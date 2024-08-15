package com.sensetime.iag.v2x.device.vehicle.sensor;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-device/vehicle_sensor.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class SensorServiceGrpc {

  private SensorServiceGrpc() {}

  public static final String SERVICE_NAME = "com.sensetime.iag.v2x.device.sensor.SensorService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorRequest,
      com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorReply> getListSensorsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListSensors",
      requestType = com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorRequest,
      com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorReply> getListSensorsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorRequest, com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorReply> getListSensorsMethod;
    if ((getListSensorsMethod = SensorServiceGrpc.getListSensorsMethod) == null) {
      synchronized (SensorServiceGrpc.class) {
        if ((getListSensorsMethod = SensorServiceGrpc.getListSensorsMethod) == null) {
          SensorServiceGrpc.getListSensorsMethod = getListSensorsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorRequest, com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListSensors"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorReply.getDefaultInstance()))
              .setSchemaDescriptor(new SensorServiceMethodDescriptorSupplier("ListSensors"))
              .build();
        }
      }
    }
    return getListSensorsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorRequest,
      com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorReply> getNewSensorMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewSensor",
      requestType = com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorRequest,
      com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorReply> getNewSensorMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorRequest, com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorReply> getNewSensorMethod;
    if ((getNewSensorMethod = SensorServiceGrpc.getNewSensorMethod) == null) {
      synchronized (SensorServiceGrpc.class) {
        if ((getNewSensorMethod = SensorServiceGrpc.getNewSensorMethod) == null) {
          SensorServiceGrpc.getNewSensorMethod = getNewSensorMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorRequest, com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewSensor"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorReply.getDefaultInstance()))
              .setSchemaDescriptor(new SensorServiceMethodDescriptorSupplier("NewSensor"))
              .build();
        }
      }
    }
    return getNewSensorMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorRequest,
      com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorReply> getUpdateSensorMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateSensor",
      requestType = com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorRequest,
      com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorReply> getUpdateSensorMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorRequest, com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorReply> getUpdateSensorMethod;
    if ((getUpdateSensorMethod = SensorServiceGrpc.getUpdateSensorMethod) == null) {
      synchronized (SensorServiceGrpc.class) {
        if ((getUpdateSensorMethod = SensorServiceGrpc.getUpdateSensorMethod) == null) {
          SensorServiceGrpc.getUpdateSensorMethod = getUpdateSensorMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorRequest, com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateSensor"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorReply.getDefaultInstance()))
              .setSchemaDescriptor(new SensorServiceMethodDescriptorSupplier("UpdateSensor"))
              .build();
        }
      }
    }
    return getUpdateSensorMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorRequest,
      com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorReply> getGetSensorMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSensor",
      requestType = com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorRequest,
      com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorReply> getGetSensorMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorRequest, com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorReply> getGetSensorMethod;
    if ((getGetSensorMethod = SensorServiceGrpc.getGetSensorMethod) == null) {
      synchronized (SensorServiceGrpc.class) {
        if ((getGetSensorMethod = SensorServiceGrpc.getGetSensorMethod) == null) {
          SensorServiceGrpc.getGetSensorMethod = getGetSensorMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorRequest, com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSensor"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorReply.getDefaultInstance()))
              .setSchemaDescriptor(new SensorServiceMethodDescriptorSupplier("GetSensor"))
              .build();
        }
      }
    }
    return getGetSensorMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorRequest,
      com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorReply> getDeleteSensorMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteSensor",
      requestType = com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorRequest.class,
      responseType = com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorRequest,
      com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorReply> getDeleteSensorMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorRequest, com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorReply> getDeleteSensorMethod;
    if ((getDeleteSensorMethod = SensorServiceGrpc.getDeleteSensorMethod) == null) {
      synchronized (SensorServiceGrpc.class) {
        if ((getDeleteSensorMethod = SensorServiceGrpc.getDeleteSensorMethod) == null) {
          SensorServiceGrpc.getDeleteSensorMethod = getDeleteSensorMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorRequest, com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteSensor"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorReply.getDefaultInstance()))
              .setSchemaDescriptor(new SensorServiceMethodDescriptorSupplier("DeleteSensor"))
              .build();
        }
      }
    }
    return getDeleteSensorMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static SensorServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SensorServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SensorServiceStub>() {
        @java.lang.Override
        public SensorServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SensorServiceStub(channel, callOptions);
        }
      };
    return SensorServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static SensorServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SensorServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SensorServiceBlockingStub>() {
        @java.lang.Override
        public SensorServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SensorServiceBlockingStub(channel, callOptions);
        }
      };
    return SensorServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static SensorServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SensorServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SensorServiceFutureStub>() {
        @java.lang.Override
        public SensorServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SensorServiceFutureStub(channel, callOptions);
        }
      };
    return SensorServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class SensorServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 传感器列表检索
     * </pre>
     */
    public void listSensors(com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListSensorsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 传感器新增
     * </pre>
     */
    public void newSensor(com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewSensorMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新传感器信息
     * </pre>
     */
    public void updateSensor(com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateSensorMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取传感器信息
     * </pre>
     */
    public void getSensor(com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSensorMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除传感器
     * </pre>
     */
    public void deleteSensor(com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteSensorMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListSensorsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorRequest,
                com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorReply>(
                  this, METHODID_LIST_SENSORS)))
          .addMethod(
            getNewSensorMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorRequest,
                com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorReply>(
                  this, METHODID_NEW_SENSOR)))
          .addMethod(
            getUpdateSensorMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorRequest,
                com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorReply>(
                  this, METHODID_UPDATE_SENSOR)))
          .addMethod(
            getGetSensorMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorRequest,
                com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorReply>(
                  this, METHODID_GET_SENSOR)))
          .addMethod(
            getDeleteSensorMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorRequest,
                com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorReply>(
                  this, METHODID_DELETE_SENSOR)))
          .build();
    }
  }

  /**
   */
  public static final class SensorServiceStub extends io.grpc.stub.AbstractAsyncStub<SensorServiceStub> {
    private SensorServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SensorServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SensorServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 传感器列表检索
     * </pre>
     */
    public void listSensors(com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListSensorsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 传感器新增
     * </pre>
     */
    public void newSensor(com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewSensorMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新传感器信息
     * </pre>
     */
    public void updateSensor(com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateSensorMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取传感器信息
     * </pre>
     */
    public void getSensor(com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSensorMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除传感器
     * </pre>
     */
    public void deleteSensor(com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteSensorMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class SensorServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<SensorServiceBlockingStub> {
    private SensorServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SensorServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SensorServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 传感器列表检索
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorReply listSensors(com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListSensorsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 传感器新增
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorReply newSensor(com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewSensorMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新传感器信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorReply updateSensor(com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateSensorMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取传感器信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorReply getSensor(com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSensorMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除传感器
     * </pre>
     */
    public com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorReply deleteSensor(com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteSensorMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class SensorServiceFutureStub extends io.grpc.stub.AbstractFutureStub<SensorServiceFutureStub> {
    private SensorServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SensorServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SensorServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 传感器列表检索
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorReply> listSensors(
        com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListSensorsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 传感器新增
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorReply> newSensor(
        com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewSensorMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新传感器信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorReply> updateSensor(
        com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateSensorMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取传感器信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorReply> getSensor(
        com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSensorMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除传感器
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorReply> deleteSensor(
        com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteSensorMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_SENSORS = 0;
  private static final int METHODID_NEW_SENSOR = 1;
  private static final int METHODID_UPDATE_SENSOR = 2;
  private static final int METHODID_GET_SENSOR = 3;
  private static final int METHODID_DELETE_SENSOR = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final SensorServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(SensorServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_SENSORS:
          serviceImpl.listSensors((com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.ListSensorReply>) responseObserver);
          break;
        case METHODID_NEW_SENSOR:
          serviceImpl.newSensor((com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.NewSensorReply>) responseObserver);
          break;
        case METHODID_UPDATE_SENSOR:
          serviceImpl.updateSensor((com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.UpdateSensorReply>) responseObserver);
          break;
        case METHODID_GET_SENSOR:
          serviceImpl.getSensor((com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.GetSensorReply>) responseObserver);
          break;
        case METHODID_DELETE_SENSOR:
          serviceImpl.deleteSensor((com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.DeleteSensorReply>) responseObserver);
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

  private static abstract class SensorServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    SensorServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.device.vehicle.sensor.SensorProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("SensorService");
    }
  }

  private static final class SensorServiceFileDescriptorSupplier
      extends SensorServiceBaseDescriptorSupplier {
    SensorServiceFileDescriptorSupplier() {}
  }

  private static final class SensorServiceMethodDescriptorSupplier
      extends SensorServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    SensorServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (SensorServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new SensorServiceFileDescriptorSupplier())
              .addMethod(getListSensorsMethod())
              .addMethod(getNewSensorMethod())
              .addMethod(getUpdateSensorMethod())
              .addMethod(getGetSensorMethod())
              .addMethod(getDeleteSensorMethod())
              .build();
        }
      }
    }
    return result;
  }
}
