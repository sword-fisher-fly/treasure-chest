package com.sensetime.iag.v2x.device.mec;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-device/mec.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MecServiceGrpc {

  private MecServiceGrpc() {}

  public static final String SERVICE_NAME = "com.sensetime.iag.v2x.device.mec.MecService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.NewMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.NewMecReply> getNewMecMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewMec",
      requestType = com.sensetime.iag.v2x.device.mec.MecProtos.NewMecRequest.class,
      responseType = com.sensetime.iag.v2x.device.mec.MecProtos.NewMecReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.NewMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.NewMecReply> getNewMecMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.NewMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.NewMecReply> getNewMecMethod;
    if ((getNewMecMethod = MecServiceGrpc.getNewMecMethod) == null) {
      synchronized (MecServiceGrpc.class) {
        if ((getNewMecMethod = MecServiceGrpc.getNewMecMethod) == null) {
          MecServiceGrpc.getNewMecMethod = getNewMecMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.mec.MecProtos.NewMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.NewMecReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewMec"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.NewMecRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.NewMecReply.getDefaultInstance()))
              .setSchemaDescriptor(new MecServiceMethodDescriptorSupplier("NewMec"))
              .build();
        }
      }
    }
    return getNewMecMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.GetMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.GetMecReply> getGetMecMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMec",
      requestType = com.sensetime.iag.v2x.device.mec.MecProtos.GetMecRequest.class,
      responseType = com.sensetime.iag.v2x.device.mec.MecProtos.GetMecReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.GetMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.GetMecReply> getGetMecMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.GetMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.GetMecReply> getGetMecMethod;
    if ((getGetMecMethod = MecServiceGrpc.getGetMecMethod) == null) {
      synchronized (MecServiceGrpc.class) {
        if ((getGetMecMethod = MecServiceGrpc.getGetMecMethod) == null) {
          MecServiceGrpc.getGetMecMethod = getGetMecMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.mec.MecProtos.GetMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.GetMecReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMec"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.GetMecRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.GetMecReply.getDefaultInstance()))
              .setSchemaDescriptor(new MecServiceMethodDescriptorSupplier("GetMec"))
              .build();
        }
      }
    }
    return getGetMecMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecReply> getUpdateMecMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateMec",
      requestType = com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecRequest.class,
      responseType = com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecReply> getUpdateMecMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecReply> getUpdateMecMethod;
    if ((getUpdateMecMethod = MecServiceGrpc.getUpdateMecMethod) == null) {
      synchronized (MecServiceGrpc.class) {
        if ((getUpdateMecMethod = MecServiceGrpc.getUpdateMecMethod) == null) {
          MecServiceGrpc.getUpdateMecMethod = getUpdateMecMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateMec"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecReply.getDefaultInstance()))
              .setSchemaDescriptor(new MecServiceMethodDescriptorSupplier("UpdateMec"))
              .build();
        }
      }
    }
    return getUpdateMecMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> getDeleteMecMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteMec",
      requestType = com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest.class,
      responseType = com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> getDeleteMecMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> getDeleteMecMethod;
    if ((getDeleteMecMethod = MecServiceGrpc.getDeleteMecMethod) == null) {
      synchronized (MecServiceGrpc.class) {
        if ((getDeleteMecMethod = MecServiceGrpc.getDeleteMecMethod) == null) {
          MecServiceGrpc.getDeleteMecMethod = getDeleteMecMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteMec"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply.getDefaultInstance()))
              .setSchemaDescriptor(new MecServiceMethodDescriptorSupplier("DeleteMec"))
              .build();
        }
      }
    }
    return getDeleteMecMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.ListMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.ListMecReply> getListMecsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListMecs",
      requestType = com.sensetime.iag.v2x.device.mec.MecProtos.ListMecRequest.class,
      responseType = com.sensetime.iag.v2x.device.mec.MecProtos.ListMecReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.ListMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.ListMecReply> getListMecsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.ListMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.ListMecReply> getListMecsMethod;
    if ((getListMecsMethod = MecServiceGrpc.getListMecsMethod) == null) {
      synchronized (MecServiceGrpc.class) {
        if ((getListMecsMethod = MecServiceGrpc.getListMecsMethod) == null) {
          MecServiceGrpc.getListMecsMethod = getListMecsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.mec.MecProtos.ListMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.ListMecReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListMecs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.ListMecRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.ListMecReply.getDefaultInstance()))
              .setSchemaDescriptor(new MecServiceMethodDescriptorSupplier("ListMecs"))
              .build();
        }
      }
    }
    return getListMecsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> getEnableMecsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnableMecs",
      requestType = com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest.class,
      responseType = com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> getEnableMecsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> getEnableMecsMethod;
    if ((getEnableMecsMethod = MecServiceGrpc.getEnableMecsMethod) == null) {
      synchronized (MecServiceGrpc.class) {
        if ((getEnableMecsMethod = MecServiceGrpc.getEnableMecsMethod) == null) {
          MecServiceGrpc.getEnableMecsMethod = getEnableMecsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnableMecs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply.getDefaultInstance()))
              .setSchemaDescriptor(new MecServiceMethodDescriptorSupplier("EnableMecs"))
              .build();
        }
      }
    }
    return getEnableMecsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> getDisableMecsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DisableMecs",
      requestType = com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest.class,
      responseType = com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> getDisableMecsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> getDisableMecsMethod;
    if ((getDisableMecsMethod = MecServiceGrpc.getDisableMecsMethod) == null) {
      synchronized (MecServiceGrpc.class) {
        if ((getDisableMecsMethod = MecServiceGrpc.getDisableMecsMethod) == null) {
          MecServiceGrpc.getDisableMecsMethod = getDisableMecsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DisableMecs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply.getDefaultInstance()))
              .setSchemaDescriptor(new MecServiceMethodDescriptorSupplier("DisableMecs"))
              .build();
        }
      }
    }
    return getDisableMecsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportMecsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ImportMecs",
      requestType = com.google.api.HttpBody.class,
      responseType = com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportMecsMethod() {
    io.grpc.MethodDescriptor<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportMecsMethod;
    if ((getImportMecsMethod = MecServiceGrpc.getImportMecsMethod) == null) {
      synchronized (MecServiceGrpc.class) {
        if ((getImportMecsMethod = MecServiceGrpc.getImportMecsMethod) == null) {
          MecServiceGrpc.getImportMecsMethod = getImportMecsMethod =
              io.grpc.MethodDescriptor.<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ImportMecs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.api.HttpBody.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.getDefaultInstance()))
              .setSchemaDescriptor(new MecServiceMethodDescriptorSupplier("ImportMecs"))
              .build();
        }
      }
    }
    return getImportMecsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.MecExportReply> getExportMecsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExportMecs",
      requestType = com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest.class,
      responseType = com.sensetime.iag.v2x.device.mec.MecProtos.MecExportReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.MecExportReply> getExportMecsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.MecExportReply> getExportMecsMethod;
    if ((getExportMecsMethod = MecServiceGrpc.getExportMecsMethod) == null) {
      synchronized (MecServiceGrpc.class) {
        if ((getExportMecsMethod = MecServiceGrpc.getExportMecsMethod) == null) {
          MecServiceGrpc.getExportMecsMethod = getExportMecsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest, com.sensetime.iag.v2x.device.mec.MecProtos.MecExportReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExportMecs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.MecExportReply.getDefaultInstance()))
              .setSchemaDescriptor(new MecServiceMethodDescriptorSupplier("ExportMecs"))
              .build();
        }
      }
    }
    return getExportMecsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapReply> getUploadMapMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UploadMap",
      requestType = com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapRequest.class,
      responseType = com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapReply> getUploadMapMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapRequest, com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapReply> getUploadMapMethod;
    if ((getUploadMapMethod = MecServiceGrpc.getUploadMapMethod) == null) {
      synchronized (MecServiceGrpc.class) {
        if ((getUploadMapMethod = MecServiceGrpc.getUploadMapMethod) == null) {
          MecServiceGrpc.getUploadMapMethod = getUploadMapMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapRequest, com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UploadMap"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapReply.getDefaultInstance()))
              .setSchemaDescriptor(new MecServiceMethodDescriptorSupplier("UploadMap"))
              .build();
        }
      }
    }
    return getUploadMapMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathReply> getGetMapPathMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMapPath",
      requestType = com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathRequest.class,
      responseType = com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathRequest,
      com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathReply> getGetMapPathMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathRequest, com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathReply> getGetMapPathMethod;
    if ((getGetMapPathMethod = MecServiceGrpc.getGetMapPathMethod) == null) {
      synchronized (MecServiceGrpc.class) {
        if ((getGetMapPathMethod = MecServiceGrpc.getGetMapPathMethod) == null) {
          MecServiceGrpc.getGetMapPathMethod = getGetMapPathMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathRequest, com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMapPath"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathReply.getDefaultInstance()))
              .setSchemaDescriptor(new MecServiceMethodDescriptorSupplier("GetMapPath"))
              .build();
        }
      }
    }
    return getGetMapPathMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MecServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MecServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MecServiceStub>() {
        @java.lang.Override
        public MecServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MecServiceStub(channel, callOptions);
        }
      };
    return MecServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MecServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MecServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MecServiceBlockingStub>() {
        @java.lang.Override
        public MecServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MecServiceBlockingStub(channel, callOptions);
        }
      };
    return MecServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MecServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MecServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MecServiceFutureStub>() {
        @java.lang.Override
        public MecServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MecServiceFutureStub(channel, callOptions);
        }
      };
    return MecServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MecServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建MEC信息
     * </pre>
     */
    public void newMec(com.sensetime.iag.v2x.device.mec.MecProtos.NewMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.NewMecReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewMecMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取MEC信息
     * </pre>
     */
    public void getMec(com.sensetime.iag.v2x.device.mec.MecProtos.GetMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.GetMecReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMecMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新MEC信息
     * </pre>
     */
    public void updateMec(com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMecMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除MEC信息
     * </pre>
     */
    public void deleteMec(com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMecMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取MEC设备列表
     * </pre>
     */
    public void listMecs(com.sensetime.iag.v2x.device.mec.MecProtos.ListMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.ListMecReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMecsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用MEC设备
     * </pre>
     */
    public void enableMecs(com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnableMecsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 停用MEC设备
     * </pre>
     */
    public void disableMecs(com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDisableMecsMethod(), responseObserver);
    }

    /**
     * <pre>
     * MEC设备导入
     * </pre>
     */
    public void importMecs(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getImportMecsMethod(), responseObserver);
    }

    /**
     * <pre>
     * MEC设备导出
     * </pre>
     */
    public void exportMecs(com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.MecExportReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExportMecsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 上传高精地图
     * </pre>
     */
    public void uploadMap(com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUploadMapMethod(), responseObserver);
    }

    /**
     */
    public void getMapPath(com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMapPathMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getNewMecMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.mec.MecProtos.NewMecRequest,
                com.sensetime.iag.v2x.device.mec.MecProtos.NewMecReply>(
                  this, METHODID_NEW_MEC)))
          .addMethod(
            getGetMecMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.mec.MecProtos.GetMecRequest,
                com.sensetime.iag.v2x.device.mec.MecProtos.GetMecReply>(
                  this, METHODID_GET_MEC)))
          .addMethod(
            getUpdateMecMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecRequest,
                com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecReply>(
                  this, METHODID_UPDATE_MEC)))
          .addMethod(
            getDeleteMecMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest,
                com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply>(
                  this, METHODID_DELETE_MEC)))
          .addMethod(
            getListMecsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.mec.MecProtos.ListMecRequest,
                com.sensetime.iag.v2x.device.mec.MecProtos.ListMecReply>(
                  this, METHODID_LIST_MECS)))
          .addMethod(
            getEnableMecsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest,
                com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply>(
                  this, METHODID_ENABLE_MECS)))
          .addMethod(
            getDisableMecsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest,
                com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply>(
                  this, METHODID_DISABLE_MECS)))
          .addMethod(
            getImportMecsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.api.HttpBody,
                com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>(
                  this, METHODID_IMPORT_MECS)))
          .addMethod(
            getExportMecsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest,
                com.sensetime.iag.v2x.device.mec.MecProtos.MecExportReply>(
                  this, METHODID_EXPORT_MECS)))
          .addMethod(
            getUploadMapMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapRequest,
                com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapReply>(
                  this, METHODID_UPLOAD_MAP)))
          .addMethod(
            getGetMapPathMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathRequest,
                com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathReply>(
                  this, METHODID_GET_MAP_PATH)))
          .build();
    }
  }

  /**
   */
  public static final class MecServiceStub extends io.grpc.stub.AbstractAsyncStub<MecServiceStub> {
    private MecServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MecServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MecServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建MEC信息
     * </pre>
     */
    public void newMec(com.sensetime.iag.v2x.device.mec.MecProtos.NewMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.NewMecReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewMecMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取MEC信息
     * </pre>
     */
    public void getMec(com.sensetime.iag.v2x.device.mec.MecProtos.GetMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.GetMecReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMecMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新MEC信息
     * </pre>
     */
    public void updateMec(com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMecMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除MEC信息
     * </pre>
     */
    public void deleteMec(com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMecMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取MEC设备列表
     * </pre>
     */
    public void listMecs(com.sensetime.iag.v2x.device.mec.MecProtos.ListMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.ListMecReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMecsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用MEC设备
     * </pre>
     */
    public void enableMecs(com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnableMecsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 停用MEC设备
     * </pre>
     */
    public void disableMecs(com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDisableMecsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * MEC设备导入
     * </pre>
     */
    public void importMecs(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getImportMecsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * MEC设备导出
     * </pre>
     */
    public void exportMecs(com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.MecExportReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExportMecsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 上传高精地图
     * </pre>
     */
    public void uploadMap(com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUploadMapMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getMapPath(com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMapPathMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MecServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MecServiceBlockingStub> {
    private MecServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MecServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MecServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建MEC信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.mec.MecProtos.NewMecReply newMec(com.sensetime.iag.v2x.device.mec.MecProtos.NewMecRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewMecMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取MEC信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.mec.MecProtos.GetMecReply getMec(com.sensetime.iag.v2x.device.mec.MecProtos.GetMecRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMecMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新MEC信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecReply updateMec(com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMecMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除MEC信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply deleteMec(com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMecMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取MEC设备列表
     * </pre>
     */
    public com.sensetime.iag.v2x.device.mec.MecProtos.ListMecReply listMecs(com.sensetime.iag.v2x.device.mec.MecProtos.ListMecRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMecsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用MEC设备
     * </pre>
     */
    public com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply enableMecs(com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnableMecsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 停用MEC设备
     * </pre>
     */
    public com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply disableMecs(com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDisableMecsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * MEC设备导入
     * </pre>
     */
    public com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo importMecs(com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getImportMecsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * MEC设备导出
     * </pre>
     */
    public com.sensetime.iag.v2x.device.mec.MecProtos.MecExportReply exportMecs(com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExportMecsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 上传高精地图
     * </pre>
     */
    public com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapReply uploadMap(com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUploadMapMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathReply getMapPath(com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMapPathMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MecServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MecServiceFutureStub> {
    private MecServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MecServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MecServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建MEC信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.mec.MecProtos.NewMecReply> newMec(
        com.sensetime.iag.v2x.device.mec.MecProtos.NewMecRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewMecMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取MEC信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.mec.MecProtos.GetMecReply> getMec(
        com.sensetime.iag.v2x.device.mec.MecProtos.GetMecRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMecMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新MEC信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecReply> updateMec(
        com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMecMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除MEC信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> deleteMec(
        com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMecMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取MEC设备列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.mec.MecProtos.ListMecReply> listMecs(
        com.sensetime.iag.v2x.device.mec.MecProtos.ListMecRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMecsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用MEC设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> enableMecs(
        com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnableMecsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 停用MEC设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply> disableMecs(
        com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDisableMecsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * MEC设备导入
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> importMecs(
        com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getImportMecsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * MEC设备导出
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.mec.MecProtos.MecExportReply> exportMecs(
        com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExportMecsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 上传高精地图
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapReply> uploadMap(
        com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUploadMapMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathReply> getMapPath(
        com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMapPathMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_NEW_MEC = 0;
  private static final int METHODID_GET_MEC = 1;
  private static final int METHODID_UPDATE_MEC = 2;
  private static final int METHODID_DELETE_MEC = 3;
  private static final int METHODID_LIST_MECS = 4;
  private static final int METHODID_ENABLE_MECS = 5;
  private static final int METHODID_DISABLE_MECS = 6;
  private static final int METHODID_IMPORT_MECS = 7;
  private static final int METHODID_EXPORT_MECS = 8;
  private static final int METHODID_UPLOAD_MAP = 9;
  private static final int METHODID_GET_MAP_PATH = 10;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MecServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MecServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_NEW_MEC:
          serviceImpl.newMec((com.sensetime.iag.v2x.device.mec.MecProtos.NewMecRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.NewMecReply>) responseObserver);
          break;
        case METHODID_GET_MEC:
          serviceImpl.getMec((com.sensetime.iag.v2x.device.mec.MecProtos.GetMecRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.GetMecReply>) responseObserver);
          break;
        case METHODID_UPDATE_MEC:
          serviceImpl.updateMec((com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.UpdateMecReply>) responseObserver);
          break;
        case METHODID_DELETE_MEC:
          serviceImpl.deleteMec((com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply>) responseObserver);
          break;
        case METHODID_LIST_MECS:
          serviceImpl.listMecs((com.sensetime.iag.v2x.device.mec.MecProtos.ListMecRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.ListMecReply>) responseObserver);
          break;
        case METHODID_ENABLE_MECS:
          serviceImpl.enableMecs((com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply>) responseObserver);
          break;
        case METHODID_DISABLE_MECS:
          serviceImpl.disableMecs((com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecReply>) responseObserver);
          break;
        case METHODID_IMPORT_MECS:
          serviceImpl.importMecs((com.google.api.HttpBody) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>) responseObserver);
          break;
        case METHODID_EXPORT_MECS:
          serviceImpl.exportMecs((com.sensetime.iag.v2x.device.mec.MecProtos.OperationMecRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.MecExportReply>) responseObserver);
          break;
        case METHODID_UPLOAD_MAP:
          serviceImpl.uploadMap((com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.UploadMapReply>) responseObserver);
          break;
        case METHODID_GET_MAP_PATH:
          serviceImpl.getMapPath((com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.mec.MecProtos.GetMapPathReply>) responseObserver);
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

  private static abstract class MecServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MecServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.device.mec.MecProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MecService");
    }
  }

  private static final class MecServiceFileDescriptorSupplier
      extends MecServiceBaseDescriptorSupplier {
    MecServiceFileDescriptorSupplier() {}
  }

  private static final class MecServiceMethodDescriptorSupplier
      extends MecServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MecServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MecServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MecServiceFileDescriptorSupplier())
              .addMethod(getNewMecMethod())
              .addMethod(getGetMecMethod())
              .addMethod(getUpdateMecMethod())
              .addMethod(getDeleteMecMethod())
              .addMethod(getListMecsMethod())
              .addMethod(getEnableMecsMethod())
              .addMethod(getDisableMecsMethod())
              .addMethod(getImportMecsMethod())
              .addMethod(getExportMecsMethod())
              .addMethod(getUploadMapMethod())
              .addMethod(getGetMapPathMethod())
              .build();
        }
      }
    }
    return result;
  }
}
