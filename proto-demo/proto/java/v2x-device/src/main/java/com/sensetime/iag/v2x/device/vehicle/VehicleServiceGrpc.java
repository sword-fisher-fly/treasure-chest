package com.sensetime.iag.v2x.device.vehicle;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 自动驾驶车辆管理相关接口
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-device/vehicle.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class VehicleServiceGrpc {

  private VehicleServiceGrpc() {}

  public static final String SERVICE_NAME = "com.sensetime.iag.v2x.device.vehicle.VehicleService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleReply> getListVehicleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListVehicle",
      requestType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleReply> getListVehicleMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleReply> getListVehicleMethod;
    if ((getListVehicleMethod = VehicleServiceGrpc.getListVehicleMethod) == null) {
      synchronized (VehicleServiceGrpc.class) {
        if ((getListVehicleMethod = VehicleServiceGrpc.getListVehicleMethod) == null) {
          VehicleServiceGrpc.getListVehicleMethod = getListVehicleMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListVehicle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleReply.getDefaultInstance()))
              .setSchemaDescriptor(new VehicleServiceMethodDescriptorSupplier("ListVehicle"))
              .build();
        }
      }
    }
    return getListVehicleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleReply> getNewVehicleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewVehicle",
      requestType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleReply> getNewVehicleMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleReply> getNewVehicleMethod;
    if ((getNewVehicleMethod = VehicleServiceGrpc.getNewVehicleMethod) == null) {
      synchronized (VehicleServiceGrpc.class) {
        if ((getNewVehicleMethod = VehicleServiceGrpc.getNewVehicleMethod) == null) {
          VehicleServiceGrpc.getNewVehicleMethod = getNewVehicleMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewVehicle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleReply.getDefaultInstance()))
              .setSchemaDescriptor(new VehicleServiceMethodDescriptorSupplier("NewVehicle"))
              .build();
        }
      }
    }
    return getNewVehicleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleReply> getUpdateVehicleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateVehicle",
      requestType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleReply> getUpdateVehicleMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleReply> getUpdateVehicleMethod;
    if ((getUpdateVehicleMethod = VehicleServiceGrpc.getUpdateVehicleMethod) == null) {
      synchronized (VehicleServiceGrpc.class) {
        if ((getUpdateVehicleMethod = VehicleServiceGrpc.getUpdateVehicleMethod) == null) {
          VehicleServiceGrpc.getUpdateVehicleMethod = getUpdateVehicleMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateVehicle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleReply.getDefaultInstance()))
              .setSchemaDescriptor(new VehicleServiceMethodDescriptorSupplier("UpdateVehicle"))
              .build();
        }
      }
    }
    return getUpdateVehicleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleReply> getGetVehicleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetVehicle",
      requestType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleReply> getGetVehicleMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleReply> getGetVehicleMethod;
    if ((getGetVehicleMethod = VehicleServiceGrpc.getGetVehicleMethod) == null) {
      synchronized (VehicleServiceGrpc.class) {
        if ((getGetVehicleMethod = VehicleServiceGrpc.getGetVehicleMethod) == null) {
          VehicleServiceGrpc.getGetVehicleMethod = getGetVehicleMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetVehicle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleReply.getDefaultInstance()))
              .setSchemaDescriptor(new VehicleServiceMethodDescriptorSupplier("GetVehicle"))
              .build();
        }
      }
    }
    return getGetVehicleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> getEnableVehicleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnableVehicle",
      requestType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> getEnableVehicleMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> getEnableVehicleMethod;
    if ((getEnableVehicleMethod = VehicleServiceGrpc.getEnableVehicleMethod) == null) {
      synchronized (VehicleServiceGrpc.class) {
        if ((getEnableVehicleMethod = VehicleServiceGrpc.getEnableVehicleMethod) == null) {
          VehicleServiceGrpc.getEnableVehicleMethod = getEnableVehicleMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnableVehicle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply.getDefaultInstance()))
              .setSchemaDescriptor(new VehicleServiceMethodDescriptorSupplier("EnableVehicle"))
              .build();
        }
      }
    }
    return getEnableVehicleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> getDisableVehicleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DisableVehicle",
      requestType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> getDisableVehicleMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> getDisableVehicleMethod;
    if ((getDisableVehicleMethod = VehicleServiceGrpc.getDisableVehicleMethod) == null) {
      synchronized (VehicleServiceGrpc.class) {
        if ((getDisableVehicleMethod = VehicleServiceGrpc.getDisableVehicleMethod) == null) {
          VehicleServiceGrpc.getDisableVehicleMethod = getDisableVehicleMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DisableVehicle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply.getDefaultInstance()))
              .setSchemaDescriptor(new VehicleServiceMethodDescriptorSupplier("DisableVehicle"))
              .build();
        }
      }
    }
    return getDisableVehicleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> getDeleteVehicleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteVehicle",
      requestType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> getDeleteVehicleMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> getDeleteVehicleMethod;
    if ((getDeleteVehicleMethod = VehicleServiceGrpc.getDeleteVehicleMethod) == null) {
      synchronized (VehicleServiceGrpc.class) {
        if ((getDeleteVehicleMethod = VehicleServiceGrpc.getDeleteVehicleMethod) == null) {
          VehicleServiceGrpc.getDeleteVehicleMethod = getDeleteVehicleMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteVehicle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply.getDefaultInstance()))
              .setSchemaDescriptor(new VehicleServiceMethodDescriptorSupplier("DeleteVehicle"))
              .build();
        }
      }
    }
    return getDeleteVehicleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportCamerasMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ImportCameras",
      requestType = com.google.api.HttpBody.class,
      responseType = com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportCamerasMethod() {
    io.grpc.MethodDescriptor<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportCamerasMethod;
    if ((getImportCamerasMethod = VehicleServiceGrpc.getImportCamerasMethod) == null) {
      synchronized (VehicleServiceGrpc.class) {
        if ((getImportCamerasMethod = VehicleServiceGrpc.getImportCamerasMethod) == null) {
          VehicleServiceGrpc.getImportCamerasMethod = getImportCamerasMethod =
              io.grpc.MethodDescriptor.<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ImportCameras"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.api.HttpBody.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.getDefaultInstance()))
              .setSchemaDescriptor(new VehicleServiceMethodDescriptorSupplier("ImportCameras"))
              .build();
        }
      }
    }
    return getImportCamerasMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.VehicleExportReply> getExportCamerasMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExportCameras",
      requestType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.VehicleProtos.VehicleExportReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest,
      com.sensetime.iag.v2x.device.vehicle.VehicleProtos.VehicleExportReply> getExportCamerasMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.VehicleExportReply> getExportCamerasMethod;
    if ((getExportCamerasMethod = VehicleServiceGrpc.getExportCamerasMethod) == null) {
      synchronized (VehicleServiceGrpc.class) {
        if ((getExportCamerasMethod = VehicleServiceGrpc.getExportCamerasMethod) == null) {
          VehicleServiceGrpc.getExportCamerasMethod = getExportCamerasMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest, com.sensetime.iag.v2x.device.vehicle.VehicleProtos.VehicleExportReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExportCameras"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.VehicleProtos.VehicleExportReply.getDefaultInstance()))
              .setSchemaDescriptor(new VehicleServiceMethodDescriptorSupplier("ExportCameras"))
              .build();
        }
      }
    }
    return getExportCamerasMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static VehicleServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<VehicleServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<VehicleServiceStub>() {
        @java.lang.Override
        public VehicleServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new VehicleServiceStub(channel, callOptions);
        }
      };
    return VehicleServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static VehicleServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<VehicleServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<VehicleServiceBlockingStub>() {
        @java.lang.Override
        public VehicleServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new VehicleServiceBlockingStub(channel, callOptions);
        }
      };
    return VehicleServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static VehicleServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<VehicleServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<VehicleServiceFutureStub>() {
        @java.lang.Override
        public VehicleServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new VehicleServiceFutureStub(channel, callOptions);
        }
      };
    return VehicleServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 自动驾驶车辆管理相关接口
   * </pre>
   */
  public static abstract class VehicleServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 车辆列表检索
     * </pre>
     */
    public void listVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListVehicleMethod(), responseObserver);
    }

    /**
     * <pre>
     * 新增车辆
     * </pre>
     */
    public void newVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewVehicleMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新车辆信息
     * </pre>
     */
    public void updateVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateVehicleMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取车辆信息
     * </pre>
     */
    public void getVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetVehicleMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用车辆
     * </pre>
     */
    public void enableVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnableVehicleMethod(), responseObserver);
    }

    /**
     * <pre>
     * 停用车辆
     * </pre>
     */
    public void disableVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDisableVehicleMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除车辆
     * </pre>
     */
    public void deleteVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteVehicleMethod(), responseObserver);
    }

    /**
     * <pre>
     * 车辆导入
     * </pre>
     */
    public void importCameras(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getImportCamerasMethod(), responseObserver);
    }

    /**
     * <pre>
     * 车辆导出
     * </pre>
     */
    public void exportCameras(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.VehicleExportReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExportCamerasMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListVehicleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleRequest,
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleReply>(
                  this, METHODID_LIST_VEHICLE)))
          .addMethod(
            getNewVehicleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleRequest,
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleReply>(
                  this, METHODID_NEW_VEHICLE)))
          .addMethod(
            getUpdateVehicleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleRequest,
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleReply>(
                  this, METHODID_UPDATE_VEHICLE)))
          .addMethod(
            getGetVehicleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleRequest,
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleReply>(
                  this, METHODID_GET_VEHICLE)))
          .addMethod(
            getEnableVehicleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest,
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply>(
                  this, METHODID_ENABLE_VEHICLE)))
          .addMethod(
            getDisableVehicleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest,
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply>(
                  this, METHODID_DISABLE_VEHICLE)))
          .addMethod(
            getDeleteVehicleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest,
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply>(
                  this, METHODID_DELETE_VEHICLE)))
          .addMethod(
            getImportCamerasMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.api.HttpBody,
                com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>(
                  this, METHODID_IMPORT_CAMERAS)))
          .addMethod(
            getExportCamerasMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest,
                com.sensetime.iag.v2x.device.vehicle.VehicleProtos.VehicleExportReply>(
                  this, METHODID_EXPORT_CAMERAS)))
          .build();
    }
  }

  /**
   * <pre>
   * 自动驾驶车辆管理相关接口
   * </pre>
   */
  public static final class VehicleServiceStub extends io.grpc.stub.AbstractAsyncStub<VehicleServiceStub> {
    private VehicleServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected VehicleServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new VehicleServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 车辆列表检索
     * </pre>
     */
    public void listVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListVehicleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 新增车辆
     * </pre>
     */
    public void newVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewVehicleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新车辆信息
     * </pre>
     */
    public void updateVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateVehicleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取车辆信息
     * </pre>
     */
    public void getVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetVehicleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用车辆
     * </pre>
     */
    public void enableVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnableVehicleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 停用车辆
     * </pre>
     */
    public void disableVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDisableVehicleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除车辆
     * </pre>
     */
    public void deleteVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteVehicleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 车辆导入
     * </pre>
     */
    public void importCameras(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getImportCamerasMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 车辆导出
     * </pre>
     */
    public void exportCameras(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.VehicleExportReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExportCamerasMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 自动驾驶车辆管理相关接口
   * </pre>
   */
  public static final class VehicleServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<VehicleServiceBlockingStub> {
    private VehicleServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected VehicleServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new VehicleServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 车辆列表检索
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleReply listVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListVehicleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 新增车辆
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleReply newVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewVehicleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新车辆信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleReply updateVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateVehicleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取车辆信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleReply getVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetVehicleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用车辆
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply enableVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnableVehicleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 停用车辆
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply disableVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDisableVehicleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除车辆
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply deleteVehicle(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteVehicleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 车辆导入
     * </pre>
     */
    public com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo importCameras(com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getImportCamerasMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 车辆导出
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.VehicleProtos.VehicleExportReply exportCameras(com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExportCamerasMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 自动驾驶车辆管理相关接口
   * </pre>
   */
  public static final class VehicleServiceFutureStub extends io.grpc.stub.AbstractFutureStub<VehicleServiceFutureStub> {
    private VehicleServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected VehicleServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new VehicleServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 车辆列表检索
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleReply> listVehicle(
        com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListVehicleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 新增车辆
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleReply> newVehicle(
        com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewVehicleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新车辆信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleReply> updateVehicle(
        com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateVehicleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取车辆信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleReply> getVehicle(
        com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetVehicleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用车辆
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> enableVehicle(
        com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnableVehicleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 停用车辆
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> disableVehicle(
        com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDisableVehicleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除车辆
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply> deleteVehicle(
        com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteVehicleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 车辆导入
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> importCameras(
        com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getImportCamerasMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 车辆导出
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.VehicleExportReply> exportCameras(
        com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExportCamerasMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_VEHICLE = 0;
  private static final int METHODID_NEW_VEHICLE = 1;
  private static final int METHODID_UPDATE_VEHICLE = 2;
  private static final int METHODID_GET_VEHICLE = 3;
  private static final int METHODID_ENABLE_VEHICLE = 4;
  private static final int METHODID_DISABLE_VEHICLE = 5;
  private static final int METHODID_DELETE_VEHICLE = 6;
  private static final int METHODID_IMPORT_CAMERAS = 7;
  private static final int METHODID_EXPORT_CAMERAS = 8;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final VehicleServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(VehicleServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_VEHICLE:
          serviceImpl.listVehicle((com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.ListVehicleReply>) responseObserver);
          break;
        case METHODID_NEW_VEHICLE:
          serviceImpl.newVehicle((com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.NewVehicleReply>) responseObserver);
          break;
        case METHODID_UPDATE_VEHICLE:
          serviceImpl.updateVehicle((com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.UpdateVehicleReply>) responseObserver);
          break;
        case METHODID_GET_VEHICLE:
          serviceImpl.getVehicle((com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.GetVehicleReply>) responseObserver);
          break;
        case METHODID_ENABLE_VEHICLE:
          serviceImpl.enableVehicle((com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply>) responseObserver);
          break;
        case METHODID_DISABLE_VEHICLE:
          serviceImpl.disableVehicle((com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply>) responseObserver);
          break;
        case METHODID_DELETE_VEHICLE:
          serviceImpl.deleteVehicle((com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleReply>) responseObserver);
          break;
        case METHODID_IMPORT_CAMERAS:
          serviceImpl.importCameras((com.google.api.HttpBody) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>) responseObserver);
          break;
        case METHODID_EXPORT_CAMERAS:
          serviceImpl.exportCameras((com.sensetime.iag.v2x.device.vehicle.VehicleProtos.OperationVehicleRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.VehicleProtos.VehicleExportReply>) responseObserver);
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

  private static abstract class VehicleServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    VehicleServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.device.vehicle.VehicleProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("VehicleService");
    }
  }

  private static final class VehicleServiceFileDescriptorSupplier
      extends VehicleServiceBaseDescriptorSupplier {
    VehicleServiceFileDescriptorSupplier() {}
  }

  private static final class VehicleServiceMethodDescriptorSupplier
      extends VehicleServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    VehicleServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (VehicleServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new VehicleServiceFileDescriptorSupplier())
              .addMethod(getListVehicleMethod())
              .addMethod(getNewVehicleMethod())
              .addMethod(getUpdateVehicleMethod())
              .addMethod(getGetVehicleMethod())
              .addMethod(getEnableVehicleMethod())
              .addMethod(getDisableVehicleMethod())
              .addMethod(getDeleteVehicleMethod())
              .addMethod(getImportCamerasMethod())
              .addMethod(getExportCamerasMethod())
              .build();
        }
      }
    }
    return result;
  }
}
