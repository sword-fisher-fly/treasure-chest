package com.senseauto.iag.v2x.auth.center.client.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-auth-center/jwt_authorize.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class JwtAuthorizeServiceGrpc {

  private JwtAuthorizeServiceGrpc() {}

  public static final String SERVICE_NAME = "com.senseauto.iag.v2x.auth.jwt.authorize.JwtAuthorizeService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeReply> getTokenCheckJwtAuthorizeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TokenCheckJwtAuthorize",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeReply> getTokenCheckJwtAuthorizeMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeRequest, com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeReply> getTokenCheckJwtAuthorizeMethod;
    if ((getTokenCheckJwtAuthorizeMethod = JwtAuthorizeServiceGrpc.getTokenCheckJwtAuthorizeMethod) == null) {
      synchronized (JwtAuthorizeServiceGrpc.class) {
        if ((getTokenCheckJwtAuthorizeMethod = JwtAuthorizeServiceGrpc.getTokenCheckJwtAuthorizeMethod) == null) {
          JwtAuthorizeServiceGrpc.getTokenCheckJwtAuthorizeMethod = getTokenCheckJwtAuthorizeMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeRequest, com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TokenCheckJwtAuthorize"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeReply.getDefaultInstance()))
              .setSchemaDescriptor(new JwtAuthorizeServiceMethodDescriptorSupplier("TokenCheckJwtAuthorize"))
              .build();
        }
      }
    }
    return getTokenCheckJwtAuthorizeMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static JwtAuthorizeServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<JwtAuthorizeServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<JwtAuthorizeServiceStub>() {
        @java.lang.Override
        public JwtAuthorizeServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new JwtAuthorizeServiceStub(channel, callOptions);
        }
      };
    return JwtAuthorizeServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static JwtAuthorizeServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<JwtAuthorizeServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<JwtAuthorizeServiceBlockingStub>() {
        @java.lang.Override
        public JwtAuthorizeServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new JwtAuthorizeServiceBlockingStub(channel, callOptions);
        }
      };
    return JwtAuthorizeServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static JwtAuthorizeServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<JwtAuthorizeServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<JwtAuthorizeServiceFutureStub>() {
        @java.lang.Override
        public JwtAuthorizeServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new JwtAuthorizeServiceFutureStub(channel, callOptions);
        }
      };
    return JwtAuthorizeServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class JwtAuthorizeServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * token验证
     * </pre>
     */
    public void tokenCheckJwtAuthorize(com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTokenCheckJwtAuthorizeMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getTokenCheckJwtAuthorizeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeReply>(
                  this, METHODID_TOKEN_CHECK_JWT_AUTHORIZE)))
          .build();
    }
  }

  /**
   */
  public static final class JwtAuthorizeServiceStub extends io.grpc.stub.AbstractAsyncStub<JwtAuthorizeServiceStub> {
    private JwtAuthorizeServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected JwtAuthorizeServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new JwtAuthorizeServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * token验证
     * </pre>
     */
    public void tokenCheckJwtAuthorize(com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTokenCheckJwtAuthorizeMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class JwtAuthorizeServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<JwtAuthorizeServiceBlockingStub> {
    private JwtAuthorizeServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected JwtAuthorizeServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new JwtAuthorizeServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * token验证
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeReply tokenCheckJwtAuthorize(com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTokenCheckJwtAuthorizeMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class JwtAuthorizeServiceFutureStub extends io.grpc.stub.AbstractFutureStub<JwtAuthorizeServiceFutureStub> {
    private JwtAuthorizeServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected JwtAuthorizeServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new JwtAuthorizeServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * token验证
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeReply> tokenCheckJwtAuthorize(
        com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTokenCheckJwtAuthorizeMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_TOKEN_CHECK_JWT_AUTHORIZE = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final JwtAuthorizeServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(JwtAuthorizeServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_TOKEN_CHECK_JWT_AUTHORIZE:
          serviceImpl.tokenCheckJwtAuthorize((com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.TokenCheckJwtAuthorizeReply>) responseObserver);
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

  private static abstract class JwtAuthorizeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    JwtAuthorizeServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.senseauto.iag.v2x.auth.center.client.grpc.JwtAuthorizeProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("JwtAuthorizeService");
    }
  }

  private static final class JwtAuthorizeServiceFileDescriptorSupplier
      extends JwtAuthorizeServiceBaseDescriptorSupplier {
    JwtAuthorizeServiceFileDescriptorSupplier() {}
  }

  private static final class JwtAuthorizeServiceMethodDescriptorSupplier
      extends JwtAuthorizeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    JwtAuthorizeServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (JwtAuthorizeServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new JwtAuthorizeServiceFileDescriptorSupplier())
              .addMethod(getTokenCheckJwtAuthorizeMethod())
              .build();
        }
      }
    }
    return result;
  }
}
