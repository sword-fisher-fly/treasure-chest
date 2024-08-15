package com.sensetime.iag.v2x.device.signal.controller;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: v2x-device/signal_controller.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class TrafficSignalControllerServiceGrpc {

  private TrafficSignalControllerServiceGrpc() {}

  public static final String SERVICE_NAME = "com.sensetime.iag.v2x.device.signal.controller.TrafficSignalControllerService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerReply> getNewControllerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NewController",
      requestType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerRequest.class,
      responseType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerReply> getNewControllerMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerReply> getNewControllerMethod;
    if ((getNewControllerMethod = TrafficSignalControllerServiceGrpc.getNewControllerMethod) == null) {
      synchronized (TrafficSignalControllerServiceGrpc.class) {
        if ((getNewControllerMethod = TrafficSignalControllerServiceGrpc.getNewControllerMethod) == null) {
          TrafficSignalControllerServiceGrpc.getNewControllerMethod = getNewControllerMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NewController"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerReply.getDefaultInstance()))
              .setSchemaDescriptor(new TrafficSignalControllerServiceMethodDescriptorSupplier("NewController"))
              .build();
        }
      }
    }
    return getNewControllerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerReply> getGetControllerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetController",
      requestType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerRequest.class,
      responseType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerReply> getGetControllerMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerReply> getGetControllerMethod;
    if ((getGetControllerMethod = TrafficSignalControllerServiceGrpc.getGetControllerMethod) == null) {
      synchronized (TrafficSignalControllerServiceGrpc.class) {
        if ((getGetControllerMethod = TrafficSignalControllerServiceGrpc.getGetControllerMethod) == null) {
          TrafficSignalControllerServiceGrpc.getGetControllerMethod = getGetControllerMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetController"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerReply.getDefaultInstance()))
              .setSchemaDescriptor(new TrafficSignalControllerServiceMethodDescriptorSupplier("GetController"))
              .build();
        }
      }
    }
    return getGetControllerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerReply> getListControllerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListController",
      requestType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerRequest.class,
      responseType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerReply> getListControllerMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerReply> getListControllerMethod;
    if ((getListControllerMethod = TrafficSignalControllerServiceGrpc.getListControllerMethod) == null) {
      synchronized (TrafficSignalControllerServiceGrpc.class) {
        if ((getListControllerMethod = TrafficSignalControllerServiceGrpc.getListControllerMethod) == null) {
          TrafficSignalControllerServiceGrpc.getListControllerMethod = getListControllerMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListController"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerReply.getDefaultInstance()))
              .setSchemaDescriptor(new TrafficSignalControllerServiceMethodDescriptorSupplier("ListController"))
              .build();
        }
      }
    }
    return getListControllerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerReply> getUpdateControllerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateController",
      requestType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerRequest.class,
      responseType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerReply> getUpdateControllerMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerReply> getUpdateControllerMethod;
    if ((getUpdateControllerMethod = TrafficSignalControllerServiceGrpc.getUpdateControllerMethod) == null) {
      synchronized (TrafficSignalControllerServiceGrpc.class) {
        if ((getUpdateControllerMethod = TrafficSignalControllerServiceGrpc.getUpdateControllerMethod) == null) {
          TrafficSignalControllerServiceGrpc.getUpdateControllerMethod = getUpdateControllerMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateController"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerReply.getDefaultInstance()))
              .setSchemaDescriptor(new TrafficSignalControllerServiceMethodDescriptorSupplier("UpdateController"))
              .build();
        }
      }
    }
    return getUpdateControllerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> getDeleteControllerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteController",
      requestType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest.class,
      responseType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> getDeleteControllerMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> getDeleteControllerMethod;
    if ((getDeleteControllerMethod = TrafficSignalControllerServiceGrpc.getDeleteControllerMethod) == null) {
      synchronized (TrafficSignalControllerServiceGrpc.class) {
        if ((getDeleteControllerMethod = TrafficSignalControllerServiceGrpc.getDeleteControllerMethod) == null) {
          TrafficSignalControllerServiceGrpc.getDeleteControllerMethod = getDeleteControllerMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteController"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply.getDefaultInstance()))
              .setSchemaDescriptor(new TrafficSignalControllerServiceMethodDescriptorSupplier("DeleteController"))
              .build();
        }
      }
    }
    return getDeleteControllerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> getEnableControllerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnableController",
      requestType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest.class,
      responseType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> getEnableControllerMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> getEnableControllerMethod;
    if ((getEnableControllerMethod = TrafficSignalControllerServiceGrpc.getEnableControllerMethod) == null) {
      synchronized (TrafficSignalControllerServiceGrpc.class) {
        if ((getEnableControllerMethod = TrafficSignalControllerServiceGrpc.getEnableControllerMethod) == null) {
          TrafficSignalControllerServiceGrpc.getEnableControllerMethod = getEnableControllerMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnableController"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply.getDefaultInstance()))
              .setSchemaDescriptor(new TrafficSignalControllerServiceMethodDescriptorSupplier("EnableController"))
              .build();
        }
      }
    }
    return getEnableControllerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> getDisableControllerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DisableController",
      requestType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest.class,
      responseType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> getDisableControllerMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> getDisableControllerMethod;
    if ((getDisableControllerMethod = TrafficSignalControllerServiceGrpc.getDisableControllerMethod) == null) {
      synchronized (TrafficSignalControllerServiceGrpc.class) {
        if ((getDisableControllerMethod = TrafficSignalControllerServiceGrpc.getDisableControllerMethod) == null) {
          TrafficSignalControllerServiceGrpc.getDisableControllerMethod = getDisableControllerMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DisableController"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply.getDefaultInstance()))
              .setSchemaDescriptor(new TrafficSignalControllerServiceMethodDescriptorSupplier("DisableController"))
              .build();
        }
      }
    }
    return getDisableControllerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportControllersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ImportControllers",
      requestType = com.google.api.HttpBody.class,
      responseType = com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.api.HttpBody,
      com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportControllersMethod() {
    io.grpc.MethodDescriptor<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> getImportControllersMethod;
    if ((getImportControllersMethod = TrafficSignalControllerServiceGrpc.getImportControllersMethod) == null) {
      synchronized (TrafficSignalControllerServiceGrpc.class) {
        if ((getImportControllersMethod = TrafficSignalControllerServiceGrpc.getImportControllersMethod) == null) {
          TrafficSignalControllerServiceGrpc.getImportControllersMethod = getImportControllersMethod =
              io.grpc.MethodDescriptor.<com.google.api.HttpBody, com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ImportControllers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.api.HttpBody.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo.getDefaultInstance()))
              .setSchemaDescriptor(new TrafficSignalControllerServiceMethodDescriptorSupplier("ImportControllers"))
              .build();
        }
      }
    }
    return getImportControllersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ExportSignalControllerReply> getExportControllersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExportControllers",
      requestType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest.class,
      responseType = com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ExportSignalControllerReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest,
      com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ExportSignalControllerReply> getExportControllersMethod() {
    io.grpc.MethodDescriptor<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ExportSignalControllerReply> getExportControllersMethod;
    if ((getExportControllersMethod = TrafficSignalControllerServiceGrpc.getExportControllersMethod) == null) {
      synchronized (TrafficSignalControllerServiceGrpc.class) {
        if ((getExportControllersMethod = TrafficSignalControllerServiceGrpc.getExportControllersMethod) == null) {
          TrafficSignalControllerServiceGrpc.getExportControllersMethod = getExportControllersMethod =
              io.grpc.MethodDescriptor.<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest, com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ExportSignalControllerReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExportControllers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ExportSignalControllerReply.getDefaultInstance()))
              .setSchemaDescriptor(new TrafficSignalControllerServiceMethodDescriptorSupplier("ExportControllers"))
              .build();
        }
      }
    }
    return getExportControllersMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TrafficSignalControllerServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TrafficSignalControllerServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TrafficSignalControllerServiceStub>() {
        @java.lang.Override
        public TrafficSignalControllerServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TrafficSignalControllerServiceStub(channel, callOptions);
        }
      };
    return TrafficSignalControllerServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TrafficSignalControllerServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TrafficSignalControllerServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TrafficSignalControllerServiceBlockingStub>() {
        @java.lang.Override
        public TrafficSignalControllerServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TrafficSignalControllerServiceBlockingStub(channel, callOptions);
        }
      };
    return TrafficSignalControllerServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TrafficSignalControllerServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TrafficSignalControllerServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TrafficSignalControllerServiceFutureStub>() {
        @java.lang.Override
        public TrafficSignalControllerServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TrafficSignalControllerServiceFutureStub(channel, callOptions);
        }
      };
    return TrafficSignalControllerServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class TrafficSignalControllerServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建交通信号机
     * </pre>
     */
    public void newController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNewControllerMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取交通信号机信息
     * </pre>
     */
    public void getController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetControllerMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取交通信号机列表
     * </pre>
     */
    public void listController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListControllerMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新交通信号机信息
     * </pre>
     */
    public void updateController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateControllerMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除交通信号机信息
     * </pre>
     */
    public void deleteController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteControllerMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用交通信号机
     * </pre>
     */
    public void enableController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnableControllerMethod(), responseObserver);
    }

    /**
     * <pre>
     * 停用交通信号机
     * </pre>
     */
    public void disableController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDisableControllerMethod(), responseObserver);
    }

    /**
     * <pre>
     * 导入交通信号机
     * </pre>
     */
    public void importControllers(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getImportControllersMethod(), responseObserver);
    }

    /**
     * <pre>
     * 导出交通信号机
     * </pre>
     */
    public void exportControllers(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ExportSignalControllerReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExportControllersMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getNewControllerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerRequest,
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerReply>(
                  this, METHODID_NEW_CONTROLLER)))
          .addMethod(
            getGetControllerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerRequest,
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerReply>(
                  this, METHODID_GET_CONTROLLER)))
          .addMethod(
            getListControllerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerRequest,
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerReply>(
                  this, METHODID_LIST_CONTROLLER)))
          .addMethod(
            getUpdateControllerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerRequest,
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerReply>(
                  this, METHODID_UPDATE_CONTROLLER)))
          .addMethod(
            getDeleteControllerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest,
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply>(
                  this, METHODID_DELETE_CONTROLLER)))
          .addMethod(
            getEnableControllerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest,
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply>(
                  this, METHODID_ENABLE_CONTROLLER)))
          .addMethod(
            getDisableControllerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest,
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply>(
                  this, METHODID_DISABLE_CONTROLLER)))
          .addMethod(
            getImportControllersMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.api.HttpBody,
                com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>(
                  this, METHODID_IMPORT_CONTROLLERS)))
          .addMethod(
            getExportControllersMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest,
                com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ExportSignalControllerReply>(
                  this, METHODID_EXPORT_CONTROLLERS)))
          .build();
    }
  }

  /**
   */
  public static final class TrafficSignalControllerServiceStub extends io.grpc.stub.AbstractAsyncStub<TrafficSignalControllerServiceStub> {
    private TrafficSignalControllerServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TrafficSignalControllerServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TrafficSignalControllerServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建交通信号机
     * </pre>
     */
    public void newController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNewControllerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取交通信号机信息
     * </pre>
     */
    public void getController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetControllerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取交通信号机列表
     * </pre>
     */
    public void listController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListControllerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新交通信号机信息
     * </pre>
     */
    public void updateController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateControllerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除交通信号机信息
     * </pre>
     */
    public void deleteController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteControllerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用交通信号机
     * </pre>
     */
    public void enableController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnableControllerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 停用交通信号机
     * </pre>
     */
    public void disableController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDisableControllerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 导入交通信号机
     * </pre>
     */
    public void importControllers(com.google.api.HttpBody request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getImportControllersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 导出交通信号机
     * </pre>
     */
    public void exportControllers(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ExportSignalControllerReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExportControllersMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class TrafficSignalControllerServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<TrafficSignalControllerServiceBlockingStub> {
    private TrafficSignalControllerServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TrafficSignalControllerServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TrafficSignalControllerServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建交通信号机
     * </pre>
     */
    public com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerReply newController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNewControllerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取交通信号机信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerReply getController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetControllerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取交通信号机列表
     * </pre>
     */
    public com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerReply listController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListControllerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新交通信号机信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerReply updateController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateControllerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除交通信号机信息
     * </pre>
     */
    public com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply deleteController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteControllerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用交通信号机
     * </pre>
     */
    public com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply enableController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnableControllerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 停用交通信号机
     * </pre>
     */
    public com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply disableController(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDisableControllerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 导入交通信号机
     * </pre>
     */
    public com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo importControllers(com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getImportControllersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 导出交通信号机
     * </pre>
     */
    public com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ExportSignalControllerReply exportControllers(com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExportControllersMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class TrafficSignalControllerServiceFutureStub extends io.grpc.stub.AbstractFutureStub<TrafficSignalControllerServiceFutureStub> {
    private TrafficSignalControllerServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TrafficSignalControllerServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TrafficSignalControllerServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建交通信号机
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerReply> newController(
        com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNewControllerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取交通信号机信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerReply> getController(
        com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetControllerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取交通信号机列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerReply> listController(
        com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListControllerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新交通信号机信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerReply> updateController(
        com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateControllerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除交通信号机信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> deleteController(
        com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteControllerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用交通信号机
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> enableController(
        com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnableControllerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 停用交通信号机
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply> disableController(
        com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDisableControllerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 导入交通信号机
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo> importControllers(
        com.google.api.HttpBody request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getImportControllersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 导出交通信号机
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ExportSignalControllerReply> exportControllers(
        com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExportControllersMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_NEW_CONTROLLER = 0;
  private static final int METHODID_GET_CONTROLLER = 1;
  private static final int METHODID_LIST_CONTROLLER = 2;
  private static final int METHODID_UPDATE_CONTROLLER = 3;
  private static final int METHODID_DELETE_CONTROLLER = 4;
  private static final int METHODID_ENABLE_CONTROLLER = 5;
  private static final int METHODID_DISABLE_CONTROLLER = 6;
  private static final int METHODID_IMPORT_CONTROLLERS = 7;
  private static final int METHODID_EXPORT_CONTROLLERS = 8;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final TrafficSignalControllerServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(TrafficSignalControllerServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_NEW_CONTROLLER:
          serviceImpl.newController((com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.NewSignalControllerReply>) responseObserver);
          break;
        case METHODID_GET_CONTROLLER:
          serviceImpl.getController((com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.GetSignalControllerReply>) responseObserver);
          break;
        case METHODID_LIST_CONTROLLER:
          serviceImpl.listController((com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ListSignalControllerReply>) responseObserver);
          break;
        case METHODID_UPDATE_CONTROLLER:
          serviceImpl.updateController((com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.UpdateSignalControllerReply>) responseObserver);
          break;
        case METHODID_DELETE_CONTROLLER:
          serviceImpl.deleteController((com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply>) responseObserver);
          break;
        case METHODID_ENABLE_CONTROLLER:
          serviceImpl.enableController((com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply>) responseObserver);
          break;
        case METHODID_DISABLE_CONTROLLER:
          serviceImpl.disableController((com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerReply>) responseObserver);
          break;
        case METHODID_IMPORT_CONTROLLERS:
          serviceImpl.importControllers((com.google.api.HttpBody) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.base.BaseProtos.ImportResultReplyVo>) responseObserver);
          break;
        case METHODID_EXPORT_CONTROLLERS:
          serviceImpl.exportControllers((com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.OperationSignalControllerRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.ExportSignalControllerReply>) responseObserver);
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

  private static abstract class TrafficSignalControllerServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TrafficSignalControllerServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.iag.v2x.device.signal.controller.SignalControllerProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TrafficSignalControllerService");
    }
  }

  private static final class TrafficSignalControllerServiceFileDescriptorSupplier
      extends TrafficSignalControllerServiceBaseDescriptorSupplier {
    TrafficSignalControllerServiceFileDescriptorSupplier() {}
  }

  private static final class TrafficSignalControllerServiceMethodDescriptorSupplier
      extends TrafficSignalControllerServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    TrafficSignalControllerServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (TrafficSignalControllerServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TrafficSignalControllerServiceFileDescriptorSupplier())
              .addMethod(getNewControllerMethod())
              .addMethod(getGetControllerMethod())
              .addMethod(getListControllerMethod())
              .addMethod(getUpdateControllerMethod())
              .addMethod(getDeleteControllerMethod())
              .addMethod(getEnableControllerMethod())
              .addMethod(getDisableControllerMethod())
              .addMethod(getImportControllersMethod())
              .addMethod(getExportControllersMethod())
              .build();
        }
      }
    }
    return result;
  }
}
