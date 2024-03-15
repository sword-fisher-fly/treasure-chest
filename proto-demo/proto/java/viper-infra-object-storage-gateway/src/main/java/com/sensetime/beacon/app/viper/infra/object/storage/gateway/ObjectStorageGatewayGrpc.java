package com.sensetime.beacon.app.viper.infra.object.storage.gateway;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * ObjectStorageGateway 接口:
 * 所有的接口均同步执行, RPC 返回时操作结果或错误信息.
 * 错误码:
 * - GRPC: 使用GRPC标准定义的错误码
 *   https://github.com/grpc/grpc/blob/master/doc/statuscodes.md
 * - HTTP: 返回码与GRPC返回码的映射关系
 *   https://github.com/grpc-ecosystem/grpc-gateway/blob/master/runtime/errors.go#L15
 * 不同类型的 Bucket 所支持的功能略有不同, 说明如下:
 * | 功能                         |
 * |------------------------------|
 * | PutObject(Fixed key)         |
 * | PutObject(Autogenereted key) |
 * | GetObject                    |
 * | DeleteObject                 |
 * | ListObjects                  |
 * | DeleteObjectsByDate          |
 * | ScanObjects                  |
 * ---
 * ObjectStorageGateway 功能说明请查阅:
 * http://gitlab.sz.sensetime.com/viper/infra/infra-docs/blob/master/object-store-gateway.md
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: viper/infra-object-storage-gateway/infra-object-storage-gateway.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ObjectStorageGatewayGrpc {

  private ObjectStorageGatewayGrpc() {}

  public static final String SERVICE_NAME = "sensetime.viper.object_storage_gateway.ObjectStorageGateway";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketResponse> getCreateBucketMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateBucket",
      requestType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketRequest.class,
      responseType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketResponse> getCreateBucketMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketResponse> getCreateBucketMethod;
    if ((getCreateBucketMethod = ObjectStorageGatewayGrpc.getCreateBucketMethod) == null) {
      synchronized (ObjectStorageGatewayGrpc.class) {
        if ((getCreateBucketMethod = ObjectStorageGatewayGrpc.getCreateBucketMethod) == null) {
          ObjectStorageGatewayGrpc.getCreateBucketMethod = getCreateBucketMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateBucket"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ObjectStorageGatewayMethodDescriptorSupplier("CreateBucket"))
              .build();
        }
      }
    }
    return getCreateBucketMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsResponse> getListBucketsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListBuckets",
      requestType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsRequest.class,
      responseType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsResponse> getListBucketsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsResponse> getListBucketsMethod;
    if ((getListBucketsMethod = ObjectStorageGatewayGrpc.getListBucketsMethod) == null) {
      synchronized (ObjectStorageGatewayGrpc.class) {
        if ((getListBucketsMethod = ObjectStorageGatewayGrpc.getListBucketsMethod) == null) {
          ObjectStorageGatewayGrpc.getListBucketsMethod = getListBucketsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListBuckets"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ObjectStorageGatewayMethodDescriptorSupplier("ListBuckets"))
              .build();
        }
      }
    }
    return getListBucketsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketResponse> getDeleteBucketMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteBucket",
      requestType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketRequest.class,
      responseType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketResponse> getDeleteBucketMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketResponse> getDeleteBucketMethod;
    if ((getDeleteBucketMethod = ObjectStorageGatewayGrpc.getDeleteBucketMethod) == null) {
      synchronized (ObjectStorageGatewayGrpc.class) {
        if ((getDeleteBucketMethod = ObjectStorageGatewayGrpc.getDeleteBucketMethod) == null) {
          ObjectStorageGatewayGrpc.getDeleteBucketMethod = getDeleteBucketMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteBucket"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ObjectStorageGatewayMethodDescriptorSupplier("DeleteBucket"))
              .build();
        }
      }
    }
    return getDeleteBucketMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectResponse> getGetObjectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetObject",
      requestType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectRequest.class,
      responseType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectResponse> getGetObjectMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectResponse> getGetObjectMethod;
    if ((getGetObjectMethod = ObjectStorageGatewayGrpc.getGetObjectMethod) == null) {
      synchronized (ObjectStorageGatewayGrpc.class) {
        if ((getGetObjectMethod = ObjectStorageGatewayGrpc.getGetObjectMethod) == null) {
          ObjectStorageGatewayGrpc.getGetObjectMethod = getGetObjectMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetObject"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ObjectStorageGatewayMethodDescriptorSupplier("GetObject"))
              .build();
        }
      }
    }
    return getGetObjectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsResponse> getListObjectsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListObjects",
      requestType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsRequest.class,
      responseType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsResponse> getListObjectsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsResponse> getListObjectsMethod;
    if ((getListObjectsMethod = ObjectStorageGatewayGrpc.getListObjectsMethod) == null) {
      synchronized (ObjectStorageGatewayGrpc.class) {
        if ((getListObjectsMethod = ObjectStorageGatewayGrpc.getListObjectsMethod) == null) {
          ObjectStorageGatewayGrpc.getListObjectsMethod = getListObjectsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListObjects"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ObjectStorageGatewayMethodDescriptorSupplier("ListObjects"))
              .build();
        }
      }
    }
    return getListObjectsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectResponse> getPutObjectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PutObject",
      requestType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectRequest.class,
      responseType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectResponse> getPutObjectMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectResponse> getPutObjectMethod;
    if ((getPutObjectMethod = ObjectStorageGatewayGrpc.getPutObjectMethod) == null) {
      synchronized (ObjectStorageGatewayGrpc.class) {
        if ((getPutObjectMethod = ObjectStorageGatewayGrpc.getPutObjectMethod) == null) {
          ObjectStorageGatewayGrpc.getPutObjectMethod = getPutObjectMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PutObject"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ObjectStorageGatewayMethodDescriptorSupplier("PutObject"))
              .build();
        }
      }
    }
    return getPutObjectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysResponse> getReserveObjectKeysMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReserveObjectKeys",
      requestType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysRequest.class,
      responseType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysResponse> getReserveObjectKeysMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysResponse> getReserveObjectKeysMethod;
    if ((getReserveObjectKeysMethod = ObjectStorageGatewayGrpc.getReserveObjectKeysMethod) == null) {
      synchronized (ObjectStorageGatewayGrpc.class) {
        if ((getReserveObjectKeysMethod = ObjectStorageGatewayGrpc.getReserveObjectKeysMethod) == null) {
          ObjectStorageGatewayGrpc.getReserveObjectKeysMethod = getReserveObjectKeysMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReserveObjectKeys"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ObjectStorageGatewayMethodDescriptorSupplier("ReserveObjectKeys"))
              .build();
        }
      }
    }
    return getReserveObjectKeysMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectResponse> getDeleteObjectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteObject",
      requestType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectRequest.class,
      responseType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectResponse> getDeleteObjectMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectResponse> getDeleteObjectMethod;
    if ((getDeleteObjectMethod = ObjectStorageGatewayGrpc.getDeleteObjectMethod) == null) {
      synchronized (ObjectStorageGatewayGrpc.class) {
        if ((getDeleteObjectMethod = ObjectStorageGatewayGrpc.getDeleteObjectMethod) == null) {
          ObjectStorageGatewayGrpc.getDeleteObjectMethod = getDeleteObjectMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteObject"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ObjectStorageGatewayMethodDescriptorSupplier("DeleteObject"))
              .build();
        }
      }
    }
    return getDeleteObjectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsResponse> getScanObjectsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ScanObjects",
      requestType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsRequest.class,
      responseType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsResponse> getScanObjectsMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsResponse> getScanObjectsMethod;
    if ((getScanObjectsMethod = ObjectStorageGatewayGrpc.getScanObjectsMethod) == null) {
      synchronized (ObjectStorageGatewayGrpc.class) {
        if ((getScanObjectsMethod = ObjectStorageGatewayGrpc.getScanObjectsMethod) == null) {
          ObjectStorageGatewayGrpc.getScanObjectsMethod = getScanObjectsMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ScanObjects"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ObjectStorageGatewayMethodDescriptorSupplier("ScanObjects"))
              .build();
        }
      }
    }
    return getScanObjectsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateResponse> getDeleteObjectsByDateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteObjectsByDate",
      requestType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateRequest.class,
      responseType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateResponse> getDeleteObjectsByDateMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateResponse> getDeleteObjectsByDateMethod;
    if ((getDeleteObjectsByDateMethod = ObjectStorageGatewayGrpc.getDeleteObjectsByDateMethod) == null) {
      synchronized (ObjectStorageGatewayGrpc.class) {
        if ((getDeleteObjectsByDateMethod = ObjectStorageGatewayGrpc.getDeleteObjectsByDateMethod) == null) {
          ObjectStorageGatewayGrpc.getDeleteObjectsByDateMethod = getDeleteObjectsByDateMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteObjectsByDate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ObjectStorageGatewayMethodDescriptorSupplier("DeleteObjectsByDate"))
              .build();
        }
      }
    }
    return getDeleteObjectsByDateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateResponse> getDeleteObjectsBeforeDateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteObjectsBeforeDate",
      requestType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateRequest.class,
      responseType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateResponse> getDeleteObjectsBeforeDateMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateResponse> getDeleteObjectsBeforeDateMethod;
    if ((getDeleteObjectsBeforeDateMethod = ObjectStorageGatewayGrpc.getDeleteObjectsBeforeDateMethod) == null) {
      synchronized (ObjectStorageGatewayGrpc.class) {
        if ((getDeleteObjectsBeforeDateMethod = ObjectStorageGatewayGrpc.getDeleteObjectsBeforeDateMethod) == null) {
          ObjectStorageGatewayGrpc.getDeleteObjectsBeforeDateMethod = getDeleteObjectsBeforeDateMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteObjectsBeforeDate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ObjectStorageGatewayMethodDescriptorSupplier("DeleteObjectsBeforeDate"))
              .build();
        }
      }
    }
    return getDeleteObjectsBeforeDateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeResponse> getDeleteObjectsBeforeTimeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteObjectsBeforeTime",
      requestType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeRequest.class,
      responseType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeResponse> getDeleteObjectsBeforeTimeMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeResponse> getDeleteObjectsBeforeTimeMethod;
    if ((getDeleteObjectsBeforeTimeMethod = ObjectStorageGatewayGrpc.getDeleteObjectsBeforeTimeMethod) == null) {
      synchronized (ObjectStorageGatewayGrpc.class) {
        if ((getDeleteObjectsBeforeTimeMethod = ObjectStorageGatewayGrpc.getDeleteObjectsBeforeTimeMethod) == null) {
          ObjectStorageGatewayGrpc.getDeleteObjectsBeforeTimeMethod = getDeleteObjectsBeforeTimeMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteObjectsBeforeTime"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ObjectStorageGatewayMethodDescriptorSupplier("DeleteObjectsBeforeTime"))
              .build();
        }
      }
    }
    return getDeleteObjectsBeforeTimeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoResponse> getGetSystemInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSystemInfo",
      requestType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoRequest.class,
      responseType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoResponse> getGetSystemInfoMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoResponse> getGetSystemInfoMethod;
    if ((getGetSystemInfoMethod = ObjectStorageGatewayGrpc.getGetSystemInfoMethod) == null) {
      synchronized (ObjectStorageGatewayGrpc.class) {
        if ((getGetSystemInfoMethod = ObjectStorageGatewayGrpc.getGetSystemInfoMethod) == null) {
          ObjectStorageGatewayGrpc.getGetSystemInfoMethod = getGetSystemInfoMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSystemInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ObjectStorageGatewayMethodDescriptorSupplier("GetSystemInfo"))
              .build();
        }
      }
    }
    return getGetSystemInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketResponse> getUpdateBucketMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateBucket",
      requestType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketRequest.class,
      responseType = com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketRequest,
      com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketResponse> getUpdateBucketMethod() {
    io.grpc.MethodDescriptor<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketResponse> getUpdateBucketMethod;
    if ((getUpdateBucketMethod = ObjectStorageGatewayGrpc.getUpdateBucketMethod) == null) {
      synchronized (ObjectStorageGatewayGrpc.class) {
        if ((getUpdateBucketMethod = ObjectStorageGatewayGrpc.getUpdateBucketMethod) == null) {
          ObjectStorageGatewayGrpc.getUpdateBucketMethod = getUpdateBucketMethod =
              io.grpc.MethodDescriptor.<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketRequest, com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateBucket"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ObjectStorageGatewayMethodDescriptorSupplier("UpdateBucket"))
              .build();
        }
      }
    }
    return getUpdateBucketMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ObjectStorageGatewayStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ObjectStorageGatewayStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ObjectStorageGatewayStub>() {
        @java.lang.Override
        public ObjectStorageGatewayStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ObjectStorageGatewayStub(channel, callOptions);
        }
      };
    return ObjectStorageGatewayStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ObjectStorageGatewayBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ObjectStorageGatewayBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ObjectStorageGatewayBlockingStub>() {
        @java.lang.Override
        public ObjectStorageGatewayBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ObjectStorageGatewayBlockingStub(channel, callOptions);
        }
      };
    return ObjectStorageGatewayBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ObjectStorageGatewayFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ObjectStorageGatewayFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ObjectStorageGatewayFutureStub>() {
        @java.lang.Override
        public ObjectStorageGatewayFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ObjectStorageGatewayFutureStub(channel, callOptions);
        }
      };
    return ObjectStorageGatewayFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * ObjectStorageGateway 接口:
   * 所有的接口均同步执行, RPC 返回时操作结果或错误信息.
   * 错误码:
   * - GRPC: 使用GRPC标准定义的错误码
   *   https://github.com/grpc/grpc/blob/master/doc/statuscodes.md
   * - HTTP: 返回码与GRPC返回码的映射关系
   *   https://github.com/grpc-ecosystem/grpc-gateway/blob/master/runtime/errors.go#L15
   * 不同类型的 Bucket 所支持的功能略有不同, 说明如下:
   * | 功能                         |
   * |------------------------------|
   * | PutObject(Fixed key)         |
   * | PutObject(Autogenereted key) |
   * | GetObject                    |
   * | DeleteObject                 |
   * | ListObjects                  |
   * | DeleteObjectsByDate          |
   * | ScanObjects                  |
   * ---
   * ObjectStorageGateway 功能说明请查阅:
   * http://gitlab.sz.sensetime.com/viper/infra/infra-docs/blob/master/object-store-gateway.md
   * </pre>
   */
  public static abstract class ObjectStorageGatewayImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建 Bucket 空间 [Internal].
     * [EN] Create Bucket [Internal].
     * </pre>
     */
    public void createBucket(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateBucketMethod(), responseObserver);
    }

    /**
     * <pre>
     * 列出当前所有 Bucket 空间 [Internal].
     * [EN] List all Buckets [Internal].
     * </pre>
     */
    public void listBuckets(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListBucketsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除 Bucket 空间 [Internal].
     * [EN] Delete Bucket [Internal].
     * </pre>
     */
    public void deleteBucket(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteBucketMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取 Object 对象.
     * [EN] Get Object.
     * </pre>
     */
    public void getObject(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetObjectMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询 Object 对象 [Internal].
     * [EN] Query Objects [Internal].
     * </pre>
     */
    public void listObjects(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListObjectsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 上传 Object 对象 [Internal].
     * [EN] Upload Object [Internal].
     * </pre>
     */
    public void putObject(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPutObjectMethod(), responseObserver);
    }

    /**
     * <pre>
     * 申请Object 对象Key [Internal].
     * [EN] Apply Object Keys [Internal].
     * </pre>
     */
    public void reserveObjectKeys(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReserveObjectKeysMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除 Object 对象.
     * [EN] Delete Object.
     * </pre>
     */
    public void deleteObject(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteObjectMethod(), responseObserver);
    }

    /**
     * <pre>
     * 扫描 Object 对象数据 [Internal].
     * [EN] Scan Object data [Internal].
     * </pre>
     */
    public void scanObjects(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getScanObjectsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 按时间删除 Object 对象数据 [Internal].
     * [EN] Delete Object data by time [Internal].
     * </pre>
     */
    public void deleteObjectsByDate(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteObjectsByDateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除某一日期之前的数据.
     * [EN] Delete Object data before time [Internal].
     * </pre>
     */
    public void deleteObjectsBeforeDate(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteObjectsBeforeDateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除某一时间之前的数据. 最小时间粒度:小时,仅支持posix存储的非flattened bucket [SINCE v5.2.0] [Internal]. 
     * [EN] Delete Object data before time. The minimum time granularity is hours. Only the non flattened buckets stored in posix are supported [SINCE v5.2.0] [Internal].
     * </pre>
     */
    public void deleteObjectsBeforeTime(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteObjectsBeforeTimeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取系统用量信息 [Internal].
     * [EN] Get system usage information [Internal].
     * </pre>
     */
    public void getSystemInfo(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSystemInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新bucket元信息 [SINCE v1.4.0] [Internal].
     * [EN] Update bucket meta information [SINCE v1.4.0] [Internal].
     * </pre>
     */
    public void updateBucket(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateBucketMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateBucketMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketRequest,
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketResponse>(
                  this, METHODID_CREATE_BUCKET)))
          .addMethod(
            getListBucketsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsRequest,
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsResponse>(
                  this, METHODID_LIST_BUCKETS)))
          .addMethod(
            getDeleteBucketMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketRequest,
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketResponse>(
                  this, METHODID_DELETE_BUCKET)))
          .addMethod(
            getGetObjectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectRequest,
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectResponse>(
                  this, METHODID_GET_OBJECT)))
          .addMethod(
            getListObjectsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsRequest,
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsResponse>(
                  this, METHODID_LIST_OBJECTS)))
          .addMethod(
            getPutObjectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectRequest,
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectResponse>(
                  this, METHODID_PUT_OBJECT)))
          .addMethod(
            getReserveObjectKeysMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysRequest,
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysResponse>(
                  this, METHODID_RESERVE_OBJECT_KEYS)))
          .addMethod(
            getDeleteObjectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectRequest,
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectResponse>(
                  this, METHODID_DELETE_OBJECT)))
          .addMethod(
            getScanObjectsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsRequest,
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsResponse>(
                  this, METHODID_SCAN_OBJECTS)))
          .addMethod(
            getDeleteObjectsByDateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateRequest,
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateResponse>(
                  this, METHODID_DELETE_OBJECTS_BY_DATE)))
          .addMethod(
            getDeleteObjectsBeforeDateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateRequest,
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateResponse>(
                  this, METHODID_DELETE_OBJECTS_BEFORE_DATE)))
          .addMethod(
            getDeleteObjectsBeforeTimeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeRequest,
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeResponse>(
                  this, METHODID_DELETE_OBJECTS_BEFORE_TIME)))
          .addMethod(
            getGetSystemInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoRequest,
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoResponse>(
                  this, METHODID_GET_SYSTEM_INFO)))
          .addMethod(
            getUpdateBucketMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketRequest,
                com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketResponse>(
                  this, METHODID_UPDATE_BUCKET)))
          .build();
    }
  }

  /**
   * <pre>
   * ObjectStorageGateway 接口:
   * 所有的接口均同步执行, RPC 返回时操作结果或错误信息.
   * 错误码:
   * - GRPC: 使用GRPC标准定义的错误码
   *   https://github.com/grpc/grpc/blob/master/doc/statuscodes.md
   * - HTTP: 返回码与GRPC返回码的映射关系
   *   https://github.com/grpc-ecosystem/grpc-gateway/blob/master/runtime/errors.go#L15
   * 不同类型的 Bucket 所支持的功能略有不同, 说明如下:
   * | 功能                         |
   * |------------------------------|
   * | PutObject(Fixed key)         |
   * | PutObject(Autogenereted key) |
   * | GetObject                    |
   * | DeleteObject                 |
   * | ListObjects                  |
   * | DeleteObjectsByDate          |
   * | ScanObjects                  |
   * ---
   * ObjectStorageGateway 功能说明请查阅:
   * http://gitlab.sz.sensetime.com/viper/infra/infra-docs/blob/master/object-store-gateway.md
   * </pre>
   */
  public static final class ObjectStorageGatewayStub extends io.grpc.stub.AbstractAsyncStub<ObjectStorageGatewayStub> {
    private ObjectStorageGatewayStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ObjectStorageGatewayStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ObjectStorageGatewayStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建 Bucket 空间 [Internal].
     * [EN] Create Bucket [Internal].
     * </pre>
     */
    public void createBucket(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateBucketMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 列出当前所有 Bucket 空间 [Internal].
     * [EN] List all Buckets [Internal].
     * </pre>
     */
    public void listBuckets(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListBucketsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除 Bucket 空间 [Internal].
     * [EN] Delete Bucket [Internal].
     * </pre>
     */
    public void deleteBucket(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteBucketMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取 Object 对象.
     * [EN] Get Object.
     * </pre>
     */
    public void getObject(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetObjectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询 Object 对象 [Internal].
     * [EN] Query Objects [Internal].
     * </pre>
     */
    public void listObjects(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListObjectsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 上传 Object 对象 [Internal].
     * [EN] Upload Object [Internal].
     * </pre>
     */
    public void putObject(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPutObjectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 申请Object 对象Key [Internal].
     * [EN] Apply Object Keys [Internal].
     * </pre>
     */
    public void reserveObjectKeys(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReserveObjectKeysMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除 Object 对象.
     * [EN] Delete Object.
     * </pre>
     */
    public void deleteObject(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteObjectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 扫描 Object 对象数据 [Internal].
     * [EN] Scan Object data [Internal].
     * </pre>
     */
    public void scanObjects(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getScanObjectsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 按时间删除 Object 对象数据 [Internal].
     * [EN] Delete Object data by time [Internal].
     * </pre>
     */
    public void deleteObjectsByDate(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteObjectsByDateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除某一日期之前的数据.
     * [EN] Delete Object data before time [Internal].
     * </pre>
     */
    public void deleteObjectsBeforeDate(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteObjectsBeforeDateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除某一时间之前的数据. 最小时间粒度:小时,仅支持posix存储的非flattened bucket [SINCE v5.2.0] [Internal]. 
     * [EN] Delete Object data before time. The minimum time granularity is hours. Only the non flattened buckets stored in posix are supported [SINCE v5.2.0] [Internal].
     * </pre>
     */
    public void deleteObjectsBeforeTime(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteObjectsBeforeTimeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取系统用量信息 [Internal].
     * [EN] Get system usage information [Internal].
     * </pre>
     */
    public void getSystemInfo(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSystemInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新bucket元信息 [SINCE v1.4.0] [Internal].
     * [EN] Update bucket meta information [SINCE v1.4.0] [Internal].
     * </pre>
     */
    public void updateBucket(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketRequest request,
        io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateBucketMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * ObjectStorageGateway 接口:
   * 所有的接口均同步执行, RPC 返回时操作结果或错误信息.
   * 错误码:
   * - GRPC: 使用GRPC标准定义的错误码
   *   https://github.com/grpc/grpc/blob/master/doc/statuscodes.md
   * - HTTP: 返回码与GRPC返回码的映射关系
   *   https://github.com/grpc-ecosystem/grpc-gateway/blob/master/runtime/errors.go#L15
   * 不同类型的 Bucket 所支持的功能略有不同, 说明如下:
   * | 功能                         |
   * |------------------------------|
   * | PutObject(Fixed key)         |
   * | PutObject(Autogenereted key) |
   * | GetObject                    |
   * | DeleteObject                 |
   * | ListObjects                  |
   * | DeleteObjectsByDate          |
   * | ScanObjects                  |
   * ---
   * ObjectStorageGateway 功能说明请查阅:
   * http://gitlab.sz.sensetime.com/viper/infra/infra-docs/blob/master/object-store-gateway.md
   * </pre>
   */
  public static final class ObjectStorageGatewayBlockingStub extends io.grpc.stub.AbstractBlockingStub<ObjectStorageGatewayBlockingStub> {
    private ObjectStorageGatewayBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ObjectStorageGatewayBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ObjectStorageGatewayBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建 Bucket 空间 [Internal].
     * [EN] Create Bucket [Internal].
     * </pre>
     */
    public com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketResponse createBucket(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateBucketMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 列出当前所有 Bucket 空间 [Internal].
     * [EN] List all Buckets [Internal].
     * </pre>
     */
    public com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsResponse listBuckets(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListBucketsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除 Bucket 空间 [Internal].
     * [EN] Delete Bucket [Internal].
     * </pre>
     */
    public com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketResponse deleteBucket(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteBucketMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取 Object 对象.
     * [EN] Get Object.
     * </pre>
     */
    public com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectResponse getObject(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetObjectMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询 Object 对象 [Internal].
     * [EN] Query Objects [Internal].
     * </pre>
     */
    public com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsResponse listObjects(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListObjectsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 上传 Object 对象 [Internal].
     * [EN] Upload Object [Internal].
     * </pre>
     */
    public com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectResponse putObject(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPutObjectMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 申请Object 对象Key [Internal].
     * [EN] Apply Object Keys [Internal].
     * </pre>
     */
    public com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysResponse reserveObjectKeys(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReserveObjectKeysMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除 Object 对象.
     * [EN] Delete Object.
     * </pre>
     */
    public com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectResponse deleteObject(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteObjectMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 扫描 Object 对象数据 [Internal].
     * [EN] Scan Object data [Internal].
     * </pre>
     */
    public com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsResponse scanObjects(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getScanObjectsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 按时间删除 Object 对象数据 [Internal].
     * [EN] Delete Object data by time [Internal].
     * </pre>
     */
    public com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateResponse deleteObjectsByDate(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteObjectsByDateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除某一日期之前的数据.
     * [EN] Delete Object data before time [Internal].
     * </pre>
     */
    public com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateResponse deleteObjectsBeforeDate(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteObjectsBeforeDateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除某一时间之前的数据. 最小时间粒度:小时,仅支持posix存储的非flattened bucket [SINCE v5.2.0] [Internal]. 
     * [EN] Delete Object data before time. The minimum time granularity is hours. Only the non flattened buckets stored in posix are supported [SINCE v5.2.0] [Internal].
     * </pre>
     */
    public com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeResponse deleteObjectsBeforeTime(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteObjectsBeforeTimeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取系统用量信息 [Internal].
     * [EN] Get system usage information [Internal].
     * </pre>
     */
    public com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoResponse getSystemInfo(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSystemInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新bucket元信息 [SINCE v1.4.0] [Internal].
     * [EN] Update bucket meta information [SINCE v1.4.0] [Internal].
     * </pre>
     */
    public com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketResponse updateBucket(com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateBucketMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * ObjectStorageGateway 接口:
   * 所有的接口均同步执行, RPC 返回时操作结果或错误信息.
   * 错误码:
   * - GRPC: 使用GRPC标准定义的错误码
   *   https://github.com/grpc/grpc/blob/master/doc/statuscodes.md
   * - HTTP: 返回码与GRPC返回码的映射关系
   *   https://github.com/grpc-ecosystem/grpc-gateway/blob/master/runtime/errors.go#L15
   * 不同类型的 Bucket 所支持的功能略有不同, 说明如下:
   * | 功能                         |
   * |------------------------------|
   * | PutObject(Fixed key)         |
   * | PutObject(Autogenereted key) |
   * | GetObject                    |
   * | DeleteObject                 |
   * | ListObjects                  |
   * | DeleteObjectsByDate          |
   * | ScanObjects                  |
   * ---
   * ObjectStorageGateway 功能说明请查阅:
   * http://gitlab.sz.sensetime.com/viper/infra/infra-docs/blob/master/object-store-gateway.md
   * </pre>
   */
  public static final class ObjectStorageGatewayFutureStub extends io.grpc.stub.AbstractFutureStub<ObjectStorageGatewayFutureStub> {
    private ObjectStorageGatewayFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ObjectStorageGatewayFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ObjectStorageGatewayFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建 Bucket 空间 [Internal].
     * [EN] Create Bucket [Internal].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketResponse> createBucket(
        com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateBucketMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 列出当前所有 Bucket 空间 [Internal].
     * [EN] List all Buckets [Internal].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsResponse> listBuckets(
        com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListBucketsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除 Bucket 空间 [Internal].
     * [EN] Delete Bucket [Internal].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketResponse> deleteBucket(
        com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteBucketMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取 Object 对象.
     * [EN] Get Object.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectResponse> getObject(
        com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetObjectMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询 Object 对象 [Internal].
     * [EN] Query Objects [Internal].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsResponse> listObjects(
        com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListObjectsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 上传 Object 对象 [Internal].
     * [EN] Upload Object [Internal].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectResponse> putObject(
        com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPutObjectMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 申请Object 对象Key [Internal].
     * [EN] Apply Object Keys [Internal].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysResponse> reserveObjectKeys(
        com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReserveObjectKeysMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除 Object 对象.
     * [EN] Delete Object.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectResponse> deleteObject(
        com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteObjectMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 扫描 Object 对象数据 [Internal].
     * [EN] Scan Object data [Internal].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsResponse> scanObjects(
        com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getScanObjectsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 按时间删除 Object 对象数据 [Internal].
     * [EN] Delete Object data by time [Internal].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateResponse> deleteObjectsByDate(
        com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteObjectsByDateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除某一日期之前的数据.
     * [EN] Delete Object data before time [Internal].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateResponse> deleteObjectsBeforeDate(
        com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteObjectsBeforeDateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除某一时间之前的数据. 最小时间粒度:小时,仅支持posix存储的非flattened bucket [SINCE v5.2.0] [Internal]. 
     * [EN] Delete Object data before time. The minimum time granularity is hours. Only the non flattened buckets stored in posix are supported [SINCE v5.2.0] [Internal].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeResponse> deleteObjectsBeforeTime(
        com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteObjectsBeforeTimeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取系统用量信息 [Internal].
     * [EN] Get system usage information [Internal].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoResponse> getSystemInfo(
        com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSystemInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新bucket元信息 [SINCE v1.4.0] [Internal].
     * [EN] Update bucket meta information [SINCE v1.4.0] [Internal].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketResponse> updateBucket(
        com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateBucketMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_BUCKET = 0;
  private static final int METHODID_LIST_BUCKETS = 1;
  private static final int METHODID_DELETE_BUCKET = 2;
  private static final int METHODID_GET_OBJECT = 3;
  private static final int METHODID_LIST_OBJECTS = 4;
  private static final int METHODID_PUT_OBJECT = 5;
  private static final int METHODID_RESERVE_OBJECT_KEYS = 6;
  private static final int METHODID_DELETE_OBJECT = 7;
  private static final int METHODID_SCAN_OBJECTS = 8;
  private static final int METHODID_DELETE_OBJECTS_BY_DATE = 9;
  private static final int METHODID_DELETE_OBJECTS_BEFORE_DATE = 10;
  private static final int METHODID_DELETE_OBJECTS_BEFORE_TIME = 11;
  private static final int METHODID_GET_SYSTEM_INFO = 12;
  private static final int METHODID_UPDATE_BUCKET = 13;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ObjectStorageGatewayImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ObjectStorageGatewayImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_BUCKET:
          serviceImpl.createBucket((com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.CreateBucketResponse>) responseObserver);
          break;
        case METHODID_LIST_BUCKETS:
          serviceImpl.listBuckets((com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListBucketsResponse>) responseObserver);
          break;
        case METHODID_DELETE_BUCKET:
          serviceImpl.deleteBucket((com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteBucketResponse>) responseObserver);
          break;
        case METHODID_GET_OBJECT:
          serviceImpl.getObject((com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetObjectResponse>) responseObserver);
          break;
        case METHODID_LIST_OBJECTS:
          serviceImpl.listObjects((com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ListObjectsResponse>) responseObserver);
          break;
        case METHODID_PUT_OBJECT:
          serviceImpl.putObject((com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.PutObjectResponse>) responseObserver);
          break;
        case METHODID_RESERVE_OBJECT_KEYS:
          serviceImpl.reserveObjectKeys((com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ReserveObjectKeysResponse>) responseObserver);
          break;
        case METHODID_DELETE_OBJECT:
          serviceImpl.deleteObject((com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectResponse>) responseObserver);
          break;
        case METHODID_SCAN_OBJECTS:
          serviceImpl.scanObjects((com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.ScanObjectsResponse>) responseObserver);
          break;
        case METHODID_DELETE_OBJECTS_BY_DATE:
          serviceImpl.deleteObjectsByDate((com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsByDateResponse>) responseObserver);
          break;
        case METHODID_DELETE_OBJECTS_BEFORE_DATE:
          serviceImpl.deleteObjectsBeforeDate((com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeDateResponse>) responseObserver);
          break;
        case METHODID_DELETE_OBJECTS_BEFORE_TIME:
          serviceImpl.deleteObjectsBeforeTime((com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.DeleteObjectsBeforeTimeResponse>) responseObserver);
          break;
        case METHODID_GET_SYSTEM_INFO:
          serviceImpl.getSystemInfo((com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.GetSystemInfoResponse>) responseObserver);
          break;
        case METHODID_UPDATE_BUCKET:
          serviceImpl.updateBucket((com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketRequest) request,
              (io.grpc.stub.StreamObserver<com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.UpdateBucketResponse>) responseObserver);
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

  private static abstract class ObjectStorageGatewayBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ObjectStorageGatewayBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sensetime.beacon.app.viper.infra.object.storage.gateway.InfraObjectStorageGatewayProtos.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ObjectStorageGateway");
    }
  }

  private static final class ObjectStorageGatewayFileDescriptorSupplier
      extends ObjectStorageGatewayBaseDescriptorSupplier {
    ObjectStorageGatewayFileDescriptorSupplier() {}
  }

  private static final class ObjectStorageGatewayMethodDescriptorSupplier
      extends ObjectStorageGatewayBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ObjectStorageGatewayMethodDescriptorSupplier(String methodName) {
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
      synchronized (ObjectStorageGatewayGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ObjectStorageGatewayFileDescriptorSupplier())
              .addMethod(getCreateBucketMethod())
              .addMethod(getListBucketsMethod())
              .addMethod(getDeleteBucketMethod())
              .addMethod(getGetObjectMethod())
              .addMethod(getListObjectsMethod())
              .addMethod(getPutObjectMethod())
              .addMethod(getReserveObjectKeysMethod())
              .addMethod(getDeleteObjectMethod())
              .addMethod(getScanObjectsMethod())
              .addMethod(getDeleteObjectsByDateMethod())
              .addMethod(getDeleteObjectsBeforeDateMethod())
              .addMethod(getDeleteObjectsBeforeTimeMethod())
              .addMethod(getGetSystemInfoMethod())
              .addMethod(getUpdateBucketMethod())
              .build();
        }
      }
    }
    return result;
  }
}
