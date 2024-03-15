package com.sensetime.iag.v2x.device.camera;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-device/camera.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CameraServiceGrpc {

  private CameraServiceGrpc() {}

  public static final String SERVICE_NAME = "com.sensetime.iag.v2x.device.camera.CameraService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraReply> getNewCameraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewCamera",
      requestType = com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraRequest.class,
      responseType = com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraReply> getNewCameraMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraReply> getNewCameraMethod;
    if ((getNewCameraMethod = CameraServiceGrpc.getNewCameraMethod) == null) {
      synchronized (CameraServiceGrpc.class) {
        if ((getNewCameraMethod = CameraServiceGrpc.getNewCameraMethod) == null) {
          CameraServiceGrpc.getNewCameraMethod = getNewCameraMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewCamera"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraReply.getDefaultInstance()))
              .setSchemaDescriptor(new CameraServiceMethodDescriptorSupplier("NewCamera"))
              .build();
        }
      }
    }
    return getNewCameraMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraReply> getUpdateCameraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateCamera",
      requestType = com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraRequest.class,
      responseType = com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraReply> getUpdateCameraMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraReply> getUpdateCameraMethod;
    if ((getUpdateCameraMethod = CameraServiceGrpc.getUpdateCameraMethod) == null) {
      synchronized (CameraServiceGrpc.class) {
        if ((getUpdateCameraMethod = CameraServiceGrpc.getUpdateCameraMethod) == null) {
          CameraServiceGrpc.getUpdateCameraMethod = getUpdateCameraMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateCamera"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraReply.getDefaultInstance()))
              .setSchemaDescriptor(new CameraServiceMethodDescriptorSupplier("UpdateCamera"))
              .build();
        }
      }
    }
    return getUpdateCameraMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> getDeleteCamerasMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteCameras",
      requestType = com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest.class,
      responseType = com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> getDeleteCamerasMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> getDeleteCamerasMethod;
    if ((getDeleteCamerasMethod = CameraServiceGrpc.getDeleteCamerasMethod) == null) {
      synchronized (CameraServiceGrpc.class) {
        if ((getDeleteCamerasMethod = CameraServiceGrpc.getDeleteCamerasMethod) == null) {
          CameraServiceGrpc.getDeleteCamerasMethod = getDeleteCamerasMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteCameras"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply.getDefaultInstance()))
              .setSchemaDescriptor(new CameraServiceMethodDescriptorSupplier("DeleteCameras"))
              .build();
        }
      }
    }
    return getDeleteCamerasMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraReply> getGetCameraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCamera",
      requestType = com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraRequest.class,
      responseType = com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraReply> getGetCameraMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraReply> getGetCameraMethod;
    if ((getGetCameraMethod = CameraServiceGrpc.getGetCameraMethod) == null) {
      synchronized (CameraServiceGrpc.class) {
        if ((getGetCameraMethod = CameraServiceGrpc.getGetCameraMethod) == null) {
          CameraServiceGrpc.getGetCameraMethod = getGetCameraMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCamera"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraReply.getDefaultInstance()))
              .setSchemaDescriptor(new CameraServiceMethodDescriptorSupplier("GetCamera"))
              .build();
        }
      }
    }
    return getGetCameraMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraReply> getListCameraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListCamera",
      requestType = com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraRequest.class,
      responseType = com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraReply> getListCameraMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraReply> getListCameraMethod;
    if ((getListCameraMethod = CameraServiceGrpc.getListCameraMethod) == null) {
      synchronized (CameraServiceGrpc.class) {
        if ((getListCameraMethod = CameraServiceGrpc.getListCameraMethod) == null) {
          CameraServiceGrpc.getListCameraMethod = getListCameraMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListCamera"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraReply.getDefaultInstance()))
              .setSchemaDescriptor(new CameraServiceMethodDescriptorSupplier("ListCamera"))
              .build();
        }
      }
    }
    return getListCameraMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> getEnableCamerasMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnableCameras",
      requestType = com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest.class,
      responseType = com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> getEnableCamerasMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> getEnableCamerasMethod;
    if ((getEnableCamerasMethod = CameraServiceGrpc.getEnableCamerasMethod) == null) {
      synchronized (CameraServiceGrpc.class) {
        if ((getEnableCamerasMethod = CameraServiceGrpc.getEnableCamerasMethod) == null) {
          CameraServiceGrpc.getEnableCamerasMethod = getEnableCamerasMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnableCameras"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply.getDefaultInstance()))
              .setSchemaDescriptor(new CameraServiceMethodDescriptorSupplier("EnableCameras"))
              .build();
        }
      }
    }
    return getEnableCamerasMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> getDisableCamerasMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DisableCameras",
      requestType = com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest.class,
      responseType = com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> getDisableCamerasMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> getDisableCamerasMethod;
    if ((getDisableCamerasMethod = CameraServiceGrpc.getDisableCamerasMethod) == null) {
      synchronized (CameraServiceGrpc.class) {
        if ((getDisableCamerasMethod = CameraServiceGrpc.getDisableCamerasMethod) == null) {
          CameraServiceGrpc.getDisableCamerasMethod = getDisableCamerasMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DisableCameras"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply.getDefaultInstance()))
              .setSchemaDescriptor(new CameraServiceMethodDescriptorSupplier("DisableCameras"))
              .build();
        }
      }
    }
    return getDisableCamerasMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportCamerasMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ImportCameras",
      requestType = com.google.api.HttpBody.class,
      responseType = com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportCamerasMethod() {
    io.grpc.MethodDescriptor<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportCamerasMethod;
    if ((getImportCamerasMethod = CameraServiceGrpc.getImportCamerasMethod) == null) {
      synchronized (CameraServiceGrpc.class) {
        if ((getImportCamerasMethod = CameraServiceGrpc.getImportCamerasMethod) == null) {
          CameraServiceGrpc.getImportCamerasMethod = getImportCamerasMethod =
              io.grpc.MethodDescriptor.<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ImportCameras"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.api.HttpBody.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.getDefaultInstance()))
              .setSchemaDescriptor(new CameraServiceMethodDescriptorSupplier("ImportCameras"))
              .build();
        }
      }
    }
    return getImportCamerasMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.CameraExportReply> getExportCamerasMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExportCameras",
      requestType = com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest.class,
      responseType = com.sensetime.iag.v2x.device.camera.CameraProtos.CameraExportReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest,
      com.sensetime.iag.v2x.device.camera.CameraProtos.CameraExportReply> getExportCamerasMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.CameraExportReply> getExportCamerasMethod;
    if ((getExportCamerasMethod = CameraServiceGrpc.getExportCamerasMethod) == null) {
      synchronized (CameraServiceGrpc.class) {
        if ((getExportCamerasMethod = CameraServiceGrpc.getExportCamerasMethod) == null) {
          CameraServiceGrpc.getExportCamerasMethod = getExportCamerasMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest, com.sensetime.iag.v2x.device.camera.CameraProtos.CameraExportReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExportCameras"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.CameraProtos.CameraExportReply.getDefaultInstance()))
              .setSchemaDescriptor(new CameraServiceMethodDescriptorSupplier("ExportCameras"))
              .build();
        }
      }
    }
    return getExportCamerasMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CameraServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CameraServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CameraServiceStub>() {
        @java.lang.Override
        public CameraServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CameraServiceStub(channel, callOptions);
        }
      };
    return CameraServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CameraServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CameraServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CameraServiceBlockingStub>() {
        @java.lang.Override
        public CameraServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CameraServiceBlockingStub(channel, callOptions);
        }
      };
    return CameraServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CameraServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CameraServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CameraServiceFutureStub>() {
        @java.lang.Override
        public CameraServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CameraServiceFutureStub(channel, callOptions);
        }
      };
    return CameraServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class CameraServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 新增摄像头
     * </pre>
     */
    public void newCamera(com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewCameraMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新摄像头信息
     * </pre>
     */
    public void updateCamera(com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateCameraMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除摄像头
     * </pre>
     */
    public void deleteCameras(com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteCamerasMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取摄像头信息
     * </pre>
     */
    public void getCamera(com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCameraMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取摄像头列表
     * </pre>
     */
    public void listCamera(com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListCameraMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用摄像头
     * </pre>
     */
    public void enableCameras(com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnableCamerasMethod(), responseObserver);
    }

    /**
     * <pre>
     * 停用摄像头
     * </pre>
     */
    public void disableCameras(com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDisableCamerasMethod(), responseObserver);
    }

    /**
     * <pre>
     * 导入摄像头
     * </pre>
     */
    public void importCameras(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getImportCamerasMethod(), responseObserver);
    }

    /**
     * <pre>
     * 导出摄像头
     * </pre>
     */
    public void exportCameras(com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.CameraExportReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExportCamerasMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getNewCameraMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraRequest,
                com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraReply>(
                  this, METHODID_NEW_CAMERA)))
          .addMethod(
            getUpdateCameraMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraRequest,
                com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraReply>(
                  this, METHODID_UPDATE_CAMERA)))
          .addMethod(
            getDeleteCamerasMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest,
                com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply>(
                  this, METHODID_DELETE_CAMERAS)))
          .addMethod(
            getGetCameraMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraRequest,
                com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraReply>(
                  this, METHODID_GET_CAMERA)))
          .addMethod(
            getListCameraMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraRequest,
                com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraReply>(
                  this, METHODID_LIST_CAMERA)))
          .addMethod(
            getEnableCamerasMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest,
                com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply>(
                  this, METHODID_ENABLE_CAMERAS)))
          .addMethod(
            getDisableCamerasMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest,
                com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply>(
                  this, METHODID_DISABLE_CAMERAS)))
          .addMethod(
            getImportCamerasMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.api.HttpBody,
                com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>(
                  this, METHODID_IMPORT_CAMERAS)))
          .addMethod(
            getExportCamerasMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest,
                com.sensetime.iag.v2x.device.camera.CameraProtos.CameraExportReply>(
                  this, METHODID_EXPORT_CAMERAS)))
          .build();
    }
  }

  /**
   */
  public static final class CameraServiceStub extends io.grpc.stub.AbstractAsyncStub<CameraServiceStub> {
    private CameraServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CameraServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CameraServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新增摄像头
     * </pre>
     */
    public void newCamera(com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewCameraMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新摄像头信息
     * </pre>
     */
    public void updateCamera(com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateCameraMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除摄像头
     * </pre>
     */
    public void deleteCameras(com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteCamerasMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取摄像头信息
     * </pre>
     */
    public void getCamera(com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCameraMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取摄像头列表
     * </pre>
     */
    public void listCamera(com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListCameraMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用摄像头
     * </pre>
     */
    public void enableCameras(com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnableCamerasMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 停用摄像头
     * </pre>
     */
    public void disableCameras(com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDisableCamerasMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 导入摄像头
     * </pre>
     */
    public void importCameras(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getImportCamerasMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 导出摄像头
     * </pre>
     */
    public void exportCameras(com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.CameraExportReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExportCamerasMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class CameraServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<CameraServiceBlockingStub> {
    private CameraServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CameraServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CameraServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新增摄像头
     * </pre>
     */
    public com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraReply newCamera(com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewCameraMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新摄像头信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraReply updateCamera(com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateCameraMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除摄像头
     * </pre>
     */
    public com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply deleteCameras(com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteCamerasMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取摄像头信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraReply getCamera(com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCameraMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取摄像头列表
     * </pre>
     */
    public com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraReply listCamera(com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListCameraMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用摄像头
     * </pre>
     */
    public com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply enableCameras(com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnableCamerasMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 停用摄像头
     * </pre>
     */
    public com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply disableCameras(com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDisableCamerasMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 导入摄像头
     * </pre>
     */
    public com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo importCameras(com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getImportCamerasMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 导出摄像头
     * </pre>
     */
    public com.sensetime.iag.v2x.device.camera.CameraProtos.CameraExportReply exportCameras(com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExportCamerasMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class CameraServiceFutureStub extends io.grpc.stub.AbstractFutureStub<CameraServiceFutureStub> {
    private CameraServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CameraServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CameraServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新增摄像头
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraReply> newCamera(
        com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewCameraMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新摄像头信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraReply> updateCamera(
        com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateCameraMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除摄像头
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> deleteCameras(
        com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteCamerasMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取摄像头信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraReply> getCamera(
        com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCameraMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取摄像头列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraReply> listCamera(
        com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListCameraMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用摄像头
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> enableCameras(
        com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnableCamerasMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 停用摄像头
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply> disableCameras(
        com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDisableCamerasMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 导入摄像头
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> importCameras(
        com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getImportCamerasMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 导出摄像头
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.camera.CameraProtos.CameraExportReply> exportCameras(
        com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExportCamerasMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_NEW_CAMERA = 0;
  private static final int METHODID_UPDATE_CAMERA = 1;
  private static final int METHODID_DELETE_CAMERAS = 2;
  private static final int METHODID_GET_CAMERA = 3;
  private static final int METHODID_LIST_CAMERA = 4;
  private static final int METHODID_ENABLE_CAMERAS = 5;
  private static final int METHODID_DISABLE_CAMERAS = 6;
  private static final int METHODID_IMPORT_CAMERAS = 7;
  private static final int METHODID_EXPORT_CAMERAS = 8;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final CameraServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(CameraServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_NEW_CAMERA:
          serviceImpl.newCamera((com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.NewCameraReply>) responseObserver);
          break;
        case METHODID_UPDATE_CAMERA:
          serviceImpl.updateCamera((com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.UpdateCameraReply>) responseObserver);
          break;
        case METHODID_DELETE_CAMERAS:
          serviceImpl.deleteCameras((com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply>) responseObserver);
          break;
        case METHODID_GET_CAMERA:
          serviceImpl.getCamera((com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.GetCameraReply>) responseObserver);
          break;
        case METHODID_LIST_CAMERA:
          serviceImpl.listCamera((com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.ListCameraReply>) responseObserver);
          break;
        case METHODID_ENABLE_CAMERAS:
          serviceImpl.enableCameras((com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply>) responseObserver);
          break;
        case METHODID_DISABLE_CAMERAS:
          serviceImpl.disableCameras((com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraReply>) responseObserver);
          break;
        case METHODID_IMPORT_CAMERAS:
          serviceImpl.importCameras((com.google.api.HttpBody) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>) responseObserver);
          break;
        case METHODID_EXPORT_CAMERAS:
          serviceImpl.exportCameras((com.sensetime.iag.v2x.device.camera.CameraProtos.OperationCameraRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.CameraProtos.CameraExportReply>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  private static abstract class CameraServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CameraServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.device.camera.CameraProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CameraService");
    }
  }

  private static final class CameraServiceFileDescriptorSupplier
      extends CameraServiceBaseDescriptorSupplier {
    CameraServiceFileDescriptorSupplier() {}
  }

  private static final class CameraServiceMethodDescriptorSupplier
      extends CameraServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    CameraServiceMethodDescriptorSupplier(String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (CameraServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CameraServiceFileDescriptorSupplier())
              .addMethod(getNewCameraMethod())
              .addMethod(getUpdateCameraMethod())
              .addMethod(getDeleteCamerasMethod())
              .addMethod(getGetCameraMethod())
              .addMethod(getListCameraMethod())
              .addMethod(getEnableCamerasMethod())
              .addMethod(getDisableCamerasMethod())
              .addMethod(getImportCamerasMethod())
              .addMethod(getExportCamerasMethod())
              .build();
        }
      }
    }
    return result;
  }
}
