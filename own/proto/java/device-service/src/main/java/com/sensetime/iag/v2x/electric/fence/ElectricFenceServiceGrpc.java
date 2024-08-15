package com.sensetime.iag.v2x.electric.fence;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: device-service/electric_fence.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ElectricFenceServiceGrpc {

  private ElectricFenceServiceGrpc() {}

  public static final String SERVICE_NAME = "sensetime.beacon.app.device.v1.ElectricFenceService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesRequest,
      com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesReply> getListElectricFencesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListElectricFences",
      requestType = com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesRequest.class,
      responseType = com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesRequest,
      com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesReply> getListElectricFencesMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesRequest, com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesReply> getListElectricFencesMethod;
    if ((getListElectricFencesMethod = ElectricFenceServiceGrpc.getListElectricFencesMethod) == null) {
      synchronized (ElectricFenceServiceGrpc.class) {
        if ((getListElectricFencesMethod = ElectricFenceServiceGrpc.getListElectricFencesMethod) == null) {
          ElectricFenceServiceGrpc.getListElectricFencesMethod = getListElectricFencesMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesRequest, com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListElectricFences"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesReply.getDefaultInstance()))
              .setSchemaDescriptor(new ElectricFenceServiceMethodDescriptorSupplier("ListElectricFences"))
              .build();
        }
      }
    }
    return getListElectricFencesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceRequest,
      com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceReply> getGetElectricFenceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetElectricFence",
      requestType = com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceRequest.class,
      responseType = com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceRequest,
      com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceReply> getGetElectricFenceMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceRequest, com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceReply> getGetElectricFenceMethod;
    if ((getGetElectricFenceMethod = ElectricFenceServiceGrpc.getGetElectricFenceMethod) == null) {
      synchronized (ElectricFenceServiceGrpc.class) {
        if ((getGetElectricFenceMethod = ElectricFenceServiceGrpc.getGetElectricFenceMethod) == null) {
          ElectricFenceServiceGrpc.getGetElectricFenceMethod = getGetElectricFenceMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceRequest, com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetElectricFence"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceReply.getDefaultInstance()))
              .setSchemaDescriptor(new ElectricFenceServiceMethodDescriptorSupplier("GetElectricFence"))
              .build();
        }
      }
    }
    return getGetElectricFenceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceRequest,
      com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceReply> getNewElectricFenceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewElectricFence",
      requestType = com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceRequest.class,
      responseType = com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceRequest,
      com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceReply> getNewElectricFenceMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceRequest, com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceReply> getNewElectricFenceMethod;
    if ((getNewElectricFenceMethod = ElectricFenceServiceGrpc.getNewElectricFenceMethod) == null) {
      synchronized (ElectricFenceServiceGrpc.class) {
        if ((getNewElectricFenceMethod = ElectricFenceServiceGrpc.getNewElectricFenceMethod) == null) {
          ElectricFenceServiceGrpc.getNewElectricFenceMethod = getNewElectricFenceMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceRequest, com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewElectricFence"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceReply.getDefaultInstance()))
              .setSchemaDescriptor(new ElectricFenceServiceMethodDescriptorSupplier("NewElectricFence"))
              .build();
        }
      }
    }
    return getNewElectricFenceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceRequest,
      com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceReply> getUpdateElectricFenceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateElectricFence",
      requestType = com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceRequest.class,
      responseType = com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceRequest,
      com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceReply> getUpdateElectricFenceMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceRequest, com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceReply> getUpdateElectricFenceMethod;
    if ((getUpdateElectricFenceMethod = ElectricFenceServiceGrpc.getUpdateElectricFenceMethod) == null) {
      synchronized (ElectricFenceServiceGrpc.class) {
        if ((getUpdateElectricFenceMethod = ElectricFenceServiceGrpc.getUpdateElectricFenceMethod) == null) {
          ElectricFenceServiceGrpc.getUpdateElectricFenceMethod = getUpdateElectricFenceMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceRequest, com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateElectricFence"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceReply.getDefaultInstance()))
              .setSchemaDescriptor(new ElectricFenceServiceMethodDescriptorSupplier("UpdateElectricFence"))
              .build();
        }
      }
    }
    return getUpdateElectricFenceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceRequest,
      com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceReply> getDeleteElectricFenceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteElectricFence",
      requestType = com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceRequest.class,
      responseType = com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceRequest,
      com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceReply> getDeleteElectricFenceMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceRequest, com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceReply> getDeleteElectricFenceMethod;
    if ((getDeleteElectricFenceMethod = ElectricFenceServiceGrpc.getDeleteElectricFenceMethod) == null) {
      synchronized (ElectricFenceServiceGrpc.class) {
        if ((getDeleteElectricFenceMethod = ElectricFenceServiceGrpc.getDeleteElectricFenceMethod) == null) {
          ElectricFenceServiceGrpc.getDeleteElectricFenceMethod = getDeleteElectricFenceMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceRequest, com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteElectricFence"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceReply.getDefaultInstance()))
              .setSchemaDescriptor(new ElectricFenceServiceMethodDescriptorSupplier("DeleteElectricFence"))
              .build();
        }
      }
    }
    return getDeleteElectricFenceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsRequest,
      com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsReply> getListElectricFenceAlarmsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListElectricFenceAlarms",
      requestType = com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsRequest.class,
      responseType = com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsRequest,
      com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsReply> getListElectricFenceAlarmsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsRequest, com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsReply> getListElectricFenceAlarmsMethod;
    if ((getListElectricFenceAlarmsMethod = ElectricFenceServiceGrpc.getListElectricFenceAlarmsMethod) == null) {
      synchronized (ElectricFenceServiceGrpc.class) {
        if ((getListElectricFenceAlarmsMethod = ElectricFenceServiceGrpc.getListElectricFenceAlarmsMethod) == null) {
          ElectricFenceServiceGrpc.getListElectricFenceAlarmsMethod = getListElectricFenceAlarmsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsRequest, com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListElectricFenceAlarms"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsReply.getDefaultInstance()))
              .setSchemaDescriptor(new ElectricFenceServiceMethodDescriptorSupplier("ListElectricFenceAlarms"))
              .build();
        }
      }
    }
    return getListElectricFenceAlarmsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailRequest,
      com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailReply> getGetElectricFenceAlarmTrailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetElectricFenceAlarmTrail",
      requestType = com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailRequest.class,
      responseType = com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailRequest,
      com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailReply> getGetElectricFenceAlarmTrailMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailRequest, com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailReply> getGetElectricFenceAlarmTrailMethod;
    if ((getGetElectricFenceAlarmTrailMethod = ElectricFenceServiceGrpc.getGetElectricFenceAlarmTrailMethod) == null) {
      synchronized (ElectricFenceServiceGrpc.class) {
        if ((getGetElectricFenceAlarmTrailMethod = ElectricFenceServiceGrpc.getGetElectricFenceAlarmTrailMethod) == null) {
          ElectricFenceServiceGrpc.getGetElectricFenceAlarmTrailMethod = getGetElectricFenceAlarmTrailMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailRequest, com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetElectricFenceAlarmTrail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailReply.getDefaultInstance()))
              .setSchemaDescriptor(new ElectricFenceServiceMethodDescriptorSupplier("GetElectricFenceAlarmTrail"))
              .build();
        }
      }
    }
    return getGetElectricFenceAlarmTrailMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ElectricFenceServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ElectricFenceServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ElectricFenceServiceStub>() {
        @java.lang.Override
        public ElectricFenceServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ElectricFenceServiceStub(channel, callOptions);
        }
      };
    return ElectricFenceServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ElectricFenceServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ElectricFenceServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ElectricFenceServiceBlockingStub>() {
        @java.lang.Override
        public ElectricFenceServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ElectricFenceServiceBlockingStub(channel, callOptions);
        }
      };
    return ElectricFenceServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ElectricFenceServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ElectricFenceServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ElectricFenceServiceFutureStub>() {
        @java.lang.Override
        public ElectricFenceServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ElectricFenceServiceFutureStub(channel, callOptions);
        }
      };
    return ElectricFenceServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ElectricFenceServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 查询电子围栏列表
     * </pre>
     */
    public void listElectricFences(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListElectricFencesMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询指定电子围栏信息
     * </pre>
     */
    public void getElectricFence(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetElectricFenceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 新增电子围栏
     * </pre>
     */
    public void newElectricFence(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewElectricFenceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 修改电子围栏
     * </pre>
     */
    public void updateElectricFence(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateElectricFenceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除电子围栏
     * </pre>
     */
    public void deleteElectricFence(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteElectricFenceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询异常记录列表
     * </pre>
     */
    public void listElectricFenceAlarms(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListElectricFenceAlarmsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询异常记录所属车辆异常轨迹
     * </pre>
     */
    public void getElectricFenceAlarmTrail(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetElectricFenceAlarmTrailMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListElectricFencesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesRequest,
                com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesReply>(
                  this, METHODID_LIST_ELECTRIC_FENCES)))
          .addMethod(
            getGetElectricFenceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceRequest,
                com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceReply>(
                  this, METHODID_GET_ELECTRIC_FENCE)))
          .addMethod(
            getNewElectricFenceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceRequest,
                com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceReply>(
                  this, METHODID_NEW_ELECTRIC_FENCE)))
          .addMethod(
            getUpdateElectricFenceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceRequest,
                com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceReply>(
                  this, METHODID_UPDATE_ELECTRIC_FENCE)))
          .addMethod(
            getDeleteElectricFenceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceRequest,
                com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceReply>(
                  this, METHODID_DELETE_ELECTRIC_FENCE)))
          .addMethod(
            getListElectricFenceAlarmsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsRequest,
                com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsReply>(
                  this, METHODID_LIST_ELECTRIC_FENCE_ALARMS)))
          .addMethod(
            getGetElectricFenceAlarmTrailMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailRequest,
                com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailReply>(
                  this, METHODID_GET_ELECTRIC_FENCE_ALARM_TRAIL)))
          .build();
    }
  }

  /**
   */
  public static final class ElectricFenceServiceStub extends io.grpc.stub.AbstractAsyncStub<ElectricFenceServiceStub> {
    private ElectricFenceServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ElectricFenceServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ElectricFenceServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询电子围栏列表
     * </pre>
     */
    public void listElectricFences(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListElectricFencesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询指定电子围栏信息
     * </pre>
     */
    public void getElectricFence(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetElectricFenceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 新增电子围栏
     * </pre>
     */
    public void newElectricFence(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewElectricFenceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 修改电子围栏
     * </pre>
     */
    public void updateElectricFence(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateElectricFenceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除电子围栏
     * </pre>
     */
    public void deleteElectricFence(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteElectricFenceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询异常记录列表
     * </pre>
     */
    public void listElectricFenceAlarms(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListElectricFenceAlarmsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询异常记录所属车辆异常轨迹
     * </pre>
     */
    public void getElectricFenceAlarmTrail(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetElectricFenceAlarmTrailMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ElectricFenceServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ElectricFenceServiceBlockingStub> {
    private ElectricFenceServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ElectricFenceServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ElectricFenceServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询电子围栏列表
     * </pre>
     */
    public com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesReply listElectricFences(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListElectricFencesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询指定电子围栏信息
     * </pre>
     */
    public com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceReply getElectricFence(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetElectricFenceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 新增电子围栏
     * </pre>
     */
    public com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceReply newElectricFence(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewElectricFenceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 修改电子围栏
     * </pre>
     */
    public com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceReply updateElectricFence(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateElectricFenceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除电子围栏
     * </pre>
     */
    public com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceReply deleteElectricFence(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteElectricFenceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询异常记录列表
     * </pre>
     */
    public com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsReply listElectricFenceAlarms(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListElectricFenceAlarmsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询异常记录所属车辆异常轨迹
     * </pre>
     */
    public com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailReply getElectricFenceAlarmTrail(com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetElectricFenceAlarmTrailMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ElectricFenceServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ElectricFenceServiceFutureStub> {
    private ElectricFenceServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ElectricFenceServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ElectricFenceServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询电子围栏列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesReply> listElectricFences(
        com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListElectricFencesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询指定电子围栏信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceReply> getElectricFence(
        com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetElectricFenceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 新增电子围栏
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceReply> newElectricFence(
        com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewElectricFenceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 修改电子围栏
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceReply> updateElectricFence(
        com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateElectricFenceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除电子围栏
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceReply> deleteElectricFence(
        com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteElectricFenceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询异常记录列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsReply> listElectricFenceAlarms(
        com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListElectricFenceAlarmsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询异常记录所属车辆异常轨迹
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailReply> getElectricFenceAlarmTrail(
        com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetElectricFenceAlarmTrailMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_ELECTRIC_FENCES = 0;
  private static final int METHODID_GET_ELECTRIC_FENCE = 1;
  private static final int METHODID_NEW_ELECTRIC_FENCE = 2;
  private static final int METHODID_UPDATE_ELECTRIC_FENCE = 3;
  private static final int METHODID_DELETE_ELECTRIC_FENCE = 4;
  private static final int METHODID_LIST_ELECTRIC_FENCE_ALARMS = 5;
  private static final int METHODID_GET_ELECTRIC_FENCE_ALARM_TRAIL = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ElectricFenceServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ElectricFenceServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_ELECTRIC_FENCES:
          serviceImpl.listElectricFences((com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFencesReply>) responseObserver);
          break;
        case METHODID_GET_ELECTRIC_FENCE:
          serviceImpl.getElectricFence((com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceReply>) responseObserver);
          break;
        case METHODID_NEW_ELECTRIC_FENCE:
          serviceImpl.newElectricFence((com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.NewElectricFenceReply>) responseObserver);
          break;
        case METHODID_UPDATE_ELECTRIC_FENCE:
          serviceImpl.updateElectricFence((com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.UpdateElectricFenceReply>) responseObserver);
          break;
        case METHODID_DELETE_ELECTRIC_FENCE:
          serviceImpl.deleteElectricFence((com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.DeleteElectricFenceReply>) responseObserver);
          break;
        case METHODID_LIST_ELECTRIC_FENCE_ALARMS:
          serviceImpl.listElectricFenceAlarms((com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.ListElectricFenceAlarmsReply>) responseObserver);
          break;
        case METHODID_GET_ELECTRIC_FENCE_ALARM_TRAIL:
          serviceImpl.getElectricFenceAlarmTrail((com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.GetElectricFenceAlarmTrailReply>) responseObserver);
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

  private static abstract class ElectricFenceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ElectricFenceServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.electric.fence.ElectricFenceProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ElectricFenceService");
    }
  }

  private static final class ElectricFenceServiceFileDescriptorSupplier
      extends ElectricFenceServiceBaseDescriptorSupplier {
    ElectricFenceServiceFileDescriptorSupplier() {}
  }

  private static final class ElectricFenceServiceMethodDescriptorSupplier
      extends ElectricFenceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ElectricFenceServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ElectricFenceServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ElectricFenceServiceFileDescriptorSupplier())
              .addMethod(getListElectricFencesMethod())
              .addMethod(getGetElectricFenceMethod())
              .addMethod(getNewElectricFenceMethod())
              .addMethod(getUpdateElectricFenceMethod())
              .addMethod(getDeleteElectricFenceMethod())
              .addMethod(getListElectricFenceAlarmsMethod())
              .addMethod(getGetElectricFenceAlarmTrailMethod())
              .build();
        }
      }
    }
    return result;
  }
}
