package com.sensetime.beacon.app.cloud.iot.atom;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: cloud-iot-atom-service/cloud-iot-atom-callback-service.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class IoTAtomCallbackServiceGrpc {

  private IoTAtomCallbackServiceGrpc() {}

  public static final String SERVICE_NAME = "sensetime.symphony.symphony_atom.iot_atom.callback.IoTAtomCallbackService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudRequest,
      com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudResponse> getRPCCallCloudMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RPCCallCloud",
      requestType = com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudRequest.class,
      responseType = com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudRequest,
      com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudResponse> getRPCCallCloudMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudRequest, com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudResponse> getRPCCallCloudMethod;
    if ((getRPCCallCloudMethod = IoTAtomCallbackServiceGrpc.getRPCCallCloudMethod) == null) {
      synchronized (IoTAtomCallbackServiceGrpc.class) {
        if ((getRPCCallCloudMethod = IoTAtomCallbackServiceGrpc.getRPCCallCloudMethod) == null) {
          IoTAtomCallbackServiceGrpc.getRPCCallCloudMethod = getRPCCallCloudMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudRequest, com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RPCCallCloud"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudResponse.getDefaultInstance()))
              .setSchemaDescriptor(new IoTAtomCallbackServiceMethodDescriptorSupplier("RPCCallCloud"))
              .build();
        }
      }
    }
    return getRPCCallCloudMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static IoTAtomCallbackServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<IoTAtomCallbackServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<IoTAtomCallbackServiceStub>() {
        @java.lang.Override
        public IoTAtomCallbackServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new IoTAtomCallbackServiceStub(channel, callOptions);
        }
      };
    return IoTAtomCallbackServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static IoTAtomCallbackServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<IoTAtomCallbackServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<IoTAtomCallbackServiceBlockingStub>() {
        @java.lang.Override
        public IoTAtomCallbackServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new IoTAtomCallbackServiceBlockingStub(channel, callOptions);
        }
      };
    return IoTAtomCallbackServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static IoTAtomCallbackServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<IoTAtomCallbackServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<IoTAtomCallbackServiceFutureStub>() {
        @java.lang.Override
        public IoTAtomCallbackServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new IoTAtomCallbackServiceFutureStub(channel, callOptions);
        }
      };
    return IoTAtomCallbackServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class IoTAtomCallbackServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void rPCCallCloud(com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRPCCallCloudMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getRPCCallCloudMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudRequest,
                com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudResponse>(
                  this, METHODID_RPCCALL_CLOUD)))
          .build();
    }
  }

  /**
   */
  public static final class IoTAtomCallbackServiceStub extends io.grpc.stub.AbstractAsyncStub<IoTAtomCallbackServiceStub> {
    private IoTAtomCallbackServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected IoTAtomCallbackServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new IoTAtomCallbackServiceStub(channel, callOptions);
    }

    /**
     */
    public void rPCCallCloud(com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRPCCallCloudMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class IoTAtomCallbackServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<IoTAtomCallbackServiceBlockingStub> {
    private IoTAtomCallbackServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected IoTAtomCallbackServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new IoTAtomCallbackServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudResponse rPCCallCloud(com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRPCCallCloudMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class IoTAtomCallbackServiceFutureStub extends io.grpc.stub.AbstractFutureStub<IoTAtomCallbackServiceFutureStub> {
    private IoTAtomCallbackServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected IoTAtomCallbackServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new IoTAtomCallbackServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudResponse> rPCCallCloud(
        com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRPCCallCloudMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_RPCCALL_CLOUD = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final IoTAtomCallbackServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(IoTAtomCallbackServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_RPCCALL_CLOUD:
          serviceImpl.rPCCallCloud((com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.RPCCallCloudResponse>) responseObserver);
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

  private static abstract class IoTAtomCallbackServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    IoTAtomCallbackServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.beacon.app.cloud.iot.atom.IoTAtomCallbackProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("IoTAtomCallbackService");
    }
  }

  private static final class IoTAtomCallbackServiceFileDescriptorSupplier
      extends IoTAtomCallbackServiceBaseDescriptorSupplier {
    IoTAtomCallbackServiceFileDescriptorSupplier() {}
  }

  private static final class IoTAtomCallbackServiceMethodDescriptorSupplier
      extends IoTAtomCallbackServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    IoTAtomCallbackServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (IoTAtomCallbackServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new IoTAtomCallbackServiceFileDescriptorSupplier())
              .addMethod(getRPCCallCloudMethod())
              .build();
        }
      }
    }
    return result;
  }
}
