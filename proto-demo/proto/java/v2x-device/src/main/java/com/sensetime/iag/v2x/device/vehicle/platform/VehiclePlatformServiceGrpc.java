package com.sensetime.iag.v2x.device.vehicle.platform;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 自动驾驶车辆管理相关接口
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-device/vehicle_platform.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class VehiclePlatformServiceGrpc {

  private VehiclePlatformServiceGrpc() {}

  public static final String SERVICE_NAME = "com.sensetime.iag.v2x.device.vehicle.VehiclePlatformService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformRequest,
      com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformReply> getNewVehicleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewVehicle",
      requestType = com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformRequest,
      com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformReply> getNewVehicleMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformRequest, com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformReply> getNewVehicleMethod;
    if ((getNewVehicleMethod = VehiclePlatformServiceGrpc.getNewVehicleMethod) == null) {
      synchronized (VehiclePlatformServiceGrpc.class) {
        if ((getNewVehicleMethod = VehiclePlatformServiceGrpc.getNewVehicleMethod) == null) {
          VehiclePlatformServiceGrpc.getNewVehicleMethod = getNewVehicleMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformRequest, com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewVehicle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformReply.getDefaultInstance()))
              .setSchemaDescriptor(new VehiclePlatformServiceMethodDescriptorSupplier("NewVehicle"))
              .build();
        }
      }
    }
    return getNewVehicleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformRequest,
      com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformReply> getUpdateVehicleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateVehicle",
      requestType = com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformRequest,
      com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformReply> getUpdateVehicleMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformRequest, com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformReply> getUpdateVehicleMethod;
    if ((getUpdateVehicleMethod = VehiclePlatformServiceGrpc.getUpdateVehicleMethod) == null) {
      synchronized (VehiclePlatformServiceGrpc.class) {
        if ((getUpdateVehicleMethod = VehiclePlatformServiceGrpc.getUpdateVehicleMethod) == null) {
          VehiclePlatformServiceGrpc.getUpdateVehicleMethod = getUpdateVehicleMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformRequest, com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateVehicle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformReply.getDefaultInstance()))
              .setSchemaDescriptor(new VehiclePlatformServiceMethodDescriptorSupplier("UpdateVehicle"))
              .build();
        }
      }
    }
    return getUpdateVehicleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformRequest,
      com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformReply> getGetVehiclePlatformMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetVehiclePlatform",
      requestType = com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformRequest,
      com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformReply> getGetVehiclePlatformMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformRequest, com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformReply> getGetVehiclePlatformMethod;
    if ((getGetVehiclePlatformMethod = VehiclePlatformServiceGrpc.getGetVehiclePlatformMethod) == null) {
      synchronized (VehiclePlatformServiceGrpc.class) {
        if ((getGetVehiclePlatformMethod = VehiclePlatformServiceGrpc.getGetVehiclePlatformMethod) == null) {
          VehiclePlatformServiceGrpc.getGetVehiclePlatformMethod = getGetVehiclePlatformMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformRequest, com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetVehiclePlatform"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformReply.getDefaultInstance()))
              .setSchemaDescriptor(new VehiclePlatformServiceMethodDescriptorSupplier("GetVehiclePlatform"))
              .build();
        }
      }
    }
    return getGetVehiclePlatformMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.OperationVehiclePlatformRequest,
      com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.DeleteVehiclePlatformReply> getDeleteVehiclePlatformMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteVehiclePlatform",
      requestType = com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.OperationVehiclePlatformRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.DeleteVehiclePlatformReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.OperationVehiclePlatformRequest,
      com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.DeleteVehiclePlatformReply> getDeleteVehiclePlatformMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.OperationVehiclePlatformRequest, com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.DeleteVehiclePlatformReply> getDeleteVehiclePlatformMethod;
    if ((getDeleteVehiclePlatformMethod = VehiclePlatformServiceGrpc.getDeleteVehiclePlatformMethod) == null) {
      synchronized (VehiclePlatformServiceGrpc.class) {
        if ((getDeleteVehiclePlatformMethod = VehiclePlatformServiceGrpc.getDeleteVehiclePlatformMethod) == null) {
          VehiclePlatformServiceGrpc.getDeleteVehiclePlatformMethod = getDeleteVehiclePlatformMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.OperationVehiclePlatformRequest, com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.DeleteVehiclePlatformReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteVehiclePlatform"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.OperationVehiclePlatformRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.DeleteVehiclePlatformReply.getDefaultInstance()))
              .setSchemaDescriptor(new VehiclePlatformServiceMethodDescriptorSupplier("DeleteVehiclePlatform"))
              .build();
        }
      }
    }
    return getDeleteVehiclePlatformMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformRequest,
      com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformReply> getListVehicleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListVehicle",
      requestType = com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformRequest,
      com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformReply> getListVehicleMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformRequest, com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformReply> getListVehicleMethod;
    if ((getListVehicleMethod = VehiclePlatformServiceGrpc.getListVehicleMethod) == null) {
      synchronized (VehiclePlatformServiceGrpc.class) {
        if ((getListVehicleMethod = VehiclePlatformServiceGrpc.getListVehicleMethod) == null) {
          VehiclePlatformServiceGrpc.getListVehicleMethod = getListVehicleMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformRequest, com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListVehicle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformReply.getDefaultInstance()))
              .setSchemaDescriptor(new VehiclePlatformServiceMethodDescriptorSupplier("ListVehicle"))
              .build();
        }
      }
    }
    return getListVehicleMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static VehiclePlatformServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<VehiclePlatformServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<VehiclePlatformServiceStub>() {
        @java.lang.Override
        public VehiclePlatformServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new VehiclePlatformServiceStub(channel, callOptions);
        }
      };
    return VehiclePlatformServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static VehiclePlatformServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<VehiclePlatformServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<VehiclePlatformServiceBlockingStub>() {
        @java.lang.Override
        public VehiclePlatformServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new VehiclePlatformServiceBlockingStub(channel, callOptions);
        }
      };
    return VehiclePlatformServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static VehiclePlatformServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<VehiclePlatformServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<VehiclePlatformServiceFutureStub>() {
        @java.lang.Override
        public VehiclePlatformServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new VehiclePlatformServiceFutureStub(channel, callOptions);
        }
      };
    return VehiclePlatformServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 自动驾驶车辆管理相关接口
   * </pre>
   */
  public static abstract class VehiclePlatformServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 新建平台
     * </pre>
     */
    public void newVehicle(com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewVehicleMethod(), responseObserver);
    }

    /**
     * <pre>
     * 编辑平台信息
     * </pre>
     */
    public void updateVehicle(com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateVehicleMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取平台信息
     * </pre>
     */
    public void getVehiclePlatform(com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetVehiclePlatformMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除平台信息
     * </pre>
     */
    public void deleteVehiclePlatform(com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.OperationVehiclePlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.DeleteVehiclePlatformReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteVehiclePlatformMethod(), responseObserver);
    }

    /**
     * <pre>
     * 车辆列表检索
     * </pre>
     */
    public void listVehicle(com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListVehicleMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getNewVehicleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformRequest,
                com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformReply>(
                  this, METHODID_NEW_VEHICLE)))
          .addMethod(
            getUpdateVehicleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformRequest,
                com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformReply>(
                  this, METHODID_UPDATE_VEHICLE)))
          .addMethod(
            getGetVehiclePlatformMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformRequest,
                com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformReply>(
                  this, METHODID_GET_VEHICLE_PLATFORM)))
          .addMethod(
            getDeleteVehiclePlatformMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.OperationVehiclePlatformRequest,
                com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.DeleteVehiclePlatformReply>(
                  this, METHODID_DELETE_VEHICLE_PLATFORM)))
          .addMethod(
            getListVehicleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformRequest,
                com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformReply>(
                  this, METHODID_LIST_VEHICLE)))
          .build();
    }
  }

  /**
   * <pre>
   * 自动驾驶车辆管理相关接口
   * </pre>
   */
  public static final class VehiclePlatformServiceStub extends io.grpc.stub.AbstractAsyncStub<VehiclePlatformServiceStub> {
    private VehiclePlatformServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected VehiclePlatformServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new VehiclePlatformServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建平台
     * </pre>
     */
    public void newVehicle(com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewVehicleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 编辑平台信息
     * </pre>
     */
    public void updateVehicle(com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateVehicleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取平台信息
     * </pre>
     */
    public void getVehiclePlatform(com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetVehiclePlatformMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除平台信息
     * </pre>
     */
    public void deleteVehiclePlatform(com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.OperationVehiclePlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.DeleteVehiclePlatformReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteVehiclePlatformMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 车辆列表检索
     * </pre>
     */
    public void listVehicle(com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListVehicleMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 自动驾驶车辆管理相关接口
   * </pre>
   */
  public static final class VehiclePlatformServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<VehiclePlatformServiceBlockingStub> {
    private VehiclePlatformServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected VehiclePlatformServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new VehiclePlatformServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建平台
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformReply newVehicle(com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewVehicleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 编辑平台信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformReply updateVehicle(com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateVehicleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取平台信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformReply getVehiclePlatform(com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetVehiclePlatformMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除平台信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.DeleteVehiclePlatformReply deleteVehiclePlatform(com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.OperationVehiclePlatformRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteVehiclePlatformMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 车辆列表检索
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformReply listVehicle(com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListVehicleMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 自动驾驶车辆管理相关接口
   * </pre>
   */
  public static final class VehiclePlatformServiceFutureStub extends io.grpc.stub.AbstractFutureStub<VehiclePlatformServiceFutureStub> {
    private VehiclePlatformServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected VehiclePlatformServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new VehiclePlatformServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建平台
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformReply> newVehicle(
        com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewVehicleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 编辑平台信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformReply> updateVehicle(
        com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateVehicleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取平台信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformReply> getVehiclePlatform(
        com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetVehiclePlatformMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除平台信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.DeleteVehiclePlatformReply> deleteVehiclePlatform(
        com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.OperationVehiclePlatformRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteVehiclePlatformMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 车辆列表检索
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformReply> listVehicle(
        com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListVehicleMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_NEW_VEHICLE = 0;
  private static final int METHODID_UPDATE_VEHICLE = 1;
  private static final int METHODID_GET_VEHICLE_PLATFORM = 2;
  private static final int METHODID_DELETE_VEHICLE_PLATFORM = 3;
  private static final int METHODID_LIST_VEHICLE = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final VehiclePlatformServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(VehiclePlatformServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_NEW_VEHICLE:
          serviceImpl.newVehicle((com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.NewVehiclePlatformReply>) responseObserver);
          break;
        case METHODID_UPDATE_VEHICLE:
          serviceImpl.updateVehicle((com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.UpdateVehiclePlatformReply>) responseObserver);
          break;
        case METHODID_GET_VEHICLE_PLATFORM:
          serviceImpl.getVehiclePlatform((com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.GetVehiclePlatformReply>) responseObserver);
          break;
        case METHODID_DELETE_VEHICLE_PLATFORM:
          serviceImpl.deleteVehiclePlatform((com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.OperationVehiclePlatformRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.DeleteVehiclePlatformReply>) responseObserver);
          break;
        case METHODID_LIST_VEHICLE:
          serviceImpl.listVehicle((com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.ListVehiclePlatformReply>) responseObserver);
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

  private static abstract class VehiclePlatformServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    VehiclePlatformServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.device.vehicle.platform.VehiclePlatformProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("VehiclePlatformService");
    }
  }

  private static final class VehiclePlatformServiceFileDescriptorSupplier
      extends VehiclePlatformServiceBaseDescriptorSupplier {
    VehiclePlatformServiceFileDescriptorSupplier() {}
  }

  private static final class VehiclePlatformServiceMethodDescriptorSupplier
      extends VehiclePlatformServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    VehiclePlatformServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (VehiclePlatformServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new VehiclePlatformServiceFileDescriptorSupplier())
              .addMethod(getNewVehicleMethod())
              .addMethod(getUpdateVehicleMethod())
              .addMethod(getGetVehiclePlatformMethod())
              .addMethod(getDeleteVehiclePlatformMethod())
              .addMethod(getListVehicleMethod())
              .build();
        }
      }
    }
    return result;
  }
}
