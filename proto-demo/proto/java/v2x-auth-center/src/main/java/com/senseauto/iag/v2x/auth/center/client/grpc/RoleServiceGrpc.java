package com.senseauto.iag.v2x.auth.center.client.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-auth-center/role.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class RoleServiceGrpc {

  private RoleServiceGrpc() {}

  public static final String SERVICE_NAME = "com.senseauto.iag.v2x.auth.role.RoleService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesReply> getListRolesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRoles",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesReply> getListRolesMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesRequest, com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesReply> getListRolesMethod;
    if ((getListRolesMethod = RoleServiceGrpc.getListRolesMethod) == null) {
      synchronized (RoleServiceGrpc.class) {
        if ((getListRolesMethod = RoleServiceGrpc.getListRolesMethod) == null) {
          RoleServiceGrpc.getListRolesMethod = getListRolesMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesRequest, com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRoles"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesReply.getDefaultInstance()))
              .setSchemaDescriptor(new RoleServiceMethodDescriptorSupplier("ListRoles"))
              .build();
        }
      }
    }
    return getListRolesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleReply> getDetailRoleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DetailRole",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleReply> getDetailRoleMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleRequest, com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleReply> getDetailRoleMethod;
    if ((getDetailRoleMethod = RoleServiceGrpc.getDetailRoleMethod) == null) {
      synchronized (RoleServiceGrpc.class) {
        if ((getDetailRoleMethod = RoleServiceGrpc.getDetailRoleMethod) == null) {
          RoleServiceGrpc.getDetailRoleMethod = getDetailRoleMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleRequest, com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DetailRole"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleReply.getDefaultInstance()))
              .setSchemaDescriptor(new RoleServiceMethodDescriptorSupplier("DetailRole"))
              .build();
        }
      }
    }
    return getDetailRoleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleReply> getNewRoleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewRole",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleReply> getNewRoleMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleRequest, com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleReply> getNewRoleMethod;
    if ((getNewRoleMethod = RoleServiceGrpc.getNewRoleMethod) == null) {
      synchronized (RoleServiceGrpc.class) {
        if ((getNewRoleMethod = RoleServiceGrpc.getNewRoleMethod) == null) {
          RoleServiceGrpc.getNewRoleMethod = getNewRoleMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleRequest, com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewRole"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleReply.getDefaultInstance()))
              .setSchemaDescriptor(new RoleServiceMethodDescriptorSupplier("NewRole"))
              .build();
        }
      }
    }
    return getNewRoleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleReply> getUpdateRoleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateRole",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleReply> getUpdateRoleMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleRequest, com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleReply> getUpdateRoleMethod;
    if ((getUpdateRoleMethod = RoleServiceGrpc.getUpdateRoleMethod) == null) {
      synchronized (RoleServiceGrpc.class) {
        if ((getUpdateRoleMethod = RoleServiceGrpc.getUpdateRoleMethod) == null) {
          RoleServiceGrpc.getUpdateRoleMethod = getUpdateRoleMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleRequest, com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateRole"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleReply.getDefaultInstance()))
              .setSchemaDescriptor(new RoleServiceMethodDescriptorSupplier("UpdateRole"))
              .build();
        }
      }
    }
    return getUpdateRoleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleReply> getDeleteRoleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteRole",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleReply> getDeleteRoleMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleRequest, com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleReply> getDeleteRoleMethod;
    if ((getDeleteRoleMethod = RoleServiceGrpc.getDeleteRoleMethod) == null) {
      synchronized (RoleServiceGrpc.class) {
        if ((getDeleteRoleMethod = RoleServiceGrpc.getDeleteRoleMethod) == null) {
          RoleServiceGrpc.getDeleteRoleMethod = getDeleteRoleMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleRequest, com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteRole"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleReply.getDefaultInstance()))
              .setSchemaDescriptor(new RoleServiceMethodDescriptorSupplier("DeleteRole"))
              .build();
        }
      }
    }
    return getDeleteRoleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusReply> getListRoleMenusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRoleMenus",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusReply> getListRoleMenusMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusRequest, com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusReply> getListRoleMenusMethod;
    if ((getListRoleMenusMethod = RoleServiceGrpc.getListRoleMenusMethod) == null) {
      synchronized (RoleServiceGrpc.class) {
        if ((getListRoleMenusMethod = RoleServiceGrpc.getListRoleMenusMethod) == null) {
          RoleServiceGrpc.getListRoleMenusMethod = getListRoleMenusMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusRequest, com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRoleMenus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusReply.getDefaultInstance()))
              .setSchemaDescriptor(new RoleServiceMethodDescriptorSupplier("ListRoleMenus"))
              .build();
        }
      }
    }
    return getListRoleMenusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusReply> getUpdateRoleMenusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateRoleMenus",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusReply> getUpdateRoleMenusMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusRequest, com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusReply> getUpdateRoleMenusMethod;
    if ((getUpdateRoleMenusMethod = RoleServiceGrpc.getUpdateRoleMenusMethod) == null) {
      synchronized (RoleServiceGrpc.class) {
        if ((getUpdateRoleMenusMethod = RoleServiceGrpc.getUpdateRoleMenusMethod) == null) {
          RoleServiceGrpc.getUpdateRoleMenusMethod = getUpdateRoleMenusMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusRequest, com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateRoleMenus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusReply.getDefaultInstance()))
              .setSchemaDescriptor(new RoleServiceMethodDescriptorSupplier("UpdateRoleMenus"))
              .build();
        }
      }
    }
    return getUpdateRoleMenusMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RoleServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RoleServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RoleServiceStub>() {
        @java.lang.Override
        public RoleServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RoleServiceStub(channel, callOptions);
        }
      };
    return RoleServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RoleServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RoleServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RoleServiceBlockingStub>() {
        @java.lang.Override
        public RoleServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RoleServiceBlockingStub(channel, callOptions);
        }
      };
    return RoleServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RoleServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RoleServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RoleServiceFutureStub>() {
        @java.lang.Override
        public RoleServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RoleServiceFutureStub(channel, callOptions);
        }
      };
    return RoleServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class RoleServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 角色列表查询
     * </pre>
     */
    public void listRoles(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRolesMethod(), responseObserver);
    }

    /**
     * <pre>
     * 角色详情查询
     * </pre>
     */
    public void detailRole(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDetailRoleMethod(), responseObserver);
    }

    /**
     * <pre>
     * 角色新增
     * </pre>
     */
    public void newRole(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewRoleMethod(), responseObserver);
    }

    /**
     * <pre>
     * 角色修改
     * </pre>
     */
    public void updateRole(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateRoleMethod(), responseObserver);
    }

    /**
     * <pre>
     * 角色删除
     * </pre>
     */
    public void deleteRole(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteRoleMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查看当前角色的功能列表 (从 auth-service role.proto 迁移 )
     * </pre>
     */
    public void listRoleMenus(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRoleMenusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 修改当前角色的功能列表
     * </pre>
     */
    public void updateRoleMenus(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateRoleMenusMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListRolesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesReply>(
                  this, METHODID_LIST_ROLES)))
          .addMethod(
            getDetailRoleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleReply>(
                  this, METHODID_DETAIL_ROLE)))
          .addMethod(
            getNewRoleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleReply>(
                  this, METHODID_NEW_ROLE)))
          .addMethod(
            getUpdateRoleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleReply>(
                  this, METHODID_UPDATE_ROLE)))
          .addMethod(
            getDeleteRoleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleReply>(
                  this, METHODID_DELETE_ROLE)))
          .addMethod(
            getListRoleMenusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusReply>(
                  this, METHODID_LIST_ROLE_MENUS)))
          .addMethod(
            getUpdateRoleMenusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusReply>(
                  this, METHODID_UPDATE_ROLE_MENUS)))
          .build();
    }
  }

  /**
   */
  public static final class RoleServiceStub extends io.grpc.stub.AbstractAsyncStub<RoleServiceStub> {
    private RoleServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RoleServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RoleServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 角色列表查询
     * </pre>
     */
    public void listRoles(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRolesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 角色详情查询
     * </pre>
     */
    public void detailRole(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDetailRoleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 角色新增
     * </pre>
     */
    public void newRole(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewRoleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 角色修改
     * </pre>
     */
    public void updateRole(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateRoleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 角色删除
     * </pre>
     */
    public void deleteRole(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteRoleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查看当前角色的功能列表 (从 auth-service role.proto 迁移 )
     * </pre>
     */
    public void listRoleMenus(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRoleMenusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 修改当前角色的功能列表
     * </pre>
     */
    public void updateRoleMenus(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateRoleMenusMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class RoleServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<RoleServiceBlockingStub> {
    private RoleServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RoleServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RoleServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 角色列表查询
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesReply listRoles(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRolesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 角色详情查询
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleReply detailRole(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDetailRoleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 角色新增
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleReply newRole(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewRoleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 角色修改
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleReply updateRole(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateRoleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 角色删除
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleReply deleteRole(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteRoleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查看当前角色的功能列表 (从 auth-service role.proto 迁移 )
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusReply listRoleMenus(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRoleMenusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 修改当前角色的功能列表
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusReply updateRoleMenus(com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateRoleMenusMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class RoleServiceFutureStub extends io.grpc.stub.AbstractFutureStub<RoleServiceFutureStub> {
    private RoleServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RoleServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RoleServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 角色列表查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesReply> listRoles(
        com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRolesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 角色详情查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleReply> detailRole(
        com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDetailRoleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 角色新增
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleReply> newRole(
        com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewRoleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 角色修改
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleReply> updateRole(
        com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateRoleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 角色删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleReply> deleteRole(
        com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteRoleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查看当前角色的功能列表 (从 auth-service role.proto 迁移 )
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusReply> listRoleMenus(
        com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRoleMenusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 修改当前角色的功能列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusReply> updateRoleMenus(
        com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateRoleMenusMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_ROLES = 0;
  private static final int METHODID_DETAIL_ROLE = 1;
  private static final int METHODID_NEW_ROLE = 2;
  private static final int METHODID_UPDATE_ROLE = 3;
  private static final int METHODID_DELETE_ROLE = 4;
  private static final int METHODID_LIST_ROLE_MENUS = 5;
  private static final int METHODID_UPDATE_ROLE_MENUS = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final RoleServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(RoleServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_ROLES:
          serviceImpl.listRoles((com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRolesReply>) responseObserver);
          break;
        case METHODID_DETAIL_ROLE:
          serviceImpl.detailRole((com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DetailRoleReply>) responseObserver);
          break;
        case METHODID_NEW_ROLE:
          serviceImpl.newRole((com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.NewRoleReply>) responseObserver);
          break;
        case METHODID_UPDATE_ROLE:
          serviceImpl.updateRole((com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleReply>) responseObserver);
          break;
        case METHODID_DELETE_ROLE:
          serviceImpl.deleteRole((com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.DeleteRoleReply>) responseObserver);
          break;
        case METHODID_LIST_ROLE_MENUS:
          serviceImpl.listRoleMenus((com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.ListRoleMenusReply>) responseObserver);
          break;
        case METHODID_UPDATE_ROLE_MENUS:
          serviceImpl.updateRoleMenus((com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.UpdateRoleMenusReply>) responseObserver);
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

  private static abstract class RoleServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RoleServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.senseauto.iag.v2x.auth.center.client.grpc.RoleProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RoleService");
    }
  }

  private static final class RoleServiceFileDescriptorSupplier
      extends RoleServiceBaseDescriptorSupplier {
    RoleServiceFileDescriptorSupplier() {}
  }

  private static final class RoleServiceMethodDescriptorSupplier
      extends RoleServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    RoleServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (RoleServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RoleServiceFileDescriptorSupplier())
              .addMethod(getListRolesMethod())
              .addMethod(getDetailRoleMethod())
              .addMethod(getNewRoleMethod())
              .addMethod(getUpdateRoleMethod())
              .addMethod(getDeleteRoleMethod())
              .addMethod(getListRoleMenusMethod())
              .addMethod(getUpdateRoleMenusMethod())
              .build();
        }
      }
    }
    return result;
  }
}
