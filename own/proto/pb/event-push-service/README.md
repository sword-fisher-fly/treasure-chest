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
go-swagger-merger -o swagger.yaml event.swagger.json event-push-rules.swagger.json
swagger.yaml 转 swagger.json : https://editor.swagger.io/
```
