package com.sensetime.iag.v2x.device.camera.platform;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-device/camera_platform.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CameraPlatformServiceGrpc {

  private CameraPlatformServiceGrpc() {}

  public static final String SERVICE_NAME = "com.sensetime.iag.v2x.device.camera.platform.CameraPlatformService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformRequest,
      com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformReply> getNewCameraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewCamera",
      requestType = com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformRequest.class,
      responseType = com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformRequest,
      com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformReply> getNewCameraMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformRequest, com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformReply> getNewCameraMethod;
    if ((getNewCameraMethod = CameraPlatformServiceGrpc.getNewCameraMethod) == null) {
      synchronized (CameraPlatformServiceGrpc.class) {
        if ((getNewCameraMethod = CameraPlatformServiceGrpc.getNewCameraMethod) == null) {
          CameraPlatformServiceGrpc.getNewCameraMethod = getNewCameraMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformRequest, com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewCamera"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformReply.getDefaultInstance()))
              .setSchemaDescriptor(new CameraPlatformServiceMethodDescriptorSupplier("NewCamera"))
              .build();
        }
      }
    }
    return getNewCameraMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformRequest,
      com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformReply> getUpdateCameraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateCamera",
      requestType = com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformRequest.class,
      responseType = com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformRequest,
      com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformReply> getUpdateCameraMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformRequest, com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformReply> getUpdateCameraMethod;
    if ((getUpdateCameraMethod = CameraPlatformServiceGrpc.getUpdateCameraMethod) == null) {
      synchronized (CameraPlatformServiceGrpc.class) {
        if ((getUpdateCameraMethod = CameraPlatformServiceGrpc.getUpdateCameraMethod) == null) {
          CameraPlatformServiceGrpc.getUpdateCameraMethod = getUpdateCameraMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformRequest, com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateCamera"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformReply.getDefaultInstance()))
              .setSchemaDescriptor(new CameraPlatformServiceMethodDescriptorSupplier("UpdateCamera"))
              .build();
        }
      }
    }
    return getUpdateCameraMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.OperationCameraPlatformRequest,
      com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.DeleteGb28181PlatformReply> getDeleteCamerasMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteCameras",
      requestType = com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.OperationCameraPlatformRequest.class,
      responseType = com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.DeleteGb28181PlatformReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.OperationCameraPlatformRequest,
      com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.DeleteGb28181PlatformReply> getDeleteCamerasMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.OperationCameraPlatformRequest, com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.DeleteGb28181PlatformReply> getDeleteCamerasMethod;
    if ((getDeleteCamerasMethod = CameraPlatformServiceGrpc.getDeleteCamerasMethod) == null) {
      synchronized (CameraPlatformServiceGrpc.class) {
        if ((getDeleteCamerasMethod = CameraPlatformServiceGrpc.getDeleteCamerasMethod) == null) {
          CameraPlatformServiceGrpc.getDeleteCamerasMethod = getDeleteCamerasMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.OperationCameraPlatformRequest, com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.DeleteGb28181PlatformReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteCameras"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.OperationCameraPlatformRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.DeleteGb28181PlatformReply.getDefaultInstance()))
              .setSchemaDescriptor(new CameraPlatformServiceMethodDescriptorSupplier("DeleteCameras"))
              .build();
        }
      }
    }
    return getDeleteCamerasMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181CameraPlatformRequest,
      com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181PlatformReply> getGetCameraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCamera",
      requestType = com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181CameraPlatformRequest.class,
      responseType = com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181PlatformReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181CameraPlatformRequest,
      com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181PlatformReply> getGetCameraMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181CameraPlatformRequest, com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181PlatformReply> getGetCameraMethod;
    if ((getGetCameraMethod = CameraPlatformServiceGrpc.getGetCameraMethod) == null) {
      synchronized (CameraPlatformServiceGrpc.class) {
        if ((getGetCameraMethod = CameraPlatformServiceGrpc.getGetCameraMethod) == null) {
          CameraPlatformServiceGrpc.getGetCameraMethod = getGetCameraMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181CameraPlatformRequest, com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181PlatformReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCamera"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181CameraPlatformRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181PlatformReply.getDefaultInstance()))
              .setSchemaDescriptor(new CameraPlatformServiceMethodDescriptorSupplier("GetCamera"))
              .build();
        }
      }
    }
    return getGetCameraMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformRequest,
      com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformReply> getListCameraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListCamera",
      requestType = com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformRequest.class,
      responseType = com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformRequest,
      com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformReply> getListCameraMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformRequest, com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformReply> getListCameraMethod;
    if ((getListCameraMethod = CameraPlatformServiceGrpc.getListCameraMethod) == null) {
      synchronized (CameraPlatformServiceGrpc.class) {
        if ((getListCameraMethod = CameraPlatformServiceGrpc.getListCameraMethod) == null) {
          CameraPlatformServiceGrpc.getListCameraMethod = getListCameraMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformRequest, com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListCamera"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformReply.getDefaultInstance()))
              .setSchemaDescriptor(new CameraPlatformServiceMethodDescriptorSupplier("ListCamera"))
              .build();
        }
      }
    }
    return getListCameraMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CameraPlatformServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CameraPlatformServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CameraPlatformServiceStub>() {
        @java.lang.Override
        public CameraPlatformServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CameraPlatformServiceStub(channel, callOptions);
        }
      };
    return CameraPlatformServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CameraPlatformServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CameraPlatformServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CameraPlatformServiceBlockingStub>() {
        @java.lang.Override
        public CameraPlatformServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CameraPlatformServiceBlockingStub(channel, callOptions);
        }
      };
    return CameraPlatformServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CameraPlatformServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CameraPlatformServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CameraPlatformServiceFutureStub>() {
        @java.lang.Override
        public CameraPlatformServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CameraPlatformServiceFutureStub(channel, callOptions);
        }
      };
    return CameraPlatformServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class CameraPlatformServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 新建平台
     * </pre>
     */
    public void newCamera(com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewCameraMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新摄像头平台信息
     * </pre>
     */
    public void updateCamera(com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateCameraMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除摄像头平台
     * </pre>
     */
    public void deleteCameras(com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.OperationCameraPlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.DeleteGb28181PlatformReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteCamerasMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取平台信息
     * </pre>
     */
    public void getCamera(com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181CameraPlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181PlatformReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCameraMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取平台列表
     * </pre>
     */
    public void listCamera(com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListCameraMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getNewCameraMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformRequest,
                com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformReply>(
                  this, METHODID_NEW_CAMERA)))
          .addMethod(
            getUpdateCameraMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformRequest,
                com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformReply>(
                  this, METHODID_UPDATE_CAMERA)))
          .addMethod(
            getDeleteCamerasMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.OperationCameraPlatformRequest,
                com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.DeleteGb28181PlatformReply>(
                  this, METHODID_DELETE_CAMERAS)))
          .addMethod(
            getGetCameraMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181CameraPlatformRequest,
                com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181PlatformReply>(
                  this, METHODID_GET_CAMERA)))
          .addMethod(
            getListCameraMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformRequest,
                com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformReply>(
                  this, METHODID_LIST_CAMERA)))
          .build();
    }
  }

  /**
   */
  public static final class CameraPlatformServiceStub extends io.grpc.stub.AbstractAsyncStub<CameraPlatformServiceStub> {
    private CameraPlatformServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CameraPlatformServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CameraPlatformServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建平台
     * </pre>
     */
    public void newCamera(com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewCameraMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新摄像头平台信息
     * </pre>
     */
    public void updateCamera(com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateCameraMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除摄像头平台
     * </pre>
     */
    public void deleteCameras(com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.OperationCameraPlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.DeleteGb28181PlatformReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteCamerasMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取平台信息
     * </pre>
     */
    public void getCamera(com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181CameraPlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181PlatformReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCameraMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取平台列表
     * </pre>
     */
    public void listCamera(com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListCameraMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class CameraPlatformServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<CameraPlatformServiceBlockingStub> {
    private CameraPlatformServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CameraPlatformServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CameraPlatformServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建平台
     * </pre>
     */
    public com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformReply newCamera(com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewCameraMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新摄像头平台信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformReply updateCamera(com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateCameraMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除摄像头平台
     * </pre>
     */
    public com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.DeleteGb28181PlatformReply deleteCameras(com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.OperationCameraPlatformRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteCamerasMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取平台信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181PlatformReply getCamera(com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181CameraPlatformRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCameraMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取平台列表
     * </pre>
     */
    public com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformReply listCamera(com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListCameraMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class CameraPlatformServiceFutureStub extends io.grpc.stub.AbstractFutureStub<CameraPlatformServiceFutureStub> {
    private CameraPlatformServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CameraPlatformServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CameraPlatformServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建平台
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformReply> newCamera(
        com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewCameraMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新摄像头平台信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformReply> updateCamera(
        com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateCameraMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除摄像头平台
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.DeleteGb28181PlatformReply> deleteCameras(
        com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.OperationCameraPlatformRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteCamerasMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取平台信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181PlatformReply> getCamera(
        com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181CameraPlatformRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCameraMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取平台列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformReply> listCamera(
        com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListCameraMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_NEW_CAMERA = 0;
  private static final int METHODID_UPDATE_CAMERA = 1;
  private static final int METHODID_DELETE_CAMERAS = 2;
  private static final int METHODID_GET_CAMERA = 3;
  private static final int METHODID_LIST_CAMERA = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final CameraPlatformServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(CameraPlatformServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_NEW_CAMERA:
          serviceImpl.newCamera((com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.NewGb28181PlatformReply>) responseObserver);
          break;
        case METHODID_UPDATE_CAMERA:
          serviceImpl.updateCamera((com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.UpdateGb28181PlatformReply>) responseObserver);
          break;
        case METHODID_DELETE_CAMERAS:
          serviceImpl.deleteCameras((com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.OperationCameraPlatformRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.DeleteGb28181PlatformReply>) responseObserver);
          break;
        case METHODID_GET_CAMERA:
          serviceImpl.getCamera((com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181CameraPlatformRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.GetGb28181PlatformReply>) responseObserver);
          break;
        case METHODID_LIST_CAMERA:
          serviceImpl.listCamera((com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.ListGb28181CameraPlatformReply>) responseObserver);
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

  private static abstract class CameraPlatformServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CameraPlatformServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.device.camera.platform.CameraPlatformProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CameraPlatformService");
    }
  }

  private static final class CameraPlatformServiceFileDescriptorSupplier
      extends CameraPlatformServiceBaseDescriptorSupplier {
    CameraPlatformServiceFileDescriptorSupplier() {}
  }

  private static final class CameraPlatformServiceMethodDescriptorSupplier
      extends CameraPlatformServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    CameraPlatformServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (CameraPlatformServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CameraPlatformServiceFileDescriptorSupplier())
              .addMethod(getNewCameraMethod())
              .addMethod(getUpdateCameraMethod())
              .addMethod(getDeleteCamerasMethod())
              .addMethod(getGetCameraMethod())
              .addMethod(getListCameraMethod())
              .build();
        }
      }
    }
    return result;
  }
}
