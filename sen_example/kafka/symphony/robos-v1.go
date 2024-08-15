package symphony

import (
	"encoding/json"
	"fmt"
	"sync"
	"time"

	device_api "gitlab.senseauto.com/beacon/app/proto/api/device-service/device_api"
	video_api "gitlab.senseauto.com/beacon/app/proto/api/video-service/device_api"

	kafka_connector_api "gitlab.senseauto.com/beacon/app/proto/api/symphony-kafka-connector"

	"google.golang.org/protobuf/proto"
	"google.golang.org/protobuf/types/known/timestamppb"
)

/*
	CallName:
		reportState         = "ReportState"  //对应car_status, system_resource, node_status
		reportSensorConfig  = "ReportSensorConfig"
	Name:
		- name: car_status
		- name: system_resource
		- name: node_status
		- name: sensor_state
*/

const (
	//defaultSymphonyId    = "9fb241b3646eb60c2322bc6fa4f3c888f59b560b38c1b84bfa8c0c3ee41d44b4"
	//defaultSymphonyId    = "1ae06e7cb11f73026ac07537f5f4a90cc31cac994337838232720e973bcfa3cf"
	//23a07e8c7fe7e0196b02f79dbb5c32d027bf0fd14ecc2e7eceb1aa8f2cada930
	defaultSymphonyId    = "23a07e8c7fe7e0196b02f79dbb5c32d027bf0fd14ecc2e7eceb1aa8f2cada930"
	callNameReportState  = "ReportState"
	callNameSensorConfig = "ReportSensorConfig"
	nameCarStatus        = "car_status"
	nameSystemResource   = "system_resource"
	nameNodeStatus       = "node_status"
	nameSensorState      = "sensor_state"
)

var symphonyRPCNameToCallNameMap = map[string]string{
	nameCarStatus:      callNameReportState,
	nameSystemResource: callNameReportState,
	nameNodeStatus:     callNameReportState,
	nameSensorState:    callNameSensorConfig,
}

func buildCarStatus() *device_api.VehicleDynamicData_DeviceState {
	ret := &device_api.VehicleDynamicData_DeviceState{
		Speed: 90.0,
		Pose: &device_api.VehicleDynamicData_DeviceState_Pose{
			//Longitude: generateRandomLongtitude(),
			//Latitude:  generateRandomLatitude(),
			Heading: 12.0,
		},
		Door: &device_api.VehicleDynamicData_DeviceState_Door{
			FrontLeft:  true,
			FrontRight: true,
			RearLeft:   true,
			RearRight:  true,
			Hood:       true,
			Trunk:      true,
		},
		Beam: &device_api.VehicleDynamicData_DeviceState_Beam{
			StopLamp:      false,
			TurnLeftLamp:  false,
			TurnRightLamp: false,
		},
		Gear: &device_api.VehicleDynamicData_DeviceState_Gear{
			Value: 36,
		},
		Steering: &device_api.VehicleDynamicData_DeviceState_Steering{
			Value: 88.8,
		},
		Throttle: &device_api.VehicleDynamicData_DeviceState_Throttle{
			Value: 30.8,
		},
		Brake: &device_api.VehicleDynamicData_DeviceState_Brake{
			Value:        60.6,
			ParkingBrake: true,
		},
		Accel: &device_api.VehicleDynamicData_DeviceState_Acceleration{
			AccelX: 1.88,
			AccelY: 6.99,
			GyroZ:  0.0,
		},
		DrivingMode: device_api.VehicleDynamicData_DeviceState_MODE_AUTONOMOUS,
		Mission: &device_api.VehicleDynamicData_DeviceState_Mission{
			MissionId: generateMissionID(),
		},
		Video: &device_api.VehicleDynamicData_DeviceState_Video{
			Streams: []*device_api.VehicleDynamicData_DeviceState_Video_StreamInfo{
				{
					Name:        "camera-front",
					Topic:       "/sensor/camera/front",
					Status:      device_api.VehicleDynamicData_DeviceState_Video_StreamInfo_STATUS_PUSHING,
					TopicStatus: video_api.TopicInfo_STATUS_PUSH_ALWAYS,
				},
				{
					Name:        "camera-backend",
					Topic:       "/sensor/camera/backend",
					Status:      device_api.VehicleDynamicData_DeviceState_Video_StreamInfo_STATUS_CLOSED,
					TopicStatus: video_api.TopicInfo_STATUS_PUSH_ALWAYS,
				},
			},
		},
		UpdatedAt: timestamppb.New(time.Now()),
		Extra: &device_api.VehicleDynamicData_DeviceState_Extra{
			Computed: &device_api.VehicleDynamicData_DeviceState_Extra_Computed{
				SpeedByFrame: 88.0,
				SessionId:    generateSessionID(),
			},
		},
	}

	ret.Pose.Longitude, ret.Pose.Latitude = generateLocation()
	return ret
}

func buildNodeState() *device_api.VehicleDynamicData_SystemNode {
	return &device_api.VehicleDynamicData_SystemNode{
		NodeState: []*device_api.VehicleDynamicData_NodeState{
			{Name: "node1", Status: device_api.VehicleDynamicData_NodeState_STATUS_ERROR},
			{Name: "node2", Status: device_api.VehicleDynamicData_NodeState_STATUS_RUNNING},
		},
		UpdatedAt: timestamppb.New(time.Now()),
	}
}

func buildSystemResource() *device_api.VehicleDynamicData_SystemResource {
	return &device_api.VehicleDynamicData_SystemResource{
		Cpu: &device_api.VehicleDynamicData_SystemResource_CPU{
			Usage:          0.7,
			AvgTemperature: 56.0,
			MaxTemperature: 200.0,
		},
		Memory: &device_api.VehicleDynamicData_SystemResource_Memory{
			Usage: 0.5,
		},
		Network: &device_api.VehicleDynamicData_SystemResource_Network{
			UpstreamRate:   17000.3,
			DownstreamRate: 100.8,
		},
		UpdatedAt: timestamppb.New(time.Now()),
	}
}

func buildSensorConfig() *device_api.VehicleMetaData_SensorConfig {
	return &device_api.VehicleMetaData_SensorConfig{
		Camera: &device_api.VehicleMetaData_SensorConfig_CameraConfig{
			CameraTopics: []string{"/sensor/camera/front", "/sensor/camera/backend", "/sensor/camera/rear"},
			FreqHz:       10.0,
			ImageHeight:  300,
			ImageWidth:   200,
		},
	}
}

func generateRobosdevice_apiSymphonyData(reportType, name string, req interface{}) (key, value []byte) {
	reqData, _ := json.Marshal(req)
	symphonyData := &kafka_connector_api.SymphonyData{
		SymphonyId: defaultSymphonyId,
		CallName:   reportType,
		Type:       name,
		Data:       reqData,
		DeviceType: device_api.DeviceExtra_TYPE_SENSEAUTO_ROBOX_device_api,
	}

	key = []byte(defaultSymphonyId)
	value, _ = Marshal(symphonyData)

	fmt.Printf("SymphonyData: %s\n", string(value))

	return
}

func SendCarCANData(client *KafkaClient, wg *sync.WaitGroup) error {
	defer wg.Done()

	var msgKey, msgValue []byte
	for name, callName := range symphonyRPCNameToCallNameMap {
		var req proto.Message
		switch name {
		case nameCarStatus:
			req = buildCarStatus()
		case nameNodeStatus:
			req = buildNodeState()
		case nameSystemResource:
			req = buildSystemResource()
		case nameSensorState:
			req = buildSensorConfig()
		}
		msgKey, msgValue = generateRobosdevice_apiSymphonyData(callName, name, req)
	}

	return client.SendMessage(msgKey, msgValue)
}
