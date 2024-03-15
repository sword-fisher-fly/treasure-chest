package com.sensetime.iag.v2x.event.push;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: event-push-service/file.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class FileServiceGrpc {

  private FileServiceGrpc() {}

  public static final String SERVICE_NAME = "sensetime.beacon.app.event.push.v1.FileService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageRequest,
      com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageReply> getDownloadImageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DownloadImage",
      requestType = com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageRequest.class,
      responseType = com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageRequest,
      com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageReply> getDownloadImageMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageRequest, com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageReply> getDownloadImageMethod;
    if ((getDownloadImageMethod = FileServiceGrpc.getDownloadImageMethod) == null) {
      synchronized (FileServiceGrpc.class) {
        if ((getDownloadImageMethod = FileServiceGrpc.getDownloadImageMethod) == null) {
          FileServiceGrpc.getDownloadImageMethod = getDownloadImageMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageRequest, com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DownloadImage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageReply.getDefaultInstance()))
              .setSchemaDescriptor(new FileServiceMethodDescriptorSupplier("DownloadImage"))
              .build();
        }
      }
    }
    return getDownloadImageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoRequest,
      com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoReply> getDownloadVideoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DownloadVideo",
      requestType = com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoRequest.class,
      responseType = com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoRequest,
      com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoReply> getDownloadVideoMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoRequest, com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoReply> getDownloadVideoMethod;
    if ((getDownloadVideoMethod = FileServiceGrpc.getDownloadVideoMethod) == null) {
      synchronized (FileServiceGrpc.class) {
        if ((getDownloadVideoMethod = FileServiceGrpc.getDownloadVideoMethod) == null) {
          FileServiceGrpc.getDownloadVideoMethod = getDownloadVideoMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoRequest, com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DownloadVideo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoReply.getDefaultInstance()))
              .setSchemaDescriptor(new FileServiceMethodDescriptorSupplier("DownloadVideo"))
              .build();
        }
      }
    }
    return getDownloadVideoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static FileServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FileServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FileServiceStub>() {
        @java.lang.Override
        public FileServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FileServiceStub(channel, callOptions);
        }
      };
    return FileServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static FileServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FileServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FileServiceBlockingStub>() {
        @java.lang.Override
        public FileServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FileServiceBlockingStub(channel, callOptions);
        }
      };
    return FileServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static FileServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FileServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FileServiceFutureStub>() {
        @java.lang.Override
        public FileServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FileServiceFutureStub(channel, callOptions);
        }
      };
    return FileServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class FileServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 下载图片
     * </pre>
     */
    public void downloadImage(com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDownloadImageMethod(), responseObserver);
    }

    /**
     * <pre>
     *查询事件视频
     * </pre>
     */
    public void downloadVideo(com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDownloadVideoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getDownloadImageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageRequest,
                com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageReply>(
                  this, METHODID_DOWNLOAD_IMAGE)))
          .addMethod(
            getDownloadVideoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoRequest,
                com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoReply>(
                  this, METHODID_DOWNLOAD_VIDEO)))
          .build();
    }
  }

  /**
   */
  public static final class FileServiceStub extends io.grpc.stub.AbstractAsyncStub<FileServiceStub> {
    private FileServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FileServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FileServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 下载图片
     * </pre>
     */
    public void downloadImage(com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDownloadImageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *查询事件视频
     * </pre>
     */
    public void downloadVideo(com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDownloadVideoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class FileServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<FileServiceBlockingStub> {
    private FileServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FileServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FileServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 下载图片
     * </pre>
     */
    public com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageReply downloadImage(com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDownloadImageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *查询事件视频
     * </pre>
     */
    public com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoReply downloadVideo(com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDownloadVideoMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class FileServiceFutureStub extends io.grpc.stub.AbstractFutureStub<FileServiceFutureStub> {
    private FileServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FileServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FileServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 下载图片
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageReply> downloadImage(
        com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDownloadImageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *查询事件视频
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoReply> downloadVideo(
        com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDownloadVideoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_DOWNLOAD_IMAGE = 0;
  private static final int METHODID_DOWNLOAD_VIDEO = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final FileServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(FileServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_DOWNLOAD_IMAGE:
          serviceImpl.downloadImage((com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.FileProtos.DownloadImageReply>) responseObserver);
          break;
        case METHODID_DOWNLOAD_VIDEO:
          serviceImpl.downloadVideo((com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.FileProtos.DownloadVideoReply>) responseObserver);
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

  private static abstract class FileServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    FileServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.event.push.FileProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("FileService");
    }
  }

  private static final class FileServiceFileDescriptorSupplier
      extends FileServiceBaseDescriptorSupplier {
    FileServiceFileDescriptorSupplier() {}
  }

  private static final class FileServiceMethodDescriptorSupplier
      extends FileServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    FileServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (FileServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new FileServiceFileDescriptorSupplier())
              .addMethod(getDownloadImageMethod())
              .addMethod(getDownloadVideoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
