package com.senseauto.iag.v2x.auth.center.client.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-auth-center/user_group.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class UserGroupServiceGrpc {

  private UserGroupServiceGrpc() {}

  public static final String SERVICE_NAME = "com.senseauto.iag.v2x.auth.user.group.UserGroupService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsReply> getListUserGroupsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListUserGroups",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsReply> getListUserGroupsMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsReply> getListUserGroupsMethod;
    if ((getListUserGroupsMethod = UserGroupServiceGrpc.getListUserGroupsMethod) == null) {
      synchronized (UserGroupServiceGrpc.class) {
        if ((getListUserGroupsMethod = UserGroupServiceGrpc.getListUserGroupsMethod) == null) {
          UserGroupServiceGrpc.getListUserGroupsMethod = getListUserGroupsMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListUserGroups"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserGroupServiceMethodDescriptorSupplier("ListUserGroups"))
              .build();
        }
      }
    }
    return getListUserGroupsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupReply> getDetailUserGroupMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DetailUserGroup",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupReply> getDetailUserGroupMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupReply> getDetailUserGroupMethod;
    if ((getDetailUserGroupMethod = UserGroupServiceGrpc.getDetailUserGroupMethod) == null) {
      synchronized (UserGroupServiceGrpc.class) {
        if ((getDetailUserGroupMethod = UserGroupServiceGrpc.getDetailUserGroupMethod) == null) {
          UserGroupServiceGrpc.getDetailUserGroupMethod = getDetailUserGroupMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DetailUserGroup"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserGroupServiceMethodDescriptorSupplier("DetailUserGroup"))
              .build();
        }
      }
    }
    return getDetailUserGroupMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupReply> getNewUserGroupMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewUserGroup",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupReply> getNewUserGroupMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupReply> getNewUserGroupMethod;
    if ((getNewUserGroupMethod = UserGroupServiceGrpc.getNewUserGroupMethod) == null) {
      synchronized (UserGroupServiceGrpc.class) {
        if ((getNewUserGroupMethod = UserGroupServiceGrpc.getNewUserGroupMethod) == null) {
          UserGroupServiceGrpc.getNewUserGroupMethod = getNewUserGroupMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewUserGroup"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserGroupServiceMethodDescriptorSupplier("NewUserGroup"))
              .build();
        }
      }
    }
    return getNewUserGroupMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupReply> getUpdateUserGroupMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateUserGroup",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupReply> getUpdateUserGroupMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupReply> getUpdateUserGroupMethod;
    if ((getUpdateUserGroupMethod = UserGroupServiceGrpc.getUpdateUserGroupMethod) == null) {
      synchronized (UserGroupServiceGrpc.class) {
        if ((getUpdateUserGroupMethod = UserGroupServiceGrpc.getUpdateUserGroupMethod) == null) {
          UserGroupServiceGrpc.getUpdateUserGroupMethod = getUpdateUserGroupMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateUserGroup"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserGroupServiceMethodDescriptorSupplier("UpdateUserGroup"))
              .build();
        }
      }
    }
    return getUpdateUserGroupMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupReply> getDeleteUserGroupMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteUserGroup",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupReply> getDeleteUserGroupMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupReply> getDeleteUserGroupMethod;
    if ((getDeleteUserGroupMethod = UserGroupServiceGrpc.getDeleteUserGroupMethod) == null) {
      synchronized (UserGroupServiceGrpc.class) {
        if ((getDeleteUserGroupMethod = UserGroupServiceGrpc.getDeleteUserGroupMethod) == null) {
          UserGroupServiceGrpc.getDeleteUserGroupMethod = getDeleteUserGroupMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteUserGroup"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserGroupServiceMethodDescriptorSupplier("DeleteUserGroup"))
              .build();
        }
      }
    }
    return getDeleteUserGroupMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static UserGroupServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserGroupServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserGroupServiceStub>() {
        @java.lang.Override
        public UserGroupServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserGroupServiceStub(channel, callOptions);
        }
      };
    return UserGroupServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static UserGroupServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserGroupServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserGroupServiceBlockingStub>() {
        @java.lang.Override
        public UserGroupServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserGroupServiceBlockingStub(channel, callOptions);
        }
      };
    return UserGroupServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static UserGroupServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserGroupServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserGroupServiceFutureStub>() {
        @java.lang.Override
        public UserGroupServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserGroupServiceFutureStub(channel, callOptions);
        }
      };
    return UserGroupServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class UserGroupServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 用户组列表查询
     * </pre>
     */
    public void listUserGroups(com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListUserGroupsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 用户组详情查询
     * </pre>
     */
    public void detailUserGroup(com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDetailUserGroupMethod(), responseObserver);
    }

    /**
     * <pre>
     * 用户组新增
     * </pre>
     */
    public void newUserGroup(com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewUserGroupMethod(), responseObserver);
    }

    /**
     * <pre>
     * 用户组修改
     * </pre>
     */
    public void updateUserGroup(com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateUserGroupMethod(), responseObserver);
    }

    /**
     * <pre>
     * 用户组删除
     * </pre>
     */
    public void deleteUserGroup(com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteUserGroupMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListUserGroupsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsReply>(
                  this, METHODID_LIST_USER_GROUPS)))
          .addMethod(
            getDetailUserGroupMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupReply>(
                  this, METHODID_DETAIL_USER_GROUP)))
          .addMethod(
            getNewUserGroupMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupReply>(
                  this, METHODID_NEW_USER_GROUP)))
          .addMethod(
            getUpdateUserGroupMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupReply>(
                  this, METHODID_UPDATE_USER_GROUP)))
          .addMethod(
            getDeleteUserGroupMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupReply>(
                  this, METHODID_DELETE_USER_GROUP)))
          .build();
    }
  }

  /**
   */
  public static final class UserGroupServiceStub extends io.grpc.stub.AbstractAsyncStub<UserGroupServiceStub> {
    private UserGroupServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserGroupServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserGroupServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 用户组列表查询
     * </pre>
     */
    public void listUserGroups(com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListUserGroupsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 用户组详情查询
     * </pre>
     */
    public void detailUserGroup(com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDetailUserGroupMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 用户组新增
     * </pre>
     */
    public void newUserGroup(com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewUserGroupMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 用户组修改
     * </pre>
     */
    public void updateUserGroup(com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateUserGroupMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 用户组删除
     * </pre>
     */
    public void deleteUserGroup(com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteUserGroupMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class UserGroupServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<UserGroupServiceBlockingStub> {
    private UserGroupServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserGroupServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserGroupServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 用户组列表查询
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsReply listUserGroups(com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListUserGroupsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 用户组详情查询
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupReply detailUserGroup(com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDetailUserGroupMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 用户组新增
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupReply newUserGroup(com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewUserGroupMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 用户组修改
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupReply updateUserGroup(com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateUserGroupMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 用户组删除
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupReply deleteUserGroup(com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteUserGroupMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class UserGroupServiceFutureStub extends io.grpc.stub.AbstractFutureStub<UserGroupServiceFutureStub> {
    private UserGroupServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserGroupServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserGroupServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 用户组列表查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsReply> listUserGroups(
        com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListUserGroupsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 用户组详情查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupReply> detailUserGroup(
        com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDetailUserGroupMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 用户组新增
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupReply> newUserGroup(
        com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewUserGroupMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 用户组修改
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupReply> updateUserGroup(
        com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateUserGroupMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 用户组删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupReply> deleteUserGroup(
        com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteUserGroupMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_USER_GROUPS = 0;
  private static final int METHODID_DETAIL_USER_GROUP = 1;
  private static final int METHODID_NEW_USER_GROUP = 2;
  private static final int METHODID_UPDATE_USER_GROUP = 3;
  private static final int METHODID_DELETE_USER_GROUP = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final UserGroupServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(UserGroupServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_USER_GROUPS:
          serviceImpl.listUserGroups((com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.ListUserGroupsReply>) responseObserver);
          break;
        case METHODID_DETAIL_USER_GROUP:
          serviceImpl.detailUserGroup((com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DetailUserGroupReply>) responseObserver);
          break;
        case METHODID_NEW_USER_GROUP:
          serviceImpl.newUserGroup((com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.NewUserGroupReply>) responseObserver);
          break;
        case METHODID_UPDATE_USER_GROUP:
          serviceImpl.updateUserGroup((com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.UpdateUserGroupReply>) responseObserver);
          break;
        case METHODID_DELETE_USER_GROUP:
          serviceImpl.deleteUserGroup((com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.DeleteUserGroupReply>) responseObserver);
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

  private static abstract class UserGroupServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    UserGroupServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.senseauto.iag.v2x.auth.center.client.grpc.UserGroupProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("UserGroupService");
    }
  }

  private static final class UserGroupServiceFileDescriptorSupplier
      extends UserGroupServiceBaseDescriptorSupplier {
    UserGroupServiceFileDescriptorSupplier() {}
  }

  private static final class UserGroupServiceMethodDescriptorSupplier
      extends UserGroupServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    UserGroupServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (UserGroupServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new UserGroupServiceFileDescriptorSupplier())
              .addMethod(getListUserGroupsMethod())
              .addMethod(getDetailUserGroupMethod())
              .addMethod(getNewUserGroupMethod())
              .addMethod(getUpdateUserGroupMethod())
              .addMethod(getDeleteUserGroupMethod())
              .build();
        }
      }
    }
    return result;
  }
}
