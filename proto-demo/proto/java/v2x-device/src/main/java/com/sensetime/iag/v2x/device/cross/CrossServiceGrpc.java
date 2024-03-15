package com.sensetime.iag.v2x.device.cross;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 路口信息服务
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-device/cross.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CrossServiceGrpc {

  private CrossServiceGrpc() {}

  public static final String SERVICE_NAME = "com.sensetime.iag.v2x.device.cross.CrossService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossRequest,
      com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossReply> getListCrossesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListCrosses",
      requestType = com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossRequest.class,
      responseType = com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossRequest,
      com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossReply> getListCrossesMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossRequest, com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossReply> getListCrossesMethod;
    if ((getListCrossesMethod = CrossServiceGrpc.getListCrossesMethod) == null) {
      synchronized (CrossServiceGrpc.class) {
        if ((getListCrossesMethod = CrossServiceGrpc.getListCrossesMethod) == null) {
          CrossServiceGrpc.getListCrossesMethod = getListCrossesMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossRequest, com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListCrosses"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossReply.getDefaultInstance()))
              .setSchemaDescriptor(new CrossServiceMethodDescriptorSupplier("ListCrosses"))
              .build();
        }
      }
    }
    return getListCrossesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.NewCrossRequest,
      com.sensetime.iag.v2x.device.cross.CrossProtos.CrossAddReply> getNewCrossMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewCross",
      requestType = com.sensetime.iag.v2x.device.cross.CrossProtos.NewCrossRequest.class,
      responseType = com.sensetime.iag.v2x.device.cross.CrossProtos.CrossAddReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.NewCrossRequest,
      com.sensetime.iag.v2x.device.cross.CrossProtos.CrossAddReply> getNewCrossMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.NewCrossRequest, com.sensetime.iag.v2x.device.cross.CrossProtos.CrossAddReply> getNewCrossMethod;
    if ((getNewCrossMethod = CrossServiceGrpc.getNewCrossMethod) == null) {
      synchronized (CrossServiceGrpc.class) {
        if ((getNewCrossMethod = CrossServiceGrpc.getNewCrossMethod) == null) {
          CrossServiceGrpc.getNewCrossMethod = getNewCrossMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.cross.CrossProtos.NewCrossRequest, com.sensetime.iag.v2x.device.cross.CrossProtos.CrossAddReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewCross"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.cross.CrossProtos.NewCrossRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.cross.CrossProtos.CrossAddReply.getDefaultInstance()))
              .setSchemaDescriptor(new CrossServiceMethodDescriptorSupplier("NewCross"))
              .build();
        }
      }
    }
    return getNewCrossMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossRequest,
      com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossReply> getDeleteCrossMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteCross",
      requestType = com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossRequest.class,
      responseType = com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossRequest,
      com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossReply> getDeleteCrossMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossRequest, com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossReply> getDeleteCrossMethod;
    if ((getDeleteCrossMethod = CrossServiceGrpc.getDeleteCrossMethod) == null) {
      synchronized (CrossServiceGrpc.class) {
        if ((getDeleteCrossMethod = CrossServiceGrpc.getDeleteCrossMethod) == null) {
          CrossServiceGrpc.getDeleteCrossMethod = getDeleteCrossMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossRequest, com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteCross"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossReply.getDefaultInstance()))
              .setSchemaDescriptor(new CrossServiceMethodDescriptorSupplier("DeleteCross"))
              .build();
        }
      }
    }
    return getDeleteCrossMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossRequest,
      com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossReply> getUpdateCrossMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateCross",
      requestType = com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossRequest.class,
      responseType = com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossRequest,
      com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossReply> getUpdateCrossMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossRequest, com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossReply> getUpdateCrossMethod;
    if ((getUpdateCrossMethod = CrossServiceGrpc.getUpdateCrossMethod) == null) {
      synchronized (CrossServiceGrpc.class) {
        if ((getUpdateCrossMethod = CrossServiceGrpc.getUpdateCrossMethod) == null) {
          CrossServiceGrpc.getUpdateCrossMethod = getUpdateCrossMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossRequest, com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateCross"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossReply.getDefaultInstance()))
              .setSchemaDescriptor(new CrossServiceMethodDescriptorSupplier("UpdateCross"))
              .build();
        }
      }
    }
    return getUpdateCrossMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossRequest,
      com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossReply> getDetailCrossMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DetailCross",
      requestType = com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossRequest.class,
      responseType = com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossRequest,
      com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossReply> getDetailCrossMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossRequest, com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossReply> getDetailCrossMethod;
    if ((getDetailCrossMethod = CrossServiceGrpc.getDetailCrossMethod) == null) {
      synchronized (CrossServiceGrpc.class) {
        if ((getDetailCrossMethod = CrossServiceGrpc.getDetailCrossMethod) == null) {
          CrossServiceGrpc.getDetailCrossMethod = getDetailCrossMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossRequest, com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DetailCross"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossReply.getDefaultInstance()))
              .setSchemaDescriptor(new CrossServiceMethodDescriptorSupplier("DetailCross"))
              .build();
        }
      }
    }
    return getDetailCrossMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesRequest,
      com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesReply> getNamesCrossMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NamesCross",
      requestType = com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesRequest.class,
      responseType = com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesRequest,
      com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesReply> getNamesCrossMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesRequest, com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesReply> getNamesCrossMethod;
    if ((getNamesCrossMethod = CrossServiceGrpc.getNamesCrossMethod) == null) {
      synchronized (CrossServiceGrpc.class) {
        if ((getNamesCrossMethod = CrossServiceGrpc.getNamesCrossMethod) == null) {
          CrossServiceGrpc.getNamesCrossMethod = getNamesCrossMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesRequest, com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NamesCross"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesReply.getDefaultInstance()))
              .setSchemaDescriptor(new CrossServiceMethodDescriptorSupplier("NamesCross"))
              .build();
        }
      }
    }
    return getNamesCrossMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportCrossesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ImportCrosses",
      requestType = com.google.api.HttpBody.class,
      responseType = com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportCrossesMethod() {
    io.grpc.MethodDescriptor<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportCrossesMethod;
    if ((getImportCrossesMethod = CrossServiceGrpc.getImportCrossesMethod) == null) {
      synchronized (CrossServiceGrpc.class) {
        if ((getImportCrossesMethod = CrossServiceGrpc.getImportCrossesMethod) == null) {
          CrossServiceGrpc.getImportCrossesMethod = getImportCrossesMethod =
              io.grpc.MethodDescriptor.<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ImportCrosses"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.api.HttpBody.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.getDefaultInstance()))
              .setSchemaDescriptor(new CrossServiceMethodDescriptorSupplier("ImportCrosses"))
              .build();
        }
      }
    }
    return getImportCrossesMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CrossServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CrossServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CrossServiceStub>() {
        @java.lang.Override
        public CrossServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CrossServiceStub(channel, callOptions);
        }
      };
    return CrossServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CrossServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CrossServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CrossServiceBlockingStub>() {
        @java.lang.Override
        public CrossServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CrossServiceBlockingStub(channel, callOptions);
        }
      };
    return CrossServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CrossServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CrossServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CrossServiceFutureStub>() {
        @java.lang.Override
        public CrossServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CrossServiceFutureStub(channel, callOptions);
        }
      };
    return CrossServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 路口信息服务
   * </pre>
   */
  public static abstract class CrossServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取路口列表信息
     * </pre>
     */
    public void listCrosses(com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListCrossesMethod(), responseObserver);
    }

    /**
     * <pre>
     * 添加路口信息
     * </pre>
     */
    public void newCross(com.sensetime.iag.v2x.device.cross.CrossProtos.NewCrossRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.CrossAddReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewCrossMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除路口信息
     * </pre>
     */
    public void deleteCross(com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteCrossMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新路口信息
     * </pre>
     */
    public void updateCross(com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateCrossMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查看路口信息详情
     * </pre>
     */
    public void detailCross(com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDetailCrossMethod(), responseObserver);
    }

    /**
     * <pre>
     * 路口下拉列表，根据路段编号进行查询
     * </pre>
     */
    public void namesCross(com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNamesCrossMethod(), responseObserver);
    }

    /**
     */
    public void importCrosses(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getImportCrossesMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListCrossesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossRequest,
                com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossReply>(
                  this, METHODID_LIST_CROSSES)))
          .addMethod(
            getNewCrossMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.cross.CrossProtos.NewCrossRequest,
                com.sensetime.iag.v2x.device.cross.CrossProtos.CrossAddReply>(
                  this, METHODID_NEW_CROSS)))
          .addMethod(
            getDeleteCrossMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossRequest,
                com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossReply>(
                  this, METHODID_DELETE_CROSS)))
          .addMethod(
            getUpdateCrossMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossRequest,
                com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossReply>(
                  this, METHODID_UPDATE_CROSS)))
          .addMethod(
            getDetailCrossMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossRequest,
                com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossReply>(
                  this, METHODID_DETAIL_CROSS)))
          .addMethod(
            getNamesCrossMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesRequest,
                com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesReply>(
                  this, METHODID_NAMES_CROSS)))
          .addMethod(
            getImportCrossesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.api.HttpBody,
                com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>(
                  this, METHODID_IMPORT_CROSSES)))
          .build();
    }
  }

  /**
   * <pre>
   * 路口信息服务
   * </pre>
   */
  public static final class CrossServiceStub extends io.grpc.stub.AbstractAsyncStub<CrossServiceStub> {
    private CrossServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CrossServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CrossServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取路口列表信息
     * </pre>
     */
    public void listCrosses(com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListCrossesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 添加路口信息
     * </pre>
     */
    public void newCross(com.sensetime.iag.v2x.device.cross.CrossProtos.NewCrossRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.CrossAddReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewCrossMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除路口信息
     * </pre>
     */
    public void deleteCross(com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteCrossMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新路口信息
     * </pre>
     */
    public void updateCross(com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateCrossMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查看路口信息详情
     * </pre>
     */
    public void detailCross(com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDetailCrossMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 路口下拉列表，根据路段编号进行查询
     * </pre>
     */
    public void namesCross(com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNamesCrossMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void importCrosses(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getImportCrossesMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 路口信息服务
   * </pre>
   */
  public static final class CrossServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<CrossServiceBlockingStub> {
    private CrossServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CrossServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CrossServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取路口列表信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossReply listCrosses(com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListCrossesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 添加路口信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.cross.CrossProtos.CrossAddReply newCross(com.sensetime.iag.v2x.device.cross.CrossProtos.NewCrossRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewCrossMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除路口信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossReply deleteCross(com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteCrossMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新路口信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossReply updateCross(com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateCrossMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查看路口信息详情
     * </pre>
     */
    public com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossReply detailCross(com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDetailCrossMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 路口下拉列表，根据路段编号进行查询
     * </pre>
     */
    public com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesReply namesCross(com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNamesCrossMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo importCrosses(com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getImportCrossesMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 路口信息服务
   * </pre>
   */
  public static final class CrossServiceFutureStub extends io.grpc.stub.AbstractFutureStub<CrossServiceFutureStub> {
    private CrossServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CrossServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CrossServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取路口列表信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossReply> listCrosses(
        com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListCrossesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 添加路口信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.cross.CrossProtos.CrossAddReply> newCross(
        com.sensetime.iag.v2x.device.cross.CrossProtos.NewCrossRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewCrossMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除路口信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossReply> deleteCross(
        com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteCrossMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新路口信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossReply> updateCross(
        com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateCrossMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查看路口信息详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossReply> detailCross(
        com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDetailCrossMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 路口下拉列表，根据路段编号进行查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesReply> namesCross(
        com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNamesCrossMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> importCrosses(
        com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getImportCrossesMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_CROSSES = 0;
  private static final int METHODID_NEW_CROSS = 1;
  private static final int METHODID_DELETE_CROSS = 2;
  private static final int METHODID_UPDATE_CROSS = 3;
  private static final int METHODID_DETAIL_CROSS = 4;
  private static final int METHODID_NAMES_CROSS = 5;
  private static final int METHODID_IMPORT_CROSSES = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final CrossServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(CrossServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_CROSSES:
          serviceImpl.listCrosses((com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.ListCrossReply>) responseObserver);
          break;
        case METHODID_NEW_CROSS:
          serviceImpl.newCross((com.sensetime.iag.v2x.device.cross.CrossProtos.NewCrossRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.CrossAddReply>) responseObserver);
          break;
        case METHODID_DELETE_CROSS:
          serviceImpl.deleteCross((com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.DeleteCrossReply>) responseObserver);
          break;
        case METHODID_UPDATE_CROSS:
          serviceImpl.updateCross((com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.UpdateCrossReply>) responseObserver);
          break;
        case METHODID_DETAIL_CROSS:
          serviceImpl.detailCross((com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.GetCrossReply>) responseObserver);
          break;
        case METHODID_NAMES_CROSS:
          serviceImpl.namesCross((com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.cross.CrossProtos.CrossNamesReply>) responseObserver);
          break;
        case METHODID_IMPORT_CROSSES:
          serviceImpl.importCrosses((com.google.api.HttpBody) request,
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

  private static abstract class CrossServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CrossServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.device.cross.CrossProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CrossService");
    }
  }

  private static final class CrossServiceFileDescriptorSupplier
      extends CrossServiceBaseDescriptorSupplier {
    CrossServiceFileDescriptorSupplier() {}
  }

  private static final class CrossServiceMethodDescriptorSupplier
      extends CrossServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    CrossServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (CrossServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CrossServiceFileDescriptorSupplier())
              .addMethod(getListCrossesMethod())
              .addMethod(getNewCrossMethod())
              .addMethod(getDeleteCrossMethod())
              .addMethod(getUpdateCrossMethod())
              .addMethod(getDetailCrossMethod())
              .addMethod(getNamesCrossMethod())
              .addMethod(getImportCrossesMethod())
              .build();
        }
      }
    }
    return result;
  }
}
