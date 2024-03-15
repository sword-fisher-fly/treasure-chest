# Proto 格式定义及说明
见 [格式说明](https://ones.ainewera.com/wiki/#/team/Ttz6FJha/space/LDxLaZDi/page/EV3ABTad)
# 具体定义说明
- rsm （路侧感知数据）
- vsm（车侧感知数据）
- spat（信号灯定义数据）
- rsi（交通事件）
- vir（车辆意图请求）
- rsc（车辆控车信息）
- time（时间格式定义）
- geometry（几何定义）

# 使用方法

1. `pip install protobuf<=3.20`
2. `protoc --python_out=./ *.proto`

```python
from google.protobuf import json_format
from rsi_pb2 import RSIMessage

rsi_dict = {
    "ProtocolVersion": "2",
    "SeqNo": 1,
    "Timestamp": 11111,
    "Events": [
        {
            "ID": "event1",
            "Type": 1,
            "Source": 2,
            "Position": {
                "Longitude": 1.1,
                "Latitude": 1.1,
                "Elevation": 1.1
            },
            "Polygon": [
                {
                    "Position": {
                        "Longitude": 1.1,
                        "Latitude": 1.1,
                        "Elevation": 1.1
                    }
                }
            ],
            "Description": "desc",
            "StartTime": 11111,
            "LifeTime": 3.1,
            "Priority": 1,
            "Confidence": 0.5
        }
    ],
    "Signs": [
        {
            "ID": "sign1",
            "Type": 1,
            "Position": {
                "Longitude": 1.1,
                "Latitude": 1.1,
                "Elevation": 1.1
            },
            "Description": "desc",
            "StartTime": 11111,
            "LifeTime": 3.1,
            "Priority": 1
        }
    ]
}
msg = RSIMessage()
json_format.ParseDict(rsi_dict, msg)

msg_dict = json_format.MessageToDict(msg, True, True)
```
