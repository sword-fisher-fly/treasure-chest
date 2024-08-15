package com.senseauto.iag.v2x.auth.center.client.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-auth-center/operation_log.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class OperationLogServiceGrpc {

  private OperationLogServiceGrpc() {}

  public static final String SERVICE_NAME = "com.senseauto.iag.v2x.auth.operation.log.OperationLogService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsReply> getListOperationLogsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListOperationLogs",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsReply> getListOperationLogsMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsRequest, com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsReply> getListOperationLogsMethod;
    if ((getListOperationLogsMethod = OperationLogServiceGrpc.getListOperationLogsMethod) == null) {
      synchronized (OperationLogServiceGrpc.class) {
        if ((getListOperationLogsMethod = OperationLogServiceGrpc.getListOperationLogsMethod) == null) {
          OperationLogServiceGrpc.getListOperationLogsMethod = getListOperationLogsMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsRequest, com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListOperationLogs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsReply.getDefaultInstance()))
              .setSchemaDescriptor(new OperationLogServiceMethodDescriptorSupplier("ListOperationLogs"))
              .build();
        }
      }
    }
    return getListOperationLogsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static OperationLogServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OperationLogServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OperationLogServiceStub>() {
        @java.lang.Override
        public OperationLogServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OperationLogServiceStub(channel, callOptions);
        }
      };
    return OperationLogServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static OperationLogServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OperationLogServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OperationLogServiceBlockingStub>() {
        @java.lang.Override
        public OperationLogServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OperationLogServiceBlockingStub(channel, callOptions);
        }
      };
    return OperationLogServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static OperationLogServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OperationLogServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OperationLogServiceFutureStub>() {
        @java.lang.Override
        public OperationLogServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OperationLogServiceFutureStub(channel, callOptions);
        }
      };
    return OperationLogServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class OperationLogServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 操作日志列表查询
     * </pre>
     */
    public void listOperationLogs(com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListOperationLogsMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListOperationLogsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsReply>(
                  this, METHODID_LIST_OPERATION_LOGS)))
          .build();
    }
  }

  /**
   */
  public static final class OperationLogServiceStub extends io.grpc.stub.AbstractAsyncStub<OperationLogServiceStub> {
    private OperationLogServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OperationLogServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OperationLogServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 操作日志列表查询
     * </pre>
     */
    public void listOperationLogs(com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListOperationLogsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class OperationLogServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<OperationLogServiceBlockingStub> {
    private OperationLogServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OperationLogServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OperationLogServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 操作日志列表查询
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsReply listOperationLogs(com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListOperationLogsMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class OperationLogServiceFutureStub extends io.grpc.stub.AbstractFutureStub<OperationLogServiceFutureStub> {
    private OperationLogServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OperationLogServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OperationLogServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 操作日志列表查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsReply> listOperationLogs(
        com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListOperationLogsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_OPERATION_LOGS = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final OperationLogServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(OperationLogServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_OPERATION_LOGS:
          serviceImpl.listOperationLogs((com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.ListOperationLogsReply>) responseObserver);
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

  private static abstract class OperationLogServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    OperationLogServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.senseauto.iag.v2x.auth.center.client.grpc.OperationLogProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("OperationLogService");
    }
  }

  private static final class OperationLogServiceFileDescriptorSupplier
      extends OperationLogServiceBaseDescriptorSupplier {
    OperationLogServiceFileDescriptorSupplier() {}
  }

  private static final class OperationLogServiceMethodDescriptorSupplier
      extends OperationLogServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    OperationLogServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (OperationLogServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new OperationLogServiceFileDescriptorSupplier())
              .addMethod(getListOperationLogsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
