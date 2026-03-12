package org.fastjob.remote.api;

import static io.grpc.stub.ClientCalls.asyncUnaryCall;
import static io.grpc.stub.ClientCalls.asyncServerStreamingCall;
import static io.grpc.stub.ClientCalls.asyncClientStreamingCall;
import static io.grpc.stub.ClientCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ClientCalls.blockingUnaryCall;
import static io.grpc.stub.ClientCalls.blockingServerStreamingCall;
import static io.grpc.stub.ClientCalls.futureUnaryCall;
import static io.grpc.MethodDescriptor.generateFullMethodName;
import static io.grpc.stub.ServerCalls.asyncUnaryCall;
import static io.grpc.stub.ServerCalls.asyncServerStreamingCall;
import static io.grpc.stub.ServerCalls.asyncClientStreamingCall;
import static io.grpc.stub.ServerCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.6.1)",
    comments = "Source: causa/cgrpc.proto")
public final class DistroGrpc {

  private DistroGrpc() {}

  public static final String SERVICE_NAME = "Distro";

  // Static method descriptors that strictly reflect the proto.
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq,
      org.kjob.remote.protos.CommonCausa.Response> METHOD_SYNC_NODE_INFO =
      io.grpc.MethodDescriptor.<org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq, org.kjob.remote.protos.CommonCausa.Response>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "Distro", "syncNodeInfo"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.CommonCausa.Response.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq,
      org.kjob.remote.protos.CommonCausa.Response> METHOD_REDIRECT_SYNC_INFO =
      io.grpc.MethodDescriptor.<org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq, org.kjob.remote.protos.CommonCausa.Response>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "Distro", "redirectSyncInfo"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.CommonCausa.Response.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<org.kjob.remote.protos.DistroCausa.DataCheckReq,
      org.kjob.remote.protos.CommonCausa.Response> METHOD_CLUSTER_DATA_CHECK =
      io.grpc.MethodDescriptor.<org.kjob.remote.protos.DistroCausa.DataCheckReq, org.kjob.remote.protos.CommonCausa.Response>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "Distro", "clusterDataCheck"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.DistroCausa.DataCheckReq.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.CommonCausa.Response.getDefaultInstance()))
          .build();

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DistroStub newStub(io.grpc.Channel channel) {
    return new DistroStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DistroBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new DistroBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DistroFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new DistroFutureStub(channel);
  }

  /**
   */
  public static abstract class DistroImplBase implements io.grpc.BindableService {

    /**
     */
    public void syncNodeInfo(org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_SYNC_NODE_INFO, responseObserver);
    }

    /**
     */
    public void redirectSyncInfo(org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_REDIRECT_SYNC_INFO, responseObserver);
    }

    /**
     */
    public void clusterDataCheck(org.kjob.remote.protos.DistroCausa.DataCheckReq request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_CLUSTER_DATA_CHECK, responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            METHOD_SYNC_NODE_INFO,
            asyncUnaryCall(
              new MethodHandlers<
                org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq,
                org.kjob.remote.protos.CommonCausa.Response>(
                  this, METHODID_SYNC_NODE_INFO)))
          .addMethod(
            METHOD_REDIRECT_SYNC_INFO,
            asyncUnaryCall(
              new MethodHandlers<
                org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq,
                org.kjob.remote.protos.CommonCausa.Response>(
                  this, METHODID_REDIRECT_SYNC_INFO)))
          .addMethod(
            METHOD_CLUSTER_DATA_CHECK,
            asyncUnaryCall(
              new MethodHandlers<
                org.kjob.remote.protos.DistroCausa.DataCheckReq,
                org.kjob.remote.protos.CommonCausa.Response>(
                  this, METHODID_CLUSTER_DATA_CHECK)))
          .build();
    }
  }

  /**
   */
  public static final class DistroStub extends io.grpc.stub.AbstractStub<DistroStub> {
    private DistroStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DistroStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DistroStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DistroStub(channel, callOptions);
    }

    /**
     */
    public void syncNodeInfo(org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_SYNC_NODE_INFO, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void redirectSyncInfo(org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_REDIRECT_SYNC_INFO, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void clusterDataCheck(org.kjob.remote.protos.DistroCausa.DataCheckReq request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_CLUSTER_DATA_CHECK, getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class DistroBlockingStub extends io.grpc.stub.AbstractStub<DistroBlockingStub> {
    private DistroBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DistroBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DistroBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DistroBlockingStub(channel, callOptions);
    }

    /**
     */
    public org.kjob.remote.protos.CommonCausa.Response syncNodeInfo(org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq request) {
      return blockingUnaryCall(
          getChannel(), METHOD_SYNC_NODE_INFO, getCallOptions(), request);
    }

    /**
     */
    public org.kjob.remote.protos.CommonCausa.Response redirectSyncInfo(org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq request) {
      return blockingUnaryCall(
          getChannel(), METHOD_REDIRECT_SYNC_INFO, getCallOptions(), request);
    }

    /**
     */
    public org.kjob.remote.protos.CommonCausa.Response clusterDataCheck(org.kjob.remote.protos.DistroCausa.DataCheckReq request) {
      return blockingUnaryCall(
          getChannel(), METHOD_CLUSTER_DATA_CHECK, getCallOptions(), request);
    }
  }

  /**
   */
  public static final class DistroFutureStub extends io.grpc.stub.AbstractStub<DistroFutureStub> {
    private DistroFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DistroFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DistroFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DistroFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<org.kjob.remote.protos.CommonCausa.Response> syncNodeInfo(
        org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_SYNC_NODE_INFO, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<org.kjob.remote.protos.CommonCausa.Response> redirectSyncInfo(
        org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_REDIRECT_SYNC_INFO, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<org.kjob.remote.protos.CommonCausa.Response> clusterDataCheck(
        org.kjob.remote.protos.DistroCausa.DataCheckReq request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_CLUSTER_DATA_CHECK, getCallOptions()), request);
    }
  }

  private static final int METHODID_SYNC_NODE_INFO = 0;
  private static final int METHODID_REDIRECT_SYNC_INFO = 1;
  private static final int METHODID_CLUSTER_DATA_CHECK = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DistroImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DistroImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SYNC_NODE_INFO:
          serviceImpl.syncNodeInfo((org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq) request,
              (io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response>) responseObserver);
          break;
        case METHODID_REDIRECT_SYNC_INFO:
          serviceImpl.redirectSyncInfo((org.kjob.remote.protos.DistroCausa.SyncNodeInfoReq) request,
              (io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response>) responseObserver);
          break;
        case METHODID_CLUSTER_DATA_CHECK:
          serviceImpl.clusterDataCheck((org.kjob.remote.protos.DistroCausa.DataCheckReq) request,
              (io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response>) responseObserver);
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

  private static final class DistroDescriptorSupplier implements io.grpc.protobuf.ProtoFileDescriptorSupplier {
    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return org.kjob.remote.api.CausaGrpcClientGen.getDescriptor();
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (DistroGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DistroDescriptorSupplier())
              .addMethod(METHOD_SYNC_NODE_INFO)
              .addMethod(METHOD_REDIRECT_SYNC_INFO)
              .addMethod(METHOD_CLUSTER_DATA_CHECK)
              .build();
        }
      }
    }
    return result;
  }
}
