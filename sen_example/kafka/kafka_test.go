package kafka

import (
	"fmt"
	"math/rand"
	"testing"
	"time"

	device_api "gitlab.senseauto.com/beacon/app/proto/api/device-service/device_api"

	"github.com/Shopify/sarama"
	cmpb "gitlab.senseauto.com/beacon/app/common-go/lib/pb"
	senseauto "gitlab.senseauto.com/beacon/app/proto/api/adaptor/senseauto/device_api"
	sweeper_api "gitlab.senseauto.com/beacon/app/proto/api/adaptor/senseauto/robosweeper/device_api"
	kafka_connector_api "gitlab.senseauto.com/beacon/app/proto/api/symphony-kafka-connector"

	"google.golang.org/protobuf/encoding/protojson"
	"google.golang.org/protobuf/proto"
	"google.golang.org/protobuf/types/known/timestamppb"
)

const (
	cfgCallNameReportDynamic = "ReportDynamic"
	cfgCallNameReportMeta    = "ReportMeta"
	cfgCallNameReportEvent   = "ReportEvent"
)

const (
	FRONT_CAMERA = "front_camera"
	REAR_CAMERA  = "rear_camera"

	FRONT_LADAR = "front_ladar"
	REAR_LADAR  = "rear_ladar"

	FRONT_CAMERA_TOPIC = "/sensor/camera/camera_front"
	REAR_CAMERA_TOPIC  = "/sensor/camera/camera_rear"
)

/*
const (

	cfgVehicleCarStatusType      = "car_status"
	cfgVehicleSensorConfigType   = "sensor_state"
	cfgVehicleSystemResourceType = "system_resource"
	cfgVehicleNodeStateType      = "node_status"

)
*/
const (
	LOOP_COUNT_META    = 100000
	LOOP_COUNT_DYNAMIC = 1000000

	cfgReportTypeVehicleData  = "vehicle_data"
	cfgReportTypeHardwareData = "hardware_data"
	cfgReportTypeSoftwareData = "software_data"
	cfgReportTypeMissionData  = "mission_data"

	//cfgReportDynamicType = "sweeper_state"
	cfgReportMetaType = "sweeper_meta"

	cfgReportMeta    = "ReportMeta"
	cfgReportDynamic = "ReportDynamic"

	symphonyId = "a6d90bfc6655a1062042279d66947b04dc61f8c7d81ff084524aa1329e473618"
)

var (
	metaReportInterval    = 2000 * time.Millisecond
	dynamicReportInterval = 5000 * time.Millisecond

	brokers = []string{
		"kafka.magnet.com:31900",
		"kafka.magnet.com:31901",
		"kafka.magnet.com:31902",
	}

	localBroker = []string{
		"localhost:9092",
	}

	topicDeviceStateConnector = "device-state-connector"
	topicDeviceState          = "device-state"

	groupName = "local-group"
)

func generateRandState() senseauto.VehicleHardwareData_Sensor_State {
	return senseauto.VehicleHardwareData_Sensor_SENSOR_RUNNING
	//return senseauto.VehicleHardwareData_Sensor_State(rand.Intn(4))
}

func generateObstaclesDistance() []float64 {
	return []float64{100 * rand.Float64(), 100 * rand.Float64()}
}

func generateMeta(client *KafkaClient) {
	//producer
	go func() {
		for i := 0; i < LOOP_COUNT_META; i++ {
			sendSymphonyMeta(client)
			time.Sleep(metaReportInterval)
		}
	}()
}

func generateDynamic(client *KafkaClient) {
	//consumer
	go func() {
		for i := 0; i < LOOP_COUNT_DYNAMIC; i++ {
			sendSymphonyDynamic(client)
			time.Sleep(dynamicReportInterval)
		}
	}()
}

func subscribeTopicDeviceStateConnector(t *testing.T, client *KafkaClient) {
	go client.RunConsumerLoop(topicDeviceStateConnector, func(msg *sarama.ConsumerMessage) (submittable bool, err error) {
		symphonyData := &kafka_connector_api.SymphonyData{}
		if err := cmpb.Unmarshal(msg.Value, symphonyData); err != nil {
			return true, err
		}

		if symphonyData.SymphonyId == symphonyId {
			t.Logf("Symphony data: symphonyId=%s, callName=%s, type=%s, data=%s",
				symphonyData.SymphonyId, symphonyData.CallName,
				symphonyData.Type, string(symphonyData.Data))
		}

		if symphonyData.DeviceType != device_api.DeviceExtra_TYPE_SENSEAUTO_ROBOSWEEPER_device_api {
			return true, nil
		}

		return true, nil
	})
}

func subscribeTopicDeviceState(t *testing.T, client *KafkaClient) {
	go client.RunConsumerLoop(topicDeviceState, func(msg *sarama.ConsumerMessage) (submittable bool, err error) {
		deviceStateMessage := &device_api.DeviceStateMessage{}
		if err := cmpb.Unmarshal(msg.Value, deviceStateMessage); err != nil {
			return true, err
		}

		if deviceStateMessage.GetType() == device_api.DeviceExtra_TYPE_SENSEAUTO_ROBOX_device_api {
			return true, nil
		}

		t.Logf("Device state: deviceId=%d, deviceType=%s",
			deviceStateMessage.DeviceId, deviceStateMessage.GetType().String())
		if sensor := deviceStateMessage.GetSenseautoRobosweeperDynamicdevice_api().GetHardwareData().GetSensor(); sensor != nil {
			if sensor.GetCamera() != nil {
				for i, camera := range sensor.GetCamera() {
					t.Logf("camera %d, name: %s, status: %s", i, camera.Name, camera.State)
				}
			}

			for i, uss := range sensor.GetUss() {
				t.Logf("USS %d, name: %s, status: %s", i, uss.Name, uss.State)
			}
		}

		return true, nil
	})
}

func mockClient(local bool, topic string) *KafkaClient {
	if local {
		return NewKafkaClient(
			WithTopic(topic),
			WithGroupName(groupName),
			WithPartitionNum(1),
			WithReplicaNum(1),
			WithLocal(),
		)
	}

	return NewKafkaClient(
		WithTopic(topic),
		WithGroupName(groupName),
		WithBrokers(brokers...),
		WithPartitionNum(1),
		WithReplicaNum(1),
		WithUser("kafka", "test123"),
	)
}

func TestKafkaClient(t *testing.T) {
	// client := mockClient(false, topicDeviceStateConnector)
	// client2 := mockClient(false, topicDeviceState)

	client := mockClient(true, topicDeviceStateConnector)
	client2 := mockClient(true, topicDeviceState)

	// client := mockClient(true, topicDeviceStateConnector)
	// client2 := mockClient(true, topicDeviceState)
	defer func() {
		client.Close()
		client2.Close()
	}()

	subscribeTopicDeviceStateConnector(t, client)
	subscribeTopicDeviceState(t, client2)

	generateMeta(client)
	generateDynamic(client)

	//select {}
	time.Sleep(3600 * time.Second)
}

func buildSweeperMeta() *sweeper_api.Metadata {
	return &sweeper_api.Metadata{
		//EnergyType: senseauto.Metadata_TYPE_BEV,
		SensorConfig: &senseauto.Metadata_SensorConfig{
			CameraConfig: []*senseauto.Metadata_SensorConfig_CameraConfig{
				{
					Id:    1000,
					Name:  FRONT_CAMERA,
					Topic: FRONT_CAMERA_TOPIC,
				},
				{
					Id:    2000,
					Name:  REAR_CAMERA,
					Topic: REAR_CAMERA_TOPIC,
				},
			},
		},
		UpdatedAt: timestamppb.Now(),
	}
}

func buildSweeperDynamicHardwareData() *sweeper_api.VehicleHardwareData {
	return &sweeper_api.VehicleHardwareData{
		Sensor: &senseauto.VehicleHardwareData_Sensor{
			Camera: []*senseauto.VehicleHardwareData_Sensor_Camera{
				{
					Id:   1000,
					Name: FRONT_CAMERA,
					//generateRandState()
					//State: senseauto.VehicleHardwareData_Sensor_SENSOR_RUNNING,
					State: generateRandState(),
				},
				{
					Id:    2000,
					Name:  REAR_CAMERA,
					State: generateRandState(),
				},
			},
			Uss: []*senseauto.VehicleHardwareData_Sensor_USS{
				{
					Id:       1000,
					Name:     FRONT_LADAR,
					State:    generateRandState(),
					Distance: generateObstaclesDistance(),
				},
				{
					Id:       2000,
					Name:     REAR_LADAR,
					State:    generateRandState(),
					Distance: generateObstaclesDistance(),
				},
			},
		},
		UpdatedAt: timestamppb.Now(),
	}
}

func initSymphonyData(callName, typ string, data []byte) *kafka_connector_api.SymphonyData {
	return &kafka_connector_api.SymphonyData{
		SymphonyId: symphonyId,
		CallName:   callName,
		Type:       typ,
		Data:       data,
		DeviceType: device_api.DeviceExtra_TYPE_SENSEAUTO_ROBOSWEEPER_device_api,
	}
}

func serialize(symphonyRaw *kafka_connector_api.SymphonyData) []byte {
	bs, _ := marshalWithProtoName(symphonyRaw)
	fmt.Printf("SymphonyRAW: %s\n", string(bs))
	return bs
}

func sendSymphonyMeta(client *KafkaClient) error {
	data, _ := marshalWithProtoName(buildSweeperMeta())
	symphonyData := initSymphonyData(cfgReportMeta, cfgReportMetaType, data)

	return client.SendMessage([]byte(symphonyData.SymphonyId), serialize(symphonyData))
}

func sendSymphonyDynamic(client *KafkaClient) error {
	data, _ := marshalWithProtoName(buildSweeperDynamicHardwareData())
	symphonyData := initSymphonyData(cfgReportDynamic, cfgReportTypeHardwareData, data)
	return client.SendMessage([]byte(symphonyData.SymphonyId), serialize(symphonyData))
}

func marshalWithProtoName(m proto.Message) ([]byte, error) {
	// "google.golang.org/protobuf/encoding/protojson"
	// return protojson.MarshalOptions{UseProtoNames: true}.Marshal(m)
	return protojson.MarshalOptions{}.Marshal(m)
}
