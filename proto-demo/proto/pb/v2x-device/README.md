swagger 上传文件定义示例片段

```
"/camera/import": {
  "post": {
    "summary": "导入摄像头",
    "operationId": "CameraService_ImportCameras",
    "consumes": [
        "multipart/form-data"
    ],
    "responses": {
      "200": {
        "description": "A successful response.",
        "schema": {
          "$ref": "#/definitions/baseImportResultReplyVo"
        }
      }
    },
    "parameters": [
      {
        "name": "file",
        "in": "formData",
        "required": false,
        "type": "file"
      }
    ],
    "tags": [
      "CameraService"
    ]
  }
}
```
swagger接口文件合并：
```
go install github.com/g3co/go-swagger-merger@latest
go-swagger-merger -o swagger.yaml area.swagger.json base.swagger.json camera.swagger.json camera_platform.swagger.json  cross.swagger.json  mec.swagger.json place.swagger.json radar.swagger.json  road.swagger.json  rsu.swagger.json vehicle_sensor.swagger.json signal_controller.swagger.json signal_light.swagger.json vehicle.swagger.json vehicle_platform.swagger.json
swagger.yaml 转 swagger.json : https://editor.swagger.io/
```
