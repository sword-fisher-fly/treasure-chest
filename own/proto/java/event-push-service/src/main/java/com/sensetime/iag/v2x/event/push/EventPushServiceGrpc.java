package com.sensetime.iag.v2x.event.push;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: event-push-service/event.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class EventPushServiceGrpc {

  private EventPushServiceGrpc() {}

  public static final String SERVICE_NAME = "sensetime.beacon.app.event.push.v1.EventPushService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.ListEventsRequest,
      com.sensetime.iag.v2x.event.push.EventProtos.ListEventsReply> getListEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListEvents",
      requestType = com.sensetime.iag.v2x.event.push.EventProtos.ListEventsRequest.class,
      responseType = com.sensetime.iag.v2x.event.push.EventProtos.ListEventsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.ListEventsRequest,
      com.sensetime.iag.v2x.event.push.EventProtos.ListEventsReply> getListEventsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.ListEventsRequest, com.sensetime.iag.v2x.event.push.EventProtos.ListEventsReply> getListEventsMethod;
    if ((getListEventsMethod = EventPushServiceGrpc.getListEventsMethod) == null) {
      synchronized (EventPushServiceGrpc.class) {
        if ((getListEventsMethod = EventPushServiceGrpc.getListEventsMethod) == null) {
          EventPushServiceGrpc.getListEventsMethod = getListEventsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.event.push.EventProtos.ListEventsRequest, com.sensetime.iag.v2x.event.push.EventProtos.ListEventsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventProtos.ListEventsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventProtos.ListEventsReply.getDefaultInstance()))
              .setSchemaDescriptor(new EventPushServiceMethodDescriptorSupplier("ListEvents"))
              .build();
        }
      }
    }
    return getListEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.EventSearchRequest,
      com.sensetime.iag.v2x.event.push.EventProtos.EventSearchReply> getSearchEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SearchEvents",
      requestType = com.sensetime.iag.v2x.event.push.EventProtos.EventSearchRequest.class,
      responseType = com.sensetime.iag.v2x.event.push.EventProtos.EventSearchReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.EventSearchRequest,
      com.sensetime.iag.v2x.event.push.EventProtos.EventSearchReply> getSearchEventsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.EventSearchRequest, com.sensetime.iag.v2x.event.push.EventProtos.EventSearchReply> getSearchEventsMethod;
    if ((getSearchEventsMethod = EventPushServiceGrpc.getSearchEventsMethod) == null) {
      synchronized (EventPushServiceGrpc.class) {
        if ((getSearchEventsMethod = EventPushServiceGrpc.getSearchEventsMethod) == null) {
          EventPushServiceGrpc.getSearchEventsMethod = getSearchEventsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.event.push.EventProtos.EventSearchRequest, com.sensetime.iag.v2x.event.push.EventProtos.EventSearchReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SearchEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventProtos.EventSearchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventProtos.EventSearchReply.getDefaultInstance()))
              .setSchemaDescriptor(new EventPushServiceMethodDescriptorSupplier("SearchEvents"))
              .build();
        }
      }
    }
    return getSearchEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.EventAddRequest,
      com.sensetime.iag.v2x.event.push.EventProtos.EventAddReply> getAddEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AddEvent",
      requestType = com.sensetime.iag.v2x.event.push.EventProtos.EventAddRequest.class,
      responseType = com.sensetime.iag.v2x.event.push.EventProtos.EventAddReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.EventAddRequest,
      com.sensetime.iag.v2x.event.push.EventProtos.EventAddReply> getAddEventMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.EventAddRequest, com.sensetime.iag.v2x.event.push.EventProtos.EventAddReply> getAddEventMethod;
    if ((getAddEventMethod = EventPushServiceGrpc.getAddEventMethod) == null) {
      synchronized (EventPushServiceGrpc.class) {
        if ((getAddEventMethod = EventPushServiceGrpc.getAddEventMethod) == null) {
          EventPushServiceGrpc.getAddEventMethod = getAddEventMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.event.push.EventProtos.EventAddRequest, com.sensetime.iag.v2x.event.push.EventProtos.EventAddReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AddEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventProtos.EventAddRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventProtos.EventAddReply.getDefaultInstance()))
              .setSchemaDescriptor(new EventPushServiceMethodDescriptorSupplier("AddEvent"))
              .build();
        }
      }
    }
    return getAddEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsRequest,
      com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsReply> getInvalidEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "InvalidEvents",
      requestType = com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsRequest.class,
      responseType = com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsRequest,
      com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsReply> getInvalidEventsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsRequest, com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsReply> getInvalidEventsMethod;
    if ((getInvalidEventsMethod = EventPushServiceGrpc.getInvalidEventsMethod) == null) {
      synchronized (EventPushServiceGrpc.class) {
        if ((getInvalidEventsMethod = EventPushServiceGrpc.getInvalidEventsMethod) == null) {
          EventPushServiceGrpc.getInvalidEventsMethod = getInvalidEventsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsRequest, com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "InvalidEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsReply.getDefaultInstance()))
              .setSchemaDescriptor(new EventPushServiceMethodDescriptorSupplier("InvalidEvents"))
              .build();
        }
      }
    }
    return getInvalidEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsRequest,
      com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsReply> getDeleteEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteEvents",
      requestType = com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsRequest.class,
      responseType = com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsRequest,
      com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsReply> getDeleteEventsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsRequest, com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsReply> getDeleteEventsMethod;
    if ((getDeleteEventsMethod = EventPushServiceGrpc.getDeleteEventsMethod) == null) {
      synchronized (EventPushServiceGrpc.class) {
        if ((getDeleteEventsMethod = EventPushServiceGrpc.getDeleteEventsMethod) == null) {
          EventPushServiceGrpc.getDeleteEventsMethod = getDeleteEventsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsRequest, com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsReply.getDefaultInstance()))
              .setSchemaDescriptor(new EventPushServiceMethodDescriptorSupplier("DeleteEvents"))
              .build();
        }
      }
    }
    return getDeleteEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsRequest,
      com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsReply> getEventStatisticsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EventStatistics",
      requestType = com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsRequest.class,
      responseType = com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsRequest,
      com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsReply> getEventStatisticsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsRequest, com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsReply> getEventStatisticsMethod;
    if ((getEventStatisticsMethod = EventPushServiceGrpc.getEventStatisticsMethod) == null) {
      synchronized (EventPushServiceGrpc.class) {
        if ((getEventStatisticsMethod = EventPushServiceGrpc.getEventStatisticsMethod) == null) {
          EventPushServiceGrpc.getEventStatisticsMethod = getEventStatisticsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsRequest, com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EventStatistics"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsReply.getDefaultInstance()))
              .setSchemaDescriptor(new EventPushServiceMethodDescriptorSupplier("EventStatistics"))
              .build();
        }
      }
    }
    return getEventStatisticsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.EventTypesRequest,
      com.sensetime.iag.v2x.event.push.EventProtos.EventTypesReply> getEventTypesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EventTypes",
      requestType = com.sensetime.iag.v2x.event.push.EventProtos.EventTypesRequest.class,
      responseType = com.sensetime.iag.v2x.event.push.EventProtos.EventTypesReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.EventTypesRequest,
      com.sensetime.iag.v2x.event.push.EventProtos.EventTypesReply> getEventTypesMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.event.push.EventProtos.EventTypesRequest, com.sensetime.iag.v2x.event.push.EventProtos.EventTypesReply> getEventTypesMethod;
    if ((getEventTypesMethod = EventPushServiceGrpc.getEventTypesMethod) == null) {
      synchronized (EventPushServiceGrpc.class) {
        if ((getEventTypesMethod = EventPushServiceGrpc.getEventTypesMethod) == null) {
          EventPushServiceGrpc.getEventTypesMethod = getEventTypesMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.event.push.EventProtos.EventTypesRequest, com.sensetime.iag.v2x.event.push.EventProtos.EventTypesReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EventTypes"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventProtos.EventTypesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.event.push.EventProtos.EventTypesReply.getDefaultInstance()))
              .setSchemaDescriptor(new EventPushServiceMethodDescriptorSupplier("EventTypes"))
              .build();
        }
      }
    }
    return getEventTypesMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static EventPushServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EventPushServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EventPushServiceStub>() {
        @java.lang.Override
        public EventPushServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EventPushServiceStub(channel, callOptions);
        }
      };
    return EventPushServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static EventPushServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EventPushServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EventPushServiceBlockingStub>() {
        @java.lang.Override
        public EventPushServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EventPushServiceBlockingStub(channel, callOptions);
        }
      };
    return EventPushServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static EventPushServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EventPushServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EventPushServiceFutureStub>() {
        @java.lang.Override
        public EventPushServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EventPushServiceFutureStub(channel, callOptions);
        }
      };
    return EventPushServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class EventPushServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 查询Event事件列表
     * </pre>
     */
    public void listEvents(com.sensetime.iag.v2x.event.push.EventProtos.ListEventsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.ListEventsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListEventsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 事件搜索
     * </pre>
     */
    public void searchEvents(com.sensetime.iag.v2x.event.push.EventProtos.EventSearchRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.EventSearchReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSearchEventsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 新增事件
     * </pre>
     */
    public void addEvent(com.sensetime.iag.v2x.event.push.EventProtos.EventAddRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.EventAddReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAddEventMethod(), responseObserver);
    }

    /**
     * <pre>
     * 事件失效
     * </pre>
     */
    public void invalidEvents(com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInvalidEventsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除事件
     * </pre>
     */
    public void deleteEvents(com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteEventsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 当日事件统计
     * </pre>
     */
    public void eventStatistics(com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEventStatisticsMethod(), responseObserver);
    }

    /**
     */
    public void eventTypes(com.sensetime.iag.v2x.event.push.EventProtos.EventTypesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.EventTypesReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEventTypesMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListEventsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.event.push.EventProtos.ListEventsRequest,
                com.sensetime.iag.v2x.event.push.EventProtos.ListEventsReply>(
                  this, METHODID_LIST_EVENTS)))
          .addMethod(
            getSearchEventsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.event.push.EventProtos.EventSearchRequest,
                com.sensetime.iag.v2x.event.push.EventProtos.EventSearchReply>(
                  this, METHODID_SEARCH_EVENTS)))
          .addMethod(
            getAddEventMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.event.push.EventProtos.EventAddRequest,
                com.sensetime.iag.v2x.event.push.EventProtos.EventAddReply>(
                  this, METHODID_ADD_EVENT)))
          .addMethod(
            getInvalidEventsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsRequest,
                com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsReply>(
                  this, METHODID_INVALID_EVENTS)))
          .addMethod(
            getDeleteEventsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsRequest,
                com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsReply>(
                  this, METHODID_DELETE_EVENTS)))
          .addMethod(
            getEventStatisticsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsRequest,
                com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsReply>(
                  this, METHODID_EVENT_STATISTICS)))
          .addMethod(
            getEventTypesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.event.push.EventProtos.EventTypesRequest,
                com.sensetime.iag.v2x.event.push.EventProtos.EventTypesReply>(
                  this, METHODID_EVENT_TYPES)))
          .build();
    }
  }

  /**
   */
  public static final class EventPushServiceStub extends io.grpc.stub.AbstractAsyncStub<EventPushServiceStub> {
    private EventPushServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EventPushServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EventPushServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询Event事件列表
     * </pre>
     */
    public void listEvents(com.sensetime.iag.v2x.event.push.EventProtos.ListEventsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.ListEventsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 事件搜索
     * </pre>
     */
    public void searchEvents(com.sensetime.iag.v2x.event.push.EventProtos.EventSearchRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.EventSearchReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSearchEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 新增事件
     * </pre>
     */
    public void addEvent(com.sensetime.iag.v2x.event.push.EventProtos.EventAddRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.EventAddReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAddEventMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 事件失效
     * </pre>
     */
    public void invalidEvents(com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInvalidEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除事件
     * </pre>
     */
    public void deleteEvents(com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 当日事件统计
     * </pre>
     */
    public void eventStatistics(com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEventStatisticsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void eventTypes(com.sensetime.iag.v2x.event.push.EventProtos.EventTypesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.EventTypesReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEventTypesMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class EventPushServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<EventPushServiceBlockingStub> {
    private EventPushServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EventPushServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EventPushServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询Event事件列表
     * </pre>
     */
    public com.sensetime.iag.v2x.event.push.EventProtos.ListEventsReply listEvents(com.sensetime.iag.v2x.event.push.EventProtos.ListEventsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListEventsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 事件搜索
     * </pre>
     */
    public com.sensetime.iag.v2x.event.push.EventProtos.EventSearchReply searchEvents(com.sensetime.iag.v2x.event.push.EventProtos.EventSearchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSearchEventsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 新增事件
     * </pre>
     */
    public com.sensetime.iag.v2x.event.push.EventProtos.EventAddReply addEvent(com.sensetime.iag.v2x.event.push.EventProtos.EventAddRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAddEventMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 事件失效
     * </pre>
     */
    public com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsReply invalidEvents(com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInvalidEventsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除事件
     * </pre>
     */
    public com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsReply deleteEvents(com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteEventsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 当日事件统计
     * </pre>
     */
    public com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsReply eventStatistics(com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEventStatisticsMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sensetime.iag.v2x.event.push.EventProtos.EventTypesReply eventTypes(com.sensetime.iag.v2x.event.push.EventProtos.EventTypesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEventTypesMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class EventPushServiceFutureStub extends io.grpc.stub.AbstractFutureStub<EventPushServiceFutureStub> {
    private EventPushServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EventPushServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EventPushServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询Event事件列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.event.push.EventProtos.ListEventsReply> listEvents(
        com.sensetime.iag.v2x.event.push.EventProtos.ListEventsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListEventsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 事件搜索
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.event.push.EventProtos.EventSearchReply> searchEvents(
        com.sensetime.iag.v2x.event.push.EventProtos.EventSearchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSearchEventsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 新增事件
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.event.push.EventProtos.EventAddReply> addEvent(
        com.sensetime.iag.v2x.event.push.EventProtos.EventAddRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAddEventMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 事件失效
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsReply> invalidEvents(
        com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInvalidEventsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除事件
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsReply> deleteEvents(
        com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteEventsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 当日事件统计
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsReply> eventStatistics(
        com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEventStatisticsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.event.push.EventProtos.EventTypesReply> eventTypes(
        com.sensetime.iag.v2x.event.push.EventProtos.EventTypesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEventTypesMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_EVENTS = 0;
  private static final int METHODID_SEARCH_EVENTS = 1;
  private static final int METHODID_ADD_EVENT = 2;
  private static final int METHODID_INVALID_EVENTS = 3;
  private static final int METHODID_DELETE_EVENTS = 4;
  private static final int METHODID_EVENT_STATISTICS = 5;
  private static final int METHODID_EVENT_TYPES = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final EventPushServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(EventPushServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_EVENTS:
          serviceImpl.listEvents((com.sensetime.iag.v2x.event.push.EventProtos.ListEventsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.ListEventsReply>) responseObserver);
          break;
        case METHODID_SEARCH_EVENTS:
          serviceImpl.searchEvents((com.sensetime.iag.v2x.event.push.EventProtos.EventSearchRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.EventSearchReply>) responseObserver);
          break;
        case METHODID_ADD_EVENT:
          serviceImpl.addEvent((com.sensetime.iag.v2x.event.push.EventProtos.EventAddRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.EventAddReply>) responseObserver);
          break;
        case METHODID_INVALID_EVENTS:
          serviceImpl.invalidEvents((com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.InvalidEventsReply>) responseObserver);
          break;
        case METHODID_DELETE_EVENTS:
          serviceImpl.deleteEvents((com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.DeleteEventsReply>) responseObserver);
          break;
        case METHODID_EVENT_STATISTICS:
          serviceImpl.eventStatistics((com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.EventStatisticsReply>) responseObserver);
          break;
        case METHODID_EVENT_TYPES:
          serviceImpl.eventTypes((com.sensetime.iag.v2x.event.push.EventProtos.EventTypesRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.event.push.EventProtos.EventTypesReply>) responseObserver);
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

  private static abstract class EventPushServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    EventPushServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.event.push.EventProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("EventPushService");
    }
  }

  private static final class EventPushServiceFileDescriptorSupplier
      extends EventPushServiceBaseDescriptorSupplier {
    EventPushServiceFileDescriptorSupplier() {}
  }

  private static final class EventPushServiceMethodDescriptorSupplier
      extends EventPushServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    EventPushServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (EventPushServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new EventPushServiceFileDescriptorSupplier())
              .addMethod(getListEventsMethod())
              .addMethod(getSearchEventsMethod())
              .addMethod(getAddEventMethod())
              .addMethod(getInvalidEventsMethod())
              .addMethod(getDeleteEventsMethod())
              .addMethod(getEventStatisticsMethod())
              .addMethod(getEventTypesMethod())
              .build();
        }
      }
    }
    return result;
  }
}
