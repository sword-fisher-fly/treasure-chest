package com.sensetime.beacon.app.user.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: user-service/user.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class UserServiceGrpc {

  private UserServiceGrpc() {}

  public static final String SERVICE_NAME = "sensetime.beacon.app.user.v1.UserService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.GetUserRequest,
      com.sensetime.beacon.app.user.v1.UserProto.GetUserReply> getGetUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetUser",
      requestType = com.sensetime.beacon.app.user.v1.UserProto.GetUserRequest.class,
      responseType = com.sensetime.beacon.app.user.v1.UserProto.GetUserReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.GetUserRequest,
      com.sensetime.beacon.app.user.v1.UserProto.GetUserReply> getGetUserMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.GetUserRequest, com.sensetime.beacon.app.user.v1.UserProto.GetUserReply> getGetUserMethod;
    if ((getGetUserMethod = UserServiceGrpc.getGetUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getGetUserMethod = UserServiceGrpc.getGetUserMethod) == null) {
          UserServiceGrpc.getGetUserMethod = getGetUserMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.user.v1.UserProto.GetUserRequest, com.sensetime.beacon.app.user.v1.UserProto.GetUserReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.GetUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.GetUserReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("GetUser"))
              .build();
        }
      }
    }
    return getGetUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserRequest,
      com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserReply> getGetSensitiveUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSensitiveUser",
      requestType = com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserRequest.class,
      responseType = com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserRequest,
      com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserReply> getGetSensitiveUserMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserRequest, com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserReply> getGetSensitiveUserMethod;
    if ((getGetSensitiveUserMethod = UserServiceGrpc.getGetSensitiveUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getGetSensitiveUserMethod = UserServiceGrpc.getGetSensitiveUserMethod) == null) {
          UserServiceGrpc.getGetSensitiveUserMethod = getGetSensitiveUserMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserRequest, com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSensitiveUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("GetSensitiveUser"))
              .build();
        }
      }
    }
    return getGetSensitiveUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.ListUsersRequest,
      com.sensetime.beacon.app.user.v1.UserProto.ListUsersReply> getListUsersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListUsers",
      requestType = com.sensetime.beacon.app.user.v1.UserProto.ListUsersRequest.class,
      responseType = com.sensetime.beacon.app.user.v1.UserProto.ListUsersReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.ListUsersRequest,
      com.sensetime.beacon.app.user.v1.UserProto.ListUsersReply> getListUsersMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.ListUsersRequest, com.sensetime.beacon.app.user.v1.UserProto.ListUsersReply> getListUsersMethod;
    if ((getListUsersMethod = UserServiceGrpc.getListUsersMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getListUsersMethod = UserServiceGrpc.getListUsersMethod) == null) {
          UserServiceGrpc.getListUsersMethod = getListUsersMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.user.v1.UserProto.ListUsersRequest, com.sensetime.beacon.app.user.v1.UserProto.ListUsersReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListUsers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.ListUsersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.ListUsersReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("ListUsers"))
              .build();
        }
      }
    }
    return getListUsersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.NewUserRequest,
      com.sensetime.beacon.app.user.v1.UserProto.NewUserReply> getNewUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewUser",
      requestType = com.sensetime.beacon.app.user.v1.UserProto.NewUserRequest.class,
      responseType = com.sensetime.beacon.app.user.v1.UserProto.NewUserReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.NewUserRequest,
      com.sensetime.beacon.app.user.v1.UserProto.NewUserReply> getNewUserMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.NewUserRequest, com.sensetime.beacon.app.user.v1.UserProto.NewUserReply> getNewUserMethod;
    if ((getNewUserMethod = UserServiceGrpc.getNewUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getNewUserMethod = UserServiceGrpc.getNewUserMethod) == null) {
          UserServiceGrpc.getNewUserMethod = getNewUserMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.user.v1.UserProto.NewUserRequest, com.sensetime.beacon.app.user.v1.UserProto.NewUserReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.NewUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.NewUserReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("NewUser"))
              .build();
        }
      }
    }
    return getNewUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.UpdateUserRequest,
      com.sensetime.beacon.app.user.v1.UserProto.UpdateUserReply> getUpdateUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateUser",
      requestType = com.sensetime.beacon.app.user.v1.UserProto.UpdateUserRequest.class,
      responseType = com.sensetime.beacon.app.user.v1.UserProto.UpdateUserReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.UpdateUserRequest,
      com.sensetime.beacon.app.user.v1.UserProto.UpdateUserReply> getUpdateUserMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.UpdateUserRequest, com.sensetime.beacon.app.user.v1.UserProto.UpdateUserReply> getUpdateUserMethod;
    if ((getUpdateUserMethod = UserServiceGrpc.getUpdateUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getUpdateUserMethod = UserServiceGrpc.getUpdateUserMethod) == null) {
          UserServiceGrpc.getUpdateUserMethod = getUpdateUserMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.user.v1.UserProto.UpdateUserRequest, com.sensetime.beacon.app.user.v1.UserProto.UpdateUserReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.UpdateUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.UpdateUserReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("UpdateUser"))
              .build();
        }
      }
    }
    return getUpdateUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.EnableUserRequest,
      com.sensetime.beacon.app.user.v1.UserProto.EnableUserReply> getEnableUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnableUser",
      requestType = com.sensetime.beacon.app.user.v1.UserProto.EnableUserRequest.class,
      responseType = com.sensetime.beacon.app.user.v1.UserProto.EnableUserReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.EnableUserRequest,
      com.sensetime.beacon.app.user.v1.UserProto.EnableUserReply> getEnableUserMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.EnableUserRequest, com.sensetime.beacon.app.user.v1.UserProto.EnableUserReply> getEnableUserMethod;
    if ((getEnableUserMethod = UserServiceGrpc.getEnableUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getEnableUserMethod = UserServiceGrpc.getEnableUserMethod) == null) {
          UserServiceGrpc.getEnableUserMethod = getEnableUserMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.user.v1.UserProto.EnableUserRequest, com.sensetime.beacon.app.user.v1.UserProto.EnableUserReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnableUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.EnableUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.EnableUserReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("EnableUser"))
              .build();
        }
      }
    }
    return getEnableUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.DisableUserRequest,
      com.sensetime.beacon.app.user.v1.UserProto.DisableUserReply> getDisableUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DisableUser",
      requestType = com.sensetime.beacon.app.user.v1.UserProto.DisableUserRequest.class,
      responseType = com.sensetime.beacon.app.user.v1.UserProto.DisableUserReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.DisableUserRequest,
      com.sensetime.beacon.app.user.v1.UserProto.DisableUserReply> getDisableUserMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.DisableUserRequest, com.sensetime.beacon.app.user.v1.UserProto.DisableUserReply> getDisableUserMethod;
    if ((getDisableUserMethod = UserServiceGrpc.getDisableUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getDisableUserMethod = UserServiceGrpc.getDisableUserMethod) == null) {
          UserServiceGrpc.getDisableUserMethod = getDisableUserMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.user.v1.UserProto.DisableUserRequest, com.sensetime.beacon.app.user.v1.UserProto.DisableUserReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DisableUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.DisableUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.DisableUserReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("DisableUser"))
              .build();
        }
      }
    }
    return getDisableUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.DeleteUserRequest,
      com.sensetime.beacon.app.user.v1.UserProto.DeleteUserReply> getDeleteUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteUser",
      requestType = com.sensetime.beacon.app.user.v1.UserProto.DeleteUserRequest.class,
      responseType = com.sensetime.beacon.app.user.v1.UserProto.DeleteUserReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.DeleteUserRequest,
      com.sensetime.beacon.app.user.v1.UserProto.DeleteUserReply> getDeleteUserMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.DeleteUserRequest, com.sensetime.beacon.app.user.v1.UserProto.DeleteUserReply> getDeleteUserMethod;
    if ((getDeleteUserMethod = UserServiceGrpc.getDeleteUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getDeleteUserMethod = UserServiceGrpc.getDeleteUserMethod) == null) {
          UserServiceGrpc.getDeleteUserMethod = getDeleteUserMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.user.v1.UserProto.DeleteUserRequest, com.sensetime.beacon.app.user.v1.UserProto.DeleteUserReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.DeleteUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.DeleteUserReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("DeleteUser"))
              .build();
        }
      }
    }
    return getDeleteUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordRequest,
      com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordReply> getUpdatePasswordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdatePassword",
      requestType = com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordRequest.class,
      responseType = com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordRequest,
      com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordReply> getUpdatePasswordMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordRequest, com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordReply> getUpdatePasswordMethod;
    if ((getUpdatePasswordMethod = UserServiceGrpc.getUpdatePasswordMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getUpdatePasswordMethod = UserServiceGrpc.getUpdatePasswordMethod) == null) {
          UserServiceGrpc.getUpdatePasswordMethod = getUpdatePasswordMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordRequest, com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdatePassword"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("UpdatePassword"))
              .build();
        }
      }
    }
    return getUpdatePasswordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordRequest,
      com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordReply> getPrepareResetPasswordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PrepareResetPassword",
      requestType = com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordRequest.class,
      responseType = com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordRequest,
      com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordReply> getPrepareResetPasswordMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordRequest, com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordReply> getPrepareResetPasswordMethod;
    if ((getPrepareResetPasswordMethod = UserServiceGrpc.getPrepareResetPasswordMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getPrepareResetPasswordMethod = UserServiceGrpc.getPrepareResetPasswordMethod) == null) {
          UserServiceGrpc.getPrepareResetPasswordMethod = getPrepareResetPasswordMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordRequest, com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PrepareResetPassword"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("PrepareResetPassword"))
              .build();
        }
      }
    }
    return getPrepareResetPasswordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaRequest,
      com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaReply> getVerifyResetPasswordByCaptchaMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "VerifyResetPasswordByCaptcha",
      requestType = com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaRequest.class,
      responseType = com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaRequest,
      com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaReply> getVerifyResetPasswordByCaptchaMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaRequest, com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaReply> getVerifyResetPasswordByCaptchaMethod;
    if ((getVerifyResetPasswordByCaptchaMethod = UserServiceGrpc.getVerifyResetPasswordByCaptchaMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getVerifyResetPasswordByCaptchaMethod = UserServiceGrpc.getVerifyResetPasswordByCaptchaMethod) == null) {
          UserServiceGrpc.getVerifyResetPasswordByCaptchaMethod = getVerifyResetPasswordByCaptchaMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaRequest, com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "VerifyResetPasswordByCaptcha"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("VerifyResetPasswordByCaptcha"))
              .build();
        }
      }
    }
    return getVerifyResetPasswordByCaptchaMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.IsCompletionRequest,
      com.sensetime.beacon.app.user.v1.UserProto.IsCompletionReply> getIsCompletionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "IsCompletion",
      requestType = com.sensetime.beacon.app.user.v1.UserProto.IsCompletionRequest.class,
      responseType = com.sensetime.beacon.app.user.v1.UserProto.IsCompletionReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.IsCompletionRequest,
      com.sensetime.beacon.app.user.v1.UserProto.IsCompletionReply> getIsCompletionMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.IsCompletionRequest, com.sensetime.beacon.app.user.v1.UserProto.IsCompletionReply> getIsCompletionMethod;
    if ((getIsCompletionMethod = UserServiceGrpc.getIsCompletionMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getIsCompletionMethod = UserServiceGrpc.getIsCompletionMethod) == null) {
          UserServiceGrpc.getIsCompletionMethod = getIsCompletionMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.user.v1.UserProto.IsCompletionRequest, com.sensetime.beacon.app.user.v1.UserProto.IsCompletionReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "IsCompletion"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.IsCompletionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.IsCompletionReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("IsCompletion"))
              .build();
        }
      }
    }
    return getIsCompletionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.SendSMSRequest,
      com.sensetime.beacon.app.user.v1.UserProto.SendSMSReply> getSendSMSMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SendSMS",
      requestType = com.sensetime.beacon.app.user.v1.UserProto.SendSMSRequest.class,
      responseType = com.sensetime.beacon.app.user.v1.UserProto.SendSMSReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.SendSMSRequest,
      com.sensetime.beacon.app.user.v1.UserProto.SendSMSReply> getSendSMSMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.user.v1.UserProto.SendSMSRequest, com.sensetime.beacon.app.user.v1.UserProto.SendSMSReply> getSendSMSMethod;
    if ((getSendSMSMethod = UserServiceGrpc.getSendSMSMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getSendSMSMethod = UserServiceGrpc.getSendSMSMethod) == null) {
          UserServiceGrpc.getSendSMSMethod = getSendSMSMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.user.v1.UserProto.SendSMSRequest, com.sensetime.beacon.app.user.v1.UserProto.SendSMSReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SendSMS"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.SendSMSRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.user.v1.UserProto.SendSMSReply.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("SendSMS"))
              .build();
        }
      }
    }
    return getSendSMSMethod;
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
     * 获取单个用户信息
     * 该接口返回的是已脱敏的用户信息
     * </pre>
     */
    public void getUser(com.sensetime.beacon.app.user.v1.UserProto.GetUserRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.GetUserReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取单个用户非脱敏信息
     * </pre>
     */
    public void getSensitiveUser(com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSensitiveUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取用户信息列表
     * 该接口返回的是已脱敏的用户信息
     * </pre>
     */
    public void listUsers(com.sensetime.beacon.app.user.v1.UserProto.ListUsersRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.ListUsersReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListUsersMethod(), responseObserver);
    }

    /**
     * <pre>
     * 生成新的用户信息
     * </pre>
     */
    public void newUser(com.sensetime.beacon.app.user.v1.UserProto.NewUserRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.NewUserReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 修改用户信息
     * </pre>
     */
    public void updateUser(com.sensetime.beacon.app.user.v1.UserProto.UpdateUserRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.UpdateUserReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用用户账号
     * </pre>
     */
    public void enableUser(com.sensetime.beacon.app.user.v1.UserProto.EnableUserRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.EnableUserReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnableUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 停用用户账号
     * </pre>
     */
    public void disableUser(com.sensetime.beacon.app.user.v1.UserProto.DisableUserRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.DisableUserReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDisableUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除用户账号
     * </pre>
     */
    public void deleteUser(com.sensetime.beacon.app.user.v1.UserProto.DeleteUserRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.DeleteUserReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 修改密码
     * </pre>
     */
    public void updatePassword(com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdatePasswordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 重置密码-预处理
     * 如果返回的`capthca_pic`中有值，就表示需要进行图形验证码验证；如果为空，就表示不需要图形验证码验证。
     * </pre>
     */
    public void prepareResetPassword(com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPrepareResetPasswordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 重置密码-图形验证码
     * </pre>
     */
    public void verifyResetPasswordByCaptcha(com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getVerifyResetPasswordByCaptchaMethod(), responseObserver);
    }

    /**
     * <pre>
     * 检查用户信息是否完整（必填项都有值）
     * </pre>
     */
    public void isCompletion(com.sensetime.beacon.app.user.v1.UserProto.IsCompletionRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.IsCompletionReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getIsCompletionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 批量短信发送
     * </pre>
     */
    public void sendSMS(com.sensetime.beacon.app.user.v1.UserProto.SendSMSRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.SendSMSReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSendSMSMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.user.v1.UserProto.GetUserRequest,
                com.sensetime.beacon.app.user.v1.UserProto.GetUserReply>(
                  this, METHODID_GET_USER)))
          .addMethod(
            getGetSensitiveUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserRequest,
                com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserReply>(
                  this, METHODID_GET_SENSITIVE_USER)))
          .addMethod(
            getListUsersMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.user.v1.UserProto.ListUsersRequest,
                com.sensetime.beacon.app.user.v1.UserProto.ListUsersReply>(
                  this, METHODID_LIST_USERS)))
          .addMethod(
            getNewUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.user.v1.UserProto.NewUserRequest,
                com.sensetime.beacon.app.user.v1.UserProto.NewUserReply>(
                  this, METHODID_NEW_USER)))
          .addMethod(
            getUpdateUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.user.v1.UserProto.UpdateUserRequest,
                com.sensetime.beacon.app.user.v1.UserProto.UpdateUserReply>(
                  this, METHODID_UPDATE_USER)))
          .addMethod(
            getEnableUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.user.v1.UserProto.EnableUserRequest,
                com.sensetime.beacon.app.user.v1.UserProto.EnableUserReply>(
                  this, METHODID_ENABLE_USER)))
          .addMethod(
            getDisableUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.user.v1.UserProto.DisableUserRequest,
                com.sensetime.beacon.app.user.v1.UserProto.DisableUserReply>(
                  this, METHODID_DISABLE_USER)))
          .addMethod(
            getDeleteUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.user.v1.UserProto.DeleteUserRequest,
                com.sensetime.beacon.app.user.v1.UserProto.DeleteUserReply>(
                  this, METHODID_DELETE_USER)))
          .addMethod(
            getUpdatePasswordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordRequest,
                com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordReply>(
                  this, METHODID_UPDATE_PASSWORD)))
          .addMethod(
            getPrepareResetPasswordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordRequest,
                com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordReply>(
                  this, METHODID_PREPARE_RESET_PASSWORD)))
          .addMethod(
            getVerifyResetPasswordByCaptchaMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaRequest,
                com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaReply>(
                  this, METHODID_VERIFY_RESET_PASSWORD_BY_CAPTCHA)))
          .addMethod(
            getIsCompletionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.user.v1.UserProto.IsCompletionRequest,
                com.sensetime.beacon.app.user.v1.UserProto.IsCompletionReply>(
                  this, METHODID_IS_COMPLETION)))
          .addMethod(
            getSendSMSMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.user.v1.UserProto.SendSMSRequest,
                com.sensetime.beacon.app.user.v1.UserProto.SendSMSReply>(
                  this, METHODID_SEND_SMS)))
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
     * 获取单个用户信息
     * 该接口返回的是已脱敏的用户信息
     * </pre>
     */
    public void getUser(com.sensetime.beacon.app.user.v1.UserProto.GetUserRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.GetUserReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取单个用户非脱敏信息
     * </pre>
     */
    public void getSensitiveUser(com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSensitiveUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取用户信息列表
     * 该接口返回的是已脱敏的用户信息
     * </pre>
     */
    public void listUsers(com.sensetime.beacon.app.user.v1.UserProto.ListUsersRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.ListUsersReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListUsersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 生成新的用户信息
     * </pre>
     */
    public void newUser(com.sensetime.beacon.app.user.v1.UserProto.NewUserRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.NewUserReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 修改用户信息
     * </pre>
     */
    public void updateUser(com.sensetime.beacon.app.user.v1.UserProto.UpdateUserRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.UpdateUserReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用用户账号
     * </pre>
     */
    public void enableUser(com.sensetime.beacon.app.user.v1.UserProto.EnableUserRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.EnableUserReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnableUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 停用用户账号
     * </pre>
     */
    public void disableUser(com.sensetime.beacon.app.user.v1.UserProto.DisableUserRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.DisableUserReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDisableUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除用户账号
     * </pre>
     */
    public void deleteUser(com.sensetime.beacon.app.user.v1.UserProto.DeleteUserRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.DeleteUserReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 修改密码
     * </pre>
     */
    public void updatePassword(com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdatePasswordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 重置密码-预处理
     * 如果返回的`capthca_pic`中有值，就表示需要进行图形验证码验证；如果为空，就表示不需要图形验证码验证。
     * </pre>
     */
    public void prepareResetPassword(com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPrepareResetPasswordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 重置密码-图形验证码
     * </pre>
     */
    public void verifyResetPasswordByCaptcha(com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getVerifyResetPasswordByCaptchaMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 检查用户信息是否完整（必填项都有值）
     * </pre>
     */
    public void isCompletion(com.sensetime.beacon.app.user.v1.UserProto.IsCompletionRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.IsCompletionReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getIsCompletionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 批量短信发送
     * </pre>
     */
    public void sendSMS(com.sensetime.beacon.app.user.v1.UserProto.SendSMSRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.SendSMSReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSendSMSMethod(), getCallOptions()), request, responseObserver);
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
     * 获取单个用户信息
     * 该接口返回的是已脱敏的用户信息
     * </pre>
     */
    public com.sensetime.beacon.app.user.v1.UserProto.GetUserReply getUser(com.sensetime.beacon.app.user.v1.UserProto.GetUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取单个用户非脱敏信息
     * </pre>
     */
    public com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserReply getSensitiveUser(com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSensitiveUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取用户信息列表
     * 该接口返回的是已脱敏的用户信息
     * </pre>
     */
    public com.sensetime.beacon.app.user.v1.UserProto.ListUsersReply listUsers(com.sensetime.beacon.app.user.v1.UserProto.ListUsersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListUsersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 生成新的用户信息
     * </pre>
     */
    public com.sensetime.beacon.app.user.v1.UserProto.NewUserReply newUser(com.sensetime.beacon.app.user.v1.UserProto.NewUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 修改用户信息
     * </pre>
     */
    public com.sensetime.beacon.app.user.v1.UserProto.UpdateUserReply updateUser(com.sensetime.beacon.app.user.v1.UserProto.UpdateUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用用户账号
     * </pre>
     */
    public com.sensetime.beacon.app.user.v1.UserProto.EnableUserReply enableUser(com.sensetime.beacon.app.user.v1.UserProto.EnableUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnableUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 停用用户账号
     * </pre>
     */
    public com.sensetime.beacon.app.user.v1.UserProto.DisableUserReply disableUser(com.sensetime.beacon.app.user.v1.UserProto.DisableUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDisableUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除用户账号
     * </pre>
     */
    public com.sensetime.beacon.app.user.v1.UserProto.DeleteUserReply deleteUser(com.sensetime.beacon.app.user.v1.UserProto.DeleteUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 修改密码
     * </pre>
     */
    public com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordReply updatePassword(com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdatePasswordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 重置密码-预处理
     * 如果返回的`capthca_pic`中有值，就表示需要进行图形验证码验证；如果为空，就表示不需要图形验证码验证。
     * </pre>
     */
    public com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordReply prepareResetPassword(com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPrepareResetPasswordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 重置密码-图形验证码
     * </pre>
     */
    public com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaReply verifyResetPasswordByCaptcha(com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getVerifyResetPasswordByCaptchaMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 检查用户信息是否完整（必填项都有值）
     * </pre>
     */
    public com.sensetime.beacon.app.user.v1.UserProto.IsCompletionReply isCompletion(com.sensetime.beacon.app.user.v1.UserProto.IsCompletionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getIsCompletionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 批量短信发送
     * </pre>
     */
    public com.sensetime.beacon.app.user.v1.UserProto.SendSMSReply sendSMS(com.sensetime.beacon.app.user.v1.UserProto.SendSMSRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendSMSMethod(), getCallOptions(), request);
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
     * 获取单个用户信息
     * 该接口返回的是已脱敏的用户信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.user.v1.UserProto.GetUserReply> getUser(
        com.sensetime.beacon.app.user.v1.UserProto.GetUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取单个用户非脱敏信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserReply> getSensitiveUser(
        com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSensitiveUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取用户信息列表
     * 该接口返回的是已脱敏的用户信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.user.v1.UserProto.ListUsersReply> listUsers(
        com.sensetime.beacon.app.user.v1.UserProto.ListUsersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListUsersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 生成新的用户信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.user.v1.UserProto.NewUserReply> newUser(
        com.sensetime.beacon.app.user.v1.UserProto.NewUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 修改用户信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.user.v1.UserProto.UpdateUserReply> updateUser(
        com.sensetime.beacon.app.user.v1.UserProto.UpdateUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用用户账号
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.user.v1.UserProto.EnableUserReply> enableUser(
        com.sensetime.beacon.app.user.v1.UserProto.EnableUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnableUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 停用用户账号
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.user.v1.UserProto.DisableUserReply> disableUser(
        com.sensetime.beacon.app.user.v1.UserProto.DisableUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDisableUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除用户账号
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.user.v1.UserProto.DeleteUserReply> deleteUser(
        com.sensetime.beacon.app.user.v1.UserProto.DeleteUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 修改密码
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordReply> updatePassword(
        com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdatePasswordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 重置密码-预处理
     * 如果返回的`capthca_pic`中有值，就表示需要进行图形验证码验证；如果为空，就表示不需要图形验证码验证。
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordReply> prepareResetPassword(
        com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPrepareResetPasswordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 重置密码-图形验证码
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaReply> verifyResetPasswordByCaptcha(
        com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getVerifyResetPasswordByCaptchaMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 检查用户信息是否完整（必填项都有值）
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.user.v1.UserProto.IsCompletionReply> isCompletion(
        com.sensetime.beacon.app.user.v1.UserProto.IsCompletionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getIsCompletionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 批量短信发送
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.user.v1.UserProto.SendSMSReply> sendSMS(
        com.sensetime.beacon.app.user.v1.UserProto.SendSMSRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSendSMSMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_USER = 0;
  private static final int METHODID_GET_SENSITIVE_USER = 1;
  private static final int METHODID_LIST_USERS = 2;
  private static final int METHODID_NEW_USER = 3;
  private static final int METHODID_UPDATE_USER = 4;
  private static final int METHODID_ENABLE_USER = 5;
  private static final int METHODID_DISABLE_USER = 6;
  private static final int METHODID_DELETE_USER = 7;
  private static final int METHODID_UPDATE_PASSWORD = 8;
  private static final int METHODID_PREPARE_RESET_PASSWORD = 9;
  private static final int METHODID_VERIFY_RESET_PASSWORD_BY_CAPTCHA = 10;
  private static final int METHODID_IS_COMPLETION = 11;
  private static final int METHODID_SEND_SMS = 12;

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
        case METHODID_GET_USER:
          serviceImpl.getUser((com.sensetime.beacon.app.user.v1.UserProto.GetUserRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.GetUserReply>) responseObserver);
          break;
        case METHODID_GET_SENSITIVE_USER:
          serviceImpl.getSensitiveUser((com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.GetSensitiveUserReply>) responseObserver);
          break;
        case METHODID_LIST_USERS:
          serviceImpl.listUsers((com.sensetime.beacon.app.user.v1.UserProto.ListUsersRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.ListUsersReply>) responseObserver);
          break;
        case METHODID_NEW_USER:
          serviceImpl.newUser((com.sensetime.beacon.app.user.v1.UserProto.NewUserRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.NewUserReply>) responseObserver);
          break;
        case METHODID_UPDATE_USER:
          serviceImpl.updateUser((com.sensetime.beacon.app.user.v1.UserProto.UpdateUserRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.UpdateUserReply>) responseObserver);
          break;
        case METHODID_ENABLE_USER:
          serviceImpl.enableUser((com.sensetime.beacon.app.user.v1.UserProto.EnableUserRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.EnableUserReply>) responseObserver);
          break;
        case METHODID_DISABLE_USER:
          serviceImpl.disableUser((com.sensetime.beacon.app.user.v1.UserProto.DisableUserRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.DisableUserReply>) responseObserver);
          break;
        case METHODID_DELETE_USER:
          serviceImpl.deleteUser((com.sensetime.beacon.app.user.v1.UserProto.DeleteUserRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.DeleteUserReply>) responseObserver);
          break;
        case METHODID_UPDATE_PASSWORD:
          serviceImpl.updatePassword((com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.UpdatePasswordReply>) responseObserver);
          break;
        case METHODID_PREPARE_RESET_PASSWORD:
          serviceImpl.prepareResetPassword((com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.PrepareResetPasswordReply>) responseObserver);
          break;
        case METHODID_VERIFY_RESET_PASSWORD_BY_CAPTCHA:
          serviceImpl.verifyResetPasswordByCaptcha((com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.VerifyResetPasswordByCaptchaReply>) responseObserver);
          break;
        case METHODID_IS_COMPLETION:
          serviceImpl.isCompletion((com.sensetime.beacon.app.user.v1.UserProto.IsCompletionRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.IsCompletionReply>) responseObserver);
          break;
        case METHODID_SEND_SMS:
          serviceImpl.sendSMS((com.sensetime.beacon.app.user.v1.UserProto.SendSMSRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.user.v1.UserProto.SendSMSReply>) responseObserver);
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
      return com.sensetime.beacon.app.user.v1.UserProto.getDescriptor();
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
              .addMethod(getGetUserMethod())
              .addMethod(getGetSensitiveUserMethod())
              .addMethod(getListUsersMethod())
              .addMethod(getNewUserMethod())
              .addMethod(getUpdateUserMethod())
              .addMethod(getEnableUserMethod())
              .addMethod(getDisableUserMethod())
              .addMethod(getDeleteUserMethod())
              .addMethod(getUpdatePasswordMethod())
              .addMethod(getPrepareResetPasswordMethod())
              .addMethod(getVerifyResetPasswordByCaptchaMethod())
              .addMethod(getIsCompletionMethod())
              .addMethod(getSendSMSMethod())
              .build();
        }
      }
    }
    return result;
  }
}
