package com.sensetime.iag.v2x.data.manager;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: data-manager-service/data-manager-service.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class DataManagerServiceGrpc {

  private DataManagerServiceGrpc() {}

  public static final String SERVICE_NAME = "sensetime.beacon.app.data_manager_service.DataManagerService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoResponse> getGetSystemInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSystemInfo",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoResponse> getGetSystemInfoMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoResponse> getGetSystemInfoMethod;
    if ((getGetSystemInfoMethod = DataManagerServiceGrpc.getGetSystemInfoMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getGetSystemInfoMethod = DataManagerServiceGrpc.getGetSystemInfoMethod) == null) {
          DataManagerServiceGrpc.getGetSystemInfoMethod = getGetSystemInfoMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSystemInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("GetSystemInfo"))
              .build();
        }
      }
    }
    return getGetSystemInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateResponse> getAggregateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Aggregate",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateResponse> getAggregateMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateResponse> getAggregateMethod;
    if ((getAggregateMethod = DataManagerServiceGrpc.getAggregateMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getAggregateMethod = DataManagerServiceGrpc.getAggregateMethod) == null) {
          DataManagerServiceGrpc.getAggregateMethod = getAggregateMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Aggregate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("Aggregate"))
              .build();
        }
      }
    }
    return getAggregateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryResponse> getQueryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Query",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryResponse> getQueryMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryResponse> getQueryMethod;
    if ((getQueryMethod = DataManagerServiceGrpc.getQueryMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getQueryMethod = DataManagerServiceGrpc.getQueryMethod) == null) {
          DataManagerServiceGrpc.getQueryMethod = getQueryMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Query"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("Query"))
              .build();
        }
      }
    }
    return getQueryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse> getQueryVehicleCANDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryVehicleCANData",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse> getQueryVehicleCANDataMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse> getQueryVehicleCANDataMethod;
    if ((getQueryVehicleCANDataMethod = DataManagerServiceGrpc.getQueryVehicleCANDataMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getQueryVehicleCANDataMethod = DataManagerServiceGrpc.getQueryVehicleCANDataMethod) == null) {
          DataManagerServiceGrpc.getQueryVehicleCANDataMethod = getQueryVehicleCANDataMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryVehicleCANData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("QueryVehicleCANData"))
              .build();
        }
      }
    }
    return getQueryVehicleCANDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse> getQueryLatestVehicleCANDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryLatestVehicleCANData",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse> getQueryLatestVehicleCANDataMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse> getQueryLatestVehicleCANDataMethod;
    if ((getQueryLatestVehicleCANDataMethod = DataManagerServiceGrpc.getQueryLatestVehicleCANDataMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getQueryLatestVehicleCANDataMethod = DataManagerServiceGrpc.getQueryLatestVehicleCANDataMethod) == null) {
          DataManagerServiceGrpc.getQueryLatestVehicleCANDataMethod = getQueryLatestVehicleCANDataMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryLatestVehicleCANData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("QueryLatestVehicleCANData"))
              .build();
        }
      }
    }
    return getQueryLatestVehicleCANDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataResponse> getQueryVehicleTravelDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryVehicleTravelData",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataResponse> getQueryVehicleTravelDataMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataResponse> getQueryVehicleTravelDataMethod;
    if ((getQueryVehicleTravelDataMethod = DataManagerServiceGrpc.getQueryVehicleTravelDataMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getQueryVehicleTravelDataMethod = DataManagerServiceGrpc.getQueryVehicleTravelDataMethod) == null) {
          DataManagerServiceGrpc.getQueryVehicleTravelDataMethod = getQueryVehicleTravelDataMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryVehicleTravelData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("QueryVehicleTravelData"))
              .build();
        }
      }
    }
    return getQueryVehicleTravelDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataResponse> getQueryVehicleStatusDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryVehicleStatusData",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataResponse> getQueryVehicleStatusDataMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataResponse> getQueryVehicleStatusDataMethod;
    if ((getQueryVehicleStatusDataMethod = DataManagerServiceGrpc.getQueryVehicleStatusDataMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getQueryVehicleStatusDataMethod = DataManagerServiceGrpc.getQueryVehicleStatusDataMethod) == null) {
          DataManagerServiceGrpc.getQueryVehicleStatusDataMethod = getQueryVehicleStatusDataMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryVehicleStatusData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("QueryVehicleStatusData"))
              .build();
        }
      }
    }
    return getQueryVehicleStatusDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataResponse> getQueryTrafficObjectDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTrafficObjectData",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataResponse> getQueryTrafficObjectDataMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataResponse> getQueryTrafficObjectDataMethod;
    if ((getQueryTrafficObjectDataMethod = DataManagerServiceGrpc.getQueryTrafficObjectDataMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getQueryTrafficObjectDataMethod = DataManagerServiceGrpc.getQueryTrafficObjectDataMethod) == null) {
          DataManagerServiceGrpc.getQueryTrafficObjectDataMethod = getQueryTrafficObjectDataMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTrafficObjectData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("QueryTrafficObjectData"))
              .build();
        }
      }
    }
    return getQueryTrafficObjectDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataResponse> getQueryTrafficEventDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTrafficEventData",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataResponse> getQueryTrafficEventDataMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataResponse> getQueryTrafficEventDataMethod;
    if ((getQueryTrafficEventDataMethod = DataManagerServiceGrpc.getQueryTrafficEventDataMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getQueryTrafficEventDataMethod = DataManagerServiceGrpc.getQueryTrafficEventDataMethod) == null) {
          DataManagerServiceGrpc.getQueryTrafficEventDataMethod = getQueryTrafficEventDataMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTrafficEventData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("QueryTrafficEventData"))
              .build();
        }
      }
    }
    return getQueryTrafficEventDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesResponse> getQueryTrafficEventImagesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTrafficEventImages",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesResponse> getQueryTrafficEventImagesMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesResponse> getQueryTrafficEventImagesMethod;
    if ((getQueryTrafficEventImagesMethod = DataManagerServiceGrpc.getQueryTrafficEventImagesMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getQueryTrafficEventImagesMethod = DataManagerServiceGrpc.getQueryTrafficEventImagesMethod) == null) {
          DataManagerServiceGrpc.getQueryTrafficEventImagesMethod = getQueryTrafficEventImagesMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTrafficEventImages"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("QueryTrafficEventImages"))
              .build();
        }
      }
    }
    return getQueryTrafficEventImagesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataResponse> getQueryTrafficParamDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTrafficParamData",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataResponse> getQueryTrafficParamDataMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataResponse> getQueryTrafficParamDataMethod;
    if ((getQueryTrafficParamDataMethod = DataManagerServiceGrpc.getQueryTrafficParamDataMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getQueryTrafficParamDataMethod = DataManagerServiceGrpc.getQueryTrafficParamDataMethod) == null) {
          DataManagerServiceGrpc.getQueryTrafficParamDataMethod = getQueryTrafficParamDataMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTrafficParamData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("QueryTrafficParamData"))
              .build();
        }
      }
    }
    return getQueryTrafficParamDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsResponse> getQueryVehCanPeriodsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryVehCanPeriods",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsResponse> getQueryVehCanPeriodsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsResponse> getQueryVehCanPeriodsMethod;
    if ((getQueryVehCanPeriodsMethod = DataManagerServiceGrpc.getQueryVehCanPeriodsMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getQueryVehCanPeriodsMethod = DataManagerServiceGrpc.getQueryVehCanPeriodsMethod) == null) {
          DataManagerServiceGrpc.getQueryVehCanPeriodsMethod = getQueryVehCanPeriodsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryVehCanPeriods"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("QueryVehCanPeriods"))
              .build();
        }
      }
    }
    return getQueryVehCanPeriodsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageResponse> getGetTotalVehicleMileageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTotalVehicleMileage",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageResponse> getGetTotalVehicleMileageMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageResponse> getGetTotalVehicleMileageMethod;
    if ((getGetTotalVehicleMileageMethod = DataManagerServiceGrpc.getGetTotalVehicleMileageMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getGetTotalVehicleMileageMethod = DataManagerServiceGrpc.getGetTotalVehicleMileageMethod) == null) {
          DataManagerServiceGrpc.getGetTotalVehicleMileageMethod = getGetTotalVehicleMileageMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTotalVehicleMileage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("GetTotalVehicleMileage"))
              .build();
        }
      }
    }
    return getGetTotalVehicleMileageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsReply> getCountAlertsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CountAlerts",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsReply> getCountAlertsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsReply> getCountAlertsMethod;
    if ((getCountAlertsMethod = DataManagerServiceGrpc.getCountAlertsMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getCountAlertsMethod = DataManagerServiceGrpc.getCountAlertsMethod) == null) {
          DataManagerServiceGrpc.getCountAlertsMethod = getCountAlertsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CountAlerts"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsReply.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("CountAlerts"))
              .build();
        }
      }
    }
    return getCountAlertsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsReply> getListAlertsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListAlerts",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsReply> getListAlertsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsReply> getListAlertsMethod;
    if ((getListAlertsMethod = DataManagerServiceGrpc.getListAlertsMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getListAlertsMethod = DataManagerServiceGrpc.getListAlertsMethod) == null) {
          DataManagerServiceGrpc.getListAlertsMethod = getListAlertsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListAlerts"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsReply.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("ListAlerts"))
              .build();
        }
      }
    }
    return getListAlertsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusReply> getGetMecStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMecStatus",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusReply> getGetMecStatusMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusReply> getGetMecStatusMethod;
    if ((getGetMecStatusMethod = DataManagerServiceGrpc.getGetMecStatusMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getGetMecStatusMethod = DataManagerServiceGrpc.getGetMecStatusMethod) == null) {
          DataManagerServiceGrpc.getGetMecStatusMethod = getGetMecStatusMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMecStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusReply.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("GetMecStatus"))
              .build();
        }
      }
    }
    return getGetMecStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutResponse> getLogoutMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Logout",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutResponse> getLogoutMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutResponse> getLogoutMethod;
    if ((getLogoutMethod = DataManagerServiceGrpc.getLogoutMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getLogoutMethod = DataManagerServiceGrpc.getLogoutMethod) == null) {
          DataManagerServiceGrpc.getLogoutMethod = getLogoutMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Logout"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("Logout"))
              .build();
        }
      }
    }
    return getLogoutMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoResponse> getQueryUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryUserInfo",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoResponse> getQueryUserInfoMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoResponse> getQueryUserInfoMethod;
    if ((getQueryUserInfoMethod = DataManagerServiceGrpc.getQueryUserInfoMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getQueryUserInfoMethod = DataManagerServiceGrpc.getQueryUserInfoMethod) == null) {
          DataManagerServiceGrpc.getQueryUserInfoMethod = getQueryUserInfoMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryUserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("QueryUserInfo"))
              .build();
        }
      }
    }
    return getQueryUserInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgReq,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgResp> getQueryRSUMsgMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryRSUMsg",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgReq.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgReq,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgResp> getQueryRSUMsgMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgReq, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgResp> getQueryRSUMsgMethod;
    if ((getQueryRSUMsgMethod = DataManagerServiceGrpc.getQueryRSUMsgMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getQueryRSUMsgMethod = DataManagerServiceGrpc.getQueryRSUMsgMethod) == null) {
          DataManagerServiceGrpc.getQueryRSUMsgMethod = getQueryRSUMsgMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgReq, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryRSUMsg"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgResp.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("QueryRSUMsg"))
              .build();
        }
      }
    }
    return getQueryRSUMsgMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigReq,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigResp> getQueryStorageConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryStorageConfig",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigReq.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigReq,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigResp> getQueryStorageConfigMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigReq, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigResp> getQueryStorageConfigMethod;
    if ((getQueryStorageConfigMethod = DataManagerServiceGrpc.getQueryStorageConfigMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getQueryStorageConfigMethod = DataManagerServiceGrpc.getQueryStorageConfigMethod) == null) {
          DataManagerServiceGrpc.getQueryStorageConfigMethod = getQueryStorageConfigMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigReq, com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryStorageConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigResp.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("QueryStorageConfig"))
              .build();
        }
      }
    }
    return getQueryStorageConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigReq,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigResp> getUpdateStorageConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateStorageConfig",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigReq.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigReq,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigResp> getUpdateStorageConfigMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigReq, com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigResp> getUpdateStorageConfigMethod;
    if ((getUpdateStorageConfigMethod = DataManagerServiceGrpc.getUpdateStorageConfigMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getUpdateStorageConfigMethod = DataManagerServiceGrpc.getUpdateStorageConfigMethod) == null) {
          DataManagerServiceGrpc.getUpdateStorageConfigMethod = getUpdateStorageConfigMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigReq, com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateStorageConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigResp.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("UpdateStorageConfig"))
              .build();
        }
      }
    }
    return getUpdateStorageConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsReply> getGetElectricFencesAlarmsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetElectricFencesAlarms",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsReply> getGetElectricFencesAlarmsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsReply> getGetElectricFencesAlarmsMethod;
    if ((getGetElectricFencesAlarmsMethod = DataManagerServiceGrpc.getGetElectricFencesAlarmsMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getGetElectricFencesAlarmsMethod = DataManagerServiceGrpc.getGetElectricFencesAlarmsMethod) == null) {
          DataManagerServiceGrpc.getGetElectricFencesAlarmsMethod = getGetElectricFencesAlarmsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetElectricFencesAlarms"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsReply.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("GetElectricFencesAlarms"))
              .build();
        }
      }
    }
    return getGetElectricFencesAlarmsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailReply> getGetElectricFenceAlarmTrailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetElectricFenceAlarmTrail",
      requestType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailRequest.class,
      responseType = com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailRequest,
      com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailReply> getGetElectricFenceAlarmTrailMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailReply> getGetElectricFenceAlarmTrailMethod;
    if ((getGetElectricFenceAlarmTrailMethod = DataManagerServiceGrpc.getGetElectricFenceAlarmTrailMethod) == null) {
      synchronized (DataManagerServiceGrpc.class) {
        if ((getGetElectricFenceAlarmTrailMethod = DataManagerServiceGrpc.getGetElectricFenceAlarmTrailMethod) == null) {
          DataManagerServiceGrpc.getGetElectricFenceAlarmTrailMethod = getGetElectricFenceAlarmTrailMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailRequest, com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetElectricFenceAlarmTrail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailReply.getDefaultInstance()))
              .setSchemaDescriptor(new DataManagerServiceMethodDescriptorSupplier("GetElectricFenceAlarmTrail"))
              .build();
        }
      }
    }
    return getGetElectricFenceAlarmTrailMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DataManagerServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DataManagerServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DataManagerServiceStub>() {
        @java.lang.Override
        public DataManagerServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DataManagerServiceStub(channel, callOptions);
        }
      };
    return DataManagerServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DataManagerServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DataManagerServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DataManagerServiceBlockingStub>() {
        @java.lang.Override
        public DataManagerServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DataManagerServiceBlockingStub(channel, callOptions);
        }
      };
    return DataManagerServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DataManagerServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DataManagerServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DataManagerServiceFutureStub>() {
        @java.lang.Override
        public DataManagerServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DataManagerServiceFutureStub(channel, callOptions);
        }
      };
    return DataManagerServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class DataManagerServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取数据管理系统状态信息.
     * </pre>
     */
    public void getSystemInfo(com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSystemInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 聚合统计接口, 可通过时空及属性过滤对结构化信息进行聚合统计.
     * 聚合支持以下五种类型聚合操作 AGGREGATE_TYPE_MIN, AGGREGATE_TYPE_MAX, AGGREGATE_TYPE_AVG, AGGREGATE_TYPE_SUM, AGGREGATE_TYPE_COUNT.
     * 数值类型属性能够支持全部五种聚合操作, 字符串类型属性和枚举类型属性只支持 AGGREGATE_TYPE_COUNT 聚合操作.
     * 具体属性对应的类型请查看国标属性对照表.
     * </pre>
     */
    public void aggregate(com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAggregateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 检索查询接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public void query(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryMethod(), responseObserver);
    }

    /**
     * <pre>
     * 检索车辆CAN数据接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public void queryVehicleCANData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryVehicleCANDataMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取最新的车辆CAN数据
     * </pre>
     */
    public void queryLatestVehicleCANData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryLatestVehicleCANDataMethod(), responseObserver);
    }

    /**
     * <pre>
     * 检索车辆GPS数据/行程数据接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public void queryVehicleTravelData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryVehicleTravelDataMethod(), responseObserver);
    }

    /**
     * <pre>
     * 检索车辆状态数据
     * </pre>
     */
    public void queryVehicleStatusData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryVehicleStatusDataMethod(), responseObserver);
    }

    /**
     * <pre>
     * 检索交通目标接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public void queryTrafficObjectData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTrafficObjectDataMethod(), responseObserver);
    }

    /**
     * <pre>
     * 检索交通目标接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public void queryTrafficEventData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTrafficEventDataMethod(), responseObserver);
    }

    /**
     */
    public void queryTrafficEventImages(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTrafficEventImagesMethod(), responseObserver);
    }

    /**
     * <pre>
     * 检索交通参数接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public void queryTrafficParamData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTrafficParamDataMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询车辆上报CAN数据的时间段接口
     * </pre>
     */
    public void queryVehCanPeriods(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryVehCanPeriodsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取全部在线车辆总里程数
     * </pre>
     */
    public void getTotalVehicleMileage(com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTotalVehicleMileageMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取指定设备的告警数量统计信息
     * </pre>
     */
    public void countAlerts(com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCountAlertsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取指定设备的故障告警列表
     * </pre>
     */
    public void listAlerts(com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListAlertsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取指定设备的运行状态
     * </pre>
     */
    public void getMecStatus(com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMecStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 退出登录
     * </pre>
     */
    public void logout(com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getLogoutMethod(), responseObserver);
    }

    /**
     * <pre>
     * 用户信息
     * </pre>
     */
    public void queryUserInfo(com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryUserInfoMethod(), responseObserver);
    }

    /**
     */
    public void queryRSUMsg(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgReq request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryRSUMsgMethod(), responseObserver);
    }

    /**
     * <pre>
     *查询存储策略配置
     * </pre>
     */
    public void queryStorageConfig(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigReq request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryStorageConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新存储策略配置
     * </pre>
     */
    public void updateStorageConfig(com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigReq request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateStorageConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取电子围栏告警信息
     * </pre>
     */
    public void getElectricFencesAlarms(com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetElectricFencesAlarmsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取电子围栏告警信息
     * </pre>
     */
    public void getElectricFenceAlarmTrail(com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetElectricFenceAlarmTrailMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetSystemInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoResponse>(
                  this, METHODID_GET_SYSTEM_INFO)))
          .addMethod(
            getAggregateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateResponse>(
                  this, METHODID_AGGREGATE)))
          .addMethod(
            getQueryMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryResponse>(
                  this, METHODID_QUERY)))
          .addMethod(
            getQueryVehicleCANDataMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse>(
                  this, METHODID_QUERY_VEHICLE_CANDATA)))
          .addMethod(
            getQueryLatestVehicleCANDataMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse>(
                  this, METHODID_QUERY_LATEST_VEHICLE_CANDATA)))
          .addMethod(
            getQueryVehicleTravelDataMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataResponse>(
                  this, METHODID_QUERY_VEHICLE_TRAVEL_DATA)))
          .addMethod(
            getQueryVehicleStatusDataMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataResponse>(
                  this, METHODID_QUERY_VEHICLE_STATUS_DATA)))
          .addMethod(
            getQueryTrafficObjectDataMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataResponse>(
                  this, METHODID_QUERY_TRAFFIC_OBJECT_DATA)))
          .addMethod(
            getQueryTrafficEventDataMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataResponse>(
                  this, METHODID_QUERY_TRAFFIC_EVENT_DATA)))
          .addMethod(
            getQueryTrafficEventImagesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesResponse>(
                  this, METHODID_QUERY_TRAFFIC_EVENT_IMAGES)))
          .addMethod(
            getQueryTrafficParamDataMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataResponse>(
                  this, METHODID_QUERY_TRAFFIC_PARAM_DATA)))
          .addMethod(
            getQueryVehCanPeriodsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsResponse>(
                  this, METHODID_QUERY_VEH_CAN_PERIODS)))
          .addMethod(
            getGetTotalVehicleMileageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageResponse>(
                  this, METHODID_GET_TOTAL_VEHICLE_MILEAGE)))
          .addMethod(
            getCountAlertsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsReply>(
                  this, METHODID_COUNT_ALERTS)))
          .addMethod(
            getListAlertsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsReply>(
                  this, METHODID_LIST_ALERTS)))
          .addMethod(
            getGetMecStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusReply>(
                  this, METHODID_GET_MEC_STATUS)))
          .addMethod(
            getLogoutMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutResponse>(
                  this, METHODID_LOGOUT)))
          .addMethod(
            getQueryUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoResponse>(
                  this, METHODID_QUERY_USER_INFO)))
          .addMethod(
            getQueryRSUMsgMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgReq,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgResp>(
                  this, METHODID_QUERY_RSUMSG)))
          .addMethod(
            getQueryStorageConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigReq,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigResp>(
                  this, METHODID_QUERY_STORAGE_CONFIG)))
          .addMethod(
            getUpdateStorageConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigReq,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigResp>(
                  this, METHODID_UPDATE_STORAGE_CONFIG)))
          .addMethod(
            getGetElectricFencesAlarmsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsReply>(
                  this, METHODID_GET_ELECTRIC_FENCES_ALARMS)))
          .addMethod(
            getGetElectricFenceAlarmTrailMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailRequest,
                com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailReply>(
                  this, METHODID_GET_ELECTRIC_FENCE_ALARM_TRAIL)))
          .build();
    }
  }

  /**
   */
  public static final class DataManagerServiceStub extends io.grpc.stub.AbstractAsyncStub<DataManagerServiceStub> {
    private DataManagerServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DataManagerServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DataManagerServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取数据管理系统状态信息.
     * </pre>
     */
    public void getSystemInfo(com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSystemInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 聚合统计接口, 可通过时空及属性过滤对结构化信息进行聚合统计.
     * 聚合支持以下五种类型聚合操作 AGGREGATE_TYPE_MIN, AGGREGATE_TYPE_MAX, AGGREGATE_TYPE_AVG, AGGREGATE_TYPE_SUM, AGGREGATE_TYPE_COUNT.
     * 数值类型属性能够支持全部五种聚合操作, 字符串类型属性和枚举类型属性只支持 AGGREGATE_TYPE_COUNT 聚合操作.
     * 具体属性对应的类型请查看国标属性对照表.
     * </pre>
     */
    public void aggregate(com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAggregateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 检索查询接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public void query(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 检索车辆CAN数据接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public void queryVehicleCANData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryVehicleCANDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取最新的车辆CAN数据
     * </pre>
     */
    public void queryLatestVehicleCANData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryLatestVehicleCANDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 检索车辆GPS数据/行程数据接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public void queryVehicleTravelData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryVehicleTravelDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 检索车辆状态数据
     * </pre>
     */
    public void queryVehicleStatusData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryVehicleStatusDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 检索交通目标接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public void queryTrafficObjectData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTrafficObjectDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 检索交通目标接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public void queryTrafficEventData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTrafficEventDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void queryTrafficEventImages(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTrafficEventImagesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 检索交通参数接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public void queryTrafficParamData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTrafficParamDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询车辆上报CAN数据的时间段接口
     * </pre>
     */
    public void queryVehCanPeriods(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryVehCanPeriodsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取全部在线车辆总里程数
     * </pre>
     */
    public void getTotalVehicleMileage(com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTotalVehicleMileageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取指定设备的告警数量统计信息
     * </pre>
     */
    public void countAlerts(com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCountAlertsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取指定设备的故障告警列表
     * </pre>
     */
    public void listAlerts(com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListAlertsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取指定设备的运行状态
     * </pre>
     */
    public void getMecStatus(com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMecStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 退出登录
     * </pre>
     */
    public void logout(com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getLogoutMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 用户信息
     * </pre>
     */
    public void queryUserInfo(com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryUserInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void queryRSUMsg(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgReq request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryRSUMsgMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *查询存储策略配置
     * </pre>
     */
    public void queryStorageConfig(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigReq request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryStorageConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新存储策略配置
     * </pre>
     */
    public void updateStorageConfig(com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigReq request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateStorageConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取电子围栏告警信息
     * </pre>
     */
    public void getElectricFencesAlarms(com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetElectricFencesAlarmsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取电子围栏告警信息
     * </pre>
     */
    public void getElectricFenceAlarmTrail(com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetElectricFenceAlarmTrailMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class DataManagerServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<DataManagerServiceBlockingStub> {
    private DataManagerServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DataManagerServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DataManagerServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取数据管理系统状态信息.
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoResponse getSystemInfo(com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSystemInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 聚合统计接口, 可通过时空及属性过滤对结构化信息进行聚合统计.
     * 聚合支持以下五种类型聚合操作 AGGREGATE_TYPE_MIN, AGGREGATE_TYPE_MAX, AGGREGATE_TYPE_AVG, AGGREGATE_TYPE_SUM, AGGREGATE_TYPE_COUNT.
     * 数值类型属性能够支持全部五种聚合操作, 字符串类型属性和枚举类型属性只支持 AGGREGATE_TYPE_COUNT 聚合操作.
     * 具体属性对应的类型请查看国标属性对照表.
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateResponse aggregate(com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAggregateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 检索查询接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryResponse query(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 检索车辆CAN数据接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse queryVehicleCANData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryVehicleCANDataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取最新的车辆CAN数据
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse queryLatestVehicleCANData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryLatestVehicleCANDataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 检索车辆GPS数据/行程数据接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataResponse queryVehicleTravelData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryVehicleTravelDataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 检索车辆状态数据
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataResponse queryVehicleStatusData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryVehicleStatusDataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 检索交通目标接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataResponse queryTrafficObjectData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTrafficObjectDataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 检索交通目标接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataResponse queryTrafficEventData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTrafficEventDataMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesResponse queryTrafficEventImages(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTrafficEventImagesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 检索交通参数接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataResponse queryTrafficParamData(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTrafficParamDataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询车辆上报CAN数据的时间段接口
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsResponse queryVehCanPeriods(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryVehCanPeriodsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取全部在线车辆总里程数
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageResponse getTotalVehicleMileage(com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTotalVehicleMileageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取指定设备的告警数量统计信息
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsReply countAlerts(com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCountAlertsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取指定设备的故障告警列表
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsReply listAlerts(com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListAlertsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取指定设备的运行状态
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusReply getMecStatus(com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMecStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 退出登录
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutResponse logout(com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getLogoutMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 用户信息
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoResponse queryUserInfo(com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryUserInfoMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgResp queryRSUMsg(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryRSUMsgMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *查询存储策略配置
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigResp queryStorageConfig(com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryStorageConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新存储策略配置
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigResp updateStorageConfig(com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateStorageConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取电子围栏告警信息
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsReply getElectricFencesAlarms(com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetElectricFencesAlarmsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取电子围栏告警信息
     * </pre>
     */
    public com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailReply getElectricFenceAlarmTrail(com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetElectricFenceAlarmTrailMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class DataManagerServiceFutureStub extends io.grpc.stub.AbstractFutureStub<DataManagerServiceFutureStub> {
    private DataManagerServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DataManagerServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DataManagerServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取数据管理系统状态信息.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoResponse> getSystemInfo(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSystemInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 聚合统计接口, 可通过时空及属性过滤对结构化信息进行聚合统计.
     * 聚合支持以下五种类型聚合操作 AGGREGATE_TYPE_MIN, AGGREGATE_TYPE_MAX, AGGREGATE_TYPE_AVG, AGGREGATE_TYPE_SUM, AGGREGATE_TYPE_COUNT.
     * 数值类型属性能够支持全部五种聚合操作, 字符串类型属性和枚举类型属性只支持 AGGREGATE_TYPE_COUNT 聚合操作.
     * 具体属性对应的类型请查看国标属性对照表.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateResponse> aggregate(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAggregateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 检索查询接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryResponse> query(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 检索车辆CAN数据接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse> queryVehicleCANData(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryVehicleCANDataMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取最新的车辆CAN数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse> queryLatestVehicleCANData(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryLatestVehicleCANDataMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 检索车辆GPS数据/行程数据接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataResponse> queryVehicleTravelData(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryVehicleTravelDataMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 检索车辆状态数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataResponse> queryVehicleStatusData(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryVehicleStatusDataMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 检索交通目标接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataResponse> queryTrafficObjectData(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTrafficObjectDataMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 检索交通目标接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataResponse> queryTrafficEventData(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTrafficEventDataMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesResponse> queryTrafficEventImages(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTrafficEventImagesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 检索交通参数接口, 可通过时空及属性过滤对结构化信息进行检索查询.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataResponse> queryTrafficParamData(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTrafficParamDataMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询车辆上报CAN数据的时间段接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsResponse> queryVehCanPeriods(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryVehCanPeriodsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取全部在线车辆总里程数
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageResponse> getTotalVehicleMileage(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTotalVehicleMileageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取指定设备的告警数量统计信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsReply> countAlerts(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCountAlertsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取指定设备的故障告警列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsReply> listAlerts(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListAlertsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取指定设备的运行状态
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusReply> getMecStatus(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMecStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 退出登录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutResponse> logout(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getLogoutMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 用户信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoResponse> queryUserInfo(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryUserInfoMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgResp> queryRSUMsg(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryRSUMsgMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *查询存储策略配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigResp> queryStorageConfig(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryStorageConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新存储策略配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigResp> updateStorageConfig(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateStorageConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取电子围栏告警信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsReply> getElectricFencesAlarms(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetElectricFencesAlarmsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取电子围栏告警信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailReply> getElectricFenceAlarmTrail(
        com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetElectricFenceAlarmTrailMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_SYSTEM_INFO = 0;
  private static final int METHODID_AGGREGATE = 1;
  private static final int METHODID_QUERY = 2;
  private static final int METHODID_QUERY_VEHICLE_CANDATA = 3;
  private static final int METHODID_QUERY_LATEST_VEHICLE_CANDATA = 4;
  private static final int METHODID_QUERY_VEHICLE_TRAVEL_DATA = 5;
  private static final int METHODID_QUERY_VEHICLE_STATUS_DATA = 6;
  private static final int METHODID_QUERY_TRAFFIC_OBJECT_DATA = 7;
  private static final int METHODID_QUERY_TRAFFIC_EVENT_DATA = 8;
  private static final int METHODID_QUERY_TRAFFIC_EVENT_IMAGES = 9;
  private static final int METHODID_QUERY_TRAFFIC_PARAM_DATA = 10;
  private static final int METHODID_QUERY_VEH_CAN_PERIODS = 11;
  private static final int METHODID_GET_TOTAL_VEHICLE_MILEAGE = 12;
  private static final int METHODID_COUNT_ALERTS = 13;
  private static final int METHODID_LIST_ALERTS = 14;
  private static final int METHODID_GET_MEC_STATUS = 15;
  private static final int METHODID_LOGOUT = 16;
  private static final int METHODID_QUERY_USER_INFO = 17;
  private static final int METHODID_QUERY_RSUMSG = 18;
  private static final int METHODID_QUERY_STORAGE_CONFIG = 19;
  private static final int METHODID_UPDATE_STORAGE_CONFIG = 20;
  private static final int METHODID_GET_ELECTRIC_FENCES_ALARMS = 21;
  private static final int METHODID_GET_ELECTRIC_FENCE_ALARM_TRAIL = 22;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DataManagerServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DataManagerServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_SYSTEM_INFO:
          serviceImpl.getSystemInfo((com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetSystemInfoResponse>) responseObserver);
          break;
        case METHODID_AGGREGATE:
          serviceImpl.aggregate((com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.AggregateResponse>) responseObserver);
          break;
        case METHODID_QUERY:
          serviceImpl.query((com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryResponse>) responseObserver);
          break;
        case METHODID_QUERY_VEHICLE_CANDATA:
          serviceImpl.queryVehicleCANData((com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse>) responseObserver);
          break;
        case METHODID_QUERY_LATEST_VEHICLE_CANDATA:
          serviceImpl.queryLatestVehicleCANData((com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleCANDataResponse>) responseObserver);
          break;
        case METHODID_QUERY_VEHICLE_TRAVEL_DATA:
          serviceImpl.queryVehicleTravelData((com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleTravelDataResponse>) responseObserver);
          break;
        case METHODID_QUERY_VEHICLE_STATUS_DATA:
          serviceImpl.queryVehicleStatusData((com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehicleStatusDataResponse>) responseObserver);
          break;
        case METHODID_QUERY_TRAFFIC_OBJECT_DATA:
          serviceImpl.queryTrafficObjectData((com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficObjectDataResponse>) responseObserver);
          break;
        case METHODID_QUERY_TRAFFIC_EVENT_DATA:
          serviceImpl.queryTrafficEventData((com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventDataResponse>) responseObserver);
          break;
        case METHODID_QUERY_TRAFFIC_EVENT_IMAGES:
          serviceImpl.queryTrafficEventImages((com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficEventImagesResponse>) responseObserver);
          break;
        case METHODID_QUERY_TRAFFIC_PARAM_DATA:
          serviceImpl.queryTrafficParamData((com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryTrafficParamDataResponse>) responseObserver);
          break;
        case METHODID_QUERY_VEH_CAN_PERIODS:
          serviceImpl.queryVehCanPeriods((com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryVehCanPeriodsResponse>) responseObserver);
          break;
        case METHODID_GET_TOTAL_VEHICLE_MILEAGE:
          serviceImpl.getTotalVehicleMileage((com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetTotalVehicleMileageResponse>) responseObserver);
          break;
        case METHODID_COUNT_ALERTS:
          serviceImpl.countAlerts((com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.CountAlertsReply>) responseObserver);
          break;
        case METHODID_LIST_ALERTS:
          serviceImpl.listAlerts((com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.ListAlertsReply>) responseObserver);
          break;
        case METHODID_GET_MEC_STATUS:
          serviceImpl.getMecStatus((com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetMecStatusReply>) responseObserver);
          break;
        case METHODID_LOGOUT:
          serviceImpl.logout((com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.LogoutResponse>) responseObserver);
          break;
        case METHODID_QUERY_USER_INFO:
          serviceImpl.queryUserInfo((com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UserInfoResponse>) responseObserver);
          break;
        case METHODID_QUERY_RSUMSG:
          serviceImpl.queryRSUMsg((com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgReq) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryRSUMsgResp>) responseObserver);
          break;
        case METHODID_QUERY_STORAGE_CONFIG:
          serviceImpl.queryStorageConfig((com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigReq) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.QueryStorageConfigResp>) responseObserver);
          break;
        case METHODID_UPDATE_STORAGE_CONFIG:
          serviceImpl.updateStorageConfig((com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigReq) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.UpdateStorageConfigResp>) responseObserver);
          break;
        case METHODID_GET_ELECTRIC_FENCES_ALARMS:
          serviceImpl.getElectricFencesAlarms((com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFencesAlarmsReply>) responseObserver);
          break;
        case METHODID_GET_ELECTRIC_FENCE_ALARM_TRAIL:
          serviceImpl.getElectricFenceAlarmTrail((com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.data.manager.DataManagerProtos.GetElectricFenceAlarmTrailReply>) responseObserver);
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

  private static abstract class DataManagerServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DataManagerServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.data.manager.DataManagerProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DataManagerService");
    }
  }

  private static final class DataManagerServiceFileDescriptorSupplier
      extends DataManagerServiceBaseDescriptorSupplier {
    DataManagerServiceFileDescriptorSupplier() {}
  }

  private static final class DataManagerServiceMethodDescriptorSupplier
      extends DataManagerServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DataManagerServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (DataManagerServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DataManagerServiceFileDescriptorSupplier())
              .addMethod(getGetSystemInfoMethod())
              .addMethod(getAggregateMethod())
              .addMethod(getQueryMethod())
              .addMethod(getQueryVehicleCANDataMethod())
              .addMethod(getQueryLatestVehicleCANDataMethod())
              .addMethod(getQueryVehicleTravelDataMethod())
              .addMethod(getQueryVehicleStatusDataMethod())
              .addMethod(getQueryTrafficObjectDataMethod())
              .addMethod(getQueryTrafficEventDataMethod())
              .addMethod(getQueryTrafficEventImagesMethod())
              .addMethod(getQueryTrafficParamDataMethod())
              .addMethod(getQueryVehCanPeriodsMethod())
              .addMethod(getGetTotalVehicleMileageMethod())
              .addMethod(getCountAlertsMethod())
              .addMethod(getListAlertsMethod())
              .addMethod(getGetMecStatusMethod())
              .addMethod(getLogoutMethod())
              .addMethod(getQueryUserInfoMethod())
              .addMethod(getQueryRSUMsgMethod())
              .addMethod(getQueryStorageConfigMethod())
              .addMethod(getUpdateStorageConfigMethod())
              .addMethod(getGetElectricFencesAlarmsMethod())
              .addMethod(getGetElectricFenceAlarmTrailMethod())
              .build();
        }
      }
    }
    return result;
  }
}
