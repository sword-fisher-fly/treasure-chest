package com.sensetime.iag.v2x.connect.auth;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: auth-service/auth.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AuthServiceGrpc {

  private AuthServiceGrpc() {}

  public static final String SERVICE_NAME = "sensetime.beacon.app.auth.v1.AuthService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthRequest,
      com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthReply> getAuthMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Auth",
      requestType = com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthRequest.class,
      responseType = com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthRequest,
      com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthReply> getAuthMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthRequest, com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthReply> getAuthMethod;
    if ((getAuthMethod = AuthServiceGrpc.getAuthMethod) == null) {
      synchronized (AuthServiceGrpc.class) {
        if ((getAuthMethod = AuthServiceGrpc.getAuthMethod) == null) {
          AuthServiceGrpc.getAuthMethod = getAuthMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthRequest, com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Auth"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthReply.getDefaultInstance()))
              .setSchemaDescriptor(new AuthServiceMethodDescriptorSupplier("Auth"))
              .build();
        }
      }
    }
    return getAuthMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceRequest,
      com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceReply> getEnforceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Enforce",
      requestType = com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceRequest.class,
      responseType = com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceRequest,
      com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceReply> getEnforceMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceRequest, com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceReply> getEnforceMethod;
    if ((getEnforceMethod = AuthServiceGrpc.getEnforceMethod) == null) {
      synchronized (AuthServiceGrpc.class) {
        if ((getEnforceMethod = AuthServiceGrpc.getEnforceMethod) == null) {
          AuthServiceGrpc.getEnforceMethod = getEnforceMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceRequest, com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Enforce"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceReply.getDefaultInstance()))
              .setSchemaDescriptor(new AuthServiceMethodDescriptorSupplier("Enforce"))
              .build();
        }
      }
    }
    return getEnforceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairRequest,
      com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairReply> getGenerateAppKeyPairMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GenerateAppKeyPair",
      requestType = com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairRequest.class,
      responseType = com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairRequest,
      com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairReply> getGenerateAppKeyPairMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairRequest, com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairReply> getGenerateAppKeyPairMethod;
    if ((getGenerateAppKeyPairMethod = AuthServiceGrpc.getGenerateAppKeyPairMethod) == null) {
      synchronized (AuthServiceGrpc.class) {
        if ((getGenerateAppKeyPairMethod = AuthServiceGrpc.getGenerateAppKeyPairMethod) == null) {
          AuthServiceGrpc.getGenerateAppKeyPairMethod = getGenerateAppKeyPairMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairRequest, com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GenerateAppKeyPair"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairReply.getDefaultInstance()))
              .setSchemaDescriptor(new AuthServiceMethodDescriptorSupplier("GenerateAppKeyPair"))
              .build();
        }
      }
    }
    return getGenerateAppKeyPairMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureRequest,
      com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureReply> getVerifySignatureMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "VerifySignature",
      requestType = com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureRequest.class,
      responseType = com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureRequest,
      com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureReply> getVerifySignatureMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureRequest, com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureReply> getVerifySignatureMethod;
    if ((getVerifySignatureMethod = AuthServiceGrpc.getVerifySignatureMethod) == null) {
      synchronized (AuthServiceGrpc.class) {
        if ((getVerifySignatureMethod = AuthServiceGrpc.getVerifySignatureMethod) == null) {
          AuthServiceGrpc.getVerifySignatureMethod = getVerifySignatureMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureRequest, com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "VerifySignature"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureReply.getDefaultInstance()))
              .setSchemaDescriptor(new AuthServiceMethodDescriptorSupplier("VerifySignature"))
              .build();
        }
      }
    }
    return getVerifySignatureMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionRequest,
      com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionReply> getNotifyRegenFunctionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NotifyRegenFunction",
      requestType = com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionRequest.class,
      responseType = com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionRequest,
      com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionReply> getNotifyRegenFunctionMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionRequest, com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionReply> getNotifyRegenFunctionMethod;
    if ((getNotifyRegenFunctionMethod = AuthServiceGrpc.getNotifyRegenFunctionMethod) == null) {
      synchronized (AuthServiceGrpc.class) {
        if ((getNotifyRegenFunctionMethod = AuthServiceGrpc.getNotifyRegenFunctionMethod) == null) {
          AuthServiceGrpc.getNotifyRegenFunctionMethod = getNotifyRegenFunctionMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionRequest, com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NotifyRegenFunction"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionReply.getDefaultInstance()))
              .setSchemaDescriptor(new AuthServiceMethodDescriptorSupplier("NotifyRegenFunction"))
              .build();
        }
      }
    }
    return getNotifyRegenFunctionMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AuthServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuthServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuthServiceStub>() {
        @java.lang.Override
        public AuthServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuthServiceStub(channel, callOptions);
        }
      };
    return AuthServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AuthServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuthServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuthServiceBlockingStub>() {
        @java.lang.Override
        public AuthServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuthServiceBlockingStub(channel, callOptions);
        }
      };
    return AuthServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AuthServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuthServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuthServiceFutureStub>() {
        @java.lang.Override
        public AuthServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuthServiceFutureStub(channel, callOptions);
        }
      };
    return AuthServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class AuthServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 请求层权限认证
     * 根据API网关传过来的各种信息来进行权限认证，比如Headers中的X-Forwarded-*以及Authorization
     * 最终为后续接口提供X-Auth-User-Info来帮助其进行进一步的逻辑处理
     * </pre>
     */
    public void auth(com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAuthMethod(), responseObserver);
    }

    /**
     * <pre>
     * 资源层权限认证
     * </pre>
     */
    public void enforce(com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnforceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 生成租户的密钥对app_key和app_secret
     * </pre>
     */
    public void generateAppKeyPair(com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGenerateAppKeyPairMethod(), responseObserver);
    }

    /**
     * <pre>
     * 验证签名
     * </pre>
     */
    public void verifySignature(com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getVerifySignatureMethod(), responseObserver);
    }

    /**
     * <pre>
     * 通知重新生成权限文件
     * </pre>
     */
    public void notifyRegenFunction(com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNotifyRegenFunctionMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getAuthMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthRequest,
                com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthReply>(
                  this, METHODID_AUTH)))
          .addMethod(
            getEnforceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceRequest,
                com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceReply>(
                  this, METHODID_ENFORCE)))
          .addMethod(
            getGenerateAppKeyPairMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairRequest,
                com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairReply>(
                  this, METHODID_GENERATE_APP_KEY_PAIR)))
          .addMethod(
            getVerifySignatureMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureRequest,
                com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureReply>(
                  this, METHODID_VERIFY_SIGNATURE)))
          .addMethod(
            getNotifyRegenFunctionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionRequest,
                com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionReply>(
                  this, METHODID_NOTIFY_REGEN_FUNCTION)))
          .build();
    }
  }

  /**
   */
  public static final class AuthServiceStub extends io.grpc.stub.AbstractAsyncStub<AuthServiceStub> {
    private AuthServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuthServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuthServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 请求层权限认证
     * 根据API网关传过来的各种信息来进行权限认证，比如Headers中的X-Forwarded-*以及Authorization
     * 最终为后续接口提供X-Auth-User-Info来帮助其进行进一步的逻辑处理
     * </pre>
     */
    public void auth(com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAuthMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 资源层权限认证
     * </pre>
     */
    public void enforce(com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnforceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 生成租户的密钥对app_key和app_secret
     * </pre>
     */
    public void generateAppKeyPair(com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGenerateAppKeyPairMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 验证签名
     * </pre>
     */
    public void verifySignature(com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getVerifySignatureMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 通知重新生成权限文件
     * </pre>
     */
    public void notifyRegenFunction(com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNotifyRegenFunctionMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class AuthServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<AuthServiceBlockingStub> {
    private AuthServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuthServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuthServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 请求层权限认证
     * 根据API网关传过来的各种信息来进行权限认证，比如Headers中的X-Forwarded-*以及Authorization
     * 最终为后续接口提供X-Auth-User-Info来帮助其进行进一步的逻辑处理
     * </pre>
     */
    public com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthReply auth(com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAuthMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 资源层权限认证
     * </pre>
     */
    public com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceReply enforce(com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnforceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 生成租户的密钥对app_key和app_secret
     * </pre>
     */
    public com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairReply generateAppKeyPair(com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGenerateAppKeyPairMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 验证签名
     * </pre>
     */
    public com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureReply verifySignature(com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getVerifySignatureMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 通知重新生成权限文件
     * </pre>
     */
    public com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionReply notifyRegenFunction(com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNotifyRegenFunctionMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class AuthServiceFutureStub extends io.grpc.stub.AbstractFutureStub<AuthServiceFutureStub> {
    private AuthServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuthServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuthServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 请求层权限认证
     * 根据API网关传过来的各种信息来进行权限认证，比如Headers中的X-Forwarded-*以及Authorization
     * 最终为后续接口提供X-Auth-User-Info来帮助其进行进一步的逻辑处理
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthReply> auth(
        com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAuthMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 资源层权限认证
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceReply> enforce(
        com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnforceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 生成租户的密钥对app_key和app_secret
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairReply> generateAppKeyPair(
        com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGenerateAppKeyPairMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 验证签名
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureReply> verifySignature(
        com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getVerifySignatureMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 通知重新生成权限文件
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionReply> notifyRegenFunction(
        com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNotifyRegenFunctionMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_AUTH = 0;
  private static final int METHODID_ENFORCE = 1;
  private static final int METHODID_GENERATE_APP_KEY_PAIR = 2;
  private static final int METHODID_VERIFY_SIGNATURE = 3;
  private static final int METHODID_NOTIFY_REGEN_FUNCTION = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AuthServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(AuthServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_AUTH:
          serviceImpl.auth((com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.AuthReply>) responseObserver);
          break;
        case METHODID_ENFORCE:
          serviceImpl.enforce((com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.EnforceReply>) responseObserver);
          break;
        case METHODID_GENERATE_APP_KEY_PAIR:
          serviceImpl.generateAppKeyPair((com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.GenerateAppKeyPairReply>) responseObserver);
          break;
        case METHODID_VERIFY_SIGNATURE:
          serviceImpl.verifySignature((com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.VerifySignatureReply>) responseObserver);
          break;
        case METHODID_NOTIFY_REGEN_FUNCTION:
          serviceImpl.notifyRegenFunction((com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.NotifyRegenFunctionReply>) responseObserver);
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

  private static abstract class AuthServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AuthServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.connect.auth.AuthServiceProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AuthService");
    }
  }

  private static final class AuthServiceFileDescriptorSupplier
      extends AuthServiceBaseDescriptorSupplier {
    AuthServiceFileDescriptorSupplier() {}
  }

  private static final class AuthServiceMethodDescriptorSupplier
      extends AuthServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    AuthServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (AuthServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AuthServiceFileDescriptorSupplier())
              .addMethod(getAuthMethod())
              .addMethod(getEnforceMethod())
              .addMethod(getGenerateAppKeyPairMethod())
              .addMethod(getVerifySignatureMethod())
              .addMethod(getNotifyRegenFunctionMethod())
              .build();
        }
      }
    }
    return result;
  }
}
