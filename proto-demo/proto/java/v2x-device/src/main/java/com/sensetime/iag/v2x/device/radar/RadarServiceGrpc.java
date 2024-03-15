package com.sensetime.iag.v2x.device.radar;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-device/radar.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class RadarServiceGrpc {

  private RadarServiceGrpc() {}

  public static final String SERVICE_NAME = "com.sensetime.iag.v2x.device.radar.RadarService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarReply> getNewRadarMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewRadar",
      requestType = com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarRequest.class,
      responseType = com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarReply> getNewRadarMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarReply> getNewRadarMethod;
    if ((getNewRadarMethod = RadarServiceGrpc.getNewRadarMethod) == null) {
      synchronized (RadarServiceGrpc.class) {
        if ((getNewRadarMethod = RadarServiceGrpc.getNewRadarMethod) == null) {
          RadarServiceGrpc.getNewRadarMethod = getNewRadarMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewRadar"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarReply.getDefaultInstance()))
              .setSchemaDescriptor(new RadarServiceMethodDescriptorSupplier("NewRadar"))
              .build();
        }
      }
    }
    return getNewRadarMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarReply> getGetRadarMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRadar",
      requestType = com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarRequest.class,
      responseType = com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarReply> getGetRadarMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarReply> getGetRadarMethod;
    if ((getGetRadarMethod = RadarServiceGrpc.getGetRadarMethod) == null) {
      synchronized (RadarServiceGrpc.class) {
        if ((getGetRadarMethod = RadarServiceGrpc.getGetRadarMethod) == null) {
          RadarServiceGrpc.getGetRadarMethod = getGetRadarMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRadar"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarReply.getDefaultInstance()))
              .setSchemaDescriptor(new RadarServiceMethodDescriptorSupplier("GetRadar"))
              .build();
        }
      }
    }
    return getGetRadarMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarReply> getUpdateRadarMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateRadar",
      requestType = com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarRequest.class,
      responseType = com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarReply> getUpdateRadarMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarReply> getUpdateRadarMethod;
    if ((getUpdateRadarMethod = RadarServiceGrpc.getUpdateRadarMethod) == null) {
      synchronized (RadarServiceGrpc.class) {
        if ((getUpdateRadarMethod = RadarServiceGrpc.getUpdateRadarMethod) == null) {
          RadarServiceGrpc.getUpdateRadarMethod = getUpdateRadarMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateRadar"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarReply.getDefaultInstance()))
              .setSchemaDescriptor(new RadarServiceMethodDescriptorSupplier("UpdateRadar"))
              .build();
        }
      }
    }
    return getUpdateRadarMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> getDeleteRadarMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteRadar",
      requestType = com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest.class,
      responseType = com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> getDeleteRadarMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> getDeleteRadarMethod;
    if ((getDeleteRadarMethod = RadarServiceGrpc.getDeleteRadarMethod) == null) {
      synchronized (RadarServiceGrpc.class) {
        if ((getDeleteRadarMethod = RadarServiceGrpc.getDeleteRadarMethod) == null) {
          RadarServiceGrpc.getDeleteRadarMethod = getDeleteRadarMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteRadar"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply.getDefaultInstance()))
              .setSchemaDescriptor(new RadarServiceMethodDescriptorSupplier("DeleteRadar"))
              .build();
        }
      }
    }
    return getDeleteRadarMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarReply> getListRadarMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRadar",
      requestType = com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarRequest.class,
      responseType = com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarReply> getListRadarMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarReply> getListRadarMethod;
    if ((getListRadarMethod = RadarServiceGrpc.getListRadarMethod) == null) {
      synchronized (RadarServiceGrpc.class) {
        if ((getListRadarMethod = RadarServiceGrpc.getListRadarMethod) == null) {
          RadarServiceGrpc.getListRadarMethod = getListRadarMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRadar"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarReply.getDefaultInstance()))
              .setSchemaDescriptor(new RadarServiceMethodDescriptorSupplier("ListRadar"))
              .build();
        }
      }
    }
    return getListRadarMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> getEnableRadarMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnableRadar",
      requestType = com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest.class,
      responseType = com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> getEnableRadarMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> getEnableRadarMethod;
    if ((getEnableRadarMethod = RadarServiceGrpc.getEnableRadarMethod) == null) {
      synchronized (RadarServiceGrpc.class) {
        if ((getEnableRadarMethod = RadarServiceGrpc.getEnableRadarMethod) == null) {
          RadarServiceGrpc.getEnableRadarMethod = getEnableRadarMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnableRadar"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply.getDefaultInstance()))
              .setSchemaDescriptor(new RadarServiceMethodDescriptorSupplier("EnableRadar"))
              .build();
        }
      }
    }
    return getEnableRadarMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> getDisableRadarMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DisableRadar",
      requestType = com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest.class,
      responseType = com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> getDisableRadarMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> getDisableRadarMethod;
    if ((getDisableRadarMethod = RadarServiceGrpc.getDisableRadarMethod) == null) {
      synchronized (RadarServiceGrpc.class) {
        if ((getDisableRadarMethod = RadarServiceGrpc.getDisableRadarMethod) == null) {
          RadarServiceGrpc.getDisableRadarMethod = getDisableRadarMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DisableRadar"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply.getDefaultInstance()))
              .setSchemaDescriptor(new RadarServiceMethodDescriptorSupplier("DisableRadar"))
              .build();
        }
      }
    }
    return getDisableRadarMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportRadarsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ImportRadars",
      requestType = com.google.api.HttpBody.class,
      responseType = com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportRadarsMethod() {
    io.grpc.MethodDescriptor<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportRadarsMethod;
    if ((getImportRadarsMethod = RadarServiceGrpc.getImportRadarsMethod) == null) {
      synchronized (RadarServiceGrpc.class) {
        if ((getImportRadarsMethod = RadarServiceGrpc.getImportRadarsMethod) == null) {
          RadarServiceGrpc.getImportRadarsMethod = getImportRadarsMethod =
              io.grpc.MethodDescriptor.<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ImportRadars"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.api.HttpBody.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.getDefaultInstance()))
              .setSchemaDescriptor(new RadarServiceMethodDescriptorSupplier("ImportRadars"))
              .build();
        }
      }
    }
    return getImportRadarsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.RadarExportReply> getExportRadarsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExportRadars",
      requestType = com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest.class,
      responseType = com.sensetime.iag.v2x.device.radar.RadarProtos.RadarExportReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest,
      com.sensetime.iag.v2x.device.radar.RadarProtos.RadarExportReply> getExportRadarsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.RadarExportReply> getExportRadarsMethod;
    if ((getExportRadarsMethod = RadarServiceGrpc.getExportRadarsMethod) == null) {
      synchronized (RadarServiceGrpc.class) {
        if ((getExportRadarsMethod = RadarServiceGrpc.getExportRadarsMethod) == null) {
          RadarServiceGrpc.getExportRadarsMethod = getExportRadarsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest, com.sensetime.iag.v2x.device.radar.RadarProtos.RadarExportReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExportRadars"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.radar.RadarProtos.RadarExportReply.getDefaultInstance()))
              .setSchemaDescriptor(new RadarServiceMethodDescriptorSupplier("ExportRadars"))
              .build();
        }
      }
    }
    return getExportRadarsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RadarServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RadarServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RadarServiceStub>() {
        @java.lang.Override
        public RadarServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RadarServiceStub(channel, callOptions);
        }
      };
    return RadarServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RadarServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RadarServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RadarServiceBlockingStub>() {
        @java.lang.Override
        public RadarServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RadarServiceBlockingStub(channel, callOptions);
        }
      };
    return RadarServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RadarServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RadarServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RadarServiceFutureStub>() {
        @java.lang.Override
        public RadarServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RadarServiceFutureStub(channel, callOptions);
        }
      };
    return RadarServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class RadarServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建雷达设备
     * </pre>
     */
    public void newRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewRadarMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取雷达设备信息
     * </pre>
     */
    public void getRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRadarMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新雷达设备信息
     * </pre>
     */
    public void updateRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateRadarMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除雷达设备信息
     * </pre>
     */
    public void deleteRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteRadarMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取雷达设备信息列表
     * </pre>
     */
    public void listRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRadarMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用雷达设备
     * </pre>
     */
    public void enableRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnableRadarMethod(), responseObserver);
    }

    /**
     * <pre>
     * 停用雷达设备
     * </pre>
     */
    public void disableRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDisableRadarMethod(), responseObserver);
    }

    /**
     * <pre>
     * 雷达设备导入
     * </pre>
     */
    public void importRadars(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getImportRadarsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 雷达设备导出
     * </pre>
     */
    public void exportRadars(com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.RadarExportReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExportRadarsMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getNewRadarMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarRequest,
                com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarReply>(
                  this, METHODID_NEW_RADAR)))
          .addMethod(
            getGetRadarMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarRequest,
                com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarReply>(
                  this, METHODID_GET_RADAR)))
          .addMethod(
            getUpdateRadarMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarRequest,
                com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarReply>(
                  this, METHODID_UPDATE_RADAR)))
          .addMethod(
            getDeleteRadarMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest,
                com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply>(
                  this, METHODID_DELETE_RADAR)))
          .addMethod(
            getListRadarMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarRequest,
                com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarReply>(
                  this, METHODID_LIST_RADAR)))
          .addMethod(
            getEnableRadarMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest,
                com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply>(
                  this, METHODID_ENABLE_RADAR)))
          .addMethod(
            getDisableRadarMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest,
                com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply>(
                  this, METHODID_DISABLE_RADAR)))
          .addMethod(
            getImportRadarsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.api.HttpBody,
                com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>(
                  this, METHODID_IMPORT_RADARS)))
          .addMethod(
            getExportRadarsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest,
                com.sensetime.iag.v2x.device.radar.RadarProtos.RadarExportReply>(
                  this, METHODID_EXPORT_RADARS)))
          .build();
    }
  }

  /**
   */
  public static final class RadarServiceStub extends io.grpc.stub.AbstractAsyncStub<RadarServiceStub> {
    private RadarServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RadarServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RadarServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建雷达设备
     * </pre>
     */
    public void newRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewRadarMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取雷达设备信息
     * </pre>
     */
    public void getRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRadarMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新雷达设备信息
     * </pre>
     */
    public void updateRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateRadarMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除雷达设备信息
     * </pre>
     */
    public void deleteRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteRadarMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取雷达设备信息列表
     * </pre>
     */
    public void listRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRadarMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用雷达设备
     * </pre>
     */
    public void enableRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnableRadarMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 停用雷达设备
     * </pre>
     */
    public void disableRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDisableRadarMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 雷达设备导入
     * </pre>
     */
    public void importRadars(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getImportRadarsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 雷达设备导出
     * </pre>
     */
    public void exportRadars(com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.RadarExportReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExportRadarsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class RadarServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<RadarServiceBlockingStub> {
    private RadarServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RadarServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RadarServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建雷达设备
     * </pre>
     */
    public com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarReply newRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewRadarMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取雷达设备信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarReply getRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRadarMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新雷达设备信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarReply updateRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateRadarMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除雷达设备信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply deleteRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteRadarMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取雷达设备信息列表
     * </pre>
     */
    public com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarReply listRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRadarMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用雷达设备
     * </pre>
     */
    public com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply enableRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnableRadarMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 停用雷达设备
     * </pre>
     */
    public com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply disableRadar(com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDisableRadarMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 雷达设备导入
     * </pre>
     */
    public com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo importRadars(com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getImportRadarsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 雷达设备导出
     * </pre>
     */
    public com.sensetime.iag.v2x.device.radar.RadarProtos.RadarExportReply exportRadars(com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExportRadarsMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class RadarServiceFutureStub extends io.grpc.stub.AbstractFutureStub<RadarServiceFutureStub> {
    private RadarServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RadarServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RadarServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建雷达设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarReply> newRadar(
        com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewRadarMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取雷达设备信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarReply> getRadar(
        com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRadarMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新雷达设备信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarReply> updateRadar(
        com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateRadarMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除雷达设备信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> deleteRadar(
        com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteRadarMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取雷达设备信息列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarReply> listRadar(
        com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRadarMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用雷达设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> enableRadar(
        com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnableRadarMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 停用雷达设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply> disableRadar(
        com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDisableRadarMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 雷达设备导入
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> importRadars(
        com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getImportRadarsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 雷达设备导出
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.radar.RadarProtos.RadarExportReply> exportRadars(
        com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExportRadarsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_NEW_RADAR = 0;
  private static final int METHODID_GET_RADAR = 1;
  private static final int METHODID_UPDATE_RADAR = 2;
  private static final int METHODID_DELETE_RADAR = 3;
  private static final int METHODID_LIST_RADAR = 4;
  private static final int METHODID_ENABLE_RADAR = 5;
  private static final int METHODID_DISABLE_RADAR = 6;
  private static final int METHODID_IMPORT_RADARS = 7;
  private static final int METHODID_EXPORT_RADARS = 8;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final RadarServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(RadarServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_NEW_RADAR:
          serviceImpl.newRadar((com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.NewRadarReply>) responseObserver);
          break;
        case METHODID_GET_RADAR:
          serviceImpl.getRadar((com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.GetRadarReply>) responseObserver);
          break;
        case METHODID_UPDATE_RADAR:
          serviceImpl.updateRadar((com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.UpdateRadarReply>) responseObserver);
          break;
        case METHODID_DELETE_RADAR:
          serviceImpl.deleteRadar((com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply>) responseObserver);
          break;
        case METHODID_LIST_RADAR:
          serviceImpl.listRadar((com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.ListRadarReply>) responseObserver);
          break;
        case METHODID_ENABLE_RADAR:
          serviceImpl.enableRadar((com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply>) responseObserver);
          break;
        case METHODID_DISABLE_RADAR:
          serviceImpl.disableRadar((com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarReply>) responseObserver);
          break;
        case METHODID_IMPORT_RADARS:
          serviceImpl.importRadars((com.google.api.HttpBody) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>) responseObserver);
          break;
        case METHODID_EXPORT_RADARS:
          serviceImpl.exportRadars((com.sensetime.iag.v2x.device.radar.RadarProtos.OperationRadarRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.radar.RadarProtos.RadarExportReply>) responseObserver);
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

  private static abstract class RadarServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RadarServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.device.radar.RadarProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RadarService");
    }
  }

  private static final class RadarServiceFileDescriptorSupplier
      extends RadarServiceBaseDescriptorSupplier {
    RadarServiceFileDescriptorSupplier() {}
  }

  private static final class RadarServiceMethodDescriptorSupplier
      extends RadarServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    RadarServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (RadarServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RadarServiceFileDescriptorSupplier())
              .addMethod(getNewRadarMethod())
              .addMethod(getGetRadarMethod())
              .addMethod(getUpdateRadarMethod())
              .addMethod(getDeleteRadarMethod())
              .addMethod(getListRadarMethod())
              .addMethod(getEnableRadarMethod())
              .addMethod(getDisableRadarMethod())
              .addMethod(getImportRadarsMethod())
              .addMethod(getExportRadarsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
