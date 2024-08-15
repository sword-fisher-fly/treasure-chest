package com.sensetime.iag.v2x.device.mec.config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-device/mec_config.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MecConfigServiceGrpc {

  private MecConfigServiceGrpc() {}

  public static final String SERVICE_NAME = "com.sensetime.iag.v2x.device.mec.config.MecConfigService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsRequest,
      com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsReply> getListMecConfigsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListMecConfigs",
      requestType = com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsRequest.class,
      responseType = com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsRequest,
      com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsReply> getListMecConfigsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsRequest, com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsReply> getListMecConfigsMethod;
    if ((getListMecConfigsMethod = MecConfigServiceGrpc.getListMecConfigsMethod) == null) {
      synchronized (MecConfigServiceGrpc.class) {
        if ((getListMecConfigsMethod = MecConfigServiceGrpc.getListMecConfigsMethod) == null) {
          MecConfigServiceGrpc.getListMecConfigsMethod = getListMecConfigsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsRequest, com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListMecConfigs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsReply.getDefaultInstance()))
              .setSchemaDescriptor(new MecConfigServiceMethodDescriptorSupplier("ListMecConfigs"))
              .build();
        }
      }
    }
    return getListMecConfigsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigRequest,
      com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigReply> getUpdateMecConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateMecConfig",
      requestType = com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigRequest.class,
      responseType = com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigRequest,
      com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigReply> getUpdateMecConfigMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigRequest, com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigReply> getUpdateMecConfigMethod;
    if ((getUpdateMecConfigMethod = MecConfigServiceGrpc.getUpdateMecConfigMethod) == null) {
      synchronized (MecConfigServiceGrpc.class) {
        if ((getUpdateMecConfigMethod = MecConfigServiceGrpc.getUpdateMecConfigMethod) == null) {
          MecConfigServiceGrpc.getUpdateMecConfigMethod = getUpdateMecConfigMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigRequest, com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateMecConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigReply.getDefaultInstance()))
              .setSchemaDescriptor(new MecConfigServiceMethodDescriptorSupplier("UpdateMecConfig"))
              .build();
        }
      }
    }
    return getUpdateMecConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigRequest,
      com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigReply> getGetMecConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMecConfig",
      requestType = com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigRequest.class,
      responseType = com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigRequest,
      com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigReply> getGetMecConfigMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigRequest, com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigReply> getGetMecConfigMethod;
    if ((getGetMecConfigMethod = MecConfigServiceGrpc.getGetMecConfigMethod) == null) {
      synchronized (MecConfigServiceGrpc.class) {
        if ((getGetMecConfigMethod = MecConfigServiceGrpc.getGetMecConfigMethod) == null) {
          MecConfigServiceGrpc.getGetMecConfigMethod = getGetMecConfigMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigRequest, com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMecConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigReply.getDefaultInstance()))
              .setSchemaDescriptor(new MecConfigServiceMethodDescriptorSupplier("GetMecConfig"))
              .build();
        }
      }
    }
    return getGetMecConfigMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MecConfigServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MecConfigServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MecConfigServiceStub>() {
        @java.lang.Override
        public MecConfigServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MecConfigServiceStub(channel, callOptions);
        }
      };
    return MecConfigServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MecConfigServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MecConfigServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MecConfigServiceBlockingStub>() {
        @java.lang.Override
        public MecConfigServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MecConfigServiceBlockingStub(channel, callOptions);
        }
      };
    return MecConfigServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MecConfigServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MecConfigServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MecConfigServiceFutureStub>() {
        @java.lang.Override
        public MecConfigServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MecConfigServiceFutureStub(channel, callOptions);
        }
      };
    return MecConfigServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MecConfigServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void listMecConfigs(com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMecConfigsMethod(), responseObserver);
    }

    /**
     */
    public void updateMecConfig(com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMecConfigMethod(), responseObserver);
    }

    /**
     */
    public void getMecConfig(com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMecConfigMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMecConfigsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsRequest,
                com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsReply>(
                  this, METHODID_LIST_MEC_CONFIGS)))
          .addMethod(
            getUpdateMecConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigRequest,
                com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigReply>(
                  this, METHODID_UPDATE_MEC_CONFIG)))
          .addMethod(
            getGetMecConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigRequest,
                com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigReply>(
                  this, METHODID_GET_MEC_CONFIG)))
          .build();
    }
  }

  /**
   */
  public static final class MecConfigServiceStub extends io.grpc.stub.AbstractAsyncStub<MecConfigServiceStub> {
    private MecConfigServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MecConfigServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MecConfigServiceStub(channel, callOptions);
    }

    /**
     */
    public void listMecConfigs(com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMecConfigsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateMecConfig(com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMecConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getMecConfig(com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMecConfigMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MecConfigServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MecConfigServiceBlockingStub> {
    private MecConfigServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MecConfigServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MecConfigServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsReply listMecConfigs(com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMecConfigsMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigReply updateMecConfig(com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMecConfigMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigReply getMecConfig(com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMecConfigMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MecConfigServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MecConfigServiceFutureStub> {
    private MecConfigServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MecConfigServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MecConfigServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsReply> listMecConfigs(
        com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMecConfigsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigReply> updateMecConfig(
        com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMecConfigMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigReply> getMecConfig(
        com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMecConfigMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_MEC_CONFIGS = 0;
  private static final int METHODID_UPDATE_MEC_CONFIG = 1;
  private static final int METHODID_GET_MEC_CONFIG = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MecConfigServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MecConfigServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_MEC_CONFIGS:
          serviceImpl.listMecConfigs((com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.ListMecConfigsReply>) responseObserver);
          break;
        case METHODID_UPDATE_MEC_CONFIG:
          serviceImpl.updateMecConfig((com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.UpdateMecConfigReply>) responseObserver);
          break;
        case METHODID_GET_MEC_CONFIG:
          serviceImpl.getMecConfig((com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.GetMecConfigReply>) responseObserver);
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

  private static abstract class MecConfigServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MecConfigServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.device.mec.config.MecConfigProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MecConfigService");
    }
  }

  private static final class MecConfigServiceFileDescriptorSupplier
      extends MecConfigServiceBaseDescriptorSupplier {
    MecConfigServiceFileDescriptorSupplier() {}
  }

  private static final class MecConfigServiceMethodDescriptorSupplier
      extends MecConfigServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MecConfigServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MecConfigServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MecConfigServiceFileDescriptorSupplier())
              .addMethod(getListMecConfigsMethod())
              .addMethod(getUpdateMecConfigMethod())
              .addMethod(getGetMecConfigMethod())
              .build();
        }
      }
    }
    return result;
  }
}
