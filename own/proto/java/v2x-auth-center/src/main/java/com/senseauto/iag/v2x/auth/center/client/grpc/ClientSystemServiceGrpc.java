package com.senseauto.iag.v2x.auth.center.client.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-auth-center/client_system.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ClientSystemServiceGrpc {

  private ClientSystemServiceGrpc() {}

  public static final String SERVICE_NAME = "com.senseauto.iag.v2x.auth.client.system.ClientSystemService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsReply> getListClientSystemsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListClientSystems",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsReply> getListClientSystemsMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsRequest, com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsReply> getListClientSystemsMethod;
    if ((getListClientSystemsMethod = ClientSystemServiceGrpc.getListClientSystemsMethod) == null) {
      synchronized (ClientSystemServiceGrpc.class) {
        if ((getListClientSystemsMethod = ClientSystemServiceGrpc.getListClientSystemsMethod) == null) {
          ClientSystemServiceGrpc.getListClientSystemsMethod = getListClientSystemsMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsRequest, com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListClientSystems"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsReply.getDefaultInstance()))
              .setSchemaDescriptor(new ClientSystemServiceMethodDescriptorSupplier("ListClientSystems"))
              .build();
        }
      }
    }
    return getListClientSystemsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ClientSystemServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ClientSystemServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ClientSystemServiceStub>() {
        @java.lang.Override
        public ClientSystemServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ClientSystemServiceStub(channel, callOptions);
        }
      };
    return ClientSystemServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ClientSystemServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ClientSystemServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ClientSystemServiceBlockingStub>() {
        @java.lang.Override
        public ClientSystemServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ClientSystemServiceBlockingStub(channel, callOptions);
        }
      };
    return ClientSystemServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ClientSystemServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ClientSystemServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ClientSystemServiceFutureStub>() {
        @java.lang.Override
        public ClientSystemServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ClientSystemServiceFutureStub(channel, callOptions);
        }
      };
    return ClientSystemServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ClientSystemServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 客户系统列表查询
     * </pre>
     */
    public void listClientSystems(com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListClientSystemsMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListClientSystemsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsReply>(
                  this, METHODID_LIST_CLIENT_SYSTEMS)))
          .build();
    }
  }

  /**
   */
  public static final class ClientSystemServiceStub extends io.grpc.stub.AbstractAsyncStub<ClientSystemServiceStub> {
    private ClientSystemServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ClientSystemServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ClientSystemServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 客户系统列表查询
     * </pre>
     */
    public void listClientSystems(com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListClientSystemsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ClientSystemServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ClientSystemServiceBlockingStub> {
    private ClientSystemServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ClientSystemServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ClientSystemServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 客户系统列表查询
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsReply listClientSystems(com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListClientSystemsMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ClientSystemServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ClientSystemServiceFutureStub> {
    private ClientSystemServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ClientSystemServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ClientSystemServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 客户系统列表查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsReply> listClientSystems(
        com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListClientSystemsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_CLIENT_SYSTEMS = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ClientSystemServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ClientSystemServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_CLIENT_SYSTEMS:
          serviceImpl.listClientSystems((com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.ListClientSystemsReply>) responseObserver);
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

  private static abstract class ClientSystemServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ClientSystemServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.senseauto.iag.v2x.auth.center.client.grpc.ClientSystemProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ClientSystemService");
    }
  }

  private static final class ClientSystemServiceFileDescriptorSupplier
      extends ClientSystemServiceBaseDescriptorSupplier {
    ClientSystemServiceFileDescriptorSupplier() {}
  }

  private static final class ClientSystemServiceMethodDescriptorSupplier
      extends ClientSystemServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ClientSystemServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ClientSystemServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ClientSystemServiceFileDescriptorSupplier())
              .addMethod(getListClientSystemsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
