package com.sensetime.iag.v2x.connect.video;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: video-service/video-service.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class VideoServiceGrpc {

  private VideoServiceGrpc() {}

  public static final String SERVICE_NAME = "sensetime.beacon.app.video.v1.VideoService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthRequest,
      com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthReply> getGetPublisherAuthMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPublisherAuth",
      requestType = com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthRequest.class,
      responseType = com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthRequest,
      com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthReply> getGetPublisherAuthMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthRequest, com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthReply> getGetPublisherAuthMethod;
    if ((getGetPublisherAuthMethod = VideoServiceGrpc.getGetPublisherAuthMethod) == null) {
      synchronized (VideoServiceGrpc.class) {
        if ((getGetPublisherAuthMethod = VideoServiceGrpc.getGetPublisherAuthMethod) == null) {
          VideoServiceGrpc.getGetPublisherAuthMethod = getGetPublisherAuthMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthRequest, com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPublisherAuth"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthReply.getDefaultInstance()))
              .setSchemaDescriptor(new VideoServiceMethodDescriptorSupplier("GetPublisherAuth"))
              .build();
        }
      }
    }
    return getGetPublisherAuthMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthRequest,
      com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthReply> getResetPublisherAuthMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResetPublisherAuth",
      requestType = com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthRequest.class,
      responseType = com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthRequest,
      com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthReply> getResetPublisherAuthMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthRequest, com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthReply> getResetPublisherAuthMethod;
    if ((getResetPublisherAuthMethod = VideoServiceGrpc.getResetPublisherAuthMethod) == null) {
      synchronized (VideoServiceGrpc.class) {
        if ((getResetPublisherAuthMethod = VideoServiceGrpc.getResetPublisherAuthMethod) == null) {
          VideoServiceGrpc.getResetPublisherAuthMethod = getResetPublisherAuthMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthRequest, com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResetPublisherAuth"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthReply.getDefaultInstance()))
              .setSchemaDescriptor(new VideoServiceMethodDescriptorSupplier("ResetPublisherAuth"))
              .build();
        }
      }
    }
    return getResetPublisherAuthMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsRequest,
      com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsReply> getListDeviceTopicsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListDeviceTopics",
      requestType = com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsRequest.class,
      responseType = com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsRequest,
      com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsReply> getListDeviceTopicsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsRequest, com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsReply> getListDeviceTopicsMethod;
    if ((getListDeviceTopicsMethod = VideoServiceGrpc.getListDeviceTopicsMethod) == null) {
      synchronized (VideoServiceGrpc.class) {
        if ((getListDeviceTopicsMethod = VideoServiceGrpc.getListDeviceTopicsMethod) == null) {
          VideoServiceGrpc.getListDeviceTopicsMethod = getListDeviceTopicsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsRequest, com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListDeviceTopics"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsReply.getDefaultInstance()))
              .setSchemaDescriptor(new VideoServiceMethodDescriptorSupplier("ListDeviceTopics"))
              .build();
        }
      }
    }
    return getListDeviceTopicsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusRequest,
      com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusReply> getUpdateDeviceTopicStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateDeviceTopicStatus",
      requestType = com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusRequest.class,
      responseType = com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusRequest,
      com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusReply> getUpdateDeviceTopicStatusMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusRequest, com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusReply> getUpdateDeviceTopicStatusMethod;
    if ((getUpdateDeviceTopicStatusMethod = VideoServiceGrpc.getUpdateDeviceTopicStatusMethod) == null) {
      synchronized (VideoServiceGrpc.class) {
        if ((getUpdateDeviceTopicStatusMethod = VideoServiceGrpc.getUpdateDeviceTopicStatusMethod) == null) {
          VideoServiceGrpc.getUpdateDeviceTopicStatusMethod = getUpdateDeviceTopicStatusMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusRequest, com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateDeviceTopicStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusReply.getDefaultInstance()))
              .setSchemaDescriptor(new VideoServiceMethodDescriptorSupplier("UpdateDeviceTopicStatus"))
              .build();
        }
      }
    }
    return getUpdateDeviceTopicStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherRequest,
      com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherReply> getCheckPublisherMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CheckPublisher",
      requestType = com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherRequest.class,
      responseType = com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherRequest,
      com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherReply> getCheckPublisherMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherRequest, com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherReply> getCheckPublisherMethod;
    if ((getCheckPublisherMethod = VideoServiceGrpc.getCheckPublisherMethod) == null) {
      synchronized (VideoServiceGrpc.class) {
        if ((getCheckPublisherMethod = VideoServiceGrpc.getCheckPublisherMethod) == null) {
          VideoServiceGrpc.getCheckPublisherMethod = getCheckPublisherMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherRequest, com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CheckPublisher"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherReply.getDefaultInstance()))
              .setSchemaDescriptor(new VideoServiceMethodDescriptorSupplier("CheckPublisher"))
              .build();
        }
      }
    }
    return getCheckPublisherMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static VideoServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<VideoServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<VideoServiceStub>() {
        @java.lang.Override
        public VideoServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new VideoServiceStub(channel, callOptions);
        }
      };
    return VideoServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static VideoServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<VideoServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<VideoServiceBlockingStub>() {
        @java.lang.Override
        public VideoServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new VideoServiceBlockingStub(channel, callOptions);
        }
      };
    return VideoServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static VideoServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<VideoServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<VideoServiceFutureStub>() {
        @java.lang.Override
        public VideoServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new VideoServiceFutureStub(channel, callOptions);
        }
      };
    return VideoServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class VideoServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取推流的用户名密码
     * </pre>
     */
    public void getPublisherAuth(com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPublisherAuthMethod(), responseObserver);
    }

    /**
     * <pre>
     * 重置推流的用户名密码
     * 用户名密码重新随机生成
     * </pre>
     */
    public void resetPublisherAuth(com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResetPublisherAuthMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询指定设备的视频流Topic的配置信息
     * </pre>
     */
    public void listDeviceTopics(com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListDeviceTopicsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 设置指定设备指定视频流的状态
     * </pre>
     */
    public void updateDeviceTopicStatus(com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateDeviceTopicStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 提供定时任务调用的遍历接口，遍历所有 zookeeper 在 rtsp-worker 下的节点更新数据库或关闭推流
     * </pre>
     */
    public void checkPublisher(com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckPublisherMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetPublisherAuthMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthRequest,
                com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthReply>(
                  this, METHODID_GET_PUBLISHER_AUTH)))
          .addMethod(
            getResetPublisherAuthMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthRequest,
                com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthReply>(
                  this, METHODID_RESET_PUBLISHER_AUTH)))
          .addMethod(
            getListDeviceTopicsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsRequest,
                com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsReply>(
                  this, METHODID_LIST_DEVICE_TOPICS)))
          .addMethod(
            getUpdateDeviceTopicStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusRequest,
                com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusReply>(
                  this, METHODID_UPDATE_DEVICE_TOPIC_STATUS)))
          .addMethod(
            getCheckPublisherMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherRequest,
                com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherReply>(
                  this, METHODID_CHECK_PUBLISHER)))
          .build();
    }
  }

  /**
   */
  public static final class VideoServiceStub extends io.grpc.stub.AbstractAsyncStub<VideoServiceStub> {
    private VideoServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected VideoServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new VideoServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取推流的用户名密码
     * </pre>
     */
    public void getPublisherAuth(com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPublisherAuthMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 重置推流的用户名密码
     * 用户名密码重新随机生成
     * </pre>
     */
    public void resetPublisherAuth(com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResetPublisherAuthMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询指定设备的视频流Topic的配置信息
     * </pre>
     */
    public void listDeviceTopics(com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListDeviceTopicsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 设置指定设备指定视频流的状态
     * </pre>
     */
    public void updateDeviceTopicStatus(com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateDeviceTopicStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 提供定时任务调用的遍历接口，遍历所有 zookeeper 在 rtsp-worker 下的节点更新数据库或关闭推流
     * </pre>
     */
    public void checkPublisher(com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCheckPublisherMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class VideoServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<VideoServiceBlockingStub> {
    private VideoServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected VideoServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new VideoServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取推流的用户名密码
     * </pre>
     */
    public com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthReply getPublisherAuth(com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPublisherAuthMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 重置推流的用户名密码
     * 用户名密码重新随机生成
     * </pre>
     */
    public com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthReply resetPublisherAuth(com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResetPublisherAuthMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询指定设备的视频流Topic的配置信息
     * </pre>
     */
    public com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsReply listDeviceTopics(com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListDeviceTopicsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 设置指定设备指定视频流的状态
     * </pre>
     */
    public com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusReply updateDeviceTopicStatus(com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateDeviceTopicStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 提供定时任务调用的遍历接口，遍历所有 zookeeper 在 rtsp-worker 下的节点更新数据库或关闭推流
     * </pre>
     */
    public com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherReply checkPublisher(com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCheckPublisherMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class VideoServiceFutureStub extends io.grpc.stub.AbstractFutureStub<VideoServiceFutureStub> {
    private VideoServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected VideoServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new VideoServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取推流的用户名密码
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthReply> getPublisherAuth(
        com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPublisherAuthMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 重置推流的用户名密码
     * 用户名密码重新随机生成
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthReply> resetPublisherAuth(
        com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResetPublisherAuthMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询指定设备的视频流Topic的配置信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsReply> listDeviceTopics(
        com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListDeviceTopicsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 设置指定设备指定视频流的状态
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusReply> updateDeviceTopicStatus(
        com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateDeviceTopicStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 提供定时任务调用的遍历接口，遍历所有 zookeeper 在 rtsp-worker 下的节点更新数据库或关闭推流
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherReply> checkPublisher(
        com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCheckPublisherMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_PUBLISHER_AUTH = 0;
  private static final int METHODID_RESET_PUBLISHER_AUTH = 1;
  private static final int METHODID_LIST_DEVICE_TOPICS = 2;
  private static final int METHODID_UPDATE_DEVICE_TOPIC_STATUS = 3;
  private static final int METHODID_CHECK_PUBLISHER = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final VideoServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(VideoServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_PUBLISHER_AUTH:
          serviceImpl.getPublisherAuth((com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.video.VideoProtos.GetPublisherAuthReply>) responseObserver);
          break;
        case METHODID_RESET_PUBLISHER_AUTH:
          serviceImpl.resetPublisherAuth((com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.video.VideoProtos.ResetPublisherAuthReply>) responseObserver);
          break;
        case METHODID_LIST_DEVICE_TOPICS:
          serviceImpl.listDeviceTopics((com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.video.VideoProtos.ListDeviceTopicsReply>) responseObserver);
          break;
        case METHODID_UPDATE_DEVICE_TOPIC_STATUS:
          serviceImpl.updateDeviceTopicStatus((com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.video.VideoProtos.UpdateDeviceTopicStatusReply>) responseObserver);
          break;
        case METHODID_CHECK_PUBLISHER:
          serviceImpl.checkPublisher((com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.video.VideoProtos.CheckPublisherReply>) responseObserver);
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

  private static abstract class VideoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    VideoServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.connect.video.VideoProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("VideoService");
    }
  }

  private static final class VideoServiceFileDescriptorSupplier
      extends VideoServiceBaseDescriptorSupplier {
    VideoServiceFileDescriptorSupplier() {}
  }

  private static final class VideoServiceMethodDescriptorSupplier
      extends VideoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    VideoServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (VideoServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new VideoServiceFileDescriptorSupplier())
              .addMethod(getGetPublisherAuthMethod())
              .addMethod(getResetPublisherAuthMethod())
              .addMethod(getListDeviceTopicsMethod())
              .addMethod(getUpdateDeviceTopicStatusMethod())
              .addMethod(getCheckPublisherMethod())
              .build();
        }
      }
    }
    return result;
  }
}
