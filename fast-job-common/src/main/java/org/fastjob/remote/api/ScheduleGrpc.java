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
public final class ScheduleGrpc {

  private ScheduleGrpc() {}

  public static final String SERVICE_NAME = "Schedule";

  // Static method descriptors that strictly reflect the proto.
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<org.kjob.remote.protos.ScheduleCausa.WorkerHeartbeat,
      org.kjob.remote.protos.CommonCausa.Response> METHOD_REPORT_WORKER_HEARTBEAT =
      io.grpc.MethodDescriptor.<org.kjob.remote.protos.ScheduleCausa.WorkerHeartbeat, org.kjob.remote.protos.CommonCausa.Response>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "Schedule", "reportWorkerHeartbeat"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.ScheduleCausa.WorkerHeartbeat.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.CommonCausa.Response.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<org.kjob.remote.protos.ScheduleCausa.ServerScheduleJobReq,
      org.kjob.remote.protos.CommonCausa.Response> METHOD_SERVER_SCHEDULE_JOB =
      io.grpc.MethodDescriptor.<org.kjob.remote.protos.ScheduleCausa.ServerScheduleJobReq, org.kjob.remote.protos.CommonCausa.Response>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "Schedule", "serverScheduleJob"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.ScheduleCausa.ServerScheduleJobReq.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.CommonCausa.Response.getDefaultInstance()))
          .build();

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ScheduleStub newStub(io.grpc.Channel channel) {
    return new ScheduleStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ScheduleBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new ScheduleBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ScheduleFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new ScheduleFutureStub(channel);
  }

  /**
   */
  public static abstract class ScheduleImplBase implements io.grpc.BindableService {

    /**
     */
    public void reportWorkerHeartbeat(org.kjob.remote.protos.ScheduleCausa.WorkerHeartbeat request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_REPORT_WORKER_HEARTBEAT, responseObserver);
    }

    /**
     */
    public void serverScheduleJob(org.kjob.remote.protos.ScheduleCausa.ServerScheduleJobReq request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_SERVER_SCHEDULE_JOB, responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            METHOD_REPORT_WORKER_HEARTBEAT,
            asyncUnaryCall(
              new MethodHandlers<
                org.kjob.remote.protos.ScheduleCausa.WorkerHeartbeat,
                org.kjob.remote.protos.CommonCausa.Response>(
                  this, METHODID_REPORT_WORKER_HEARTBEAT)))
          .addMethod(
            METHOD_SERVER_SCHEDULE_JOB,
            asyncUnaryCall(
              new MethodHandlers<
                org.kjob.remote.protos.ScheduleCausa.ServerScheduleJobReq,
                org.kjob.remote.protos.CommonCausa.Response>(
                  this, METHODID_SERVER_SCHEDULE_JOB)))
          .build();
    }
  }

  /**
   */
  public static final class ScheduleStub extends io.grpc.stub.AbstractStub<ScheduleStub> {
    private ScheduleStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ScheduleStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ScheduleStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ScheduleStub(channel, callOptions);
    }

    /**
     */
    public void reportWorkerHeartbeat(org.kjob.remote.protos.ScheduleCausa.WorkerHeartbeat request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_REPORT_WORKER_HEARTBEAT, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void serverScheduleJob(org.kjob.remote.protos.ScheduleCausa.ServerScheduleJobReq request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_SERVER_SCHEDULE_JOB, getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ScheduleBlockingStub extends io.grpc.stub.AbstractStub<ScheduleBlockingStub> {
    private ScheduleBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ScheduleBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ScheduleBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ScheduleBlockingStub(channel, callOptions);
    }

    /**
     */
    public org.kjob.remote.protos.CommonCausa.Response reportWorkerHeartbeat(org.kjob.remote.protos.ScheduleCausa.WorkerHeartbeat request) {
      return blockingUnaryCall(
          getChannel(), METHOD_REPORT_WORKER_HEARTBEAT, getCallOptions(), request);
    }

    /**
     */
    public org.kjob.remote.protos.CommonCausa.Response serverScheduleJob(org.kjob.remote.protos.ScheduleCausa.ServerScheduleJobReq request) {
      return blockingUnaryCall(
          getChannel(), METHOD_SERVER_SCHEDULE_JOB, getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ScheduleFutureStub extends io.grpc.stub.AbstractStub<ScheduleFutureStub> {
    private ScheduleFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ScheduleFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ScheduleFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ScheduleFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<org.kjob.remote.protos.CommonCausa.Response> reportWorkerHeartbeat(
        org.kjob.remote.protos.ScheduleCausa.WorkerHeartbeat request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_REPORT_WORKER_HEARTBEAT, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<org.kjob.remote.protos.CommonCausa.Response> serverScheduleJob(
        org.kjob.remote.protos.ScheduleCausa.ServerScheduleJobReq request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_SERVER_SCHEDULE_JOB, getCallOptions()), request);
    }
  }

  private static final int METHODID_REPORT_WORKER_HEARTBEAT = 0;
  private static final int METHODID_SERVER_SCHEDULE_JOB = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ScheduleImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ScheduleImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_REPORT_WORKER_HEARTBEAT:
          serviceImpl.reportWorkerHeartbeat((org.kjob.remote.protos.ScheduleCausa.WorkerHeartbeat) request,
              (io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response>) responseObserver);
          break;
        case METHODID_SERVER_SCHEDULE_JOB:
          serviceImpl.serverScheduleJob((org.kjob.remote.protos.ScheduleCausa.ServerScheduleJobReq) request,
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

  private static final class ScheduleDescriptorSupplier implements io.grpc.protobuf.ProtoFileDescriptorSupplier {
    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return org.kjob.remote.api.CausaGrpcClientGen.getDescriptor();
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (ScheduleGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ScheduleDescriptorSupplier())
              .addMethod(METHOD_REPORT_WORKER_HEARTBEAT)
              .addMethod(METHOD_SERVER_SCHEDULE_JOB)
              .build();
        }
      }
    }
    return result;
  }
}
