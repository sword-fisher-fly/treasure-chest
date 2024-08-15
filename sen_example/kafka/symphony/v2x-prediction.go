package symphony

import (
	"encoding/json"
	"fmt"
	"strconv"
	"sync"

	"gitlab.senseauto.com/beacon/app/proto/api/common"

	device_api "gitlab.senseauto.com/beacon/app/proto/api/device-service/device_api"
)

const (
	defaultDeviceID = "33220816716574720"
)

type AlgorithmOutput struct {
	DeviceID  string          `json:"device_id"`
	Key       string          `json:"key"`
	Data      json.RawMessage `json:"data"`
	Timestamp int64           `json:"timestamp"`
}

type Ptc struct {
	ID          string `json:"id"`
	Filter      string `json:"filter"`
	PositionENU struct {
		X float64 `json:"x"`
		Y float64 `json:"y"`
		Z float64 `json:"z"`
	} `json:"position-ENU"`
	PositionLLH struct {
		Lon float64 `json:"lon"`
		Lat float64 `json:"lat"`
		Ele float64 `json:"ele"`
	} `json:"position-LLH"`
	Yaw        float64 `json:"yaw"`
	Type       int     `json:"type"`
	Color      string  `json:"color"`
	Trajectory struct {
		Width float64 `json:"width"`
		Color string  `json:"color"`
		Shape []struct {
			PositionENU struct {
				X float64 `json:"x"`
				Y float64 `json:"y"`
				Z float64 `json:"z"`
			} `json:"position-ENU"`
			PositionLLH struct {
				Lon float64 `json:"lon"`
				Lat float64 `json:"lat"`
				Ele float64 `json:"ele"`
			} `json:"position-LLH"`
		} `json:"shape"`
	} `json:"trajectory"`
	Prediction struct {
		Width float64 `json:"width"`
		Color string  `json:"color"`
		Shape []struct {
			PositionENU struct {
				X float64 `json:"x"`
				Y float64 `json:"y"`
				Z float64 `json:"z"`
			} `json:"position-ENU"`
			PositionLLH struct {
				Lon float64 `json:"lon"`
				Lat float64 `json:"lat"`
				Ele float64 `json:"ele"`
			} `json:"position-LLH"`
		} `json:"shape"`
	} `json:"prediction"`
}

type TrafficLight struct {
	ID       string `json:"id"`
	Filter   string `json:"filter"`
	Movement int    `json:"movement"`
	Color    int    `json:"color"`
	Number   int    `json:"number"`
}

type SpeedSuggestion struct {
	ID        string    `json:"id"`
	Filter    string    `json:"filter"`
	CurSpeed  float64   `json:"curSpeed"`
	Suggested Suggested `json:"suggested"`
}

type Suggested struct {
	Lower  float64 `json:"lower"`
	Higher float64 `json:"higher"`
}

type Text struct {
	ID      string `json:"id"`
	Filter  string `json:"filter"`
	Content string `json:"content"`
}

type PositionLLH struct {
	Lon float64 `json:"lon"`
	Lat float64 `json:"lat"`
	Ele float64 `json:"ele"`
}

type Polygon struct {
	ID     string `json:"id"`
	Filter string `json:"filter"`
	Color  string `json:"color"`
	Shape  []struct {
		PositionENU struct {
			X float64 `json:"x"`
			Y float64 `json:"y"`
			Z float64 `json:"z"`
		} `json:"position-ENU"`
		PositionLLH struct {
			Lon float64 `json:"lon"`
			Lat float64 `json:"lat"`
			Ele float64 `json:"ele"`
		} `json:"position-LLH"`
	} `json:"shape"`
}

type DevicePrediction struct {
	MsgCnt          int             `json:"msgCnt"`
	TimeStamp       int             `json:"timeStamp"`
	LifeTime        float64         `json:"lifeTime"`
	Ptc             []Ptc           `json:"ptc"`
	Text            []Text          `json:"text"`
	TrafficLight    []TrafficLight  `json:"trafficLight"`
	SpeedSuggestion SpeedSuggestion `json:"speedSuggestion"`
	Polygon         []Polygon       `json:"polygon"`
}

var V2xPredictionFilterName = map[string]string{
	"traffic_light_countdown": "红绿灯倒计时提醒",       //  对应上报的字段 text
	"red_light_alert":         "闯红灯预警",          //    对应上报的字段 text
	"RSC":                     "车速建议",           //     对应上报的字段 speed_suggestion
	"SVW":                     "异常停车提醒",         //    对应上报的字段 text/comment
	"BSW":                     "盲区碰撞预警",         //    对应上报的字段 comment
	"VRUCW":                   "VRU弱势交通参与者碰撞预警", // 对应上报的字段 text/comment
	"CWM":                     "前向碰撞预警",         //     对应上报的字段 text/comment
	"OutOfRange":              "超出运营区域",
	// "暂无":                  "交叉口碰撞预警",
	// "暂无":                  "绿灯起步提醒",
}

var V2xPredictionFilterContent = map[string]string{
	"traffic_light_countdown": "红绿灯倒计时提醒",
	"red_light_alert":         "以当前车速通行存在闯红灯风险",
	"RSC":                     "请按照建议车速行驶",
	"SVW":                     "检测到XXXXXXX位置存在异常停车",
	"BSW":                     "检测到车辆盲区有行人通过，请减速行驶",
	"VRUCW":                   "检测到车辆周围有弱势交通参与者，请减速慢行",
	"CWM":                     "检测到车辆前向有碰撞风险，请减速慢行",
	"OutOfRange":              "超出运营区域",
	// "暂无":                  "检测到车辆周围有交叉路口，存在碰撞风险，请减速慢行",
	// "暂无":                  "当前为绿灯请尽快通过路口",
}

func buildAlgorithmData() []byte {
	return []byte(fmt.Sprintf(`{"key":"sensev2x_HMI","device_id":"%s","timestamp":1675048877701,"data":{"msgCnt":74,"deviceID":"56857709454700544","lifeTime":0.17,"ptc":[{"id":"56857709454700544","filter":"SSM","position-ENU":{"x":0,"y":0,"z":-100},"position-LLH":{"lon":0,"lat":0,"ele":-100},"yaw":1.5736781358718872,"type":1,"color":"#ffffff","__not_warned__":true,"prediction":{"width":1,"color":"#80808080","shape":[{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}},{"position-ENU":{"x":-13046.0380859375,"y":-1344.5546875,"z":0},"position-LLH":{"lon":121.79603270361903,"lat":30.88293664226478,"ele":13.472987120162452}}]}},{"id":"O2023013011080575600000000ST1464276301538","filter":"SSM","position-ENU":{"x":-13046.701398604308,"y":-1322.1415003397985,"z":-12.46957426022788},"position-LLH":{"lon":121.79602521364872,"lat":30.883138772682628,"ele":1},"yaw":3.0107882022857666,"type":1,"color":"#808080","__not_warned__":false,"comment":"SVW"},{"id":"O2023013010515169700000000ST1780133035834","filter":"SSM","position-ENU":{"x":-13045.959558423425,"y":-1319.6747600190126,"z":-12.467545220682993},"position-LLH":{"lon":121.79603294029543,"lat":30.88316103029772,"ele":1},"yaw":1.545515775680542,"type":1,"color":"#ffff00","__not_warned__":false,"comment":"BSW"}],"text":[{"id":"O2023013011080575600000000ST1464276301538","filter":"SVW","content":"<span style='color:#808080'><b>正前方17.44米有异常车辆 </b></span>"}],"trafficLight":[],"speedSuggestion":{},"polygon":[],"timeStamp":1675048877701,"__from__":"uu"}}`, defaultDeviceID))
}

func buildPredictionData() (*device_api.Prediction, error) {
	data := "{\"msgCnt\": 26, \"lifeTime\": 1.5, \"ptc\": [{\"id\": \"RSU_veh_oego\", \"filter\": \"SSM\", \"position-ENU\": {\"x\": -13010.397225376568, \"y\": -1441.3448208004313, \"z\": -12.421411365495715}, \"position-LLH\": {\"lon\": 121.7964064028463, \"lat\": 30.882063985739, \"ele\": 1.0}, \"yaw\": 6.278423309326172, \"type\": 1, \"color\": \"#ffffff\", \"__not_warned__\": true}, {\"id\": \"RSU_veh_1\", \"filter\": \"SSM\", \"position-ENU\": {\"x\": -13029.488905672823, \"y\": -1441.252404378279, \"z\": -12.460328691586597}, \"position-LLH\": {\"lon\": 121.7962067427676, \"lat\": 30.882064609185566, \"ele\": 1.0}, \"yaw\": 6.278246879577637, \"type\": 1, \"color\": \"#ffffff\", \"__not_warned__\": true}, {\"id\": \"RSU_motor_0\", \"filter\": \"SSM\", \"position-ENU\": {\"x\": -13068.804095670663, \"y\": -1437.6551022661674, \"z\": -12.539878357793327}, \"position-LLH\": {\"lon\": 121.795795542345, \"lat\": 30.882096622348374, \"ele\": 1.0}, \"yaw\": 3.137989044189453, \"type\": 2, \"color\": \"#ffffff\", \"__not_warned__\": true}], \"text\": [{\"id\": \"TLC_OBU_veh_0\", \"filter\": \"traffic_light_countdown\", \"content\": \"\\u4e0b\\u4e00\\u4e2a\\u4ea4\\u53c9\\u53e3\\uff1a<b>4</b> \\u4e1c\\u8fdb\\u53e3\\u9053\"}, {\"id\": \"RLA: OBU_veh_0\", \"filter\": \"red_light_alert\", \"content\": \"<p><b><span style='color:red'>\\u5b58\\u5728\\u95ef\\u7ea2\\u706f\\u98ce\\u9669\\uff01\\u8bf7\\u5408\\u7406\\u63a7\\u5236\\u8f66\\u901f\\uff01</span></b></p><p>\\u8f66\\u8f86\\u5c06\\u4e8e<b>27\\u79d2</b>\\u5230\\u8fbe\\u4ea4\\u53c9\\u53e3\\uff0c<span style='color:green'>\\u7eff\\u706f</span>\\u5c06\\u4e8e<b>41\\u79d2</b>\\u5230\\u6765</p>\"}], \"trafficLight\": [{\"id\": \"TLC_13_OBU_veh_0\", \"filter\": \"traffic_light_countdown\", \"direction\": 2, \"movement\": 13, \"color\": 4, \"number\": 41}, {\"id\": \"TLC_12_OBU_veh_0\", \"filter\": \"traffic_light_countdown\", \"direction\": 2, \"movement\": 12, \"color\": 4, \"number\": 41}], \"speedSuggestion\": {\"id\": \"OBU_veh_0\", \"filter\": \"RSC\", \"curSpeed\": 19.8, \"suggested\": {\"lower\": 10.3, \"higher\": 12.8}}, \"polygon\": [], \"timeStamp\": 1669607922247}"
	output := AlgorithmOutput{
		DeviceID:  defaultDeviceID,
		Key:       "",
		Data:      json.RawMessage(data),
		Timestamp: 0,
	}

	deviceID, err := strconv.ParseUint(output.DeviceID, 10, 64)
	if err != nil {
		return nil, err
	}

	prediction := &DevicePrediction{}
	if err := json.Unmarshal(output.Data, prediction); err != nil {
		return nil, err
	}

	return mappingDevicePrediction(deviceID, prediction), nil
}

func mappingDevicePrediction(
	deviceID uint64,
	prediction *DevicePrediction,
) *device_api.Prediction {
	ptc := []*device_api.Ptc{}
	for _, p := range prediction.Ptc {
		ptc = append(ptc, &device_api.Ptc{
			Id:   p.ID,
			Type: p.Filter,
			Position: &common.Position{
				Longitude: p.PositionLLH.Lon,
				Latitude:  p.PositionLLH.Lat,
			},
		})
	}

	text := []*device_api.Text{}
	for _, t := range prediction.Text {
		text = append(text, &device_api.Text{
			Id:      t.ID,
			Type:    t.Filter,
			Name:    V2xPredictionFilterName[t.Filter],
			Content: V2xPredictionFilterContent[t.Filter],
		})
	}

	trafficLight := []*device_api.TrafficLight{}
	for _, t := range prediction.TrafficLight {
		trafficLight = append(trafficLight, &device_api.TrafficLight{
			Id:       t.ID,
			Type:     t.Filter,
			Movement: int32(t.Movement),
			Color:    int32(t.Color),
		})
	}

	speedSuggestion := &device_api.SpeedSuggestion{
		Id:       prediction.SpeedSuggestion.ID,
		Type:     prediction.SpeedSuggestion.Filter,
		CurSpeed: prediction.SpeedSuggestion.CurSpeed,
		Suggested: &device_api.SpeedSuggestion_Suggested{
			Lower:  prediction.SpeedSuggestion.Suggested.Lower,
			Higher: prediction.SpeedSuggestion.Suggested.Higher,
		},
	}

	return &device_api.Prediction{
		DeviceId:        deviceID,
		Timestamp:       int64(prediction.TimeStamp),
		LifeTime:        prediction.LifeTime,
		Ptc:             ptc,
		Text:            text,
		TrafficLight:    trafficLight,
		SpeedSuggestion: speedSuggestion,
		Polygon:         []*device_api.Polygon{},
	}
}

func SendPrediction(client *KafkaClient, wg *sync.WaitGroup) error {
	defer wg.Done()

	var msgKey, msgValue []byte

	msgKey = []byte(defaultDeviceID)

	predict, err := buildPredictionData()
	if err != nil {
		return err
	}

	msgValue, _ = Marshal(predict)

	return client.SendMessage(msgKey, msgValue)
}

func SendAlgorithmOutput(client *KafkaClient, wg *sync.WaitGroup) error {
	defer wg.Done()

	msgKey := []byte(defaultDeviceID)
	msgValue := buildAlgorithmData()

	return client.SendMessage(msgKey, msgValue)
}
