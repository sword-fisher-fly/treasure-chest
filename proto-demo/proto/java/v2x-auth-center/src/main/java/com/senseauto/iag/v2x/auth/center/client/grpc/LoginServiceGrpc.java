package com.senseauto.iag.v2x.auth.center.client.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-auth-center/login.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class LoginServiceGrpc {

  private LoginServiceGrpc() {}

  public static final String SERVICE_NAME = "com.senseauto.iag.v2x.auth.login.LoginService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaReply> getCaptchaMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Captcha",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaReply> getCaptchaMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaRequest, com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaReply> getCaptchaMethod;
    if ((getCaptchaMethod = LoginServiceGrpc.getCaptchaMethod) == null) {
      synchronized (LoginServiceGrpc.class) {
        if ((getCaptchaMethod = LoginServiceGrpc.getCaptchaMethod) == null) {
          LoginServiceGrpc.getCaptchaMethod = getCaptchaMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaRequest, com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Captcha"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaReply.getDefaultInstance()))
              .setSchemaDescriptor(new LoginServiceMethodDescriptorSupplier("Captcha"))
              .build();
        }
      }
    }
    return getCaptchaMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdReply> getLoginByPwdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "LoginByPwd",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdReply> getLoginByPwdMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdRequest, com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdReply> getLoginByPwdMethod;
    if ((getLoginByPwdMethod = LoginServiceGrpc.getLoginByPwdMethod) == null) {
      synchronized (LoginServiceGrpc.class) {
        if ((getLoginByPwdMethod = LoginServiceGrpc.getLoginByPwdMethod) == null) {
          LoginServiceGrpc.getLoginByPwdMethod = getLoginByPwdMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdRequest, com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "LoginByPwd"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdReply.getDefaultInstance()))
              .setSchemaDescriptor(new LoginServiceMethodDescriptorSupplier("LoginByPwd"))
              .build();
        }
      }
    }
    return getLoginByPwdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKReply> getLoginByAKSKMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "LoginByAKSK",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKReply> getLoginByAKSKMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKRequest, com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKReply> getLoginByAKSKMethod;
    if ((getLoginByAKSKMethod = LoginServiceGrpc.getLoginByAKSKMethod) == null) {
      synchronized (LoginServiceGrpc.class) {
        if ((getLoginByAKSKMethod = LoginServiceGrpc.getLoginByAKSKMethod) == null) {
          LoginServiceGrpc.getLoginByAKSKMethod = getLoginByAKSKMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKRequest, com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "LoginByAKSK"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKReply.getDefaultInstance()))
              .setSchemaDescriptor(new LoginServiceMethodDescriptorSupplier("LoginByAKSK"))
              .build();
        }
      }
    }
    return getLoginByAKSKMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutReply> getLogoutMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Logout",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutReply> getLogoutMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutRequest, com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutReply> getLogoutMethod;
    if ((getLogoutMethod = LoginServiceGrpc.getLogoutMethod) == null) {
      synchronized (LoginServiceGrpc.class) {
        if ((getLogoutMethod = LoginServiceGrpc.getLogoutMethod) == null) {
          LoginServiceGrpc.getLogoutMethod = getLogoutMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutRequest, com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Logout"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutReply.getDefaultInstance()))
              .setSchemaDescriptor(new LoginServiceMethodDescriptorSupplier("Logout"))
              .build();
        }
      }
    }
    return getLogoutMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenReply> getRefreshTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RefreshToken",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenReply> getRefreshTokenMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenRequest, com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenReply> getRefreshTokenMethod;
    if ((getRefreshTokenMethod = LoginServiceGrpc.getRefreshTokenMethod) == null) {
      synchronized (LoginServiceGrpc.class) {
        if ((getRefreshTokenMethod = LoginServiceGrpc.getRefreshTokenMethod) == null) {
          LoginServiceGrpc.getRefreshTokenMethod = getRefreshTokenMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenRequest, com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RefreshToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenReply.getDefaultInstance()))
              .setSchemaDescriptor(new LoginServiceMethodDescriptorSupplier("RefreshToken"))
              .build();
        }
      }
    }
    return getRefreshTokenMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static LoginServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoginServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoginServiceStub>() {
        @java.lang.Override
        public LoginServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoginServiceStub(channel, callOptions);
        }
      };
    return LoginServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static LoginServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoginServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoginServiceBlockingStub>() {
        @java.lang.Override
        public LoginServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoginServiceBlockingStub(channel, callOptions);
        }
      };
    return LoginServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static LoginServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoginServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoginServiceFutureStub>() {
        @java.lang.Override
        public LoginServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoginServiceFutureStub(channel, callOptions);
        }
      };
    return LoginServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class LoginServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 验证码
     * </pre>
     */
    public void captcha(com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCaptchaMethod(), responseObserver);
    }

    /**
     * <pre>
     * 登录（用户名 + 密码 + 验证码）
     * </pre>
     */
    public void loginByPwd(com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getLoginByPwdMethod(), responseObserver);
    }

    /**
     * <pre>
     * 登录（ak + sk）
     * </pre>
     */
    public void loginByAKSK(com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getLoginByAKSKMethod(), responseObserver);
    }

    /**
     * <pre>
     *  登出
     *  根据http header中authorization存放的token，获取当前登录账号信息，登出账号
     * </pre>
     */
    public void logout(com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getLogoutMethod(), responseObserver);
    }

    /**
     * <pre>
     * token刷新
     * </pre>
     */
    public void refreshToken(com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRefreshTokenMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCaptchaMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaReply>(
                  this, METHODID_CAPTCHA)))
          .addMethod(
            getLoginByPwdMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdReply>(
                  this, METHODID_LOGIN_BY_PWD)))
          .addMethod(
            getLoginByAKSKMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKReply>(
                  this, METHODID_LOGIN_BY_AKSK)))
          .addMethod(
            getLogoutMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutReply>(
                  this, METHODID_LOGOUT)))
          .addMethod(
            getRefreshTokenMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenReply>(
                  this, METHODID_REFRESH_TOKEN)))
          .build();
    }
  }

  /**
   */
  public static final class LoginServiceStub extends io.grpc.stub.AbstractAsyncStub<LoginServiceStub> {
    private LoginServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoginServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoginServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 验证码
     * </pre>
     */
    public void captcha(com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCaptchaMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 登录（用户名 + 密码 + 验证码）
     * </pre>
     */
    public void loginByPwd(com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getLoginByPwdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 登录（ak + sk）
     * </pre>
     */
    public void loginByAKSK(com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getLoginByAKSKMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *  登出
     *  根据http header中authorization存放的token，获取当前登录账号信息，登出账号
     * </pre>
     */
    public void logout(com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getLogoutMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * token刷新
     * </pre>
     */
    public void refreshToken(com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRefreshTokenMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class LoginServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<LoginServiceBlockingStub> {
    private LoginServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoginServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoginServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 验证码
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaReply captcha(com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCaptchaMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 登录（用户名 + 密码 + 验证码）
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdReply loginByPwd(com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getLoginByPwdMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 登录（ak + sk）
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKReply loginByAKSK(com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getLoginByAKSKMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *  登出
     *  根据http header中authorization存放的token，获取当前登录账号信息，登出账号
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutReply logout(com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getLogoutMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * token刷新
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenReply refreshToken(com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRefreshTokenMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class LoginServiceFutureStub extends io.grpc.stub.AbstractFutureStub<LoginServiceFutureStub> {
    private LoginServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoginServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoginServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 验证码
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaReply> captcha(
        com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCaptchaMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 登录（用户名 + 密码 + 验证码）
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdReply> loginByPwd(
        com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getLoginByPwdMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 登录（ak + sk）
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKReply> loginByAKSK(
        com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getLoginByAKSKMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *  登出
     *  根据http header中authorization存放的token，获取当前登录账号信息，登出账号
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutReply> logout(
        com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getLogoutMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * token刷新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenReply> refreshToken(
        com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRefreshTokenMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CAPTCHA = 0;
  private static final int METHODID_LOGIN_BY_PWD = 1;
  private static final int METHODID_LOGIN_BY_AKSK = 2;
  private static final int METHODID_LOGOUT = 3;
  private static final int METHODID_REFRESH_TOKEN = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final LoginServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(LoginServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CAPTCHA:
          serviceImpl.captcha((com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.CaptchaReply>) responseObserver);
          break;
        case METHODID_LOGIN_BY_PWD:
          serviceImpl.loginByPwd((com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByPwdReply>) responseObserver);
          break;
        case METHODID_LOGIN_BY_AKSK:
          serviceImpl.loginByAKSK((com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LoginByAKSKReply>) responseObserver);
          break;
        case METHODID_LOGOUT:
          serviceImpl.logout((com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.LogoutReply>) responseObserver);
          break;
        case METHODID_REFRESH_TOKEN:
          serviceImpl.refreshToken((com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.RefreshTokenReply>) responseObserver);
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

  private static abstract class LoginServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    LoginServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.senseauto.iag.v2x.auth.center.client.grpc.LoginProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("LoginService");
    }
  }

  private static final class LoginServiceFileDescriptorSupplier
      extends LoginServiceBaseDescriptorSupplier {
    LoginServiceFileDescriptorSupplier() {}
  }

  private static final class LoginServiceMethodDescriptorSupplier
      extends LoginServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    LoginServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (LoginServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new LoginServiceFileDescriptorSupplier())
              .addMethod(getCaptchaMethod())
              .addMethod(getLoginByPwdMethod())
              .addMethod(getLoginByAKSKMethod())
              .addMethod(getLogoutMethod())
              .addMethod(getRefreshTokenMethod())
              .build();
        }
      }
    }
    return result;
  }
}
