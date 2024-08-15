package kafka

type MatriceDeviceReplyInterface interface {
	GetPageNum() int32
	GetPageSize() int32
	GetTotal() int32
	GetOfflineTotal() int32
	GetOnlineTotal() int32
	Len() int32
}

type MatrixDeviceType string

const (
	MatrixDeviceTypeCamera     = "CAMERA"
	MatrixDeviceTypeMec        = "MEC"
	MatrixDeviceTypeRsu        = "RSU"
	MatrixDeviceTypeLidar      = "LIDAR"
	MatrixDeviceTypeSignal     = "SIGNAL"
	MatrixDeviceTypeAutomobile = "AUTOMOBILE"
)

type DeviceRunningStatus string

const (
	DeviceRunningStatusOnline  DeviceRunningStatus = "ONLINE"
	DeviceRunningStatusOffline DeviceRunningStatus = "OFFLINE"
)

type DeviceStatus int32

const (
	DeviceStatusDisable = 0
	DeviceStatusEnable  = 1
)

type AutoMobileType string

const (
	AutoMobileTypeBus   AutoMobileType = "BUS"
	AutoMobileTypeTaxi  AutoMobileType = "TAXI"
	AutoMobileTypeTest  AutoMobileType = "TEST"
	AutoMobileTypeOther AutoMobileType = "OTHER"
)

type AutoPilotLevel string

const (
	AutoPilotLevel1 AutoPilotLevel = "L1"
	AutoPilotLevel2 AutoPilotLevel = "L2"
	AutoPilotLevel3 AutoPilotLevel = "L3"
	AutoPilotLevel4 AutoPilotLevel = "L4"
	AutoPilotLevel5 AutoPilotLevel = "L5"
)

type ConnectMode string

const (
	ConnectModeV2X ConnectMode = "V2X"
	ConnectMode4G  ConnectMode = "4G"
	ConnectMode5G  ConnectMode = "5G"
)

type NetworkStatus string

const (
	NetworkStatusOnline  NetworkStatus = "ONLINE"
	NetworkStatusOffline NetworkStatus = "OFFLINE"
)

type CrossType string

const (
	CrossTypeTen     CrossType = "TEN_CROSS"
	CrossTypeT       CrossType = "T_CROSS"
	CrossTypeY       CrossType = "Y_CROSS"
	CrossTypeL       CrossType = "L_CROSS"
	CrossTypeOne     CrossType = "ONE_CROSS"
	CrossTypeAnnulus CrossType = "ANNULUS_CROSS" //	环形路口
	CrossTypeOther   CrossType = "OTHER"
)

type PlaceType string

const (
	PlaceTypeCross PlaceType = "CROSS"
	PlaceTypeRoad  PlaceType = "ROAD"
	PlaceTypeOther PlaceType = "OTHER"
)

type NotifyAction string

const (
	ActionCreate       NotifyAction = "CREATE"
	ActionDelete       NotifyAction = "DELETE"
	ActionStatusChange NotifyAction = "STATUS_CHANGE"
	ActionUpdate       NotifyAction = "UPDATE"
)

type NotifyType string

const (
	TypeAutomobile = "AUTOMOBILE"
	TypeCamera     = "CAMERA"
	TypeCross      = "CROSS"
	TypeMec        = "MEC"
	TypeRadar      = "RADAR"
	TypeRsu        = "RSU"
	TypeSignal     = "SIGNAL"
)

type Path [][2]float64

type Area struct {
	ID        string `json:"areaId"`
	Name      string `json:"areaName"`
	Num       string `json:"areaNo"`
	Zone      string `json:"areaZone"`
	CreatedAt int64  `json:"createTime"`
	Creator   string `json:"creator"`
	UpdatedAt int64  `json:"updateTime"`
	Updater   string `json:"updater"`
}

type Cross struct {
	AreaName   string    `json:"areaName"`
	AreaNo     string    `json:"areaNo"`
	CrossID    string    `json:"crossId"`
	CrossName  string    `json:"crossName"`
	CrossNo    string    `json:"crossNo"`
	CrossType  CrossType `json:"crossType"`
	Latitude   float64   `json:"latitude"`
	Longtitude float64   `json:"longtitude"`
	CreatedAt  int64     `json:"createTime"`
	CreatedBy  string    `json:"creator"`
	UpdatedAt  int64     `json:"updateTime"`
	UpdatedBy  string    `json:"updater"`
}

type Road struct {
	AreaName   string  `json:"areaName"`
	AreaNo     string  `json:"areaNo"`
	RoadID     string  `json:"roadId"`
	RoadName   string  `json:"roadName"`
	RoadRange  string  `json:"roadRange"`
	RoadLength float64 `json:"length"`
	RoadNo     string  `json:"roadNo"`
	RoadType   string  `json:"roadType"`
	CreatedAt  int64   `json:"createTime"`
	CreatedBy  string  `json:"creator"`
	UpdatedAt  int64   `json:"updateTime"`
	UpdatedBy  string  `json:"updater"`
}

type Place struct {
	ID        string  `json:"placeId"`
	Name      string  `json:"placeName"`
	Num       string  `json:"placeNo"`
	Type      string  `json:"placeType"`
	AreaNo    string  `json:"areaNo"`
	CrossNo   string  `json:"crossNo"`
	RouteNo   string  `json:"routeNo"`
	Latitude  float64 `json:"latitude"`
	Longitude float64 `json:"longtitude"`
	CreatedAt int64   `json:"createTime"`
	Creator   string  `json:"creator"`
	UpdatedAt int64   `json:"updatedAt"`
	Updater   string  `json:"updater"`
}

type DeviceInfoNotify struct {
	DeviceType MatrixDeviceType `json:"deviceType"`
	Action     NotifyAction     `json:"notifyAction"`
	Type       NotifyType       `json:"notifyType"`
	AutoMobile *AutoMobile      `json:"automobile"`
	Rsu        *Rsu             `json:"rsu"`
	Mec        *Mec             `json:"mec"`
	Camera     *Camera          `json:"camera"`
}

type AutoMobile struct {
	ID            string              `json:"automobileId"`
	Num           string              `json:"automobileNo"`
	Type          string              `json:"automobileTypeEnum"`
	Level         AutoPilotLevel      `json:"autopilotLevel"`
	ConnectMode   ConnectMode         `json:"connectMode"`
	Manufacturer  string              `json:"manufacturer"`
	PlateNo       string              `json:"plateNo"`
	Model         string              `json:"model"`
	Vin           string              `json:"vin"`
	Status        DeviceStatus        `json:"status"`
	NetworkStatus DeviceRunningStatus `json:"networkStatus"`
	CreatedAt     int64               `json:"createTime"`
	CreatedBy     string              `json:"creator"`
	UpdatedAt     int64               `json:"updateTime"`
	UpdatedBy     string              `json:"updater"`
}

type Camera struct {
	ID                       string  `json:"cameraId"`
	Num                      string  `json:"cameraNum"`
	Type                     string  `json:"cameraType"`
	ConnectType              string  `json:"connectType"`
	DeviceSn                 string  `json:"deviceSn"`
	InterfaceProtocolVersion string  `json:"interfaceProtocolVersion"`
	Latitude                 float64 `json:"latitude"`
	Longtitude               float64 `json:"longtitude"`
	Manufacturer             string  `json:"manufacturer"`
	Model                    string  `json:"model"`
	Name                     string  `json:"name"`
	Onvif                    struct {
		Host     string `json:"host"`
		Password string `json:"password"`
		Port     int32  `json:"port"`
		UserName string `json:"username"`
	} `json:"onvif"`
	PlaceNo   string `json:"placeNo"`
	PlaceName string `json:"placeName"`
	Protocol  string `json:"protocol"`
	Remark    string `json:"remark"`
	Rtsp      struct {
		Path string `json:"path"`
	} `json:"rtsp"`
	RunningStatus DeviceRunningStatus `json:"runStatus"`
	Status        DeviceStatus        `json:"status"`
	CreatedAt     int64               `json:"createTime"`
	CreatedBy     string              `json:"creator"`
	UpdatedAt     int64               `json:"updateTime"`
	UpdatedBy     string              `json:"updater"`
}

type Mec struct {
	ID                       string              `json:"mecId"`
	Num                      string              `json:"mecNo"`
	Name                     string              `json:"name"`
	CrossName                string              `json:"crossName"`
	CrossNo                  string              `json:"crossNo"`
	DeviceSn                 string              `json:"deviceSn"`
	InterfaceProtocolVersion string              `json:"interfaceProtocolVersion"`
	Latitude                 float64             `json:"latitude"`
	Longitude                float64             `json:"longtitude"`
	Manufacturer             string              `json:"manufacturer"`
	Model                    string              `json:"model"`
	Remark                   string              `json:"remark"`
	RunningStatus            DeviceRunningStatus `json:"devcieStatus"`
	Status                   DeviceStatus        `json:"status"`
	CreatedAt                int64               `json:"createTime"`
	CreatedBy                string              `json:"creator"`
	UpdatedAt                int64               `json:"updateTime"`
	UpdatedBy                string              `json:"updater"`
}

type Rsu struct {
	ID                       string              `json:"rsuId"`
	Num                      string              `json:"rsuNo"`
	Name                     string              `json:"name"`
	DeviceSn                 string              `json:"deviceSn"`
	InterfaceProtocolVersion string              `json:"interfaceProtocolVersion"`
	Latitude                 float64             `json:"latitude"`
	Longitude                float64             `json:"longtitude"`
	Manufacturer             string              `json:"manufacturer"`
	Model                    string              `json:"model"`
	Remark                   string              `json:"remark"`
	PlaceName                string              `json:"placeName"`
	PlaceNo                  string              `json:"placeNo"`
	RunningStatus            DeviceRunningStatus `json:"devcieStatus"`
	Status                   DeviceStatus        `json:"status"`
	CreatedAt                int64               `json:"createTime"`
	CreatedBy                string              `json:"creator"`
	UpdatedAt                int64               `json:"updateTime"`
	UpdatedBy                string              `json:"updater"`
}

type SignalLight struct {
}

type Lidar struct {
}

type CommonResponse struct {
	ErrorCode string `json:"errorCode"`
	ErrorMsg  string `json:"errorMsg"`
	Success   bool   `json:"success"`
}

type ListAutomobileRequest struct {
	AutomobileID   string `json:"automobileId"`
	AutomobileType string `json:"automobileType"`
	AutopilotLevel string `json:"autopilotLevel"`
	Manufacturer   string `json:"manufacturer"`
	NetworkStatus  string `json:"networkStatus"`
	Status         int32  `json:"status"`
	PlateNo        int32  `json:"plateNo"`
	PageNum        int32  `json:"pageNum"`
	PageSize       int32  `json:"pageSize"`
}

type ListAutomobileReply struct {
	CommonResponse
	Data struct {
		Automobiles  []*AutoMobile `json:"automobileList"`
		OfflineTotal int32         `json:"offlineTotal"`
		OnlineTotal  int32         `json:"onlineTotal"`
		PageNum      int32         `json:"pageNum"`
		PageSize     int32         `json:"pageSize"`
		Pages        int32         `json:"pages"`
		Size         int32         `json:"size"`
		Total        int32         `json:"total"`
	} `json:"data"`
}

func (d *ListAutomobileReply) GetPageNum() int32 {
	if d == nil {
		return 0
	}

	return d.Data.PageNum
}

func (d *ListAutomobileReply) GetPageSize() int32 {
	if d == nil {
		return 0
	}

	return d.Data.PageSize
}

func (d *ListAutomobileReply) GetTotal() int32 {
	if d == nil {
		return 0
	}

	return d.Data.Total
}

func (d *ListAutomobileReply) GetOfflineTotal() int32 {
	if d == nil {
		return 0
	}

	return d.Data.OfflineTotal
}

func (d *ListAutomobileReply) GetOnlineTotal() int32 {
	if d == nil {
		return 0
	}

	return d.Data.OnlineTotal
}

func (d *ListAutomobileReply) Len() int32 {
	if d == nil {
		return 0
	}

	return int32(len(d.Data.Automobiles))
}

type ListMecRequest struct {
	AreaNo       string `json:"areaNo"`
	CrossNo      string `json:"crossNo"`
	DeviceSn     string `json:"deviceSn"`
	DeviceStatus string `json:"deviceStatus"`
	Manufacturer string `json:"manufacturer"`
	MecID        string `json:"mecId"`
	Name         string `json:"name"`
	Status       int32  `json:"status"`
	PageNum      int32  `json:"pageNum"`
	PageSize     int32  `json:"pageSize"`
}

type ListMecReply struct {
	CommonResponse
	Data struct {
		Mecs         []*Mec `json:"mecs"`
		OfflineTotal int32  `json:"offlineTotal"`
		OnlineTotal  int32  `json:"onlineTotal"`
		PageNum      int32  `json:"pageNum"`
		PageSize     int32  `json:"pageSize"`
		Pages        int32  `json:"pages"`
		Size         int32  `json:"size"`
		Total        int32  `json:"total"`
	} `json:"data"`
}

func (d *ListMecReply) GetPageNum() int32 {
	if d == nil {
		return 0
	}

	return d.Data.PageNum
}

func (d *ListMecReply) GetPageSize() int32 {
	if d == nil {
		return 0
	}

	return d.Data.PageSize
}

func (d *ListMecReply) GetTotal() int32 {
	if d == nil {
		return 0
	}

	return d.Data.Total
}

func (d *ListMecReply) GetOfflineTotal() int32 {
	if d == nil {
		return 0
	}

	return d.Data.OfflineTotal
}

func (d *ListMecReply) GetOnlineTotal() int32 {
	if d == nil {
		return 0
	}

	return d.Data.OnlineTotal
}

func (d *ListMecReply) Len() int32 {
	if d == nil {
		return 0
	}

	return int32(len(d.Data.Mecs))
}

type ListRsuRequest struct {
	AreaNo       string `json:"areaNo"`
	CrossNo      string `json:"crossNo"`
	DeviceSn     string `json:"deviceSn"`
	DeviceStatus string `json:"deviceStatus"`
	Manufacturer string `json:"manufacturer"`
	Name         string `json:"name"`
	RsuID        string `json:"rsuId"`
	PlaceNo      string `json:"placeNo"`
	Status       int32  `json:"status"`
	PageNum      int32  `json:"pageNum"`
	PageSize     int32  `json:"pageSize"`
}

type ListRsuReply struct {
	CommonResponse
	Data struct {
		Rsus         []*Rsu `json:"rsus"`
		OfflineTotal int32  `json:"offlineTotal"`
		OnlineTotal  int32  `json:"onlineTotal"`
		PageNum      int32  `json:"pageNum"`
		PageSize     int32  `json:"pageSize"`
		Pages        int32  `json:"pages"`
		Size         int32  `json:"size"`
		Total        int32  `json:"total"`
	} `json:"data"`
}

func (d *ListRsuReply) GetPageNum() int32 {
	if d == nil {
		return 0
	}

	return d.Data.PageNum
}

func (d *ListRsuReply) GetPageSize() int32 {
	if d == nil {
		return 0
	}

	return d.Data.PageSize
}

func (d *ListRsuReply) GetTotal() int32 {
	if d == nil {
		return 0
	}

	return d.Data.Total
}

func (d *ListRsuReply) GetOfflineTotal() int32 {
	if d == nil {
		return 0
	}

	return d.Data.OfflineTotal
}

func (d *ListRsuReply) GetOnlineTotal() int32 {
	if d == nil {
		return 0
	}

	return d.Data.OnlineTotal
}

func (d *ListRsuReply) Len() int32 {
	if d == nil {
		return 0
	}

	return int32(len(d.Data.Rsus))
}

type ListCameraRequest struct {
	AreaNo       string `json:"areaNo"`
	CameraID     string `json:"cameraId"`
	DeviceSn     string `json:"deviceSn"`
	DeviceStatus string `json:"runStatus"`
	Manufacturer string `json:"manufacturer"`
	Name         string `json:"name"`
	PlaceNo      string `json:"placeNo"`
	Status       int32  `json:"status"`
	PageNum      int32  `json:"pageNum"`
	PageSize     int32  `json:"pageSize"`
}

type ListCameraReply struct {
	CommonResponse
	Data struct {
		Cameras      []*Camera `json:"cameras"`
		OfflineTotal int32     `json:"offlineTotal"`
		OnlineTotal  int32     `json:"onlineTotal"`
		PageNum      int32     `json:"pageNum"`
		PageSize     int32     `json:"pageSize"`
		Pages        int32     `json:"pages"`
		Size         int32     `json:"size"`
		Total        int32     `json:"total"`
	} `json:"data"`
}

func (d *ListCameraReply) GetPageNum() int32 {
	if d == nil {
		return 0
	}

	return d.Data.PageNum
}

func (d *ListCameraReply) GetPageSize() int32 {
	if d == nil {
		return 0
	}

	return d.Data.PageSize
}

func (d *ListCameraReply) GetTotal() int32 {
	if d == nil {
		return 0
	}

	return d.Data.Total
}

func (d *ListCameraReply) GetOfflineTotal() int32 {
	if d == nil {
		return 0
	}

	return d.Data.OfflineTotal
}

func (d *ListCameraReply) GetOnlineTotal() int32 {
	if d == nil {
		return 0
	}

	return d.Data.OnlineTotal
}

func (d *ListCameraReply) Len() int32 {
	if d == nil {
		return 0
	}

	return int32(len(d.Data.Cameras))
}

type ListAreaRequest struct {
	PageNum  int32 `json:"pageNum"`
	PageSize int32 `json:"pageSize"`
}

type ListAreaResponse struct {
	CommonResponse
	Data struct {
		AreaInfoVoList []*Area `json:"areaList"`
		PageNum        int32   `json:"pageNum"`
		PageSize       int32   `json:"pageSize"`
		Pages          int32   `json:"pages"`
		Size           int32   `json:"size"`
		Total          int32   `json:"total"`
	} `json:"data"`
}

type ListCrossRequest struct {
	AreaNo    string    `json:"areaNo"`
	CrossID   string    `json:"crossId"`
	CrossName string    `json:"crossName"`
	CrossType CrossType `json:"crossType"`
	PageNum   int32     `json:"pageNum"`
	PageSize  int32     `json:"pageSize"`
}

type ListCrossResponse struct {
	CommonResponse
	Data struct {
		CrossList []*Cross `json:"crossList"`
		PageNum   int32    `json:"pageNum"`
		PageSize  int32    `json:"pageSize"`
		Pages     int32    `json:"pages"`
		Size      int32    `json:"size"`
		Total     int32    `json:"total"`
	} `json:"data"`
}

type ListPlaceRequest struct {
	AreaNo    string    `json:"areaNo"`
	CrossNo   string    `json:"crossNo"`
	PlaceID   string    `json:"placeId"`
	PlaceName string    `json:"placeName"`
	PlaceType PlaceType `json:"placeType"`
	PageNum   int32     `json:"pageNum"`
	PageSize  int32     `json:"pageSize"`
}

type ListPlaceResponse struct {
	CommonResponse
	Data struct {
		PlaceList []*Place `json:"placeList"`
		PageNum   int32    `json:"pageNum"`
		PageSize  int32    `json:"pageSize"`
		Pages     int32    `json:"pages"`
		Size      int32    `json:"size"`
		Total     int32    `json:"total"`
	} `json:"data"`
}

type ListRoadResponse struct {
	CommonResponse
	Data struct {
		RoadList []*Road `json:"roadList"`
		PageNum  int32   `json:"pageNum"`
		PageSize int32   `json:"pageSize"`
		Pages    int32   `json:"pages"`
		Size     int32   `json:"size"`
		Total    int32   `json:"total"`
	} `json:"data"`
}

type GetAutoMobileReply struct {
	CommonResponse
	Data struct {
		AutoMobile
	} `json:"data"`
}

type GetCameraReply struct {
	CommonResponse
	Data struct {
		Camera
	} `json:"data"`
}

type GetRsuReply struct {
	CommonResponse
	Data struct {
		Rsu
	} `json:"data"`
}

type GetMecReply struct {
	CommonResponse
	Data struct {
		Mec
	} `json:"data"`
}
