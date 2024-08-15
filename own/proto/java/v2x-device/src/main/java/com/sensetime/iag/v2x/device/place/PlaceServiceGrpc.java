package com.sensetime.iag.v2x.device.place;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 点位管理相关接口
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-device/place.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PlaceServiceGrpc {

  private PlaceServiceGrpc() {}

  public static final String SERVICE_NAME = "com.sensetime.iag.v2x.device.place.PlaceService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.NewPlaceRequest,
      com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceAddReply> getNewPlaceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewPlace",
      requestType = com.sensetime.iag.v2x.device.place.PlaceProtos.NewPlaceRequest.class,
      responseType = com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceAddReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.NewPlaceRequest,
      com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceAddReply> getNewPlaceMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.NewPlaceRequest, com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceAddReply> getNewPlaceMethod;
    if ((getNewPlaceMethod = PlaceServiceGrpc.getNewPlaceMethod) == null) {
      synchronized (PlaceServiceGrpc.class) {
        if ((getNewPlaceMethod = PlaceServiceGrpc.getNewPlaceMethod) == null) {
          PlaceServiceGrpc.getNewPlaceMethod = getNewPlaceMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.place.PlaceProtos.NewPlaceRequest, com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceAddReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewPlace"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.place.PlaceProtos.NewPlaceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceAddReply.getDefaultInstance()))
              .setSchemaDescriptor(new PlaceServiceMethodDescriptorSupplier("NewPlace"))
              .build();
        }
      }
    }
    return getNewPlaceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceRequest,
      com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceReply> getListPlacesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListPlaces",
      requestType = com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceRequest.class,
      responseType = com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceRequest,
      com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceReply> getListPlacesMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceRequest, com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceReply> getListPlacesMethod;
    if ((getListPlacesMethod = PlaceServiceGrpc.getListPlacesMethod) == null) {
      synchronized (PlaceServiceGrpc.class) {
        if ((getListPlacesMethod = PlaceServiceGrpc.getListPlacesMethod) == null) {
          PlaceServiceGrpc.getListPlacesMethod = getListPlacesMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceRequest, com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListPlaces"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceReply.getDefaultInstance()))
              .setSchemaDescriptor(new PlaceServiceMethodDescriptorSupplier("ListPlaces"))
              .build();
        }
      }
    }
    return getListPlacesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceRequest,
      com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceReply> getUpdatePlaceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdatePlace",
      requestType = com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceRequest.class,
      responseType = com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceRequest,
      com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceReply> getUpdatePlaceMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceRequest, com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceReply> getUpdatePlaceMethod;
    if ((getUpdatePlaceMethod = PlaceServiceGrpc.getUpdatePlaceMethod) == null) {
      synchronized (PlaceServiceGrpc.class) {
        if ((getUpdatePlaceMethod = PlaceServiceGrpc.getUpdatePlaceMethod) == null) {
          PlaceServiceGrpc.getUpdatePlaceMethod = getUpdatePlaceMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceRequest, com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdatePlace"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceReply.getDefaultInstance()))
              .setSchemaDescriptor(new PlaceServiceMethodDescriptorSupplier("UpdatePlace"))
              .build();
        }
      }
    }
    return getUpdatePlaceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceRequest,
      com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceReply> getDeletePlaceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeletePlace",
      requestType = com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceRequest.class,
      responseType = com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceRequest,
      com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceReply> getDeletePlaceMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceRequest, com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceReply> getDeletePlaceMethod;
    if ((getDeletePlaceMethod = PlaceServiceGrpc.getDeletePlaceMethod) == null) {
      synchronized (PlaceServiceGrpc.class) {
        if ((getDeletePlaceMethod = PlaceServiceGrpc.getDeletePlaceMethod) == null) {
          PlaceServiceGrpc.getDeletePlaceMethod = getDeletePlaceMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceRequest, com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeletePlace"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceReply.getDefaultInstance()))
              .setSchemaDescriptor(new PlaceServiceMethodDescriptorSupplier("DeletePlace"))
              .build();
        }
      }
    }
    return getDeletePlaceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceRequest,
      com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceReply> getGetPlaceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPlace",
      requestType = com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceRequest.class,
      responseType = com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceRequest,
      com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceReply> getGetPlaceMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceRequest, com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceReply> getGetPlaceMethod;
    if ((getGetPlaceMethod = PlaceServiceGrpc.getGetPlaceMethod) == null) {
      synchronized (PlaceServiceGrpc.class) {
        if ((getGetPlaceMethod = PlaceServiceGrpc.getGetPlaceMethod) == null) {
          PlaceServiceGrpc.getGetPlaceMethod = getGetPlaceMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceRequest, com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPlace"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceReply.getDefaultInstance()))
              .setSchemaDescriptor(new PlaceServiceMethodDescriptorSupplier("GetPlace"))
              .build();
        }
      }
    }
    return getGetPlaceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesRequest,
      com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesReply> getListPlaceNamesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListPlaceNames",
      requestType = com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesRequest.class,
      responseType = com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesRequest,
      com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesReply> getListPlaceNamesMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesRequest, com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesReply> getListPlaceNamesMethod;
    if ((getListPlaceNamesMethod = PlaceServiceGrpc.getListPlaceNamesMethod) == null) {
      synchronized (PlaceServiceGrpc.class) {
        if ((getListPlaceNamesMethod = PlaceServiceGrpc.getListPlaceNamesMethod) == null) {
          PlaceServiceGrpc.getListPlaceNamesMethod = getListPlaceNamesMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesRequest, com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListPlaceNames"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesReply.getDefaultInstance()))
              .setSchemaDescriptor(new PlaceServiceMethodDescriptorSupplier("ListPlaceNames"))
              .build();
        }
      }
    }
    return getListPlaceNamesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportPlacesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ImportPlaces",
      requestType = com.google.api.HttpBody.class,
      responseType = com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportPlacesMethod() {
    io.grpc.MethodDescriptor<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportPlacesMethod;
    if ((getImportPlacesMethod = PlaceServiceGrpc.getImportPlacesMethod) == null) {
      synchronized (PlaceServiceGrpc.class) {
        if ((getImportPlacesMethod = PlaceServiceGrpc.getImportPlacesMethod) == null) {
          PlaceServiceGrpc.getImportPlacesMethod = getImportPlacesMethod =
              io.grpc.MethodDescriptor.<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ImportPlaces"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.api.HttpBody.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.getDefaultInstance()))
              .setSchemaDescriptor(new PlaceServiceMethodDescriptorSupplier("ImportPlaces"))
              .build();
        }
      }
    }
    return getImportPlacesMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PlaceServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PlaceServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PlaceServiceStub>() {
        @java.lang.Override
        public PlaceServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PlaceServiceStub(channel, callOptions);
        }
      };
    return PlaceServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PlaceServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PlaceServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PlaceServiceBlockingStub>() {
        @java.lang.Override
        public PlaceServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PlaceServiceBlockingStub(channel, callOptions);
        }
      };
    return PlaceServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PlaceServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PlaceServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PlaceServiceFutureStub>() {
        @java.lang.Override
        public PlaceServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PlaceServiceFutureStub(channel, callOptions);
        }
      };
    return PlaceServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 点位管理相关接口
   * </pre>
   */
  public static abstract class PlaceServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 添加点位信息
     * </pre>
     */
    public void newPlace(com.sensetime.iag.v2x.device.place.PlaceProtos.NewPlaceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceAddReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewPlaceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取点位列表信息
     * </pre>
     */
    public void listPlaces(com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListPlacesMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新点位信息
     * </pre>
     */
    public void updatePlace(com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdatePlaceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除点位信息
     * </pre>
     */
    public void deletePlace(com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeletePlaceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查看点位详情
     * </pre>
     */
    public void getPlace(com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPlaceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 路口点位下拉列表
     * </pre>
     */
    public void listPlaceNames(com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListPlaceNamesMethod(), responseObserver);
    }

    /**
     * <pre>
     * 点位信息批量导入
     * </pre>
     */
    public void importPlaces(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getImportPlacesMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getNewPlaceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.place.PlaceProtos.NewPlaceRequest,
                com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceAddReply>(
                  this, METHODID_NEW_PLACE)))
          .addMethod(
            getListPlacesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceRequest,
                com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceReply>(
                  this, METHODID_LIST_PLACES)))
          .addMethod(
            getUpdatePlaceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceRequest,
                com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceReply>(
                  this, METHODID_UPDATE_PLACE)))
          .addMethod(
            getDeletePlaceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceRequest,
                com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceReply>(
                  this, METHODID_DELETE_PLACE)))
          .addMethod(
            getGetPlaceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceRequest,
                com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceReply>(
                  this, METHODID_GET_PLACE)))
          .addMethod(
            getListPlaceNamesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesRequest,
                com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesReply>(
                  this, METHODID_LIST_PLACE_NAMES)))
          .addMethod(
            getImportPlacesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.api.HttpBody,
                com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>(
                  this, METHODID_IMPORT_PLACES)))
          .build();
    }
  }

  /**
   * <pre>
   * 点位管理相关接口
   * </pre>
   */
  public static final class PlaceServiceStub extends io.grpc.stub.AbstractAsyncStub<PlaceServiceStub> {
    private PlaceServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PlaceServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PlaceServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 添加点位信息
     * </pre>
     */
    public void newPlace(com.sensetime.iag.v2x.device.place.PlaceProtos.NewPlaceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceAddReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewPlaceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取点位列表信息
     * </pre>
     */
    public void listPlaces(com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListPlacesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新点位信息
     * </pre>
     */
    public void updatePlace(com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdatePlaceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除点位信息
     * </pre>
     */
    public void deletePlace(com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeletePlaceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查看点位详情
     * </pre>
     */
    public void getPlace(com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPlaceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 路口点位下拉列表
     * </pre>
     */
    public void listPlaceNames(com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListPlaceNamesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 点位信息批量导入
     * </pre>
     */
    public void importPlaces(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getImportPlacesMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 点位管理相关接口
   * </pre>
   */
  public static final class PlaceServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<PlaceServiceBlockingStub> {
    private PlaceServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PlaceServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PlaceServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 添加点位信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceAddReply newPlace(com.sensetime.iag.v2x.device.place.PlaceProtos.NewPlaceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewPlaceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取点位列表信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceReply listPlaces(com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListPlacesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新点位信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceReply updatePlace(com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdatePlaceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除点位信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceReply deletePlace(com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeletePlaceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查看点位详情
     * </pre>
     */
    public com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceReply getPlace(com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPlaceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 路口点位下拉列表
     * </pre>
     */
    public com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesReply listPlaceNames(com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListPlaceNamesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 点位信息批量导入
     * </pre>
     */
    public com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo importPlaces(com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getImportPlacesMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 点位管理相关接口
   * </pre>
   */
  public static final class PlaceServiceFutureStub extends io.grpc.stub.AbstractFutureStub<PlaceServiceFutureStub> {
    private PlaceServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PlaceServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PlaceServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 添加点位信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceAddReply> newPlace(
        com.sensetime.iag.v2x.device.place.PlaceProtos.NewPlaceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewPlaceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取点位列表信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceReply> listPlaces(
        com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListPlacesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新点位信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceReply> updatePlace(
        com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdatePlaceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除点位信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceReply> deletePlace(
        com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeletePlaceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查看点位详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceReply> getPlace(
        com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPlaceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 路口点位下拉列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesReply> listPlaceNames(
        com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListPlaceNamesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 点位信息批量导入
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> importPlaces(
        com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getImportPlacesMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_NEW_PLACE = 0;
  private static final int METHODID_LIST_PLACES = 1;
  private static final int METHODID_UPDATE_PLACE = 2;
  private static final int METHODID_DELETE_PLACE = 3;
  private static final int METHODID_GET_PLACE = 4;
  private static final int METHODID_LIST_PLACE_NAMES = 5;
  private static final int METHODID_IMPORT_PLACES = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final PlaceServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(PlaceServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_NEW_PLACE:
          serviceImpl.newPlace((com.sensetime.iag.v2x.device.place.PlaceProtos.NewPlaceRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceAddReply>) responseObserver);
          break;
        case METHODID_LIST_PLACES:
          serviceImpl.listPlaces((com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.ListPlaceReply>) responseObserver);
          break;
        case METHODID_UPDATE_PLACE:
          serviceImpl.updatePlace((com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.UpdatePlaceReply>) responseObserver);
          break;
        case METHODID_DELETE_PLACE:
          serviceImpl.deletePlace((com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.DeletePlaceReply>) responseObserver);
          break;
        case METHODID_GET_PLACE:
          serviceImpl.getPlace((com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.GetPlaceReply>) responseObserver);
          break;
        case METHODID_LIST_PLACE_NAMES:
          serviceImpl.listPlaceNames((com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.place.PlaceProtos.PlaceNamesReply>) responseObserver);
          break;
        case METHODID_IMPORT_PLACES:
          serviceImpl.importPlaces((com.google.api.HttpBody) request,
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

  private static abstract class PlaceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PlaceServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.device.place.PlaceProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PlaceService");
    }
  }

  private static final class PlaceServiceFileDescriptorSupplier
      extends PlaceServiceBaseDescriptorSupplier {
    PlaceServiceFileDescriptorSupplier() {}
  }

  private static final class PlaceServiceMethodDescriptorSupplier
      extends PlaceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    PlaceServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (PlaceServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PlaceServiceFileDescriptorSupplier())
              .addMethod(getNewPlaceMethod())
              .addMethod(getListPlacesMethod())
              .addMethod(getUpdatePlaceMethod())
              .addMethod(getDeletePlaceMethod())
              .addMethod(getGetPlaceMethod())
              .addMethod(getListPlaceNamesMethod())
              .addMethod(getImportPlacesMethod())
              .build();
        }
      }
    }
    return result;
  }
}
