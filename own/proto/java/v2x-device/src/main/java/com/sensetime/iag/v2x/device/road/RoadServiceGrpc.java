package com.sensetime.iag.v2x.device.road;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 路段管理
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-device/road.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class RoadServiceGrpc {

  private RoadServiceGrpc() {}

  public static final String SERVICE_NAME = "com.sensetime.iag.v2x.device.road.RoadService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadRequest,
      com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadReply> getNewRoadMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewRoad",
      requestType = com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadRequest.class,
      responseType = com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadRequest,
      com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadReply> getNewRoadMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadRequest, com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadReply> getNewRoadMethod;
    if ((getNewRoadMethod = RoadServiceGrpc.getNewRoadMethod) == null) {
      synchronized (RoadServiceGrpc.class) {
        if ((getNewRoadMethod = RoadServiceGrpc.getNewRoadMethod) == null) {
          RoadServiceGrpc.getNewRoadMethod = getNewRoadMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadRequest, com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewRoad"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadReply.getDefaultInstance()))
              .setSchemaDescriptor(new RoadServiceMethodDescriptorSupplier("NewRoad"))
              .build();
        }
      }
    }
    return getNewRoadMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadRequest,
      com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadReply> getUpdateRoadMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateRoad",
      requestType = com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadRequest.class,
      responseType = com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadRequest,
      com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadReply> getUpdateRoadMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadRequest, com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadReply> getUpdateRoadMethod;
    if ((getUpdateRoadMethod = RoadServiceGrpc.getUpdateRoadMethod) == null) {
      synchronized (RoadServiceGrpc.class) {
        if ((getUpdateRoadMethod = RoadServiceGrpc.getUpdateRoadMethod) == null) {
          RoadServiceGrpc.getUpdateRoadMethod = getUpdateRoadMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadRequest, com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateRoad"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadReply.getDefaultInstance()))
              .setSchemaDescriptor(new RoadServiceMethodDescriptorSupplier("UpdateRoad"))
              .build();
        }
      }
    }
    return getUpdateRoadMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadRequest,
      com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadReply> getDeleteRoadMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteRoad",
      requestType = com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadRequest.class,
      responseType = com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadRequest,
      com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadReply> getDeleteRoadMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadRequest, com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadReply> getDeleteRoadMethod;
    if ((getDeleteRoadMethod = RoadServiceGrpc.getDeleteRoadMethod) == null) {
      synchronized (RoadServiceGrpc.class) {
        if ((getDeleteRoadMethod = RoadServiceGrpc.getDeleteRoadMethod) == null) {
          RoadServiceGrpc.getDeleteRoadMethod = getDeleteRoadMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadRequest, com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteRoad"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadReply.getDefaultInstance()))
              .setSchemaDescriptor(new RoadServiceMethodDescriptorSupplier("DeleteRoad"))
              .build();
        }
      }
    }
    return getDeleteRoadMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadRequest,
      com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply> getGetRoadMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRoad",
      requestType = com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadRequest.class,
      responseType = com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadRequest,
      com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply> getGetRoadMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadRequest, com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply> getGetRoadMethod;
    if ((getGetRoadMethod = RoadServiceGrpc.getGetRoadMethod) == null) {
      synchronized (RoadServiceGrpc.class) {
        if ((getGetRoadMethod = RoadServiceGrpc.getGetRoadMethod) == null) {
          RoadServiceGrpc.getGetRoadMethod = getGetRoadMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadRequest, com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRoad"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply.getDefaultInstance()))
              .setSchemaDescriptor(new RoadServiceMethodDescriptorSupplier("GetRoad"))
              .build();
        }
      }
    }
    return getGetRoadMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadRequest,
      com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadReply> getListRoadMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRoad",
      requestType = com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadRequest.class,
      responseType = com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadRequest,
      com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadReply> getListRoadMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadRequest, com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadReply> getListRoadMethod;
    if ((getListRoadMethod = RoadServiceGrpc.getListRoadMethod) == null) {
      synchronized (RoadServiceGrpc.class) {
        if ((getListRoadMethod = RoadServiceGrpc.getListRoadMethod) == null) {
          RoadServiceGrpc.getListRoadMethod = getListRoadMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadRequest, com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRoad"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadReply.getDefaultInstance()))
              .setSchemaDescriptor(new RoadServiceMethodDescriptorSupplier("ListRoad"))
              .build();
        }
      }
    }
    return getListRoadMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.Vertex,
      com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply> getGetRoadByLocationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRoadByLocation",
      requestType = com.sensetime.iag.v2x.device.road.RoadProtos.Vertex.class,
      responseType = com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.Vertex,
      com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply> getGetRoadByLocationMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.Vertex, com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply> getGetRoadByLocationMethod;
    if ((getGetRoadByLocationMethod = RoadServiceGrpc.getGetRoadByLocationMethod) == null) {
      synchronized (RoadServiceGrpc.class) {
        if ((getGetRoadByLocationMethod = RoadServiceGrpc.getGetRoadByLocationMethod) == null) {
          RoadServiceGrpc.getGetRoadByLocationMethod = getGetRoadByLocationMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.road.RoadProtos.Vertex, com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRoadByLocation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.Vertex.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply.getDefaultInstance()))
              .setSchemaDescriptor(new RoadServiceMethodDescriptorSupplier("GetRoadByLocation"))
              .build();
        }
      }
    }
    return getGetRoadByLocationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadRequest,
      com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadReply> getGetAllRoadMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAllRoad",
      requestType = com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadRequest.class,
      responseType = com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadRequest,
      com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadReply> getGetAllRoadMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadRequest, com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadReply> getGetAllRoadMethod;
    if ((getGetAllRoadMethod = RoadServiceGrpc.getGetAllRoadMethod) == null) {
      synchronized (RoadServiceGrpc.class) {
        if ((getGetAllRoadMethod = RoadServiceGrpc.getGetAllRoadMethod) == null) {
          RoadServiceGrpc.getGetAllRoadMethod = getGetAllRoadMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadRequest, com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAllRoad"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadReply.getDefaultInstance()))
              .setSchemaDescriptor(new RoadServiceMethodDescriptorSupplier("GetAllRoad"))
              .build();
        }
      }
    }
    return getGetAllRoadMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesRequest,
      com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesReply> getListRoadNamesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRoadNames",
      requestType = com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesRequest.class,
      responseType = com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesRequest,
      com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesReply> getListRoadNamesMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesRequest, com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesReply> getListRoadNamesMethod;
    if ((getListRoadNamesMethod = RoadServiceGrpc.getListRoadNamesMethod) == null) {
      synchronized (RoadServiceGrpc.class) {
        if ((getListRoadNamesMethod = RoadServiceGrpc.getListRoadNamesMethod) == null) {
          RoadServiceGrpc.getListRoadNamesMethod = getListRoadNamesMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesRequest, com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRoadNames"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesReply.getDefaultInstance()))
              .setSchemaDescriptor(new RoadServiceMethodDescriptorSupplier("ListRoadNames"))
              .build();
        }
      }
    }
    return getListRoadNamesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportRoadsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ImportRoads",
      requestType = com.google.api.HttpBody.class,
      responseType = com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportRoadsMethod() {
    io.grpc.MethodDescriptor<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportRoadsMethod;
    if ((getImportRoadsMethod = RoadServiceGrpc.getImportRoadsMethod) == null) {
      synchronized (RoadServiceGrpc.class) {
        if ((getImportRoadsMethod = RoadServiceGrpc.getImportRoadsMethod) == null) {
          RoadServiceGrpc.getImportRoadsMethod = getImportRoadsMethod =
              io.grpc.MethodDescriptor.<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ImportRoads"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.api.HttpBody.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.getDefaultInstance()))
              .setSchemaDescriptor(new RoadServiceMethodDescriptorSupplier("ImportRoads"))
              .build();
        }
      }
    }
    return getImportRoadsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RoadServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RoadServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RoadServiceStub>() {
        @java.lang.Override
        public RoadServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RoadServiceStub(channel, callOptions);
        }
      };
    return RoadServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RoadServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RoadServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RoadServiceBlockingStub>() {
        @java.lang.Override
        public RoadServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RoadServiceBlockingStub(channel, callOptions);
        }
      };
    return RoadServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RoadServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RoadServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RoadServiceFutureStub>() {
        @java.lang.Override
        public RoadServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RoadServiceFutureStub(channel, callOptions);
        }
      };
    return RoadServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 路段管理
   * </pre>
   */
  public static abstract class RoadServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 新增路段信息
     * </pre>
     */
    public void newRoad(com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewRoadMethod(), responseObserver);
    }

    /**
     * <pre>
     * 修改路段信息
     * </pre>
     */
    public void updateRoad(com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateRoadMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除路段信息
     * </pre>
     */
    public void deleteRoad(com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteRoadMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询路段信息
     * </pre>
     */
    public void getRoad(com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRoadMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取路段列表
     * </pre>
     */
    public void listRoad(com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRoadMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据目标经纬度确定所属路段
     * </pre>
     */
    public void getRoadByLocation(com.sensetime.iag.v2x.device.road.RoadProtos.Vertex request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRoadByLocationMethod(), responseObserver);
    }

    /**
     * <pre>
     * 路段列表页面，所有路段同时在一张图上呈现
     * </pre>
     */
    public void getAllRoad(com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAllRoadMethod(), responseObserver);
    }

    /**
     * <pre>
     * 路段下拉列表
     * </pre>
     */
    public void listRoadNames(com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRoadNamesMethod(), responseObserver);
    }

    /**
     * <pre>
     * 路段信息批量导入
     * </pre>
     */
    public void importRoads(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getImportRoadsMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getNewRoadMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadRequest,
                com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadReply>(
                  this, METHODID_NEW_ROAD)))
          .addMethod(
            getUpdateRoadMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadRequest,
                com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadReply>(
                  this, METHODID_UPDATE_ROAD)))
          .addMethod(
            getDeleteRoadMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadRequest,
                com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadReply>(
                  this, METHODID_DELETE_ROAD)))
          .addMethod(
            getGetRoadMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadRequest,
                com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply>(
                  this, METHODID_GET_ROAD)))
          .addMethod(
            getListRoadMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadRequest,
                com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadReply>(
                  this, METHODID_LIST_ROAD)))
          .addMethod(
            getGetRoadByLocationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.road.RoadProtos.Vertex,
                com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply>(
                  this, METHODID_GET_ROAD_BY_LOCATION)))
          .addMethod(
            getGetAllRoadMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadRequest,
                com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadReply>(
                  this, METHODID_GET_ALL_ROAD)))
          .addMethod(
            getListRoadNamesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesRequest,
                com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesReply>(
                  this, METHODID_LIST_ROAD_NAMES)))
          .addMethod(
            getImportRoadsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.api.HttpBody,
                com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>(
                  this, METHODID_IMPORT_ROADS)))
          .build();
    }
  }

  /**
   * <pre>
   * 路段管理
   * </pre>
   */
  public static final class RoadServiceStub extends io.grpc.stub.AbstractAsyncStub<RoadServiceStub> {
    private RoadServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RoadServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RoadServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新增路段信息
     * </pre>
     */
    public void newRoad(com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewRoadMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 修改路段信息
     * </pre>
     */
    public void updateRoad(com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateRoadMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除路段信息
     * </pre>
     */
    public void deleteRoad(com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteRoadMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询路段信息
     * </pre>
     */
    public void getRoad(com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRoadMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取路段列表
     * </pre>
     */
    public void listRoad(com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRoadMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据目标经纬度确定所属路段
     * </pre>
     */
    public void getRoadByLocation(com.sensetime.iag.v2x.device.road.RoadProtos.Vertex request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRoadByLocationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 路段列表页面，所有路段同时在一张图上呈现
     * </pre>
     */
    public void getAllRoad(com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAllRoadMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 路段下拉列表
     * </pre>
     */
    public void listRoadNames(com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRoadNamesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 路段信息批量导入
     * </pre>
     */
    public void importRoads(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getImportRoadsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 路段管理
   * </pre>
   */
  public static final class RoadServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<RoadServiceBlockingStub> {
    private RoadServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RoadServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RoadServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新增路段信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadReply newRoad(com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewRoadMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 修改路段信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadReply updateRoad(com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateRoadMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除路段信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadReply deleteRoad(com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteRoadMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询路段信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply getRoad(com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRoadMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取路段列表
     * </pre>
     */
    public com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadReply listRoad(com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRoadMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据目标经纬度确定所属路段
     * </pre>
     */
    public com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply getRoadByLocation(com.sensetime.iag.v2x.device.road.RoadProtos.Vertex request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRoadByLocationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 路段列表页面，所有路段同时在一张图上呈现
     * </pre>
     */
    public com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadReply getAllRoad(com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAllRoadMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 路段下拉列表
     * </pre>
     */
    public com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesReply listRoadNames(com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRoadNamesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 路段信息批量导入
     * </pre>
     */
    public com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo importRoads(com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getImportRoadsMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 路段管理
   * </pre>
   */
  public static final class RoadServiceFutureStub extends io.grpc.stub.AbstractFutureStub<RoadServiceFutureStub> {
    private RoadServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RoadServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RoadServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新增路段信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadReply> newRoad(
        com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewRoadMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 修改路段信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadReply> updateRoad(
        com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateRoadMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除路段信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadReply> deleteRoad(
        com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteRoadMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询路段信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply> getRoad(
        com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRoadMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取路段列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadReply> listRoad(
        com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRoadMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据目标经纬度确定所属路段
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply> getRoadByLocation(
        com.sensetime.iag.v2x.device.road.RoadProtos.Vertex request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRoadByLocationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 路段列表页面，所有路段同时在一张图上呈现
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadReply> getAllRoad(
        com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAllRoadMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 路段下拉列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesReply> listRoadNames(
        com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRoadNamesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 路段信息批量导入
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> importRoads(
        com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getImportRoadsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_NEW_ROAD = 0;
  private static final int METHODID_UPDATE_ROAD = 1;
  private static final int METHODID_DELETE_ROAD = 2;
  private static final int METHODID_GET_ROAD = 3;
  private static final int METHODID_LIST_ROAD = 4;
  private static final int METHODID_GET_ROAD_BY_LOCATION = 5;
  private static final int METHODID_GET_ALL_ROAD = 6;
  private static final int METHODID_LIST_ROAD_NAMES = 7;
  private static final int METHODID_IMPORT_ROADS = 8;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final RoadServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(RoadServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_NEW_ROAD:
          serviceImpl.newRoad((com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.NewRoadReply>) responseObserver);
          break;
        case METHODID_UPDATE_ROAD:
          serviceImpl.updateRoad((com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.UpdateRoadReply>) responseObserver);
          break;
        case METHODID_DELETE_ROAD:
          serviceImpl.deleteRoad((com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.DeleteRoadReply>) responseObserver);
          break;
        case METHODID_GET_ROAD:
          serviceImpl.getRoad((com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply>) responseObserver);
          break;
        case METHODID_LIST_ROAD:
          serviceImpl.listRoad((com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadReply>) responseObserver);
          break;
        case METHODID_GET_ROAD_BY_LOCATION:
          serviceImpl.getRoadByLocation((com.sensetime.iag.v2x.device.road.RoadProtos.Vertex) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.GetRoadReply>) responseObserver);
          break;
        case METHODID_GET_ALL_ROAD:
          serviceImpl.getAllRoad((com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.GetAllRoadReply>) responseObserver);
          break;
        case METHODID_LIST_ROAD_NAMES:
          serviceImpl.listRoadNames((com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.road.RoadProtos.ListRoadNamesReply>) responseObserver);
          break;
        case METHODID_IMPORT_ROADS:
          serviceImpl.importRoads((com.google.api.HttpBody) request,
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

  private static abstract class RoadServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RoadServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.device.road.RoadProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RoadService");
    }
  }

  private static final class RoadServiceFileDescriptorSupplier
      extends RoadServiceBaseDescriptorSupplier {
    RoadServiceFileDescriptorSupplier() {}
  }

  private static final class RoadServiceMethodDescriptorSupplier
      extends RoadServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    RoadServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (RoadServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RoadServiceFileDescriptorSupplier())
              .addMethod(getNewRoadMethod())
              .addMethod(getUpdateRoadMethod())
              .addMethod(getDeleteRoadMethod())
              .addMethod(getGetRoadMethod())
              .addMethod(getListRoadMethod())
              .addMethod(getGetRoadByLocationMethod())
              .addMethod(getGetAllRoadMethod())
              .addMethod(getListRoadNamesMethod())
              .addMethod(getImportRoadsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
