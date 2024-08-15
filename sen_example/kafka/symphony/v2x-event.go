package symphony

import (
	"strconv"
	"sync"
	"time"

	common_api "gitlab.senseauto.com/beacon/app/proto/api/common"
	device_api "gitlab.senseauto.com/beacon/app/proto/api/device-service/device_api"
	kafka_connector_api "gitlab.senseauto.com/beacon/app/proto/api/symphony-kafka-connector"
)

type IngressType string

const (
	ROBOSdevice_api IngressType = "robosdevice_api"
	RSU             IngressType = "rsu"
	MEC             IngressType = "mec"
	MATRIX          IngressType = "matrix"
)

const (
	defaultMecSymphonyId             = ""
	defaultRsuSymphonyId             = ""
	defaultMatrixSymphonyId          = ""
	defaultRobosdevice_apiSymphonyId = ""
)

// 路侧单元检测到的事件类型。 不确定:0 1:交通逆行 2:交通拥堵 3:道路遗撒 4:停车 10:道路施工 11:车辆慢行 13:异常变道 14:超速 15:占用应急车道 16:闯入事件
// 17:排队超限 18:行人横穿(弱势交通参与者) 19:溢出事件 20:连续变多道 101:盲区事件

// 三种type分别是4，11，31，其中4和11为异常停车，31为公交优先
const (
	MecMsgType    = 2011
	MatrixMsgType = 2011
	RobosMsgType  = 12012
	RsuMsgType    = 2011

	MecEventType    = 11
	MatrixEventType = 201
	RobosEventType  = 3
	RsuEventType    = 4
)

var MecEventTypes = [...]int32{
	4, 11, 31,
}

var PlateNums = [...]string{
	"沪C78UIX8",
	"陕D68765X",
	"苏F263528",
}

var Brands = [...]string{
	"SENSETIME",
	"GOHONG",
	"BAIDU",
}

// common_api.TrafficData
func generateV2XEvent(ingressType IngressType) *common_api.TrafficData {
	objId := generate32ByteUUID()
	trafficData := &common_api.TrafficData{
		MsgType: MecMsgType,
		//DevNo:   "camera101",
		MecNo:     strconv.FormatUint(generateMecNo(), 10),
		Timestamp: time.Now().Unix(),
		ObjList: []*common_api.TrafficData_Object{
			{
				ID:         objId,
				PtcType:    1,
				PtcLon:     generateRandomLongtitude(),
				PtcLat:     generateRandomLatitude(),
				PtcEle:     10,
				PtcSpeed:   0.12193351142579081,
				PtcHeading: 229.58043204963897,
				VehType:    10,
				PlateNum:   getRandomPlateNum(),
				Brand:      getRandomBrand(),
			},
		},
		EvtList: []*common_api.TrafficData_Event{
			{
				ObjId:   objId,
				Ele:     10,
				EvtType: MecEventType,
				VehL:    1.0,
				VehW:    20.0,
				VehH:    10.0,
				Roi:     generateRoi(),
			},
		},
	}

	switch ingressType {
	case ROBOSdevice_api:
		trafficData.MsgType = RobosMsgType
		trafficData.EvtList[0].EvtType = RobosEventType
	case RSU:
		trafficData.MsgType = RsuMsgType
		trafficData.EvtList[0].EvtType = RsuEventType
	case MEC:
		trafficData.MsgType = MecMsgType
		trafficData.EvtList[0].EvtType = MecEventType
	case MATRIX:
		trafficData.MsgType = MatrixMsgType
		trafficData.EvtList[0].EvtType = MatrixEventType
	}

	return trafficData
}

func generateRoi() []*common_api.TrafficData_Roi {
	return []*common_api.TrafficData_Roi{
		{X: 1.2, Y: 1.3},
		{X: 291.04730224609375, Y: 180},
		{X: 1244, Y: 780},
		{X: 10, Y: 780},
		{X: 10, Y: 10.0},
		{X: 78, Y: 8899},
		{X: 1847.5177001953125, Y: 1038.6666259765625},
		{X: 885.7962036132812, Y: 114.00000762939453},
		{X: 291.04730224609375, Y: 188.88664422},
	}
}

func generateMecEvent() (key, value []byte) {
	trafficData := generateV2XEvent(MEC)
	data, _ := Marshal(trafficData)
	symphonyData := &kafka_connector_api.SymphonyData{
		SymphonyId: defaultSymphonyId,
		CallName:   "ReportEvent",
		Type:       "event",
		Data:       data,
		DeviceType: device_api.DeviceExtra_TYPE_SENSEAUTO_MEC_device_api,
	}

	key = []byte(defaultMecSymphonyId)
	value, _ = Marshal(symphonyData)

	return
}

func generateRsuEvent() (key, value []byte) {
	trafficData := generateV2XEvent(RSU)
	data, _ := Marshal(trafficData)
	symphonyData := &kafka_connector_api.SymphonyData{
		SymphonyId: defaultSymphonyId,
		CallName:   "ReportEvent",
		Type:       "event",
		Data:       data,
		DeviceType: device_api.DeviceExtra_TYPE_GOHIGH_RSU_device_api,
	}

	key = []byte(defaultRsuSymphonyId)
	value, _ = Marshal(symphonyData)

	return
}

func generateMatrixEvent() (key, value []byte) {
	trafficData := generateV2XEvent(MATRIX)
	data, _ := Marshal(trafficData)
	symphonyData := &kafka_connector_api.SymphonyData{
		SymphonyId: defaultSymphonyId,
		CallName:   "ReportEvent",
		Type:       "event",
		Data:       data,
		DeviceType: device_api.DeviceExtra_TYPE_SENSEAUTO_MATRIX_device_api,
	}

	key = []byte(defaultMatrixSymphonyId)
	value, _ = Marshal(symphonyData)

	return
}

func generateRobosdevice_apiEvent() (key, value []byte) {
	trafficData := generateV2XEvent(ROBOSdevice_api)
	data, _ := Marshal(trafficData)
	symphonyData := &kafka_connector_api.SymphonyData{
		SymphonyId: defaultSymphonyId,
		CallName:   "ReportEvent",
		Type:       "event",
		Data:       data,
		DeviceType: device_api.DeviceExtra_TYPE_SENSEAUTO_ROBOX_device_api,
	}

	key = []byte(defaultRobosdevice_apiSymphonyId)
	value, _ = Marshal(symphonyData)

	return
}

func SendEvent(client *KafkaClient, wg *sync.WaitGroup) error {
	defer wg.Done()

	var msgKey, msgValue []byte

	for _, f := range []func() ([]byte, []byte){
		generateMecEvent,
		generateMatrixEvent,
		generateRobosdevice_apiEvent,
		//generateRsuEvent,
	} {
		msgKey, msgValue = f()
	}

	return client.SendMessage(msgKey, msgValue)
}
