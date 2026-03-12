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
public final class MqGrpc {

  private MqGrpc() {}

  public static final String SERVICE_NAME = "Mq";

  // Static method descriptors that strictly reflect the proto.
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<org.kjob.remote.protos.MqCausa.Message,
      org.kjob.remote.protos.CommonCausa.Response> METHOD_SEND =
      io.grpc.MethodDescriptor.<org.kjob.remote.protos.MqCausa.Message, org.kjob.remote.protos.CommonCausa.Response>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "Mq", "send"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.MqCausa.Message.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.CommonCausa.Response.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<org.kjob.remote.protos.MqCausa.CreateJobReq,
      org.kjob.remote.protos.CommonCausa.Response> METHOD_CREATE_JOB =
      io.grpc.MethodDescriptor.<org.kjob.remote.protos.MqCausa.CreateJobReq, org.kjob.remote.protos.CommonCausa.Response>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "Mq", "createJob"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.MqCausa.CreateJobReq.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.CommonCausa.Response.getDefaultInstance()))
          .build();

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MqStub newStub(io.grpc.Channel channel) {
    return new MqStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MqBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new MqBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MqFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new MqFutureStub(channel);
  }

  /**
   */
  public static abstract class MqImplBase implements io.grpc.BindableService {

    /**
     */
    public void send(org.kjob.remote.protos.MqCausa.Message request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_SEND, responseObserver);
    }

    /**
     */
    public void createJob(org.kjob.remote.protos.MqCausa.CreateJobReq request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_CREATE_JOB, responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            METHOD_SEND,
            asyncUnaryCall(
              new MethodHandlers<
                org.kjob.remote.protos.MqCausa.Message,
                org.kjob.remote.protos.CommonCausa.Response>(
                  this, METHODID_SEND)))
          .addMethod(
            METHOD_CREATE_JOB,
            asyncUnaryCall(
              new MethodHandlers<
                org.kjob.remote.protos.MqCausa.CreateJobReq,
                org.kjob.remote.protos.CommonCausa.Response>(
                  this, METHODID_CREATE_JOB)))
          .build();
    }
  }

  /**
   */
  public static final class MqStub extends io.grpc.stub.AbstractStub<MqStub> {
    private MqStub(io.grpc.Channel channel) {
      super(channel);
    }

    private MqStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MqStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new MqStub(channel, callOptions);
    }

    /**
     */
    public void send(org.kjob.remote.protos.MqCausa.Message request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_SEND, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createJob(org.kjob.remote.protos.MqCausa.CreateJobReq request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_CREATE_JOB, getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MqBlockingStub extends io.grpc.stub.AbstractStub<MqBlockingStub> {
    private MqBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private MqBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MqBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new MqBlockingStub(channel, callOptions);
    }

    /**
     */
    public org.kjob.remote.protos.CommonCausa.Response send(org.kjob.remote.protos.MqCausa.Message request) {
      return blockingUnaryCall(
          getChannel(), METHOD_SEND, getCallOptions(), request);
    }

    /**
     */
    public org.kjob.remote.protos.CommonCausa.Response createJob(org.kjob.remote.protos.MqCausa.CreateJobReq request) {
      return blockingUnaryCall(
          getChannel(), METHOD_CREATE_JOB, getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MqFutureStub extends io.grpc.stub.AbstractStub<MqFutureStub> {
    private MqFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private MqFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MqFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new MqFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<org.kjob.remote.protos.CommonCausa.Response> send(
        org.kjob.remote.protos.MqCausa.Message request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_SEND, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<org.kjob.remote.protos.CommonCausa.Response> createJob(
        org.kjob.remote.protos.MqCausa.CreateJobReq request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_CREATE_JOB, getCallOptions()), request);
    }
  }

  private static final int METHODID_SEND = 0;
  private static final int METHODID_CREATE_JOB = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MqImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MqImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SEND:
          serviceImpl.send((org.kjob.remote.protos.MqCausa.Message) request,
              (io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response>) responseObserver);
          break;
        case METHODID_CREATE_JOB:
          serviceImpl.createJob((org.kjob.remote.protos.MqCausa.CreateJobReq) request,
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

  private static final class MqDescriptorSupplier implements io.grpc.protobuf.ProtoFileDescriptorSupplier {
    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return org.kjob.remote.api.CausaGrpcClientGen.getDescriptor();
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (MqGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MqDescriptorSupplier())
              .addMethod(METHOD_SEND)
              .addMethod(METHOD_CREATE_JOB)
              .build();
        }
      }
    }
    return result;
  }
}
