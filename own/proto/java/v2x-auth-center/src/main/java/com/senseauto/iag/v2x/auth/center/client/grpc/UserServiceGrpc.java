package com.senseauto.iag.v2x.auth.center.client.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-auth-center/user.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class UserServiceGrpc {

  private UserServiceGrpc() {}

  public static final String SERVICE_NAME = "com.senseauto.iag.v2x.auth.user.UserService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersReply> getListUsersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListUsers",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersReply> getListUsersMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersReply> getListUsersMethod;
    if ((getListUsersMethod = UserServiceGrpc.getListUsersMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getListUsersMethod = UserServiceGrpc.getListUsersMethod) == null) {
          UserServiceGrpc.getListUsersMethod = getListUsersMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListUsers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("ListUsers"))
              .build();
        }
      }
    }
    return getListUsersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserReply> getDetailUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DetailUser",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserReply> getDetailUserMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserReply> getDetailUserMethod;
    if ((getDetailUserMethod = UserServiceGrpc.getDetailUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getDetailUserMethod = UserServiceGrpc.getDetailUserMethod) == null) {
          UserServiceGrpc.getDetailUserMethod = getDetailUserMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DetailUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("DetailUser"))
              .build();
        }
      }
    }
    return getDetailUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserReply> getNewUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewUser",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserReply> getNewUserMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserReply> getNewUserMethod;
    if ((getNewUserMethod = UserServiceGrpc.getNewUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getNewUserMethod = UserServiceGrpc.getNewUserMethod) == null) {
          UserServiceGrpc.getNewUserMethod = getNewUserMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("NewUser"))
              .build();
        }
      }
    }
    return getNewUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserReply> getUpdateUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateUser",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserReply> getUpdateUserMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserReply> getUpdateUserMethod;
    if ((getUpdateUserMethod = UserServiceGrpc.getUpdateUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getUpdateUserMethod = UserServiceGrpc.getUpdateUserMethod) == null) {
          UserServiceGrpc.getUpdateUserMethod = getUpdateUserMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("UpdateUser"))
              .build();
        }
      }
    }
    return getUpdateUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserReply> getResetPasswordUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResetPasswordUser",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserReply> getResetPasswordUserMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserReply> getResetPasswordUserMethod;
    if ((getResetPasswordUserMethod = UserServiceGrpc.getResetPasswordUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getResetPasswordUserMethod = UserServiceGrpc.getResetPasswordUserMethod) == null) {
          UserServiceGrpc.getResetPasswordUserMethod = getResetPasswordUserMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResetPasswordUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("ResetPasswordUser"))
              .build();
        }
      }
    }
    return getResetPasswordUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserReply> getUpdatePasswordUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdatePasswordUser",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserReply> getUpdatePasswordUserMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserReply> getUpdatePasswordUserMethod;
    if ((getUpdatePasswordUserMethod = UserServiceGrpc.getUpdatePasswordUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getUpdatePasswordUserMethod = UserServiceGrpc.getUpdatePasswordUserMethod) == null) {
          UserServiceGrpc.getUpdatePasswordUserMethod = getUpdatePasswordUserMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdatePasswordUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("UpdatePasswordUser"))
              .build();
        }
      }
    }
    return getUpdatePasswordUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserReply> getDisableUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DisableUser",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserReply> getDisableUserMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserReply> getDisableUserMethod;
    if ((getDisableUserMethod = UserServiceGrpc.getDisableUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getDisableUserMethod = UserServiceGrpc.getDisableUserMethod) == null) {
          UserServiceGrpc.getDisableUserMethod = getDisableUserMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DisableUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("DisableUser"))
              .build();
        }
      }
    }
    return getDisableUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserReply> getEnableUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnableUser",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserReply> getEnableUserMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserReply> getEnableUserMethod;
    if ((getEnableUserMethod = UserServiceGrpc.getEnableUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getEnableUserMethod = UserServiceGrpc.getEnableUserMethod) == null) {
          UserServiceGrpc.getEnableUserMethod = getEnableUserMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnableUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("EnableUser"))
              .build();
        }
      }
    }
    return getEnableUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserReply> getGetSensitiveUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSensitiveUser",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserReply> getGetSensitiveUserMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserReply> getGetSensitiveUserMethod;
    if ((getGetSensitiveUserMethod = UserServiceGrpc.getGetSensitiveUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getGetSensitiveUserMethod = UserServiceGrpc.getGetSensitiveUserMethod) == null) {
          UserServiceGrpc.getGetSensitiveUserMethod = getGetSensitiveUserMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSensitiveUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("GetSensitiveUser"))
              .build();
        }
      }
    }
    return getGetSensitiveUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordReply> getPrepareResetPasswordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PrepareResetPassword",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordReply> getPrepareResetPasswordMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordReply> getPrepareResetPasswordMethod;
    if ((getPrepareResetPasswordMethod = UserServiceGrpc.getPrepareResetPasswordMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getPrepareResetPasswordMethod = UserServiceGrpc.getPrepareResetPasswordMethod) == null) {
          UserServiceGrpc.getPrepareResetPasswordMethod = getPrepareResetPasswordMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordRequest, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PrepareResetPassword"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("PrepareResetPassword"))
              .build();
        }
      }
    }
    return getPrepareResetPasswordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.AuthCommonProto.EmptyData,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UserAccessCtlListReply> getUserAccessCtlListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UserAccessCtlList",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.AuthCommonProto.EmptyData.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UserAccessCtlListReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.AuthCommonProto.EmptyData,
      com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UserAccessCtlListReply> getUserAccessCtlListMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.AuthCommonProto.EmptyData, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UserAccessCtlListReply> getUserAccessCtlListMethod;
    if ((getUserAccessCtlListMethod = UserServiceGrpc.getUserAccessCtlListMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getUserAccessCtlListMethod = UserServiceGrpc.getUserAccessCtlListMethod) == null) {
          UserServiceGrpc.getUserAccessCtlListMethod = getUserAccessCtlListMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.AuthCommonProto.EmptyData, com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UserAccessCtlListReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UserAccessCtlList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.AuthCommonProto.EmptyData.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UserAccessCtlListReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("UserAccessCtlList"))
              .build();
        }
      }
    }
    return getUserAccessCtlListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static UserServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserServiceStub>() {
        @java.lang.Override
        public UserServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserServiceStub(channel, callOptions);
        }
      };
    return UserServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static UserServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserServiceBlockingStub>() {
        @java.lang.Override
        public UserServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserServiceBlockingStub(channel, callOptions);
        }
      };
    return UserServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static UserServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserServiceFutureStub>() {
        @java.lang.Override
        public UserServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserServiceFutureStub(channel, callOptions);
        }
      };
    return UserServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class UserServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 用户列表查询
     * </pre>
     */
    public void listUsers(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListUsersMethod(), responseObserver);
    }

    /**
     * <pre>
     * 用户详情查询
     * </pre>
     */
    public void detailUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDetailUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 用户新增
     * </pre>
     */
    public void newUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 用户修改
     * </pre>
     */
    public void updateUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 用户重置密码
     * </pre>
     */
    public void resetPasswordUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResetPasswordUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 用户修改密码
     * </pre>
     */
    public void updatePasswordUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdatePasswordUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 用户停用
     * </pre>
     */
    public void disableUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDisableUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 用户启用
     * </pre>
     */
    public void enableUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnableUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取单个用户非脱敏信息（从user-service移植，用于回显用户信息）
     * </pre>
     */
    public void getSensitiveUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSensitiveUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 重置密码-预处理 （从user-service移植，发送短信重置密码）
     * </pre>
     */
    public void prepareResetPassword(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPrepareResetPasswordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取登录用户角色的操作权限
     * </pre>
     */
    public void userAccessCtlList(com.senseauto.iag.v2x.auth.center.client.grpc.AuthCommonProto.EmptyData request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UserAccessCtlListReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUserAccessCtlListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListUsersMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersReply>(
                  this, METHODID_LIST_USERS)))
          .addMethod(
            getDetailUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserReply>(
                  this, METHODID_DETAIL_USER)))
          .addMethod(
            getNewUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserReply>(
                  this, METHODID_NEW_USER)))
          .addMethod(
            getUpdateUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserReply>(
                  this, METHODID_UPDATE_USER)))
          .addMethod(
            getResetPasswordUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserReply>(
                  this, METHODID_RESET_PASSWORD_USER)))
          .addMethod(
            getUpdatePasswordUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserReply>(
                  this, METHODID_UPDATE_PASSWORD_USER)))
          .addMethod(
            getDisableUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserReply>(
                  this, METHODID_DISABLE_USER)))
          .addMethod(
            getEnableUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserReply>(
                  this, METHODID_ENABLE_USER)))
          .addMethod(
            getGetSensitiveUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserReply>(
                  this, METHODID_GET_SENSITIVE_USER)))
          .addMethod(
            getPrepareResetPasswordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordReply>(
                  this, METHODID_PREPARE_RESET_PASSWORD)))
          .addMethod(
            getUserAccessCtlListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.AuthCommonProto.EmptyData,
                com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UserAccessCtlListReply>(
                  this, METHODID_USER_ACCESS_CTL_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class UserServiceStub extends io.grpc.stub.AbstractAsyncStub<UserServiceStub> {
    private UserServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 用户列表查询
     * </pre>
     */
    public void listUsers(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListUsersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 用户详情查询
     * </pre>
     */
    public void detailUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDetailUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 用户新增
     * </pre>
     */
    public void newUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 用户修改
     * </pre>
     */
    public void updateUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 用户重置密码
     * </pre>
     */
    public void resetPasswordUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResetPasswordUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 用户修改密码
     * </pre>
     */
    public void updatePasswordUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdatePasswordUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 用户停用
     * </pre>
     */
    public void disableUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDisableUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 用户启用
     * </pre>
     */
    public void enableUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnableUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取单个用户非脱敏信息（从user-service移植，用于回显用户信息）
     * </pre>
     */
    public void getSensitiveUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSensitiveUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 重置密码-预处理 （从user-service移植，发送短信重置密码）
     * </pre>
     */
    public void prepareResetPassword(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPrepareResetPasswordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取登录用户角色的操作权限
     * </pre>
     */
    public void userAccessCtlList(com.senseauto.iag.v2x.auth.center.client.grpc.AuthCommonProto.EmptyData request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UserAccessCtlListReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUserAccessCtlListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class UserServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<UserServiceBlockingStub> {
    private UserServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 用户列表查询
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersReply listUsers(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListUsersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 用户详情查询
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserReply detailUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDetailUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 用户新增
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserReply newUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 用户修改
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserReply updateUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 用户重置密码
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserReply resetPasswordUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResetPasswordUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 用户修改密码
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserReply updatePasswordUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdatePasswordUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 用户停用
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserReply disableUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDisableUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 用户启用
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserReply enableUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnableUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取单个用户非脱敏信息（从user-service移植，用于回显用户信息）
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserReply getSensitiveUser(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSensitiveUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 重置密码-预处理 （从user-service移植，发送短信重置密码）
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordReply prepareResetPassword(com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPrepareResetPasswordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取登录用户角色的操作权限
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UserAccessCtlListReply userAccessCtlList(com.senseauto.iag.v2x.auth.center.client.grpc.AuthCommonProto.EmptyData request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUserAccessCtlListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class UserServiceFutureStub extends io.grpc.stub.AbstractFutureStub<UserServiceFutureStub> {
    private UserServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 用户列表查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersReply> listUsers(
        com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListUsersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 用户详情查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserReply> detailUser(
        com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDetailUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 用户新增
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserReply> newUser(
        com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 用户修改
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserReply> updateUser(
        com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 用户重置密码
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserReply> resetPasswordUser(
        com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResetPasswordUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 用户修改密码
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserReply> updatePasswordUser(
        com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdatePasswordUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 用户停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserReply> disableUser(
        com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDisableUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 用户启用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserReply> enableUser(
        com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnableUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取单个用户非脱敏信息（从user-service移植，用于回显用户信息）
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserReply> getSensitiveUser(
        com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSensitiveUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 重置密码-预处理 （从user-service移植，发送短信重置密码）
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordReply> prepareResetPassword(
        com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPrepareResetPasswordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取登录用户角色的操作权限
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UserAccessCtlListReply> userAccessCtlList(
        com.senseauto.iag.v2x.auth.center.client.grpc.AuthCommonProto.EmptyData request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUserAccessCtlListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_USERS = 0;
  private static final int METHODID_DETAIL_USER = 1;
  private static final int METHODID_NEW_USER = 2;
  private static final int METHODID_UPDATE_USER = 3;
  private static final int METHODID_RESET_PASSWORD_USER = 4;
  private static final int METHODID_UPDATE_PASSWORD_USER = 5;
  private static final int METHODID_DISABLE_USER = 6;
  private static final int METHODID_ENABLE_USER = 7;
  private static final int METHODID_GET_SENSITIVE_USER = 8;
  private static final int METHODID_PREPARE_RESET_PASSWORD = 9;
  private static final int METHODID_USER_ACCESS_CTL_LIST = 10;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final UserServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(UserServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_USERS:
          serviceImpl.listUsers((com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ListUsersReply>) responseObserver);
          break;
        case METHODID_DETAIL_USER:
          serviceImpl.detailUser((com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DetailUserReply>) responseObserver);
          break;
        case METHODID_NEW_USER:
          serviceImpl.newUser((com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.NewUserReply>) responseObserver);
          break;
        case METHODID_UPDATE_USER:
          serviceImpl.updateUser((com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdateUserReply>) responseObserver);
          break;
        case METHODID_RESET_PASSWORD_USER:
          serviceImpl.resetPasswordUser((com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.ResetPasswordUserReply>) responseObserver);
          break;
        case METHODID_UPDATE_PASSWORD_USER:
          serviceImpl.updatePasswordUser((com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UpdatePasswordUserReply>) responseObserver);
          break;
        case METHODID_DISABLE_USER:
          serviceImpl.disableUser((com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.DisableUserReply>) responseObserver);
          break;
        case METHODID_ENABLE_USER:
          serviceImpl.enableUser((com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.EnableUserReply>) responseObserver);
          break;
        case METHODID_GET_SENSITIVE_USER:
          serviceImpl.getSensitiveUser((com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.GetSensitiveUserReply>) responseObserver);
          break;
        case METHODID_PREPARE_RESET_PASSWORD:
          serviceImpl.prepareResetPassword((com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.PrepareResetPasswordReply>) responseObserver);
          break;
        case METHODID_USER_ACCESS_CTL_LIST:
          serviceImpl.userAccessCtlList((com.senseauto.iag.v2x.auth.center.client.grpc.AuthCommonProto.EmptyData) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.UserAccessCtlListReply>) responseObserver);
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

  private static abstract class UserServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    UserServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.senseauto.iag.v2x.auth.center.client.grpc.UserProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("UserService");
    }
  }

  private static final class UserServiceFileDescriptorSupplier
      extends UserServiceBaseDescriptorSupplier {
    UserServiceFileDescriptorSupplier() {}
  }

  private static final class UserServiceMethodDescriptorSupplier
      extends UserServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    UserServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (UserServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new UserServiceFileDescriptorSupplier())
              .addMethod(getListUsersMethod())
              .addMethod(getDetailUserMethod())
              .addMethod(getNewUserMethod())
              .addMethod(getUpdateUserMethod())
              .addMethod(getResetPasswordUserMethod())
              .addMethod(getUpdatePasswordUserMethod())
              .addMethod(getDisableUserMethod())
              .addMethod(getEnableUserMethod())
              .addMethod(getGetSensitiveUserMethod())
              .addMethod(getPrepareResetPasswordMethod())
              .addMethod(getUserAccessCtlListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
