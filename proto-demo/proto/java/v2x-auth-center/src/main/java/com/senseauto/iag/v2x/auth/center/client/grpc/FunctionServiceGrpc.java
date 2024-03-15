package com.senseauto.iag.v2x.auth.center.client.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-auth-center/function.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class FunctionServiceGrpc {

  private FunctionServiceGrpc() {}

  public static final String SERVICE_NAME = "com.senseauto.iag.v2x.auth.function.FunctionService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionReply> getInitFunctionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "InitFunction",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionReply> getInitFunctionMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionRequest, com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionReply> getInitFunctionMethod;
    if ((getInitFunctionMethod = FunctionServiceGrpc.getInitFunctionMethod) == null) {
      synchronized (FunctionServiceGrpc.class) {
        if ((getInitFunctionMethod = FunctionServiceGrpc.getInitFunctionMethod) == null) {
          FunctionServiceGrpc.getInitFunctionMethod = getInitFunctionMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionRequest, com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "InitFunction"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionReply.getDefaultInstance()))
              .setSchemaDescriptor(new FunctionServiceMethodDescriptorSupplier("InitFunction"))
              .build();
        }
      }
    }
    return getInitFunctionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsReply> getListFunctionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListFunctions",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsReply> getListFunctionsMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsRequest, com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsReply> getListFunctionsMethod;
    if ((getListFunctionsMethod = FunctionServiceGrpc.getListFunctionsMethod) == null) {
      synchronized (FunctionServiceGrpc.class) {
        if ((getListFunctionsMethod = FunctionServiceGrpc.getListFunctionsMethod) == null) {
          FunctionServiceGrpc.getListFunctionsMethod = getListFunctionsMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsRequest, com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListFunctions"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsReply.getDefaultInstance()))
              .setSchemaDescriptor(new FunctionServiceMethodDescriptorSupplier("ListFunctions"))
              .build();
        }
      }
    }
    return getListFunctionsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsReply> getGetFunctionIdsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetFunctionIds",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsReply> getGetFunctionIdsMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsRequest, com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsReply> getGetFunctionIdsMethod;
    if ((getGetFunctionIdsMethod = FunctionServiceGrpc.getGetFunctionIdsMethod) == null) {
      synchronized (FunctionServiceGrpc.class) {
        if ((getGetFunctionIdsMethod = FunctionServiceGrpc.getGetFunctionIdsMethod) == null) {
          FunctionServiceGrpc.getGetFunctionIdsMethod = getGetFunctionIdsMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsRequest, com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetFunctionIds"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsReply.getDefaultInstance()))
              .setSchemaDescriptor(new FunctionServiceMethodDescriptorSupplier("GetFunctionIds"))
              .build();
        }
      }
    }
    return getGetFunctionIdsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static FunctionServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FunctionServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FunctionServiceStub>() {
        @java.lang.Override
        public FunctionServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FunctionServiceStub(channel, callOptions);
        }
      };
    return FunctionServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static FunctionServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FunctionServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FunctionServiceBlockingStub>() {
        @java.lang.Override
        public FunctionServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FunctionServiceBlockingStub(channel, callOptions);
        }
      };
    return FunctionServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static FunctionServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FunctionServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FunctionServiceFutureStub>() {
        @java.lang.Override
        public FunctionServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FunctionServiceFutureStub(channel, callOptions);
        }
      };
    return FunctionServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class FunctionServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 初始化功能信息
     * </pre>
     */
    public void initFunction(com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInitFunctionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询所有功能列表
     * </pre>
     */
    public void listFunctions(com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListFunctionsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查看用户所能访问的所有functionID信息
     * </pre>
     */
    public void getFunctionIds(com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetFunctionIdsMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getInitFunctionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionReply>(
                  this, METHODID_INIT_FUNCTION)))
          .addMethod(
            getListFunctionsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsReply>(
                  this, METHODID_LIST_FUNCTIONS)))
          .addMethod(
            getGetFunctionIdsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsReply>(
                  this, METHODID_GET_FUNCTION_IDS)))
          .build();
    }
  }

  /**
   */
  public static final class FunctionServiceStub extends io.grpc.stub.AbstractAsyncStub<FunctionServiceStub> {
    private FunctionServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FunctionServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FunctionServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 初始化功能信息
     * </pre>
     */
    public void initFunction(com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInitFunctionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询所有功能列表
     * </pre>
     */
    public void listFunctions(com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListFunctionsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查看用户所能访问的所有functionID信息
     * </pre>
     */
    public void getFunctionIds(com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetFunctionIdsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class FunctionServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<FunctionServiceBlockingStub> {
    private FunctionServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FunctionServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FunctionServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 初始化功能信息
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionReply initFunction(com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInitFunctionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询所有功能列表
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsReply listFunctions(com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListFunctionsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查看用户所能访问的所有functionID信息
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsReply getFunctionIds(com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetFunctionIdsMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class FunctionServiceFutureStub extends io.grpc.stub.AbstractFutureStub<FunctionServiceFutureStub> {
    private FunctionServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FunctionServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FunctionServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 初始化功能信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionReply> initFunction(
        com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInitFunctionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询所有功能列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsReply> listFunctions(
        com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListFunctionsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查看用户所能访问的所有functionID信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsReply> getFunctionIds(
        com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetFunctionIdsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_INIT_FUNCTION = 0;
  private static final int METHODID_LIST_FUNCTIONS = 1;
  private static final int METHODID_GET_FUNCTION_IDS = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final FunctionServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(FunctionServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_INIT_FUNCTION:
          serviceImpl.initFunction((com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.InitFunctionReply>) responseObserver);
          break;
        case METHODID_LIST_FUNCTIONS:
          serviceImpl.listFunctions((com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.ListFunctionsReply>) responseObserver);
          break;
        case METHODID_GET_FUNCTION_IDS:
          serviceImpl.getFunctionIds((com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.GetFunctionIdsReply>) responseObserver);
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

  private static abstract class FunctionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    FunctionServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.senseauto.iag.v2x.auth.center.client.grpc.FunctionProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("FunctionService");
    }
  }

  private static final class FunctionServiceFileDescriptorSupplier
      extends FunctionServiceBaseDescriptorSupplier {
    FunctionServiceFileDescriptorSupplier() {}
  }

  private static final class FunctionServiceMethodDescriptorSupplier
      extends FunctionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    FunctionServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (FunctionServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new FunctionServiceFileDescriptorSupplier())
              .addMethod(getInitFunctionMethod())
              .addMethod(getListFunctionsMethod())
              .addMethod(getGetFunctionIdsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
