package com.sensetime.iag.v2x.mec;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: mec-ingress/mec.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MECIngressGrpc {

  private MECIngressGrpc() {}

  public static final String SERVICE_NAME = "sensetime.beacon.app.mec.v1.MECIngress";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.ListMECsRequest,
      com.sensetime.iag.v2x.mec.MecProtos.ListMECsReply> getListMECsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListMECs",
      requestType = com.sensetime.iag.v2x.mec.MecProtos.ListMECsRequest.class,
      responseType = com.sensetime.iag.v2x.mec.MecProtos.ListMECsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.ListMECsRequest,
      com.sensetime.iag.v2x.mec.MecProtos.ListMECsReply> getListMECsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.ListMECsRequest, com.sensetime.iag.v2x.mec.MecProtos.ListMECsReply> getListMECsMethod;
    if ((getListMECsMethod = MECIngressGrpc.getListMECsMethod) == null) {
      synchronized (MECIngressGrpc.class) {
        if ((getListMECsMethod = MECIngressGrpc.getListMECsMethod) == null) {
          MECIngressGrpc.getListMECsMethod = getListMECsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.mec.MecProtos.ListMECsRequest, com.sensetime.iag.v2x.mec.MecProtos.ListMECsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListMECs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.ListMECsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.ListMECsReply.getDefaultInstance()))
              .setSchemaDescriptor(new MECIngressMethodDescriptorSupplier("ListMECs"))
              .build();
        }
      }
    }
    return getListMECsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.GetMECRequest,
      com.sensetime.iag.v2x.mec.MecProtos.GetMECReply> getGetMECMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMEC",
      requestType = com.sensetime.iag.v2x.mec.MecProtos.GetMECRequest.class,
      responseType = com.sensetime.iag.v2x.mec.MecProtos.GetMECReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.GetMECRequest,
      com.sensetime.iag.v2x.mec.MecProtos.GetMECReply> getGetMECMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.GetMECRequest, com.sensetime.iag.v2x.mec.MecProtos.GetMECReply> getGetMECMethod;
    if ((getGetMECMethod = MECIngressGrpc.getGetMECMethod) == null) {
      synchronized (MECIngressGrpc.class) {
        if ((getGetMECMethod = MECIngressGrpc.getGetMECMethod) == null) {
          MECIngressGrpc.getGetMECMethod = getGetMECMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.mec.MecProtos.GetMECRequest, com.sensetime.iag.v2x.mec.MecProtos.GetMECReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMEC"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.GetMECRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.GetMECReply.getDefaultInstance()))
              .setSchemaDescriptor(new MECIngressMethodDescriptorSupplier("GetMEC"))
              .build();
        }
      }
    }
    return getGetMECMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.NewMECRequest,
      com.sensetime.iag.v2x.mec.MecProtos.NewMECReply> getNewMECMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewMEC",
      requestType = com.sensetime.iag.v2x.mec.MecProtos.NewMECRequest.class,
      responseType = com.sensetime.iag.v2x.mec.MecProtos.NewMECReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.NewMECRequest,
      com.sensetime.iag.v2x.mec.MecProtos.NewMECReply> getNewMECMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.NewMECRequest, com.sensetime.iag.v2x.mec.MecProtos.NewMECReply> getNewMECMethod;
    if ((getNewMECMethod = MECIngressGrpc.getNewMECMethod) == null) {
      synchronized (MECIngressGrpc.class) {
        if ((getNewMECMethod = MECIngressGrpc.getNewMECMethod) == null) {
          MECIngressGrpc.getNewMECMethod = getNewMECMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.mec.MecProtos.NewMECRequest, com.sensetime.iag.v2x.mec.MecProtos.NewMECReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewMEC"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.NewMECRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.NewMECReply.getDefaultInstance()))
              .setSchemaDescriptor(new MECIngressMethodDescriptorSupplier("NewMEC"))
              .build();
        }
      }
    }
    return getNewMECMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.UpdateMECRequest,
      com.sensetime.iag.v2x.mec.MecProtos.UpdateMECReply> getUpdateMECMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateMEC",
      requestType = com.sensetime.iag.v2x.mec.MecProtos.UpdateMECRequest.class,
      responseType = com.sensetime.iag.v2x.mec.MecProtos.UpdateMECReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.UpdateMECRequest,
      com.sensetime.iag.v2x.mec.MecProtos.UpdateMECReply> getUpdateMECMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.UpdateMECRequest, com.sensetime.iag.v2x.mec.MecProtos.UpdateMECReply> getUpdateMECMethod;
    if ((getUpdateMECMethod = MECIngressGrpc.getUpdateMECMethod) == null) {
      synchronized (MECIngressGrpc.class) {
        if ((getUpdateMECMethod = MECIngressGrpc.getUpdateMECMethod) == null) {
          MECIngressGrpc.getUpdateMECMethod = getUpdateMECMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.mec.MecProtos.UpdateMECRequest, com.sensetime.iag.v2x.mec.MecProtos.UpdateMECReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateMEC"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.UpdateMECRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.UpdateMECReply.getDefaultInstance()))
              .setSchemaDescriptor(new MECIngressMethodDescriptorSupplier("UpdateMEC"))
              .build();
        }
      }
    }
    return getUpdateMECMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.DisableMECRequest,
      com.sensetime.iag.v2x.mec.MecProtos.DisableMECReply> getDisableMECMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DisableMEC",
      requestType = com.sensetime.iag.v2x.mec.MecProtos.DisableMECRequest.class,
      responseType = com.sensetime.iag.v2x.mec.MecProtos.DisableMECReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.DisableMECRequest,
      com.sensetime.iag.v2x.mec.MecProtos.DisableMECReply> getDisableMECMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.DisableMECRequest, com.sensetime.iag.v2x.mec.MecProtos.DisableMECReply> getDisableMECMethod;
    if ((getDisableMECMethod = MECIngressGrpc.getDisableMECMethod) == null) {
      synchronized (MECIngressGrpc.class) {
        if ((getDisableMECMethod = MECIngressGrpc.getDisableMECMethod) == null) {
          MECIngressGrpc.getDisableMECMethod = getDisableMECMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.mec.MecProtos.DisableMECRequest, com.sensetime.iag.v2x.mec.MecProtos.DisableMECReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DisableMEC"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.DisableMECRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.DisableMECReply.getDefaultInstance()))
              .setSchemaDescriptor(new MECIngressMethodDescriptorSupplier("DisableMEC"))
              .build();
        }
      }
    }
    return getDisableMECMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.EnableMECRequest,
      com.sensetime.iag.v2x.mec.MecProtos.EnableMECReply> getEnableMECMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnableMEC",
      requestType = com.sensetime.iag.v2x.mec.MecProtos.EnableMECRequest.class,
      responseType = com.sensetime.iag.v2x.mec.MecProtos.EnableMECReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.EnableMECRequest,
      com.sensetime.iag.v2x.mec.MecProtos.EnableMECReply> getEnableMECMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.EnableMECRequest, com.sensetime.iag.v2x.mec.MecProtos.EnableMECReply> getEnableMECMethod;
    if ((getEnableMECMethod = MECIngressGrpc.getEnableMECMethod) == null) {
      synchronized (MECIngressGrpc.class) {
        if ((getEnableMECMethod = MECIngressGrpc.getEnableMECMethod) == null) {
          MECIngressGrpc.getEnableMECMethod = getEnableMECMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.mec.MecProtos.EnableMECRequest, com.sensetime.iag.v2x.mec.MecProtos.EnableMECReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnableMEC"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.EnableMECRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.EnableMECReply.getDefaultInstance()))
              .setSchemaDescriptor(new MECIngressMethodDescriptorSupplier("EnableMEC"))
              .build();
        }
      }
    }
    return getEnableMECMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.DeleteMECRequest,
      com.sensetime.iag.v2x.mec.MecProtos.DeleteMECReply> getDeleteMECMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteMEC",
      requestType = com.sensetime.iag.v2x.mec.MecProtos.DeleteMECRequest.class,
      responseType = com.sensetime.iag.v2x.mec.MecProtos.DeleteMECReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.DeleteMECRequest,
      com.sensetime.iag.v2x.mec.MecProtos.DeleteMECReply> getDeleteMECMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.DeleteMECRequest, com.sensetime.iag.v2x.mec.MecProtos.DeleteMECReply> getDeleteMECMethod;
    if ((getDeleteMECMethod = MECIngressGrpc.getDeleteMECMethod) == null) {
      synchronized (MECIngressGrpc.class) {
        if ((getDeleteMECMethod = MECIngressGrpc.getDeleteMECMethod) == null) {
          MECIngressGrpc.getDeleteMECMethod = getDeleteMECMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.mec.MecProtos.DeleteMECRequest, com.sensetime.iag.v2x.mec.MecProtos.DeleteMECReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteMEC"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.DeleteMECRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.DeleteMECReply.getDefaultInstance()))
              .setSchemaDescriptor(new MECIngressMethodDescriptorSupplier("DeleteMEC"))
              .build();
        }
      }
    }
    return getDeleteMECMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.GetRegistryRequest,
      com.sensetime.iag.v2x.mec.MecProtos.GetRegistryReply> getGetRegistryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRegistry",
      requestType = com.sensetime.iag.v2x.mec.MecProtos.GetRegistryRequest.class,
      responseType = com.sensetime.iag.v2x.mec.MecProtos.GetRegistryReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.GetRegistryRequest,
      com.sensetime.iag.v2x.mec.MecProtos.GetRegistryReply> getGetRegistryMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.GetRegistryRequest, com.sensetime.iag.v2x.mec.MecProtos.GetRegistryReply> getGetRegistryMethod;
    if ((getGetRegistryMethod = MECIngressGrpc.getGetRegistryMethod) == null) {
      synchronized (MECIngressGrpc.class) {
        if ((getGetRegistryMethod = MECIngressGrpc.getGetRegistryMethod) == null) {
          MECIngressGrpc.getGetRegistryMethod = getGetRegistryMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.mec.MecProtos.GetRegistryRequest, com.sensetime.iag.v2x.mec.MecProtos.GetRegistryReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRegistry"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.GetRegistryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.GetRegistryReply.getDefaultInstance()))
              .setSchemaDescriptor(new MECIngressMethodDescriptorSupplier("GetRegistry"))
              .build();
        }
      }
    }
    return getGetRegistryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageRequest,
      com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageReply> getSendOTAMessageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SendOTAMessage",
      requestType = com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageRequest.class,
      responseType = com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageRequest,
      com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageReply> getSendOTAMessageMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageRequest, com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageReply> getSendOTAMessageMethod;
    if ((getSendOTAMessageMethod = MECIngressGrpc.getSendOTAMessageMethod) == null) {
      synchronized (MECIngressGrpc.class) {
        if ((getSendOTAMessageMethod = MECIngressGrpc.getSendOTAMessageMethod) == null) {
          MECIngressGrpc.getSendOTAMessageMethod = getSendOTAMessageMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageRequest, com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SendOTAMessage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageReply.getDefaultInstance()))
              .setSchemaDescriptor(new MECIngressMethodDescriptorSupplier("SendOTAMessage"))
              .build();
        }
      }
    }
    return getSendOTAMessageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyRequest,
      com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyReply> getUpdateStoragePolicyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateStoragePolicy",
      requestType = com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyRequest.class,
      responseType = com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyRequest,
      com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyReply> getUpdateStoragePolicyMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyRequest, com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyReply> getUpdateStoragePolicyMethod;
    if ((getUpdateStoragePolicyMethod = MECIngressGrpc.getUpdateStoragePolicyMethod) == null) {
      synchronized (MECIngressGrpc.class) {
        if ((getUpdateStoragePolicyMethod = MECIngressGrpc.getUpdateStoragePolicyMethod) == null) {
          MECIngressGrpc.getUpdateStoragePolicyMethod = getUpdateStoragePolicyMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyRequest, com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateStoragePolicy"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyReply.getDefaultInstance()))
              .setSchemaDescriptor(new MECIngressMethodDescriptorSupplier("UpdateStoragePolicy"))
              .build();
        }
      }
    }
    return getUpdateStoragePolicyMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyRequest,
      com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyReply> getGetStoragePolicyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetStoragePolicy",
      requestType = com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyRequest.class,
      responseType = com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyRequest,
      com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyReply> getGetStoragePolicyMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyRequest, com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyReply> getGetStoragePolicyMethod;
    if ((getGetStoragePolicyMethod = MECIngressGrpc.getGetStoragePolicyMethod) == null) {
      synchronized (MECIngressGrpc.class) {
        if ((getGetStoragePolicyMethod = MECIngressGrpc.getGetStoragePolicyMethod) == null) {
          MECIngressGrpc.getGetStoragePolicyMethod = getGetStoragePolicyMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyRequest, com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetStoragePolicy"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyReply.getDefaultInstance()))
              .setSchemaDescriptor(new MECIngressMethodDescriptorSupplier("GetStoragePolicy"))
              .build();
        }
      }
    }
    return getGetStoragePolicyMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MECIngressStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MECIngressStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MECIngressStub>() {
        @java.lang.Override
        public MECIngressStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MECIngressStub(channel, callOptions);
        }
      };
    return MECIngressStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MECIngressBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MECIngressBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MECIngressBlockingStub>() {
        @java.lang.Override
        public MECIngressBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MECIngressBlockingStub(channel, callOptions);
        }
      };
    return MECIngressBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MECIngressFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MECIngressFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MECIngressFutureStub>() {
        @java.lang.Override
        public MECIngressFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MECIngressFutureStub(channel, callOptions);
        }
      };
    return MECIngressFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MECIngressImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 查询MEC设备列表
     * </pre>
     */
    public void listMECs(com.sensetime.iag.v2x.mec.MecProtos.ListMECsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.ListMECsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMECsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询指定MEC设备信息
     * </pre>
     */
    public void getMEC(com.sensetime.iag.v2x.mec.MecProtos.GetMECRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.GetMECReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMECMethod(), responseObserver);
    }

    /**
     * <pre>
     * 新增MEC设备
     * </pre>
     */
    public void newMEC(com.sensetime.iag.v2x.mec.MecProtos.NewMECRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.NewMECReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewMECMethod(), responseObserver);
    }

    /**
     * <pre>
     * 修改MEC设备
     * </pre>
     */
    public void updateMEC(com.sensetime.iag.v2x.mec.MecProtos.UpdateMECRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.UpdateMECReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMECMethod(), responseObserver);
    }

    /**
     * <pre>
     * 禁用MEC设备
     * </pre>
     */
    public void disableMEC(com.sensetime.iag.v2x.mec.MecProtos.DisableMECRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.DisableMECReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDisableMECMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用MEC设备
     * </pre>
     */
    public void enableMEC(com.sensetime.iag.v2x.mec.MecProtos.EnableMECRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.EnableMECReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnableMECMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除MEC设备
     * </pre>
     */
    public void deleteMEC(com.sensetime.iag.v2x.mec.MecProtos.DeleteMECRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.DeleteMECReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMECMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取注册相关的地址信息
     * </pre>
     */
    public void getRegistry(com.sensetime.iag.v2x.mec.MecProtos.GetRegistryRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.GetRegistryReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRegistryMethod(), responseObserver);
    }

    /**
     * <pre>
     * 向MEC设备下发路侧信息
     * </pre>
     */
    public void sendOTAMessage(com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSendOTAMessageMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新存储策略
     * </pre>
     */
    public void updateStoragePolicy(com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateStoragePolicyMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取存储策略
     * </pre>
     */
    public void getStoragePolicy(com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetStoragePolicyMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMECsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.mec.MecProtos.ListMECsRequest,
                com.sensetime.iag.v2x.mec.MecProtos.ListMECsReply>(
                  this, METHODID_LIST_MECS)))
          .addMethod(
            getGetMECMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.mec.MecProtos.GetMECRequest,
                com.sensetime.iag.v2x.mec.MecProtos.GetMECReply>(
                  this, METHODID_GET_MEC)))
          .addMethod(
            getNewMECMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.mec.MecProtos.NewMECRequest,
                com.sensetime.iag.v2x.mec.MecProtos.NewMECReply>(
                  this, METHODID_NEW_MEC)))
          .addMethod(
            getUpdateMECMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.mec.MecProtos.UpdateMECRequest,
                com.sensetime.iag.v2x.mec.MecProtos.UpdateMECReply>(
                  this, METHODID_UPDATE_MEC)))
          .addMethod(
            getDisableMECMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.mec.MecProtos.DisableMECRequest,
                com.sensetime.iag.v2x.mec.MecProtos.DisableMECReply>(
                  this, METHODID_DISABLE_MEC)))
          .addMethod(
            getEnableMECMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.mec.MecProtos.EnableMECRequest,
                com.sensetime.iag.v2x.mec.MecProtos.EnableMECReply>(
                  this, METHODID_ENABLE_MEC)))
          .addMethod(
            getDeleteMECMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.mec.MecProtos.DeleteMECRequest,
                com.sensetime.iag.v2x.mec.MecProtos.DeleteMECReply>(
                  this, METHODID_DELETE_MEC)))
          .addMethod(
            getGetRegistryMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.mec.MecProtos.GetRegistryRequest,
                com.sensetime.iag.v2x.mec.MecProtos.GetRegistryReply>(
                  this, METHODID_GET_REGISTRY)))
          .addMethod(
            getSendOTAMessageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageRequest,
                com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageReply>(
                  this, METHODID_SEND_OTAMESSAGE)))
          .addMethod(
            getUpdateStoragePolicyMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyRequest,
                com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyReply>(
                  this, METHODID_UPDATE_STORAGE_POLICY)))
          .addMethod(
            getGetStoragePolicyMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyRequest,
                com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyReply>(
                  this, METHODID_GET_STORAGE_POLICY)))
          .build();
    }
  }

  /**
   */
  public static final class MECIngressStub extends io.grpc.stub.AbstractAsyncStub<MECIngressStub> {
    private MECIngressStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MECIngressStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MECIngressStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询MEC设备列表
     * </pre>
     */
    public void listMECs(com.sensetime.iag.v2x.mec.MecProtos.ListMECsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.ListMECsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMECsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询指定MEC设备信息
     * </pre>
     */
    public void getMEC(com.sensetime.iag.v2x.mec.MecProtos.GetMECRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.GetMECReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMECMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 新增MEC设备
     * </pre>
     */
    public void newMEC(com.sensetime.iag.v2x.mec.MecProtos.NewMECRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.NewMECReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewMECMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 修改MEC设备
     * </pre>
     */
    public void updateMEC(com.sensetime.iag.v2x.mec.MecProtos.UpdateMECRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.UpdateMECReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMECMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 禁用MEC设备
     * </pre>
     */
    public void disableMEC(com.sensetime.iag.v2x.mec.MecProtos.DisableMECRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.DisableMECReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDisableMECMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用MEC设备
     * </pre>
     */
    public void enableMEC(com.sensetime.iag.v2x.mec.MecProtos.EnableMECRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.EnableMECReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnableMECMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除MEC设备
     * </pre>
     */
    public void deleteMEC(com.sensetime.iag.v2x.mec.MecProtos.DeleteMECRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.DeleteMECReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMECMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取注册相关的地址信息
     * </pre>
     */
    public void getRegistry(com.sensetime.iag.v2x.mec.MecProtos.GetRegistryRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.GetRegistryReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRegistryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 向MEC设备下发路侧信息
     * </pre>
     */
    public void sendOTAMessage(com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSendOTAMessageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新存储策略
     * </pre>
     */
    public void updateStoragePolicy(com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateStoragePolicyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取存储策略
     * </pre>
     */
    public void getStoragePolicy(com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetStoragePolicyMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MECIngressBlockingStub extends io.grpc.stub.AbstractBlockingStub<MECIngressBlockingStub> {
    private MECIngressBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MECIngressBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MECIngressBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询MEC设备列表
     * </pre>
     */
    public com.sensetime.iag.v2x.mec.MecProtos.ListMECsReply listMECs(com.sensetime.iag.v2x.mec.MecProtos.ListMECsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMECsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询指定MEC设备信息
     * </pre>
     */
    public com.sensetime.iag.v2x.mec.MecProtos.GetMECReply getMEC(com.sensetime.iag.v2x.mec.MecProtos.GetMECRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMECMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 新增MEC设备
     * </pre>
     */
    public com.sensetime.iag.v2x.mec.MecProtos.NewMECReply newMEC(com.sensetime.iag.v2x.mec.MecProtos.NewMECRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewMECMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 修改MEC设备
     * </pre>
     */
    public com.sensetime.iag.v2x.mec.MecProtos.UpdateMECReply updateMEC(com.sensetime.iag.v2x.mec.MecProtos.UpdateMECRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMECMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 禁用MEC设备
     * </pre>
     */
    public com.sensetime.iag.v2x.mec.MecProtos.DisableMECReply disableMEC(com.sensetime.iag.v2x.mec.MecProtos.DisableMECRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDisableMECMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用MEC设备
     * </pre>
     */
    public com.sensetime.iag.v2x.mec.MecProtos.EnableMECReply enableMEC(com.sensetime.iag.v2x.mec.MecProtos.EnableMECRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnableMECMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除MEC设备
     * </pre>
     */
    public com.sensetime.iag.v2x.mec.MecProtos.DeleteMECReply deleteMEC(com.sensetime.iag.v2x.mec.MecProtos.DeleteMECRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMECMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取注册相关的地址信息
     * </pre>
     */
    public com.sensetime.iag.v2x.mec.MecProtos.GetRegistryReply getRegistry(com.sensetime.iag.v2x.mec.MecProtos.GetRegistryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRegistryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 向MEC设备下发路侧信息
     * </pre>
     */
    public com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageReply sendOTAMessage(com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendOTAMessageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新存储策略
     * </pre>
     */
    public com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyReply updateStoragePolicy(com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateStoragePolicyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取存储策略
     * </pre>
     */
    public com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyReply getStoragePolicy(com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetStoragePolicyMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MECIngressFutureStub extends io.grpc.stub.AbstractFutureStub<MECIngressFutureStub> {
    private MECIngressFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MECIngressFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MECIngressFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询MEC设备列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.mec.MecProtos.ListMECsReply> listMECs(
        com.sensetime.iag.v2x.mec.MecProtos.ListMECsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMECsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询指定MEC设备信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.mec.MecProtos.GetMECReply> getMEC(
        com.sensetime.iag.v2x.mec.MecProtos.GetMECRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMECMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 新增MEC设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.mec.MecProtos.NewMECReply> newMEC(
        com.sensetime.iag.v2x.mec.MecProtos.NewMECRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewMECMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 修改MEC设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.mec.MecProtos.UpdateMECReply> updateMEC(
        com.sensetime.iag.v2x.mec.MecProtos.UpdateMECRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMECMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 禁用MEC设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.mec.MecProtos.DisableMECReply> disableMEC(
        com.sensetime.iag.v2x.mec.MecProtos.DisableMECRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDisableMECMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用MEC设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.mec.MecProtos.EnableMECReply> enableMEC(
        com.sensetime.iag.v2x.mec.MecProtos.EnableMECRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnableMECMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除MEC设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.mec.MecProtos.DeleteMECReply> deleteMEC(
        com.sensetime.iag.v2x.mec.MecProtos.DeleteMECRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMECMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取注册相关的地址信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.mec.MecProtos.GetRegistryReply> getRegistry(
        com.sensetime.iag.v2x.mec.MecProtos.GetRegistryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRegistryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 向MEC设备下发路侧信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageReply> sendOTAMessage(
        com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSendOTAMessageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新存储策略
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyReply> updateStoragePolicy(
        com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateStoragePolicyMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取存储策略
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyReply> getStoragePolicy(
        com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetStoragePolicyMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_MECS = 0;
  private static final int METHODID_GET_MEC = 1;
  private static final int METHODID_NEW_MEC = 2;
  private static final int METHODID_UPDATE_MEC = 3;
  private static final int METHODID_DISABLE_MEC = 4;
  private static final int METHODID_ENABLE_MEC = 5;
  private static final int METHODID_DELETE_MEC = 6;
  private static final int METHODID_GET_REGISTRY = 7;
  private static final int METHODID_SEND_OTAMESSAGE = 8;
  private static final int METHODID_UPDATE_STORAGE_POLICY = 9;
  private static final int METHODID_GET_STORAGE_POLICY = 10;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MECIngressImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MECIngressImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_MECS:
          serviceImpl.listMECs((com.sensetime.iag.v2x.mec.MecProtos.ListMECsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.ListMECsReply>) responseObserver);
          break;
        case METHODID_GET_MEC:
          serviceImpl.getMEC((com.sensetime.iag.v2x.mec.MecProtos.GetMECRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.GetMECReply>) responseObserver);
          break;
        case METHODID_NEW_MEC:
          serviceImpl.newMEC((com.sensetime.iag.v2x.mec.MecProtos.NewMECRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.NewMECReply>) responseObserver);
          break;
        case METHODID_UPDATE_MEC:
          serviceImpl.updateMEC((com.sensetime.iag.v2x.mec.MecProtos.UpdateMECRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.UpdateMECReply>) responseObserver);
          break;
        case METHODID_DISABLE_MEC:
          serviceImpl.disableMEC((com.sensetime.iag.v2x.mec.MecProtos.DisableMECRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.DisableMECReply>) responseObserver);
          break;
        case METHODID_ENABLE_MEC:
          serviceImpl.enableMEC((com.sensetime.iag.v2x.mec.MecProtos.EnableMECRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.EnableMECReply>) responseObserver);
          break;
        case METHODID_DELETE_MEC:
          serviceImpl.deleteMEC((com.sensetime.iag.v2x.mec.MecProtos.DeleteMECRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.DeleteMECReply>) responseObserver);
          break;
        case METHODID_GET_REGISTRY:
          serviceImpl.getRegistry((com.sensetime.iag.v2x.mec.MecProtos.GetRegistryRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.GetRegistryReply>) responseObserver);
          break;
        case METHODID_SEND_OTAMESSAGE:
          serviceImpl.sendOTAMessage((com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.SendOTAMessageReply>) responseObserver);
          break;
        case METHODID_UPDATE_STORAGE_POLICY:
          serviceImpl.updateStoragePolicy((com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.UpdateStoragePolicyReply>) responseObserver);
          break;
        case METHODID_GET_STORAGE_POLICY:
          serviceImpl.getStoragePolicy((com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.mec.MecProtos.GetStoragePolicyReply>) responseObserver);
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

  private static abstract class MECIngressBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MECIngressBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.mec.MecProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MECIngress");
    }
  }

  private static final class MECIngressFileDescriptorSupplier
      extends MECIngressBaseDescriptorSupplier {
    MECIngressFileDescriptorSupplier() {}
  }

  private static final class MECIngressMethodDescriptorSupplier
      extends MECIngressBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MECIngressMethodDescriptorSupplier(String methodName) {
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
      synchronized (MECIngressGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MECIngressFileDescriptorSupplier())
              .addMethod(getListMECsMethod())
              .addMethod(getGetMECMethod())
              .addMethod(getNewMECMethod())
              .addMethod(getUpdateMECMethod())
              .addMethod(getDisableMECMethod())
              .addMethod(getEnableMECMethod())
              .addMethod(getDeleteMECMethod())
              .addMethod(getGetRegistryMethod())
              .addMethod(getSendOTAMessageMethod())
              .addMethod(getUpdateStoragePolicyMethod())
              .addMethod(getGetStoragePolicyMethod())
              .build();
        }
      }
    }
    return result;
  }
}
