package com.sensetime.iag.v2x.device.area;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 区域管理相关接口
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-device/area.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AreaServiceGrpc {

  private AreaServiceGrpc() {}

  public static final String SERVICE_NAME = "com.sensetime.iag.v2x.device.area.AreaService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaReply> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaRequest.class,
      responseType = com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaReply> getListMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaRequest, com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaReply> getListMethod;
    if ((getListMethod = AreaServiceGrpc.getListMethod) == null) {
      synchronized (AreaServiceGrpc.class) {
        if ((getListMethod = AreaServiceGrpc.getListMethod) == null) {
          AreaServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaRequest, com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaReply.getDefaultInstance()))
              .setSchemaDescriptor(new AreaServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaReply> getNewAreaInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewAreaInfo",
      requestType = com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaRequest.class,
      responseType = com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaReply> getNewAreaInfoMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaRequest, com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaReply> getNewAreaInfoMethod;
    if ((getNewAreaInfoMethod = AreaServiceGrpc.getNewAreaInfoMethod) == null) {
      synchronized (AreaServiceGrpc.class) {
        if ((getNewAreaInfoMethod = AreaServiceGrpc.getNewAreaInfoMethod) == null) {
          AreaServiceGrpc.getNewAreaInfoMethod = getNewAreaInfoMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaRequest, com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewAreaInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaReply.getDefaultInstance()))
              .setSchemaDescriptor(new AreaServiceMethodDescriptorSupplier("NewAreaInfo"))
              .build();
        }
      }
    }
    return getNewAreaInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaReply> getDeleteAreaMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteArea",
      requestType = com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaRequest.class,
      responseType = com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaReply> getDeleteAreaMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaRequest, com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaReply> getDeleteAreaMethod;
    if ((getDeleteAreaMethod = AreaServiceGrpc.getDeleteAreaMethod) == null) {
      synchronized (AreaServiceGrpc.class) {
        if ((getDeleteAreaMethod = AreaServiceGrpc.getDeleteAreaMethod) == null) {
          AreaServiceGrpc.getDeleteAreaMethod = getDeleteAreaMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaRequest, com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteArea"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaReply.getDefaultInstance()))
              .setSchemaDescriptor(new AreaServiceMethodDescriptorSupplier("DeleteArea"))
              .build();
        }
      }
    }
    return getDeleteAreaMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaReply> getUpdateAreaMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateArea",
      requestType = com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaRequest.class,
      responseType = com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaReply> getUpdateAreaMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaRequest, com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaReply> getUpdateAreaMethod;
    if ((getUpdateAreaMethod = AreaServiceGrpc.getUpdateAreaMethod) == null) {
      synchronized (AreaServiceGrpc.class) {
        if ((getUpdateAreaMethod = AreaServiceGrpc.getUpdateAreaMethod) == null) {
          AreaServiceGrpc.getUpdateAreaMethod = getUpdateAreaMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaRequest, com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateArea"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaReply.getDefaultInstance()))
              .setSchemaDescriptor(new AreaServiceMethodDescriptorSupplier("UpdateArea"))
              .build();
        }
      }
    }
    return getUpdateAreaMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaReply> getGetAreaMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetArea",
      requestType = com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaRequest.class,
      responseType = com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaReply> getGetAreaMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaRequest, com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaReply> getGetAreaMethod;
    if ((getGetAreaMethod = AreaServiceGrpc.getGetAreaMethod) == null) {
      synchronized (AreaServiceGrpc.class) {
        if ((getGetAreaMethod = AreaServiceGrpc.getGetAreaMethod) == null) {
          AreaServiceGrpc.getGetAreaMethod = getGetAreaMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaRequest, com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetArea"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaReply.getDefaultInstance()))
              .setSchemaDescriptor(new AreaServiceMethodDescriptorSupplier("GetArea"))
              .build();
        }
      }
    }
    return getGetAreaMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaReply> getGetAllAreaMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAllArea",
      requestType = com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaRequest.class,
      responseType = com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaReply> getGetAllAreaMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaRequest, com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaReply> getGetAllAreaMethod;
    if ((getGetAllAreaMethod = AreaServiceGrpc.getGetAllAreaMethod) == null) {
      synchronized (AreaServiceGrpc.class) {
        if ((getGetAllAreaMethod = AreaServiceGrpc.getGetAllAreaMethod) == null) {
          AreaServiceGrpc.getGetAllAreaMethod = getGetAllAreaMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaRequest, com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAllArea"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaReply.getDefaultInstance()))
              .setSchemaDescriptor(new AreaServiceMethodDescriptorSupplier("GetAllArea"))
              .build();
        }
      }
    }
    return getGetAllAreaMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesReply> getListAreaNamesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListAreaNames",
      requestType = com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesRequest.class,
      responseType = com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesReply> getListAreaNamesMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesRequest, com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesReply> getListAreaNamesMethod;
    if ((getListAreaNamesMethod = AreaServiceGrpc.getListAreaNamesMethod) == null) {
      synchronized (AreaServiceGrpc.class) {
        if ((getListAreaNamesMethod = AreaServiceGrpc.getListAreaNamesMethod) == null) {
          AreaServiceGrpc.getListAreaNamesMethod = getListAreaNamesMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesRequest, com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListAreaNames"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesReply.getDefaultInstance()))
              .setSchemaDescriptor(new AreaServiceMethodDescriptorSupplier("ListAreaNames"))
              .build();
        }
      }
    }
    return getListAreaNamesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossReply> getListCrossByAreaIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListCrossByAreaId",
      requestType = com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossRequest.class,
      responseType = com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossRequest,
      com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossReply> getListCrossByAreaIdMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossRequest, com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossReply> getListCrossByAreaIdMethod;
    if ((getListCrossByAreaIdMethod = AreaServiceGrpc.getListCrossByAreaIdMethod) == null) {
      synchronized (AreaServiceGrpc.class) {
        if ((getListCrossByAreaIdMethod = AreaServiceGrpc.getListCrossByAreaIdMethod) == null) {
          AreaServiceGrpc.getListCrossByAreaIdMethod = getListCrossByAreaIdMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossRequest, com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListCrossByAreaId"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossReply.getDefaultInstance()))
              .setSchemaDescriptor(new AreaServiceMethodDescriptorSupplier("ListCrossByAreaId"))
              .build();
        }
      }
    }
    return getListCrossByAreaIdMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AreaServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AreaServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AreaServiceStub>() {
        @java.lang.Override
        public AreaServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AreaServiceStub(channel, callOptions);
        }
      };
    return AreaServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AreaServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AreaServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AreaServiceBlockingStub>() {
        @java.lang.Override
        public AreaServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AreaServiceBlockingStub(channel, callOptions);
        }
      };
    return AreaServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AreaServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AreaServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AreaServiceFutureStub>() {
        @java.lang.Override
        public AreaServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AreaServiceFutureStub(channel, callOptions);
        }
      };
    return AreaServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 区域管理相关接口
   * </pre>
   */
  public static abstract class AreaServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取区域列表信息
     * </pre>
     */
    public void list(com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 添加区域信息
     * </pre>
     */
    public void newAreaInfo(com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewAreaInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除区域信息
     * </pre>
     */
    public void deleteArea(com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteAreaMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新区域信息
     * </pre>
     */
    public void updateArea(com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateAreaMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查看区域信息详情
     * </pre>
     */
    public void getArea(com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAreaMethod(), responseObserver);
    }

    /**
     * <pre>
     * 区域列表页面，所有区域同时在一张图上呈现
     * </pre>
     */
    public void getAllArea(com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAllAreaMethod(), responseObserver);
    }

    /**
     * <pre>
     * 区域下拉列表
     * </pre>
     */
    public void listAreaNames(com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListAreaNamesMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据区域id查询路口列表
     * </pre>
     */
    public void listCrossByAreaId(com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListCrossByAreaIdMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaRequest,
                com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaReply>(
                  this, METHODID_LIST)))
          .addMethod(
            getNewAreaInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaRequest,
                com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaReply>(
                  this, METHODID_NEW_AREA_INFO)))
          .addMethod(
            getDeleteAreaMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaRequest,
                com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaReply>(
                  this, METHODID_DELETE_AREA)))
          .addMethod(
            getUpdateAreaMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaRequest,
                com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaReply>(
                  this, METHODID_UPDATE_AREA)))
          .addMethod(
            getGetAreaMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaRequest,
                com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaReply>(
                  this, METHODID_GET_AREA)))
          .addMethod(
            getGetAllAreaMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaRequest,
                com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaReply>(
                  this, METHODID_GET_ALL_AREA)))
          .addMethod(
            getListAreaNamesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesRequest,
                com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesReply>(
                  this, METHODID_LIST_AREA_NAMES)))
          .addMethod(
            getListCrossByAreaIdMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossRequest,
                com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossReply>(
                  this, METHODID_LIST_CROSS_BY_AREA_ID)))
          .build();
    }
  }

  /**
   * <pre>
   * 区域管理相关接口
   * </pre>
   */
  public static final class AreaServiceStub extends io.grpc.stub.AbstractAsyncStub<AreaServiceStub> {
    private AreaServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AreaServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AreaServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取区域列表信息
     * </pre>
     */
    public void list(com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 添加区域信息
     * </pre>
     */
    public void newAreaInfo(com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewAreaInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除区域信息
     * </pre>
     */
    public void deleteArea(com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteAreaMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新区域信息
     * </pre>
     */
    public void updateArea(com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateAreaMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查看区域信息详情
     * </pre>
     */
    public void getArea(com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAreaMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 区域列表页面，所有区域同时在一张图上呈现
     * </pre>
     */
    public void getAllArea(com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAllAreaMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 区域下拉列表
     * </pre>
     */
    public void listAreaNames(com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListAreaNamesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据区域id查询路口列表
     * </pre>
     */
    public void listCrossByAreaId(com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListCrossByAreaIdMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 区域管理相关接口
   * </pre>
   */
  public static final class AreaServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<AreaServiceBlockingStub> {
    private AreaServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AreaServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AreaServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取区域列表信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaReply list(com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 添加区域信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaReply newAreaInfo(com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewAreaInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除区域信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaReply deleteArea(com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteAreaMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新区域信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaReply updateArea(com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateAreaMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查看区域信息详情
     * </pre>
     */
    public com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaReply getArea(com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAreaMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 区域列表页面，所有区域同时在一张图上呈现
     * </pre>
     */
    public com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaReply getAllArea(com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAllAreaMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 区域下拉列表
     * </pre>
     */
    public com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesReply listAreaNames(com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListAreaNamesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据区域id查询路口列表
     * </pre>
     */
    public com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossReply listCrossByAreaId(com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListCrossByAreaIdMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 区域管理相关接口
   * </pre>
   */
  public static final class AreaServiceFutureStub extends io.grpc.stub.AbstractFutureStub<AreaServiceFutureStub> {
    private AreaServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AreaServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AreaServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取区域列表信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaReply> list(
        com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 添加区域信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaReply> newAreaInfo(
        com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewAreaInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除区域信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaReply> deleteArea(
        com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteAreaMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新区域信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaReply> updateArea(
        com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateAreaMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查看区域信息详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaReply> getArea(
        com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAreaMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 区域列表页面，所有区域同时在一张图上呈现
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaReply> getAllArea(
        com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAllAreaMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 区域下拉列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesReply> listAreaNames(
        com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListAreaNamesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据区域id查询路口列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossReply> listCrossByAreaId(
        com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListCrossByAreaIdMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_NEW_AREA_INFO = 1;
  private static final int METHODID_DELETE_AREA = 2;
  private static final int METHODID_UPDATE_AREA = 3;
  private static final int METHODID_GET_AREA = 4;
  private static final int METHODID_GET_ALL_AREA = 5;
  private static final int METHODID_LIST_AREA_NAMES = 6;
  private static final int METHODID_LIST_CROSS_BY_AREA_ID = 7;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AreaServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(AreaServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaReply>) responseObserver);
          break;
        case METHODID_NEW_AREA_INFO:
          serviceImpl.newAreaInfo((com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.NewAreaReply>) responseObserver);
          break;
        case METHODID_DELETE_AREA:
          serviceImpl.deleteArea((com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.DeleteAreaReply>) responseObserver);
          break;
        case METHODID_UPDATE_AREA:
          serviceImpl.updateArea((com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.UpdateAreaReply>) responseObserver);
          break;
        case METHODID_GET_AREA:
          serviceImpl.getArea((com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.GetAreaReply>) responseObserver);
          break;
        case METHODID_GET_ALL_AREA:
          serviceImpl.getAllArea((com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.GetAllAreaReply>) responseObserver);
          break;
        case METHODID_LIST_AREA_NAMES:
          serviceImpl.listAreaNames((com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.ListAreaNamesReply>) responseObserver);
          break;
        case METHODID_LIST_CROSS_BY_AREA_ID:
          serviceImpl.listCrossByAreaId((com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.area.AreaProtos.AreaCrossReply>) responseObserver);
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

  private static abstract class AreaServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AreaServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.device.area.AreaProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AreaService");
    }
  }

  private static final class AreaServiceFileDescriptorSupplier
      extends AreaServiceBaseDescriptorSupplier {
    AreaServiceFileDescriptorSupplier() {}
  }

  private static final class AreaServiceMethodDescriptorSupplier
      extends AreaServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    AreaServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (AreaServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AreaServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getNewAreaInfoMethod())
              .addMethod(getDeleteAreaMethod())
              .addMethod(getUpdateAreaMethod())
              .addMethod(getGetAreaMethod())
              .addMethod(getGetAllAreaMethod())
              .addMethod(getListAreaNamesMethod())
              .addMethod(getListCrossByAreaIdMethod())
              .build();
        }
      }
    }
    return result;
  }
}
