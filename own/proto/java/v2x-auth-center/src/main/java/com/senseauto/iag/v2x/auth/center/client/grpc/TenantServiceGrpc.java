package com.senseauto.iag.v2x.auth.center.client.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-auth-center/tenant.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class TenantServiceGrpc {

  private TenantServiceGrpc() {}

  public static final String SERVICE_NAME = "com.senseauto.iag.v2x.auth.tenant.TenantService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsReply> getListTenantsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListTenants",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsReply> getListTenantsMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsRequest, com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsReply> getListTenantsMethod;
    if ((getListTenantsMethod = TenantServiceGrpc.getListTenantsMethod) == null) {
      synchronized (TenantServiceGrpc.class) {
        if ((getListTenantsMethod = TenantServiceGrpc.getListTenantsMethod) == null) {
          TenantServiceGrpc.getListTenantsMethod = getListTenantsMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsRequest, com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListTenants"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsReply.getDefaultInstance()))
              .setSchemaDescriptor(new TenantServiceMethodDescriptorSupplier("ListTenants"))
              .build();
        }
      }
    }
    return getListTenantsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantReply> getDetailTenantMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DetailTenant",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantReply> getDetailTenantMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantRequest, com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantReply> getDetailTenantMethod;
    if ((getDetailTenantMethod = TenantServiceGrpc.getDetailTenantMethod) == null) {
      synchronized (TenantServiceGrpc.class) {
        if ((getDetailTenantMethod = TenantServiceGrpc.getDetailTenantMethod) == null) {
          TenantServiceGrpc.getDetailTenantMethod = getDetailTenantMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantRequest, com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DetailTenant"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantReply.getDefaultInstance()))
              .setSchemaDescriptor(new TenantServiceMethodDescriptorSupplier("DetailTenant"))
              .build();
        }
      }
    }
    return getDetailTenantMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantReply> getNewTenantMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewTenant",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantReply> getNewTenantMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantRequest, com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantReply> getNewTenantMethod;
    if ((getNewTenantMethod = TenantServiceGrpc.getNewTenantMethod) == null) {
      synchronized (TenantServiceGrpc.class) {
        if ((getNewTenantMethod = TenantServiceGrpc.getNewTenantMethod) == null) {
          TenantServiceGrpc.getNewTenantMethod = getNewTenantMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantRequest, com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewTenant"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantReply.getDefaultInstance()))
              .setSchemaDescriptor(new TenantServiceMethodDescriptorSupplier("NewTenant"))
              .build();
        }
      }
    }
    return getNewTenantMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantReply> getUpdateTenantMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTenant",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantReply> getUpdateTenantMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantRequest, com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantReply> getUpdateTenantMethod;
    if ((getUpdateTenantMethod = TenantServiceGrpc.getUpdateTenantMethod) == null) {
      synchronized (TenantServiceGrpc.class) {
        if ((getUpdateTenantMethod = TenantServiceGrpc.getUpdateTenantMethod) == null) {
          TenantServiceGrpc.getUpdateTenantMethod = getUpdateTenantMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantRequest, com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTenant"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantReply.getDefaultInstance()))
              .setSchemaDescriptor(new TenantServiceMethodDescriptorSupplier("UpdateTenant"))
              .build();
        }
      }
    }
    return getUpdateTenantMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantReply> getResetPasswordTenantMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResetPasswordTenant",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantReply> getResetPasswordTenantMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantRequest, com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantReply> getResetPasswordTenantMethod;
    if ((getResetPasswordTenantMethod = TenantServiceGrpc.getResetPasswordTenantMethod) == null) {
      synchronized (TenantServiceGrpc.class) {
        if ((getResetPasswordTenantMethod = TenantServiceGrpc.getResetPasswordTenantMethod) == null) {
          TenantServiceGrpc.getResetPasswordTenantMethod = getResetPasswordTenantMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantRequest, com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResetPasswordTenant"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantReply.getDefaultInstance()))
              .setSchemaDescriptor(new TenantServiceMethodDescriptorSupplier("ResetPasswordTenant"))
              .build();
        }
      }
    }
    return getResetPasswordTenantMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TenantServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TenantServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TenantServiceStub>() {
        @java.lang.Override
        public TenantServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TenantServiceStub(channel, callOptions);
        }
      };
    return TenantServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TenantServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TenantServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TenantServiceBlockingStub>() {
        @java.lang.Override
        public TenantServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TenantServiceBlockingStub(channel, callOptions);
        }
      };
    return TenantServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TenantServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TenantServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TenantServiceFutureStub>() {
        @java.lang.Override
        public TenantServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TenantServiceFutureStub(channel, callOptions);
        }
      };
    return TenantServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class TenantServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 租户列表查询
     * </pre>
     */
    public void listTenants(com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListTenantsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 租户详情查询
     * </pre>
     */
    public void detailTenant(com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDetailTenantMethod(), responseObserver);
    }

    /**
     * <pre>
     * 租户新增
     * </pre>
     */
    public void newTenant(com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewTenantMethod(), responseObserver);
    }

    /**
     * <pre>
     * 租户修改
     * </pre>
     */
    public void updateTenant(com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTenantMethod(), responseObserver);
    }

    /**
     * <pre>
     * 租户超管重置密码
     * </pre>
     */
    public void resetPasswordTenant(com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResetPasswordTenantMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListTenantsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsReply>(
                  this, METHODID_LIST_TENANTS)))
          .addMethod(
            getDetailTenantMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantReply>(
                  this, METHODID_DETAIL_TENANT)))
          .addMethod(
            getNewTenantMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantReply>(
                  this, METHODID_NEW_TENANT)))
          .addMethod(
            getUpdateTenantMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantReply>(
                  this, METHODID_UPDATE_TENANT)))
          .addMethod(
            getResetPasswordTenantMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantReply>(
                  this, METHODID_RESET_PASSWORD_TENANT)))
          .build();
    }
  }

  /**
   */
  public static final class TenantServiceStub extends io.grpc.stub.AbstractAsyncStub<TenantServiceStub> {
    private TenantServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TenantServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TenantServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 租户列表查询
     * </pre>
     */
    public void listTenants(com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListTenantsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 租户详情查询
     * </pre>
     */
    public void detailTenant(com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDetailTenantMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 租户新增
     * </pre>
     */
    public void newTenant(com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewTenantMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 租户修改
     * </pre>
     */
    public void updateTenant(com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTenantMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 租户超管重置密码
     * </pre>
     */
    public void resetPasswordTenant(com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResetPasswordTenantMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class TenantServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<TenantServiceBlockingStub> {
    private TenantServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TenantServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TenantServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 租户列表查询
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsReply listTenants(com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListTenantsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 租户详情查询
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantReply detailTenant(com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDetailTenantMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 租户新增
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantReply newTenant(com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewTenantMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 租户修改
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantReply updateTenant(com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTenantMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 租户超管重置密码
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantReply resetPasswordTenant(com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResetPasswordTenantMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class TenantServiceFutureStub extends io.grpc.stub.AbstractFutureStub<TenantServiceFutureStub> {
    private TenantServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TenantServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TenantServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 租户列表查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsReply> listTenants(
        com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListTenantsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 租户详情查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantReply> detailTenant(
        com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDetailTenantMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 租户新增
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantReply> newTenant(
        com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewTenantMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 租户修改
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantReply> updateTenant(
        com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTenantMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 租户超管重置密码
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantReply> resetPasswordTenant(
        com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResetPasswordTenantMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_TENANTS = 0;
  private static final int METHODID_DETAIL_TENANT = 1;
  private static final int METHODID_NEW_TENANT = 2;
  private static final int METHODID_UPDATE_TENANT = 3;
  private static final int METHODID_RESET_PASSWORD_TENANT = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final TenantServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(TenantServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_TENANTS:
          serviceImpl.listTenants((com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ListTenantsReply>) responseObserver);
          break;
        case METHODID_DETAIL_TENANT:
          serviceImpl.detailTenant((com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.DetailTenantReply>) responseObserver);
          break;
        case METHODID_NEW_TENANT:
          serviceImpl.newTenant((com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.NewTenantReply>) responseObserver);
          break;
        case METHODID_UPDATE_TENANT:
          serviceImpl.updateTenant((com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.UpdateTenantReply>) responseObserver);
          break;
        case METHODID_RESET_PASSWORD_TENANT:
          serviceImpl.resetPasswordTenant((com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.ResetPasswordTenantReply>) responseObserver);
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

  private static abstract class TenantServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TenantServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.senseauto.iag.v2x.auth.center.client.grpc.TenantProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TenantService");
    }
  }

  private static final class TenantServiceFileDescriptorSupplier
      extends TenantServiceBaseDescriptorSupplier {
    TenantServiceFileDescriptorSupplier() {}
  }

  private static final class TenantServiceMethodDescriptorSupplier
      extends TenantServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    TenantServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (TenantServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TenantServiceFileDescriptorSupplier())
              .addMethod(getListTenantsMethod())
              .addMethod(getDetailTenantMethod())
              .addMethod(getNewTenantMethod())
              .addMethod(getUpdateTenantMethod())
              .addMethod(getResetPasswordTenantMethod())
              .build();
        }
      }
    }
    return result;
  }
}
