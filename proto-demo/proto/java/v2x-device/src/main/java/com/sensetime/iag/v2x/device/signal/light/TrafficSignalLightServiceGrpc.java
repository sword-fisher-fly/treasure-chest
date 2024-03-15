package com.sensetime.iag.v2x.device.signal.light;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-device/signal_light.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class TrafficSignalLightServiceGrpc {

  private TrafficSignalLightServiceGrpc() {}

  public static final String SERVICE_NAME = "com.sensetime.iag.v2x.device.signal.light.TrafficSignalLightService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightRequest,
      com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightReply> getListSignalLightMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListSignalLight",
      requestType = com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightRequest.class,
      responseType = com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightRequest,
      com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightReply> getListSignalLightMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightRequest, com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightReply> getListSignalLightMethod;
    if ((getListSignalLightMethod = TrafficSignalLightServiceGrpc.getListSignalLightMethod) == null) {
      synchronized (TrafficSignalLightServiceGrpc.class) {
        if ((getListSignalLightMethod = TrafficSignalLightServiceGrpc.getListSignalLightMethod) == null) {
          TrafficSignalLightServiceGrpc.getListSignalLightMethod = getListSignalLightMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightRequest, com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListSignalLight"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightReply.getDefaultInstance()))
              .setSchemaDescriptor(new TrafficSignalLightServiceMethodDescriptorSupplier("ListSignalLight"))
              .build();
        }
      }
    }
    return getListSignalLightMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightRequest,
      com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightReply> getNewSignalLightMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewSignalLight",
      requestType = com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightRequest.class,
      responseType = com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightRequest,
      com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightReply> getNewSignalLightMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightRequest, com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightReply> getNewSignalLightMethod;
    if ((getNewSignalLightMethod = TrafficSignalLightServiceGrpc.getNewSignalLightMethod) == null) {
      synchronized (TrafficSignalLightServiceGrpc.class) {
        if ((getNewSignalLightMethod = TrafficSignalLightServiceGrpc.getNewSignalLightMethod) == null) {
          TrafficSignalLightServiceGrpc.getNewSignalLightMethod = getNewSignalLightMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightRequest, com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewSignalLight"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightReply.getDefaultInstance()))
              .setSchemaDescriptor(new TrafficSignalLightServiceMethodDescriptorSupplier("NewSignalLight"))
              .build();
        }
      }
    }
    return getNewSignalLightMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightRequest,
      com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightReply> getDeleteSignalLightMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteSignalLight",
      requestType = com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightRequest.class,
      responseType = com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightRequest,
      com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightReply> getDeleteSignalLightMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightRequest, com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightReply> getDeleteSignalLightMethod;
    if ((getDeleteSignalLightMethod = TrafficSignalLightServiceGrpc.getDeleteSignalLightMethod) == null) {
      synchronized (TrafficSignalLightServiceGrpc.class) {
        if ((getDeleteSignalLightMethod = TrafficSignalLightServiceGrpc.getDeleteSignalLightMethod) == null) {
          TrafficSignalLightServiceGrpc.getDeleteSignalLightMethod = getDeleteSignalLightMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightRequest, com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteSignalLight"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightReply.getDefaultInstance()))
              .setSchemaDescriptor(new TrafficSignalLightServiceMethodDescriptorSupplier("DeleteSignalLight"))
              .build();
        }
      }
    }
    return getDeleteSignalLightMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightRequest,
      com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightReply> getUpdateSignalLightMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateSignalLight",
      requestType = com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightRequest.class,
      responseType = com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightRequest,
      com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightReply> getUpdateSignalLightMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightRequest, com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightReply> getUpdateSignalLightMethod;
    if ((getUpdateSignalLightMethod = TrafficSignalLightServiceGrpc.getUpdateSignalLightMethod) == null) {
      synchronized (TrafficSignalLightServiceGrpc.class) {
        if ((getUpdateSignalLightMethod = TrafficSignalLightServiceGrpc.getUpdateSignalLightMethod) == null) {
          TrafficSignalLightServiceGrpc.getUpdateSignalLightMethod = getUpdateSignalLightMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightRequest, com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateSignalLight"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightReply.getDefaultInstance()))
              .setSchemaDescriptor(new TrafficSignalLightServiceMethodDescriptorSupplier("UpdateSignalLight"))
              .build();
        }
      }
    }
    return getUpdateSignalLightMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalRequest,
      com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalReply> getGetSignalLightMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSignalLight",
      requestType = com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalRequest.class,
      responseType = com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalRequest,
      com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalReply> getGetSignalLightMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalRequest, com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalReply> getGetSignalLightMethod;
    if ((getGetSignalLightMethod = TrafficSignalLightServiceGrpc.getGetSignalLightMethod) == null) {
      synchronized (TrafficSignalLightServiceGrpc.class) {
        if ((getGetSignalLightMethod = TrafficSignalLightServiceGrpc.getGetSignalLightMethod) == null) {
          TrafficSignalLightServiceGrpc.getGetSignalLightMethod = getGetSignalLightMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalRequest, com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSignalLight"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalReply.getDefaultInstance()))
              .setSchemaDescriptor(new TrafficSignalLightServiceMethodDescriptorSupplier("GetSignalLight"))
              .build();
        }
      }
    }
    return getGetSignalLightMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportSignalLightMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ImportSignalLight",
      requestType = com.google.api.HttpBody.class,
      responseType = com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportSignalLightMethod() {
    io.grpc.MethodDescriptor<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportSignalLightMethod;
    if ((getImportSignalLightMethod = TrafficSignalLightServiceGrpc.getImportSignalLightMethod) == null) {
      synchronized (TrafficSignalLightServiceGrpc.class) {
        if ((getImportSignalLightMethod = TrafficSignalLightServiceGrpc.getImportSignalLightMethod) == null) {
          TrafficSignalLightServiceGrpc.getImportSignalLightMethod = getImportSignalLightMethod =
              io.grpc.MethodDescriptor.<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ImportSignalLight"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.api.HttpBody.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.getDefaultInstance()))
              .setSchemaDescriptor(new TrafficSignalLightServiceMethodDescriptorSupplier("ImportSignalLight"))
              .build();
        }
      }
    }
    return getImportSignalLightMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TrafficSignalLightServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TrafficSignalLightServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TrafficSignalLightServiceStub>() {
        @java.lang.Override
        public TrafficSignalLightServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TrafficSignalLightServiceStub(channel, callOptions);
        }
      };
    return TrafficSignalLightServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TrafficSignalLightServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TrafficSignalLightServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TrafficSignalLightServiceBlockingStub>() {
        @java.lang.Override
        public TrafficSignalLightServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TrafficSignalLightServiceBlockingStub(channel, callOptions);
        }
      };
    return TrafficSignalLightServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TrafficSignalLightServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TrafficSignalLightServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TrafficSignalLightServiceFutureStub>() {
        @java.lang.Override
        public TrafficSignalLightServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TrafficSignalLightServiceFutureStub(channel, callOptions);
        }
      };
    return TrafficSignalLightServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class TrafficSignalLightServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取交通信号灯列表信息
     * </pre>
     */
    public void listSignalLight(com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListSignalLightMethod(), responseObserver);
    }

    /**
     * <pre>
     * 添加交通信号灯信息
     * </pre>
     */
    public void newSignalLight(com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewSignalLightMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除交通信号灯信息
     * </pre>
     */
    public void deleteSignalLight(com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteSignalLightMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新交通信号灯信息
     * </pre>
     */
    public void updateSignalLight(com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateSignalLightMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查看交通信号灯信息详情
     * </pre>
     */
    public void getSignalLight(com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSignalLightMethod(), responseObserver);
    }

    /**
     * <pre>
     * 信号机批量导入
     * </pre>
     */
    public void importSignalLight(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getImportSignalLightMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListSignalLightMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightRequest,
                com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightReply>(
                  this, METHODID_LIST_SIGNAL_LIGHT)))
          .addMethod(
            getNewSignalLightMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightRequest,
                com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightReply>(
                  this, METHODID_NEW_SIGNAL_LIGHT)))
          .addMethod(
            getDeleteSignalLightMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightRequest,
                com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightReply>(
                  this, METHODID_DELETE_SIGNAL_LIGHT)))
          .addMethod(
            getUpdateSignalLightMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightRequest,
                com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightReply>(
                  this, METHODID_UPDATE_SIGNAL_LIGHT)))
          .addMethod(
            getGetSignalLightMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalRequest,
                com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalReply>(
                  this, METHODID_GET_SIGNAL_LIGHT)))
          .addMethod(
            getImportSignalLightMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.api.HttpBody,
                com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>(
                  this, METHODID_IMPORT_SIGNAL_LIGHT)))
          .build();
    }
  }

  /**
   */
  public static final class TrafficSignalLightServiceStub extends io.grpc.stub.AbstractAsyncStub<TrafficSignalLightServiceStub> {
    private TrafficSignalLightServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TrafficSignalLightServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TrafficSignalLightServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取交通信号灯列表信息
     * </pre>
     */
    public void listSignalLight(com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListSignalLightMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 添加交通信号灯信息
     * </pre>
     */
    public void newSignalLight(com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewSignalLightMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除交通信号灯信息
     * </pre>
     */
    public void deleteSignalLight(com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteSignalLightMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新交通信号灯信息
     * </pre>
     */
    public void updateSignalLight(com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateSignalLightMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查看交通信号灯信息详情
     * </pre>
     */
    public void getSignalLight(com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSignalLightMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 信号机批量导入
     * </pre>
     */
    public void importSignalLight(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getImportSignalLightMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class TrafficSignalLightServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<TrafficSignalLightServiceBlockingStub> {
    private TrafficSignalLightServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TrafficSignalLightServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TrafficSignalLightServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取交通信号灯列表信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightReply listSignalLight(com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListSignalLightMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 添加交通信号灯信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightReply newSignalLight(com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewSignalLightMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除交通信号灯信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightReply deleteSignalLight(com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteSignalLightMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新交通信号灯信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightReply updateSignalLight(com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateSignalLightMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查看交通信号灯信息详情
     * </pre>
     */
    public com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalReply getSignalLight(com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSignalLightMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 信号机批量导入
     * </pre>
     */
    public com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo importSignalLight(com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getImportSignalLightMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class TrafficSignalLightServiceFutureStub extends io.grpc.stub.AbstractFutureStub<TrafficSignalLightServiceFutureStub> {
    private TrafficSignalLightServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TrafficSignalLightServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TrafficSignalLightServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取交通信号灯列表信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightReply> listSignalLight(
        com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListSignalLightMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 添加交通信号灯信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightReply> newSignalLight(
        com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewSignalLightMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除交通信号灯信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightReply> deleteSignalLight(
        com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteSignalLightMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新交通信号灯信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightReply> updateSignalLight(
        com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateSignalLightMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查看交通信号灯信息详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalReply> getSignalLight(
        com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSignalLightMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 信号机批量导入
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> importSignalLight(
        com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getImportSignalLightMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_SIGNAL_LIGHT = 0;
  private static final int METHODID_NEW_SIGNAL_LIGHT = 1;
  private static final int METHODID_DELETE_SIGNAL_LIGHT = 2;
  private static final int METHODID_UPDATE_SIGNAL_LIGHT = 3;
  private static final int METHODID_GET_SIGNAL_LIGHT = 4;
  private static final int METHODID_IMPORT_SIGNAL_LIGHT = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final TrafficSignalLightServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(TrafficSignalLightServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_SIGNAL_LIGHT:
          serviceImpl.listSignalLight((com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.ListSignalLightReply>) responseObserver);
          break;
        case METHODID_NEW_SIGNAL_LIGHT:
          serviceImpl.newSignalLight((com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.NewSignalLightReply>) responseObserver);
          break;
        case METHODID_DELETE_SIGNAL_LIGHT:
          serviceImpl.deleteSignalLight((com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.DeleteSignalLightReply>) responseObserver);
          break;
        case METHODID_UPDATE_SIGNAL_LIGHT:
          serviceImpl.updateSignalLight((com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.UpdateSignalLightReply>) responseObserver);
          break;
        case METHODID_GET_SIGNAL_LIGHT:
          serviceImpl.getSignalLight((com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.GetSignalReply>) responseObserver);
          break;
        case METHODID_IMPORT_SIGNAL_LIGHT:
          serviceImpl.importSignalLight((com.google.api.HttpBody) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>) responseObserver);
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

  private static abstract class TrafficSignalLightServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TrafficSignalLightServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.device.signal.light.SignalLightProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TrafficSignalLightService");
    }
  }

  private static final class TrafficSignalLightServiceFileDescriptorSupplier
      extends TrafficSignalLightServiceBaseDescriptorSupplier {
    TrafficSignalLightServiceFileDescriptorSupplier() {}
  }

  private static final class TrafficSignalLightServiceMethodDescriptorSupplier
      extends TrafficSignalLightServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    TrafficSignalLightServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (TrafficSignalLightServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TrafficSignalLightServiceFileDescriptorSupplier())
              .addMethod(getListSignalLightMethod())
              .addMethod(getNewSignalLightMethod())
              .addMethod(getDeleteSignalLightMethod())
              .addMethod(getUpdateSignalLightMethod())
              .addMethod(getGetSignalLightMethod())
              .addMethod(getImportSignalLightMethod())
              .build();
        }
      }
    }
    return result;
  }
}
