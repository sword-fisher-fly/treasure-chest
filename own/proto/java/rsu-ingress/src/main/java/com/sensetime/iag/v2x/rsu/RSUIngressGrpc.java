package com.sensetime.iag.v2x.rsu;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: rsu-ingress/rsu.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class RSUIngressGrpc {

  private RSUIngressGrpc() {}

  public static final String SERVICE_NAME = "sensetime.beacon.app.rsu.v1.RSUIngress";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.GetRSURequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.GetRSUReply> getGetRSUMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRSU",
      requestType = com.sensetime.iag.v2x.rsu.RsuProtos.GetRSURequest.class,
      responseType = com.sensetime.iag.v2x.rsu.RsuProtos.GetRSUReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.GetRSURequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.GetRSUReply> getGetRSUMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.GetRSURequest, com.sensetime.iag.v2x.rsu.RsuProtos.GetRSUReply> getGetRSUMethod;
    if ((getGetRSUMethod = RSUIngressGrpc.getGetRSUMethod) == null) {
      synchronized (RSUIngressGrpc.class) {
        if ((getGetRSUMethod = RSUIngressGrpc.getGetRSUMethod) == null) {
          RSUIngressGrpc.getGetRSUMethod = getGetRSUMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.rsu.RsuProtos.GetRSURequest, com.sensetime.iag.v2x.rsu.RsuProtos.GetRSUReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRSU"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.GetRSURequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.GetRSUReply.getDefaultInstance()))
              .setSchemaDescriptor(new RSUIngressMethodDescriptorSupplier("GetRSU"))
              .build();
        }
      }
    }
    return getGetRSUMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsRequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsReply> getListRSUsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRSUs",
      requestType = com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsRequest.class,
      responseType = com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsRequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsReply> getListRSUsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsRequest, com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsReply> getListRSUsMethod;
    if ((getListRSUsMethod = RSUIngressGrpc.getListRSUsMethod) == null) {
      synchronized (RSUIngressGrpc.class) {
        if ((getListRSUsMethod = RSUIngressGrpc.getListRSUsMethod) == null) {
          RSUIngressGrpc.getListRSUsMethod = getListRSUsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsRequest, com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRSUs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsReply.getDefaultInstance()))
              .setSchemaDescriptor(new RSUIngressMethodDescriptorSupplier("ListRSUs"))
              .build();
        }
      }
    }
    return getListRSUsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.NewRSURequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.NewRSUReply> getNewRSUMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewRSU",
      requestType = com.sensetime.iag.v2x.rsu.RsuProtos.NewRSURequest.class,
      responseType = com.sensetime.iag.v2x.rsu.RsuProtos.NewRSUReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.NewRSURequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.NewRSUReply> getNewRSUMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.NewRSURequest, com.sensetime.iag.v2x.rsu.RsuProtos.NewRSUReply> getNewRSUMethod;
    if ((getNewRSUMethod = RSUIngressGrpc.getNewRSUMethod) == null) {
      synchronized (RSUIngressGrpc.class) {
        if ((getNewRSUMethod = RSUIngressGrpc.getNewRSUMethod) == null) {
          RSUIngressGrpc.getNewRSUMethod = getNewRSUMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.rsu.RsuProtos.NewRSURequest, com.sensetime.iag.v2x.rsu.RsuProtos.NewRSUReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewRSU"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.NewRSURequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.NewRSUReply.getDefaultInstance()))
              .setSchemaDescriptor(new RSUIngressMethodDescriptorSupplier("NewRSU"))
              .build();
        }
      }
    }
    return getNewRSUMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSURequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSUReply> getUpdateRSUMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateRSU",
      requestType = com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSURequest.class,
      responseType = com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSUReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSURequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSUReply> getUpdateRSUMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSURequest, com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSUReply> getUpdateRSUMethod;
    if ((getUpdateRSUMethod = RSUIngressGrpc.getUpdateRSUMethod) == null) {
      synchronized (RSUIngressGrpc.class) {
        if ((getUpdateRSUMethod = RSUIngressGrpc.getUpdateRSUMethod) == null) {
          RSUIngressGrpc.getUpdateRSUMethod = getUpdateRSUMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSURequest, com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSUReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateRSU"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSURequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSUReply.getDefaultInstance()))
              .setSchemaDescriptor(new RSUIngressMethodDescriptorSupplier("UpdateRSU"))
              .build();
        }
      }
    }
    return getUpdateRSUMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSURequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSUReply> getEnableRSUMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnableRSU",
      requestType = com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSURequest.class,
      responseType = com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSUReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSURequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSUReply> getEnableRSUMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSURequest, com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSUReply> getEnableRSUMethod;
    if ((getEnableRSUMethod = RSUIngressGrpc.getEnableRSUMethod) == null) {
      synchronized (RSUIngressGrpc.class) {
        if ((getEnableRSUMethod = RSUIngressGrpc.getEnableRSUMethod) == null) {
          RSUIngressGrpc.getEnableRSUMethod = getEnableRSUMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSURequest, com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSUReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnableRSU"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSURequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSUReply.getDefaultInstance()))
              .setSchemaDescriptor(new RSUIngressMethodDescriptorSupplier("EnableRSU"))
              .build();
        }
      }
    }
    return getEnableRSUMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSURequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSUReply> getDisableRSUMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DisableRSU",
      requestType = com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSURequest.class,
      responseType = com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSUReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSURequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSUReply> getDisableRSUMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSURequest, com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSUReply> getDisableRSUMethod;
    if ((getDisableRSUMethod = RSUIngressGrpc.getDisableRSUMethod) == null) {
      synchronized (RSUIngressGrpc.class) {
        if ((getDisableRSUMethod = RSUIngressGrpc.getDisableRSUMethod) == null) {
          RSUIngressGrpc.getDisableRSUMethod = getDisableRSUMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSURequest, com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSUReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DisableRSU"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSURequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSUReply.getDefaultInstance()))
              .setSchemaDescriptor(new RSUIngressMethodDescriptorSupplier("DisableRSU"))
              .build();
        }
      }
    }
    return getDisableRSUMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSURequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSUReply> getDeleteRSUMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteRSU",
      requestType = com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSURequest.class,
      responseType = com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSUReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSURequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSUReply> getDeleteRSUMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSURequest, com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSUReply> getDeleteRSUMethod;
    if ((getDeleteRSUMethod = RSUIngressGrpc.getDeleteRSUMethod) == null) {
      synchronized (RSUIngressGrpc.class) {
        if ((getDeleteRSUMethod = RSUIngressGrpc.getDeleteRSUMethod) == null) {
          RSUIngressGrpc.getDeleteRSUMethod = getDeleteRSUMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSURequest, com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSUReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteRSU"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSURequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSUReply.getDefaultInstance()))
              .setSchemaDescriptor(new RSUIngressMethodDescriptorSupplier("DeleteRSU"))
              .build();
        }
      }
    }
    return getDeleteRSUMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryRequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryReply> getGetRegistryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRegistry",
      requestType = com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryRequest.class,
      responseType = com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryRequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryReply> getGetRegistryMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryRequest, com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryReply> getGetRegistryMethod;
    if ((getGetRegistryMethod = RSUIngressGrpc.getGetRegistryMethod) == null) {
      synchronized (RSUIngressGrpc.class) {
        if ((getGetRegistryMethod = RSUIngressGrpc.getGetRegistryMethod) == null) {
          RSUIngressGrpc.getGetRegistryMethod = getGetRegistryMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryRequest, com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRegistry"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryReply.getDefaultInstance()))
              .setSchemaDescriptor(new RSUIngressMethodDescriptorSupplier("GetRegistry"))
              .build();
        }
      }
    }
    return getGetRegistryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageRequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageReply> getSendRSIMessageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SendRSIMessage",
      requestType = com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageRequest.class,
      responseType = com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageRequest,
      com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageReply> getSendRSIMessageMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageRequest, com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageReply> getSendRSIMessageMethod;
    if ((getSendRSIMessageMethod = RSUIngressGrpc.getSendRSIMessageMethod) == null) {
      synchronized (RSUIngressGrpc.class) {
        if ((getSendRSIMessageMethod = RSUIngressGrpc.getSendRSIMessageMethod) == null) {
          RSUIngressGrpc.getSendRSIMessageMethod = getSendRSIMessageMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageRequest, com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SendRSIMessage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageReply.getDefaultInstance()))
              .setSchemaDescriptor(new RSUIngressMethodDescriptorSupplier("SendRSIMessage"))
              .build();
        }
      }
    }
    return getSendRSIMessageMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RSUIngressStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RSUIngressStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RSUIngressStub>() {
        @java.lang.Override
        public RSUIngressStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RSUIngressStub(channel, callOptions);
        }
      };
    return RSUIngressStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RSUIngressBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RSUIngressBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RSUIngressBlockingStub>() {
        @java.lang.Override
        public RSUIngressBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RSUIngressBlockingStub(channel, callOptions);
        }
      };
    return RSUIngressBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RSUIngressFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RSUIngressFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RSUIngressFutureStub>() {
        @java.lang.Override
        public RSUIngressFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RSUIngressFutureStub(channel, callOptions);
        }
      };
    return RSUIngressFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class RSUIngressImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取指定RSU的信息
     * </pre>
     */
    public void getRSU(com.sensetime.iag.v2x.rsu.RsuProtos.GetRSURequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.GetRSUReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRSUMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询RSU设备列表
     * </pre>
     */
    public void listRSUs(com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRSUsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 注册RSU
     * </pre>
     */
    public void newRSU(com.sensetime.iag.v2x.rsu.RsuProtos.NewRSURequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.NewRSUReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewRSUMethod(), responseObserver);
    }

    /**
     * <pre>
     * 修改RSU
     * </pre>
     */
    public void updateRSU(com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSURequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSUReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateRSUMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用RSU
     * </pre>
     */
    public void enableRSU(com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSURequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSUReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnableRSUMethod(), responseObserver);
    }

    /**
     * <pre>
     * 禁用RSU
     * </pre>
     */
    public void disableRSU(com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSURequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSUReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDisableRSUMethod(), responseObserver);
    }

    /**
     * <pre>
     *  删除RSU
     * </pre>
     */
    public void deleteRSU(com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSURequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSUReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteRSUMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取注册相关的地址信息
     * </pre>
     */
    public void getRegistry(com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRegistryMethod(), responseObserver);
    }

    /**
     * <pre>
     * 向RSU设备下发路侧信息
     * </pre>
     */
    public void sendRSIMessage(com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSendRSIMessageMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetRSUMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.rsu.RsuProtos.GetRSURequest,
                com.sensetime.iag.v2x.rsu.RsuProtos.GetRSUReply>(
                  this, METHODID_GET_RSU)))
          .addMethod(
            getListRSUsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsRequest,
                com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsReply>(
                  this, METHODID_LIST_RSUS)))
          .addMethod(
            getNewRSUMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.rsu.RsuProtos.NewRSURequest,
                com.sensetime.iag.v2x.rsu.RsuProtos.NewRSUReply>(
                  this, METHODID_NEW_RSU)))
          .addMethod(
            getUpdateRSUMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSURequest,
                com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSUReply>(
                  this, METHODID_UPDATE_RSU)))
          .addMethod(
            getEnableRSUMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSURequest,
                com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSUReply>(
                  this, METHODID_ENABLE_RSU)))
          .addMethod(
            getDisableRSUMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSURequest,
                com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSUReply>(
                  this, METHODID_DISABLE_RSU)))
          .addMethod(
            getDeleteRSUMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSURequest,
                com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSUReply>(
                  this, METHODID_DELETE_RSU)))
          .addMethod(
            getGetRegistryMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryRequest,
                com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryReply>(
                  this, METHODID_GET_REGISTRY)))
          .addMethod(
            getSendRSIMessageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageRequest,
                com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageReply>(
                  this, METHODID_SEND_RSIMESSAGE)))
          .build();
    }
  }

  /**
   */
  public static final class RSUIngressStub extends io.grpc.stub.AbstractAsyncStub<RSUIngressStub> {
    private RSUIngressStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RSUIngressStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RSUIngressStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取指定RSU的信息
     * </pre>
     */
    public void getRSU(com.sensetime.iag.v2x.rsu.RsuProtos.GetRSURequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.GetRSUReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRSUMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询RSU设备列表
     * </pre>
     */
    public void listRSUs(com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRSUsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 注册RSU
     * </pre>
     */
    public void newRSU(com.sensetime.iag.v2x.rsu.RsuProtos.NewRSURequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.NewRSUReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewRSUMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 修改RSU
     * </pre>
     */
    public void updateRSU(com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSURequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSUReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateRSUMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用RSU
     * </pre>
     */
    public void enableRSU(com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSURequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSUReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnableRSUMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 禁用RSU
     * </pre>
     */
    public void disableRSU(com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSURequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSUReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDisableRSUMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *  删除RSU
     * </pre>
     */
    public void deleteRSU(com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSURequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSUReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteRSUMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取注册相关的地址信息
     * </pre>
     */
    public void getRegistry(com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRegistryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 向RSU设备下发路侧信息
     * </pre>
     */
    public void sendRSIMessage(com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSendRSIMessageMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class RSUIngressBlockingStub extends io.grpc.stub.AbstractBlockingStub<RSUIngressBlockingStub> {
    private RSUIngressBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RSUIngressBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RSUIngressBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取指定RSU的信息
     * </pre>
     */
    public com.sensetime.iag.v2x.rsu.RsuProtos.GetRSUReply getRSU(com.sensetime.iag.v2x.rsu.RsuProtos.GetRSURequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRSUMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询RSU设备列表
     * </pre>
     */
    public com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsReply listRSUs(com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRSUsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 注册RSU
     * </pre>
     */
    public com.sensetime.iag.v2x.rsu.RsuProtos.NewRSUReply newRSU(com.sensetime.iag.v2x.rsu.RsuProtos.NewRSURequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewRSUMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 修改RSU
     * </pre>
     */
    public com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSUReply updateRSU(com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSURequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateRSUMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用RSU
     * </pre>
     */
    public com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSUReply enableRSU(com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSURequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnableRSUMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 禁用RSU
     * </pre>
     */
    public com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSUReply disableRSU(com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSURequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDisableRSUMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *  删除RSU
     * </pre>
     */
    public com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSUReply deleteRSU(com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSURequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteRSUMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取注册相关的地址信息
     * </pre>
     */
    public com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryReply getRegistry(com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRegistryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 向RSU设备下发路侧信息
     * </pre>
     */
    public com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageReply sendRSIMessage(com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendRSIMessageMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class RSUIngressFutureStub extends io.grpc.stub.AbstractFutureStub<RSUIngressFutureStub> {
    private RSUIngressFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RSUIngressFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RSUIngressFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取指定RSU的信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.rsu.RsuProtos.GetRSUReply> getRSU(
        com.sensetime.iag.v2x.rsu.RsuProtos.GetRSURequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRSUMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询RSU设备列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsReply> listRSUs(
        com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRSUsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 注册RSU
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.rsu.RsuProtos.NewRSUReply> newRSU(
        com.sensetime.iag.v2x.rsu.RsuProtos.NewRSURequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewRSUMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 修改RSU
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSUReply> updateRSU(
        com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSURequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateRSUMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用RSU
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSUReply> enableRSU(
        com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSURequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnableRSUMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 禁用RSU
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSUReply> disableRSU(
        com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSURequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDisableRSUMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *  删除RSU
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSUReply> deleteRSU(
        com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSURequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteRSUMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取注册相关的地址信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryReply> getRegistry(
        com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRegistryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 向RSU设备下发路侧信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageReply> sendRSIMessage(
        com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSendRSIMessageMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_RSU = 0;
  private static final int METHODID_LIST_RSUS = 1;
  private static final int METHODID_NEW_RSU = 2;
  private static final int METHODID_UPDATE_RSU = 3;
  private static final int METHODID_ENABLE_RSU = 4;
  private static final int METHODID_DISABLE_RSU = 5;
  private static final int METHODID_DELETE_RSU = 6;
  private static final int METHODID_GET_REGISTRY = 7;
  private static final int METHODID_SEND_RSIMESSAGE = 8;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final RSUIngressImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(RSUIngressImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_RSU:
          serviceImpl.getRSU((com.sensetime.iag.v2x.rsu.RsuProtos.GetRSURequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.GetRSUReply>) responseObserver);
          break;
        case METHODID_LIST_RSUS:
          serviceImpl.listRSUs((com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.ListRSUsReply>) responseObserver);
          break;
        case METHODID_NEW_RSU:
          serviceImpl.newRSU((com.sensetime.iag.v2x.rsu.RsuProtos.NewRSURequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.NewRSUReply>) responseObserver);
          break;
        case METHODID_UPDATE_RSU:
          serviceImpl.updateRSU((com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSURequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.UpdateRSUReply>) responseObserver);
          break;
        case METHODID_ENABLE_RSU:
          serviceImpl.enableRSU((com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSURequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.EnableRSUReply>) responseObserver);
          break;
        case METHODID_DISABLE_RSU:
          serviceImpl.disableRSU((com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSURequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.DisableRSUReply>) responseObserver);
          break;
        case METHODID_DELETE_RSU:
          serviceImpl.deleteRSU((com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSURequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.DeleteRSUReply>) responseObserver);
          break;
        case METHODID_GET_REGISTRY:
          serviceImpl.getRegistry((com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.GetRegistryReply>) responseObserver);
          break;
        case METHODID_SEND_RSIMESSAGE:
          serviceImpl.sendRSIMessage((com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.rsu.RsuProtos.SendRSIMessageReply>) responseObserver);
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

  private static abstract class RSUIngressBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RSUIngressBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.rsu.RsuProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RSUIngress");
    }
  }

  private static final class RSUIngressFileDescriptorSupplier
      extends RSUIngressBaseDescriptorSupplier {
    RSUIngressFileDescriptorSupplier() {}
  }

  private static final class RSUIngressMethodDescriptorSupplier
      extends RSUIngressBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    RSUIngressMethodDescriptorSupplier(String methodName) {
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
      synchronized (RSUIngressGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RSUIngressFileDescriptorSupplier())
              .addMethod(getGetRSUMethod())
              .addMethod(getListRSUsMethod())
              .addMethod(getNewRSUMethod())
              .addMethod(getUpdateRSUMethod())
              .addMethod(getEnableRSUMethod())
              .addMethod(getDisableRSUMethod())
              .addMethod(getDeleteRSUMethod())
              .addMethod(getGetRegistryMethod())
              .addMethod(getSendRSIMessageMethod())
              .build();
        }
      }
    }
    return result;
  }
}
