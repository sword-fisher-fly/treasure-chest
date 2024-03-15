package com.sensetime.iag.v2x.event.push;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: event-push-service/event-push-rules.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class EventPushRulesServiceGrpc {

  private EventPushRulesServiceGrpc() {}

  public static final String SERVICE_NAME = "sensetime.beacon.app.event.push.rule.v1.EventPushRulesService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesRequest,
      com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesReply> getSearchRulesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SearchRules",
      requestType = com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesRequest.class,
      responseType = com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesRequest,
      com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesReply> getSearchRulesMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesRequest, com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesReply> getSearchRulesMethod;
    if ((getSearchRulesMethod = EventPushRulesServiceGrpc.getSearchRulesMethod) == null) {
      synchronized (EventPushRulesServiceGrpc.class) {
        if ((getSearchRulesMethod = EventPushRulesServiceGrpc.getSearchRulesMethod) == null) {
          EventPushRulesServiceGrpc.getSearchRulesMethod = getSearchRulesMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesRequest, com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SearchRules"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesReply.getDefaultInstance()))
              .setSchemaDescriptor(new EventPushRulesServiceMethodDescriptorSupplier("SearchRules"))
              .build();
        }
      }
    }
    return getSearchRulesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailRequest,
      com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailReply> getRuleDetailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RuleDetail",
      requestType = com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailRequest.class,
      responseType = com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailRequest,
      com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailReply> getRuleDetailMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailRequest, com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailReply> getRuleDetailMethod;
    if ((getRuleDetailMethod = EventPushRulesServiceGrpc.getRuleDetailMethod) == null) {
      synchronized (EventPushRulesServiceGrpc.class) {
        if ((getRuleDetailMethod = EventPushRulesServiceGrpc.getRuleDetailMethod) == null) {
          EventPushRulesServiceGrpc.getRuleDetailMethod = getRuleDetailMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailRequest, com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RuleDetail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailReply.getDefaultInstance()))
              .setSchemaDescriptor(new EventPushRulesServiceMethodDescriptorSupplier("RuleDetail"))
              .build();
        }
      }
    }
    return getRuleDetailMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditRequest,
      com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditReply> getEditRuleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EditRule",
      requestType = com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditRequest.class,
      responseType = com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditRequest,
      com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditReply> getEditRuleMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditRequest, com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditReply> getEditRuleMethod;
    if ((getEditRuleMethod = EventPushRulesServiceGrpc.getEditRuleMethod) == null) {
      synchronized (EventPushRulesServiceGrpc.class) {
        if ((getEditRuleMethod = EventPushRulesServiceGrpc.getEditRuleMethod) == null) {
          EventPushRulesServiceGrpc.getEditRuleMethod = getEditRuleMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditRequest, com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EditRule"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditReply.getDefaultInstance()))
              .setSchemaDescriptor(new EventPushRulesServiceMethodDescriptorSupplier("EditRule"))
              .build();
        }
      }
    }
    return getEditRuleMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static EventPushRulesServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EventPushRulesServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EventPushRulesServiceStub>() {
        @java.lang.Override
        public EventPushRulesServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EventPushRulesServiceStub(channel, callOptions);
        }
      };
    return EventPushRulesServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static EventPushRulesServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EventPushRulesServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EventPushRulesServiceBlockingStub>() {
        @java.lang.Override
        public EventPushRulesServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EventPushRulesServiceBlockingStub(channel, callOptions);
        }
      };
    return EventPushRulesServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static EventPushRulesServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EventPushRulesServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EventPushRulesServiceFutureStub>() {
        @java.lang.Override
        public EventPushRulesServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EventPushRulesServiceFutureStub(channel, callOptions);
        }
      };
    return EventPushRulesServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class EventPushRulesServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void searchRules(com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSearchRulesMethod(), responseObserver);
    }

    /**
     */
    public void ruleDetail(com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRuleDetailMethod(), responseObserver);
    }

    /**
     */
    public void editRule(com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEditRuleMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getSearchRulesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesRequest,
                com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesReply>(
                  this, METHODID_SEARCH_RULES)))
          .addMethod(
            getRuleDetailMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailRequest,
                com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailReply>(
                  this, METHODID_RULE_DETAIL)))
          .addMethod(
            getEditRuleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditRequest,
                com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditReply>(
                  this, METHODID_EDIT_RULE)))
          .build();
    }
  }

  /**
   */
  public static final class EventPushRulesServiceStub extends io.grpc.stub.AbstractAsyncStub<EventPushRulesServiceStub> {
    private EventPushRulesServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EventPushRulesServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EventPushRulesServiceStub(channel, callOptions);
    }

    /**
     */
    public void searchRules(com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSearchRulesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void ruleDetail(com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRuleDetailMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void editRule(com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEditRuleMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class EventPushRulesServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<EventPushRulesServiceBlockingStub> {
    private EventPushRulesServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EventPushRulesServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EventPushRulesServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesReply searchRules(com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSearchRulesMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailReply ruleDetail(com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRuleDetailMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditReply editRule(com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEditRuleMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class EventPushRulesServiceFutureStub extends io.grpc.stub.AbstractFutureStub<EventPushRulesServiceFutureStub> {
    private EventPushRulesServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EventPushRulesServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EventPushRulesServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesReply> searchRules(
        com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSearchRulesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailReply> ruleDetail(
        com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRuleDetailMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditReply> editRule(
        com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEditRuleMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SEARCH_RULES = 0;
  private static final int METHODID_RULE_DETAIL = 1;
  private static final int METHODID_EDIT_RULE = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final EventPushRulesServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(EventPushRulesServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SEARCH_RULES:
          serviceImpl.searchRules((com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.EventPushRulesReply>) responseObserver);
          break;
        case METHODID_RULE_DETAIL:
          serviceImpl.ruleDetail((com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRuleDetailReply>) responseObserver);
          break;
        case METHODID_EDIT_RULE:
          serviceImpl.editRule((com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventPushRuleProtos.PushedRulesEditReply>) responseObserver);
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

  private static abstract class EventPushRulesServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    EventPushRulesServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.event.push.EventPushRuleProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("EventPushRulesService");
    }
  }

  private static final class EventPushRulesServiceFileDescriptorSupplier
      extends EventPushRulesServiceBaseDescriptorSupplier {
    EventPushRulesServiceFileDescriptorSupplier() {}
  }

  private static final class EventPushRulesServiceMethodDescriptorSupplier
      extends EventPushRulesServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    EventPushRulesServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (EventPushRulesServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new EventPushRulesServiceFileDescriptorSupplier())
              .addMethod(getSearchRulesMethod())
              .addMethod(getRuleDetailMethod())
              .addMethod(getEditRuleMethod())
              .build();
        }
      }
    }
    return result;
  }
}
