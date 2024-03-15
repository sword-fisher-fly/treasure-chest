package com.senseauto.iag.v2x.auth.center.client.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-auth-center/menu.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MenuServiceGrpc {

  private MenuServiceGrpc() {}

  public static final String SERVICE_NAME = "com.senseauto.iag.v2x.auth.function.MenuService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuReply> getInitMenuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "InitMenu",
      requestType = com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuRequest.class,
      responseType = com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuRequest,
      com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuReply> getInitMenuMethod() {
    io.grpc.MethodDescriptor<com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuRequest, com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuReply> getInitMenuMethod;
    if ((getInitMenuMethod = MenuServiceGrpc.getInitMenuMethod) == null) {
      synchronized (MenuServiceGrpc.class) {
        if ((getInitMenuMethod = MenuServiceGrpc.getInitMenuMethod) == null) {
          MenuServiceGrpc.getInitMenuMethod = getInitMenuMethod =
              io.grpc.MethodDescriptor.<com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuRequest, com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "InitMenu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuReply.getDefaultInstance()))
              .setSchemaDescriptor(new MenuServiceMethodDescriptorSupplier("InitMenu"))
              .build();
        }
      }
    }
    return getInitMenuMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MenuServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MenuServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MenuServiceStub>() {
        @java.lang.Override
        public MenuServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MenuServiceStub(channel, callOptions);
        }
      };
    return MenuServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MenuServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MenuServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MenuServiceBlockingStub>() {
        @java.lang.Override
        public MenuServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MenuServiceBlockingStub(channel, callOptions);
        }
      };
    return MenuServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MenuServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MenuServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MenuServiceFutureStub>() {
        @java.lang.Override
        public MenuServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MenuServiceFutureStub(channel, callOptions);
        }
      };
    return MenuServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MenuServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 初始化菜单信息
     * </pre>
     */
    public void initMenu(com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInitMenuMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getInitMenuMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuRequest,
                com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuReply>(
                  this, METHODID_INIT_MENU)))
          .build();
    }
  }

  /**
   */
  public static final class MenuServiceStub extends io.grpc.stub.AbstractAsyncStub<MenuServiceStub> {
    private MenuServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MenuServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MenuServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 初始化菜单信息
     * </pre>
     */
    public void initMenu(com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuRequest request,
        io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInitMenuMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MenuServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MenuServiceBlockingStub> {
    private MenuServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MenuServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MenuServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 初始化菜单信息
     * </pre>
     */
    public com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuReply initMenu(com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInitMenuMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MenuServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MenuServiceFutureStub> {
    private MenuServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MenuServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MenuServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 初始化菜单信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuReply> initMenu(
        com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInitMenuMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_INIT_MENU = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MenuServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MenuServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_INIT_MENU:
          serviceImpl.initMenu((com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuRequest) request,
              (io.grpc.stub.StreamObserver<com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.InitMenuReply>) responseObserver);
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

  private static abstract class MenuServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MenuServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.senseauto.iag.v2x.auth.center.client.grpc.MenuProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MenuService");
    }
  }

  private static final class MenuServiceFileDescriptorSupplier
      extends MenuServiceBaseDescriptorSupplier {
    MenuServiceFileDescriptorSupplier() {}
  }

  private static final class MenuServiceMethodDescriptorSupplier
      extends MenuServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MenuServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MenuServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MenuServiceFileDescriptorSupplier())
              .addMethod(getInitMenuMethod())
              .build();
        }
      }
    }
    return result;
  }
}
