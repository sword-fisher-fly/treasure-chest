package com.senseauto.iag.v2x.auth.center.client.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-auth-center/data_supply.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class DataSupplyServiceGrpc {

  private DataSupplyServiceGrpc() {}

  public static final String SERVICE_NAME = "com.senseauto.iag.v2x.auth.data.supply.DataSupplyService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyReply> getUserDetailDataSupplyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UserDetailDataSupply",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyReply> getUserDetailDataSupplyMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyRequest, com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyReply> getUserDetailDataSupplyMethod;
    if ((getUserDetailDataSupplyMethod = DataSupplyServiceGrpc.getUserDetailDataSupplyMethod) == null) {
      synchronized (DataSupplyServiceGrpc.class) {
        if ((getUserDetailDataSupplyMethod = DataSupplyServiceGrpc.getUserDetailDataSupplyMethod) == null) {
          DataSupplyServiceGrpc.getUserDetailDataSupplyMethod = getUserDetailDataSupplyMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyRequest, com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UserDetailDataSupply"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyReply.getDefaultInstance()))
              .setSchemaDescriptor(new DataSupplyServiceMethodDescriptorSupplier("UserDetailDataSupply"))
              .build();
        }
      }
    }
    return getUserDetailDataSupplyMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DataSupplyServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DataSupplyServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DataSupplyServiceStub>() {
        @java.lang.Override
        public DataSupplyServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DataSupplyServiceStub(channel, callOptions);
        }
      };
    return DataSupplyServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DataSupplyServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DataSupplyServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DataSupplyServiceBlockingStub>() {
        @java.lang.Override
        public DataSupplyServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DataSupplyServiceBlockingStub(channel, callOptions);
        }
      };
    return DataSupplyServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DataSupplyServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DataSupplyServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DataSupplyServiceFutureStub>() {
        @java.lang.Override
        public DataSupplyServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DataSupplyServiceFutureStub(channel, callOptions);
        }
      };
    return DataSupplyServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class DataSupplyServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 用户详情查询
     * </pre>
     */
    public void userDetailDataSupply(com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUserDetailDataSupplyMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getUserDetailDataSupplyMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyReply>(
                  this, METHODID_USER_DETAIL_DATA_SUPPLY)))
          .build();
    }
  }

  /**
   */
  public static final class DataSupplyServiceStub extends io.grpc.stub.AbstractAsyncStub<DataSupplyServiceStub> {
    private DataSupplyServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DataSupplyServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DataSupplyServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 用户详情查询
     * </pre>
     */
    public void userDetailDataSupply(com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUserDetailDataSupplyMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class DataSupplyServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<DataSupplyServiceBlockingStub> {
    private DataSupplyServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DataSupplyServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DataSupplyServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 用户详情查询
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyReply userDetailDataSupply(com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUserDetailDataSupplyMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class DataSupplyServiceFutureStub extends io.grpc.stub.AbstractFutureStub<DataSupplyServiceFutureStub> {
    private DataSupplyServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DataSupplyServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DataSupplyServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 用户详情查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyReply> userDetailDataSupply(
        com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUserDetailDataSupplyMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_USER_DETAIL_DATA_SUPPLY = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DataSupplyServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DataSupplyServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_USER_DETAIL_DATA_SUPPLY:
          serviceImpl.userDetailDataSupply((com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.UserDetailDataSupplyReply>) responseObserver);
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

  private static abstract class DataSupplyServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DataSupplyServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.senseauto.iag.v2x.auth.center.client.grpc.DataSupplyProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DataSupplyService");
    }
  }

  private static final class DataSupplyServiceFileDescriptorSupplier
      extends DataSupplyServiceBaseDescriptorSupplier {
    DataSupplyServiceFileDescriptorSupplier() {}
  }

  private static final class DataSupplyServiceMethodDescriptorSupplier
      extends DataSupplyServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DataSupplyServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (DataSupplyServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DataSupplyServiceFileDescriptorSupplier())
              .addMethod(getUserDetailDataSupplyMethod())
              .build();
        }
      }
    }
    return result;
  }
}
