package com.sensetime.iag.v2x.device.rsu;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-device/rsu.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class RsuServiceGrpc {

  private RsuServiceGrpc() {}

  public static final String SERVICE_NAME = "com.sensetime.iag.v2x.device.rsu.RsuService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuReply> getNewRsuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewRsu",
      requestType = com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuRequest.class,
      responseType = com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuReply> getNewRsuMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuReply> getNewRsuMethod;
    if ((getNewRsuMethod = RsuServiceGrpc.getNewRsuMethod) == null) {
      synchronized (RsuServiceGrpc.class) {
        if ((getNewRsuMethod = RsuServiceGrpc.getNewRsuMethod) == null) {
          RsuServiceGrpc.getNewRsuMethod = getNewRsuMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewRsu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuReply.getDefaultInstance()))
              .setSchemaDescriptor(new RsuServiceMethodDescriptorSupplier("NewRsu"))
              .build();
        }
      }
    }
    return getNewRsuMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuReply> getGetRsuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRsu",
      requestType = com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuRequest.class,
      responseType = com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuReply> getGetRsuMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuReply> getGetRsuMethod;
    if ((getGetRsuMethod = RsuServiceGrpc.getGetRsuMethod) == null) {
      synchronized (RsuServiceGrpc.class) {
        if ((getGetRsuMethod = RsuServiceGrpc.getGetRsuMethod) == null) {
          RsuServiceGrpc.getGetRsuMethod = getGetRsuMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRsu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuReply.getDefaultInstance()))
              .setSchemaDescriptor(new RsuServiceMethodDescriptorSupplier("GetRsu"))
              .build();
        }
      }
    }
    return getGetRsuMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuReply> getUpdateRsuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateRsu",
      requestType = com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuRequest.class,
      responseType = com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuReply> getUpdateRsuMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuReply> getUpdateRsuMethod;
    if ((getUpdateRsuMethod = RsuServiceGrpc.getUpdateRsuMethod) == null) {
      synchronized (RsuServiceGrpc.class) {
        if ((getUpdateRsuMethod = RsuServiceGrpc.getUpdateRsuMethod) == null) {
          RsuServiceGrpc.getUpdateRsuMethod = getUpdateRsuMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateRsu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuReply.getDefaultInstance()))
              .setSchemaDescriptor(new RsuServiceMethodDescriptorSupplier("UpdateRsu"))
              .build();
        }
      }
    }
    return getUpdateRsuMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> getDeleteRsuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteRsu",
      requestType = com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest.class,
      responseType = com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> getDeleteRsuMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> getDeleteRsuMethod;
    if ((getDeleteRsuMethod = RsuServiceGrpc.getDeleteRsuMethod) == null) {
      synchronized (RsuServiceGrpc.class) {
        if ((getDeleteRsuMethod = RsuServiceGrpc.getDeleteRsuMethod) == null) {
          RsuServiceGrpc.getDeleteRsuMethod = getDeleteRsuMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteRsu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply.getDefaultInstance()))
              .setSchemaDescriptor(new RsuServiceMethodDescriptorSupplier("DeleteRsu"))
              .build();
        }
      }
    }
    return getDeleteRsuMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuReply> getListRsuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRsu",
      requestType = com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuRequest.class,
      responseType = com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuReply> getListRsuMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuReply> getListRsuMethod;
    if ((getListRsuMethod = RsuServiceGrpc.getListRsuMethod) == null) {
      synchronized (RsuServiceGrpc.class) {
        if ((getListRsuMethod = RsuServiceGrpc.getListRsuMethod) == null) {
          RsuServiceGrpc.getListRsuMethod = getListRsuMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRsu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuReply.getDefaultInstance()))
              .setSchemaDescriptor(new RsuServiceMethodDescriptorSupplier("ListRsu"))
              .build();
        }
      }
    }
    return getListRsuMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> getEnableRsuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnableRsu",
      requestType = com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest.class,
      responseType = com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> getEnableRsuMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> getEnableRsuMethod;
    if ((getEnableRsuMethod = RsuServiceGrpc.getEnableRsuMethod) == null) {
      synchronized (RsuServiceGrpc.class) {
        if ((getEnableRsuMethod = RsuServiceGrpc.getEnableRsuMethod) == null) {
          RsuServiceGrpc.getEnableRsuMethod = getEnableRsuMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnableRsu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply.getDefaultInstance()))
              .setSchemaDescriptor(new RsuServiceMethodDescriptorSupplier("EnableRsu"))
              .build();
        }
      }
    }
    return getEnableRsuMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> getDisableRsuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DisableRsu",
      requestType = com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest.class,
      responseType = com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> getDisableRsuMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> getDisableRsuMethod;
    if ((getDisableRsuMethod = RsuServiceGrpc.getDisableRsuMethod) == null) {
      synchronized (RsuServiceGrpc.class) {
        if ((getDisableRsuMethod = RsuServiceGrpc.getDisableRsuMethod) == null) {
          RsuServiceGrpc.getDisableRsuMethod = getDisableRsuMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DisableRsu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply.getDefaultInstance()))
              .setSchemaDescriptor(new RsuServiceMethodDescriptorSupplier("DisableRsu"))
              .build();
        }
      }
    }
    return getDisableRsuMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportRsusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ImportRsus",
      requestType = com.google.api.HttpBody.class,
      responseType = com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportRsusMethod() {
    io.grpc.MethodDescriptor<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportRsusMethod;
    if ((getImportRsusMethod = RsuServiceGrpc.getImportRsusMethod) == null) {
      synchronized (RsuServiceGrpc.class) {
        if ((getImportRsusMethod = RsuServiceGrpc.getImportRsusMethod) == null) {
          RsuServiceGrpc.getImportRsusMethod = getImportRsusMethod =
              io.grpc.MethodDescriptor.<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ImportRsus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.api.HttpBody.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.getDefaultInstance()))
              .setSchemaDescriptor(new RsuServiceMethodDescriptorSupplier("ImportRsus"))
              .build();
        }
      }
    }
    return getImportRsusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuExportReply> getExportRsusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExportRsus",
      requestType = com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest.class,
      responseType = com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuExportReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuExportReply> getExportRsusMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuExportReply> getExportRsusMethod;
    if ((getExportRsusMethod = RsuServiceGrpc.getExportRsusMethod) == null) {
      synchronized (RsuServiceGrpc.class) {
        if ((getExportRsusMethod = RsuServiceGrpc.getExportRsusMethod) == null) {
          RsuServiceGrpc.getExportRsusMethod = getExportRsusMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuExportReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExportRsus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuExportReply.getDefaultInstance()))
              .setSchemaDescriptor(new RsuServiceMethodDescriptorSupplier("ExportRsus"))
              .build();
        }
      }
    }
    return getExportRsusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.DownloadCertRequest,
      com.google.api.HttpBody> getDownloadCertMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DownloadCert",
      requestType = com.sensetime.iag.v2x.device.rsu.RsuProtos.DownloadCertRequest.class,
      responseType = com.google.api.HttpBody.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.DownloadCertRequest,
      com.google.api.HttpBody> getDownloadCertMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.DownloadCertRequest, com.google.api.HttpBody> getDownloadCertMethod;
    if ((getDownloadCertMethod = RsuServiceGrpc.getDownloadCertMethod) == null) {
      synchronized (RsuServiceGrpc.class) {
        if ((getDownloadCertMethod = RsuServiceGrpc.getDownloadCertMethod) == null) {
          RsuServiceGrpc.getDownloadCertMethod = getDownloadCertMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.rsu.RsuProtos.DownloadCertRequest, com.google.api.HttpBody>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DownloadCert"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.DownloadCertRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.api.HttpBody.getDefaultInstance()))
              .setSchemaDescriptor(new RsuServiceMethodDescriptorSupplier("DownloadCert"))
              .build();
        }
      }
    }
    return getDownloadCertMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.RevokeCertRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.CertRevokeReply> getRevokeCertMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RevokeCert",
      requestType = com.sensetime.iag.v2x.device.rsu.RsuProtos.RevokeCertRequest.class,
      responseType = com.sensetime.iag.v2x.device.rsu.RsuProtos.CertRevokeReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.RevokeCertRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.CertRevokeReply> getRevokeCertMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.RevokeCertRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.CertRevokeReply> getRevokeCertMethod;
    if ((getRevokeCertMethod = RsuServiceGrpc.getRevokeCertMethod) == null) {
      synchronized (RsuServiceGrpc.class) {
        if ((getRevokeCertMethod = RsuServiceGrpc.getRevokeCertMethod) == null) {
          RsuServiceGrpc.getRevokeCertMethod = getRevokeCertMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.rsu.RsuProtos.RevokeCertRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.CertRevokeReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RevokeCert"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.RevokeCertRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.CertRevokeReply.getDefaultInstance()))
              .setSchemaDescriptor(new RsuServiceMethodDescriptorSupplier("RevokeCert"))
              .build();
        }
      }
    }
    return getRevokeCertMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoReply> getSearchRsuByGeoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SearchRsuByGeo",
      requestType = com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoRequest.class,
      responseType = com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoRequest,
      com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoReply> getSearchRsuByGeoMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoReply> getSearchRsuByGeoMethod;
    if ((getSearchRsuByGeoMethod = RsuServiceGrpc.getSearchRsuByGeoMethod) == null) {
      synchronized (RsuServiceGrpc.class) {
        if ((getSearchRsuByGeoMethod = RsuServiceGrpc.getSearchRsuByGeoMethod) == null) {
          RsuServiceGrpc.getSearchRsuByGeoMethod = getSearchRsuByGeoMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoRequest, com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SearchRsuByGeo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoReply.getDefaultInstance()))
              .setSchemaDescriptor(new RsuServiceMethodDescriptorSupplier("SearchRsuByGeo"))
              .build();
        }
      }
    }
    return getSearchRsuByGeoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RsuServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RsuServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RsuServiceStub>() {
        @java.lang.Override
        public RsuServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RsuServiceStub(channel, callOptions);
        }
      };
    return RsuServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RsuServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RsuServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RsuServiceBlockingStub>() {
        @java.lang.Override
        public RsuServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RsuServiceBlockingStub(channel, callOptions);
        }
      };
    return RsuServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RsuServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RsuServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RsuServiceFutureStub>() {
        @java.lang.Override
        public RsuServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RsuServiceFutureStub(channel, callOptions);
        }
      };
    return RsuServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class RsuServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建RSU信息
     * </pre>
     */
    public void newRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewRsuMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取RSU信息
     * </pre>
     */
    public void getRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRsuMethod(), responseObserver);
    }

    /**
     * <pre>
     * 编辑RSU信息
     * </pre>
     */
    public void updateRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateRsuMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除RSU信息
     * </pre>
     */
    public void deleteRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteRsuMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取RSU设备列表
     * </pre>
     */
    public void listRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRsuMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用RSU设备
     * </pre>
     */
    public void enableRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnableRsuMethod(), responseObserver);
    }

    /**
     * <pre>
     * 停用RSU设备
     * </pre>
     */
    public void disableRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDisableRsuMethod(), responseObserver);
    }

    /**
     * <pre>
     * 导入rsu设备
     * </pre>
     */
    public void importRsus(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getImportRsusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 导出rsu设备
     * </pre>
     */
    public void exportRsus(com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuExportReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExportRsusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 生成证书
     * </pre>
     */
    public void downloadCert(com.sensetime.iag.v2x.device.rsu.RsuProtos.DownloadCertRequest request,
        io.grpc.stub.StreamObserver<com.google.api.HttpBody> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDownloadCertMethod(), responseObserver);
    }

    /**
     * <pre>
     * 撤销证书
     * </pre>
     */
    public void revokeCert(com.sensetime.iag.v2x.device.rsu.RsuProtos.RevokeCertRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.CertRevokeReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRevokeCertMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据地理位置信息查询rsu设备
     * </pre>
     */
    public void searchRsuByGeo(com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSearchRsuByGeoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getNewRsuMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuRequest,
                com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuReply>(
                  this, METHODID_NEW_RSU)))
          .addMethod(
            getGetRsuMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuRequest,
                com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuReply>(
                  this, METHODID_GET_RSU)))
          .addMethod(
            getUpdateRsuMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuRequest,
                com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuReply>(
                  this, METHODID_UPDATE_RSU)))
          .addMethod(
            getDeleteRsuMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest,
                com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply>(
                  this, METHODID_DELETE_RSU)))
          .addMethod(
            getListRsuMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuRequest,
                com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuReply>(
                  this, METHODID_LIST_RSU)))
          .addMethod(
            getEnableRsuMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest,
                com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply>(
                  this, METHODID_ENABLE_RSU)))
          .addMethod(
            getDisableRsuMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest,
                com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply>(
                  this, METHODID_DISABLE_RSU)))
          .addMethod(
            getImportRsusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.api.HttpBody,
                com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>(
                  this, METHODID_IMPORT_RSUS)))
          .addMethod(
            getExportRsusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest,
                com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuExportReply>(
                  this, METHODID_EXPORT_RSUS)))
          .addMethod(
            getDownloadCertMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.rsu.RsuProtos.DownloadCertRequest,
                com.google.api.HttpBody>(
                  this, METHODID_DOWNLOAD_CERT)))
          .addMethod(
            getRevokeCertMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.rsu.RsuProtos.RevokeCertRequest,
                com.sensetime.iag.v2x.device.rsu.RsuProtos.CertRevokeReply>(
                  this, METHODID_REVOKE_CERT)))
          .addMethod(
            getSearchRsuByGeoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoRequest,
                com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoReply>(
                  this, METHODID_SEARCH_RSU_BY_GEO)))
          .build();
    }
  }

  /**
   */
  public static final class RsuServiceStub extends io.grpc.stub.AbstractAsyncStub<RsuServiceStub> {
    private RsuServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RsuServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RsuServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建RSU信息
     * </pre>
     */
    public void newRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewRsuMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取RSU信息
     * </pre>
     */
    public void getRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRsuMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 编辑RSU信息
     * </pre>
     */
    public void updateRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateRsuMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除RSU信息
     * </pre>
     */
    public void deleteRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteRsuMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取RSU设备列表
     * </pre>
     */
    public void listRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRsuMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用RSU设备
     * </pre>
     */
    public void enableRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnableRsuMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 停用RSU设备
     * </pre>
     */
    public void disableRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDisableRsuMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 导入rsu设备
     * </pre>
     */
    public void importRsus(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getImportRsusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 导出rsu设备
     * </pre>
     */
    public void exportRsus(com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuExportReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExportRsusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 生成证书
     * </pre>
     */
    public void downloadCert(com.sensetime.iag.v2x.device.rsu.RsuProtos.DownloadCertRequest request,
        io.grpc.stub.StreamObserver<com.google.api.HttpBody> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDownloadCertMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 撤销证书
     * </pre>
     */
    public void revokeCert(com.sensetime.iag.v2x.device.rsu.RsuProtos.RevokeCertRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.CertRevokeReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRevokeCertMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据地理位置信息查询rsu设备
     * </pre>
     */
    public void searchRsuByGeo(com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSearchRsuByGeoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class RsuServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<RsuServiceBlockingStub> {
    private RsuServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RsuServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RsuServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建RSU信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuReply newRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewRsuMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取RSU信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuReply getRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRsuMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 编辑RSU信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuReply updateRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateRsuMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除RSU信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply deleteRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteRsuMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取RSU设备列表
     * </pre>
     */
    public com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuReply listRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRsuMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用RSU设备
     * </pre>
     */
    public com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply enableRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnableRsuMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 停用RSU设备
     * </pre>
     */
    public com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply disableRsu(com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDisableRsuMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 导入rsu设备
     * </pre>
     */
    public com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo importRsus(com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getImportRsusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 导出rsu设备
     * </pre>
     */
    public com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuExportReply exportRsus(com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExportRsusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 生成证书
     * </pre>
     */
    public com.google.api.HttpBody downloadCert(com.sensetime.iag.v2x.device.rsu.RsuProtos.DownloadCertRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDownloadCertMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 撤销证书
     * </pre>
     */
    public com.sensetime.iag.v2x.device.rsu.RsuProtos.CertRevokeReply revokeCert(com.sensetime.iag.v2x.device.rsu.RsuProtos.RevokeCertRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRevokeCertMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据地理位置信息查询rsu设备
     * </pre>
     */
    public com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoReply searchRsuByGeo(com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSearchRsuByGeoMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class RsuServiceFutureStub extends io.grpc.stub.AbstractFutureStub<RsuServiceFutureStub> {
    private RsuServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RsuServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RsuServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建RSU信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuReply> newRsu(
        com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewRsuMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取RSU信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuReply> getRsu(
        com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRsuMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 编辑RSU信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuReply> updateRsu(
        com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateRsuMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除RSU信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> deleteRsu(
        com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteRsuMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取RSU设备列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuReply> listRsu(
        com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRsuMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用RSU设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> enableRsu(
        com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnableRsuMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 停用RSU设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply> disableRsu(
        com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDisableRsuMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 导入rsu设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> importRsus(
        com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getImportRsusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 导出rsu设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuExportReply> exportRsus(
        com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExportRsusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 生成证书
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.api.HttpBody> downloadCert(
        com.sensetime.iag.v2x.device.rsu.RsuProtos.DownloadCertRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDownloadCertMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 撤销证书
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.rsu.RsuProtos.CertRevokeReply> revokeCert(
        com.sensetime.iag.v2x.device.rsu.RsuProtos.RevokeCertRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRevokeCertMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据地理位置信息查询rsu设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoReply> searchRsuByGeo(
        com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSearchRsuByGeoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_NEW_RSU = 0;
  private static final int METHODID_GET_RSU = 1;
  private static final int METHODID_UPDATE_RSU = 2;
  private static final int METHODID_DELETE_RSU = 3;
  private static final int METHODID_LIST_RSU = 4;
  private static final int METHODID_ENABLE_RSU = 5;
  private static final int METHODID_DISABLE_RSU = 6;
  private static final int METHODID_IMPORT_RSUS = 7;
  private static final int METHODID_EXPORT_RSUS = 8;
  private static final int METHODID_DOWNLOAD_CERT = 9;
  private static final int METHODID_REVOKE_CERT = 10;
  private static final int METHODID_SEARCH_RSU_BY_GEO = 11;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final RsuServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(RsuServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_NEW_RSU:
          serviceImpl.newRsu((com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.NewRsuReply>) responseObserver);
          break;
        case METHODID_GET_RSU:
          serviceImpl.getRsu((com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.GetRsuReply>) responseObserver);
          break;
        case METHODID_UPDATE_RSU:
          serviceImpl.updateRsu((com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.UpdateRsuReply>) responseObserver);
          break;
        case METHODID_DELETE_RSU:
          serviceImpl.deleteRsu((com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply>) responseObserver);
          break;
        case METHODID_LIST_RSU:
          serviceImpl.listRsu((com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.ListRsuReply>) responseObserver);
          break;
        case METHODID_ENABLE_RSU:
          serviceImpl.enableRsu((com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply>) responseObserver);
          break;
        case METHODID_DISABLE_RSU:
          serviceImpl.disableRsu((com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuReply>) responseObserver);
          break;
        case METHODID_IMPORT_RSUS:
          serviceImpl.importRsus((com.google.api.HttpBody) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>) responseObserver);
          break;
        case METHODID_EXPORT_RSUS:
          serviceImpl.exportRsus((com.sensetime.iag.v2x.device.rsu.RsuProtos.OperationRsuRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuExportReply>) responseObserver);
          break;
        case METHODID_DOWNLOAD_CERT:
          serviceImpl.downloadCert((com.sensetime.iag.v2x.device.rsu.RsuProtos.DownloadCertRequest) request,
              (io.grpc.stub.StreamObserver<com.google.api.HttpBody>) responseObserver);
          break;
        case METHODID_REVOKE_CERT:
          serviceImpl.revokeCert((com.sensetime.iag.v2x.device.rsu.RsuProtos.RevokeCertRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.CertRevokeReply>) responseObserver);
          break;
        case METHODID_SEARCH_RSU_BY_GEO:
          serviceImpl.searchRsuByGeo((com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.rsu.RsuProtos.RsuGeoReply>) responseObserver);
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

  private static abstract class RsuServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RsuServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.device.rsu.RsuProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RsuService");
    }
  }

  private static final class RsuServiceFileDescriptorSupplier
      extends RsuServiceBaseDescriptorSupplier {
    RsuServiceFileDescriptorSupplier() {}
  }

  private static final class RsuServiceMethodDescriptorSupplier
      extends RsuServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    RsuServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (RsuServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RsuServiceFileDescriptorSupplier())
              .addMethod(getNewRsuMethod())
              .addMethod(getGetRsuMethod())
              .addMethod(getUpdateRsuMethod())
              .addMethod(getDeleteRsuMethod())
              .addMethod(getListRsuMethod())
              .addMethod(getEnableRsuMethod())
              .addMethod(getDisableRsuMethod())
              .addMethod(getImportRsusMethod())
              .addMethod(getExportRsusMethod())
              .addMethod(getDownloadCertMethod())
              .addMethod(getRevokeCertMethod())
              .addMethod(getSearchRsuByGeoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
