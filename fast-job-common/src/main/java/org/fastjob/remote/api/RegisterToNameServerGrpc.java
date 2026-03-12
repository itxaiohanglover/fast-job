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
public final class RegisterToNameServerGrpc {

  private RegisterToNameServerGrpc() {}

  public static final String SERVICE_NAME = "RegisterToNameServer";

  // Static method descriptors that strictly reflect the proto.
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<org.kjob.remote.protos.RegisterCausa.ServerRegisterReporter,
      org.kjob.remote.protos.CommonCausa.Response> METHOD_SERVER_REGISTER =
      io.grpc.MethodDescriptor.<org.kjob.remote.protos.RegisterCausa.ServerRegisterReporter, org.kjob.remote.protos.CommonCausa.Response>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "RegisterToNameServer", "serverRegister"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.RegisterCausa.ServerRegisterReporter.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.CommonCausa.Response.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<org.kjob.remote.protos.RegisterCausa.WorkerSubscribeReq,
      org.kjob.remote.protos.CommonCausa.Response> METHOD_WORKER_SUBSCRIBE =
      io.grpc.MethodDescriptor.<org.kjob.remote.protos.RegisterCausa.WorkerSubscribeReq, org.kjob.remote.protos.CommonCausa.Response>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "RegisterToNameServer", "workerSubscribe"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.RegisterCausa.WorkerSubscribeReq.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.CommonCausa.Response.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<org.kjob.remote.protos.RegisterCausa.FetchServerAddressListReq,
      org.kjob.remote.protos.CommonCausa.Response> METHOD_FETCH_SERVER_LIST =
      io.grpc.MethodDescriptor.<org.kjob.remote.protos.RegisterCausa.FetchServerAddressListReq, org.kjob.remote.protos.CommonCausa.Response>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "RegisterToNameServer", "fetchServerList"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.RegisterCausa.FetchServerAddressListReq.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              org.kjob.remote.protos.CommonCausa.Response.getDefaultInstance()))
          .build();

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RegisterToNameServerStub newStub(io.grpc.Channel channel) {
    return new RegisterToNameServerStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RegisterToNameServerBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new RegisterToNameServerBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RegisterToNameServerFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new RegisterToNameServerFutureStub(channel);
  }

  /**
   */
  public static abstract class RegisterToNameServerImplBase implements io.grpc.BindableService {

    /**
     */
    public void serverRegister(org.kjob.remote.protos.RegisterCausa.ServerRegisterReporter request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_SERVER_REGISTER, responseObserver);
    }

    /**
     */
    public void workerSubscribe(org.kjob.remote.protos.RegisterCausa.WorkerSubscribeReq request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_WORKER_SUBSCRIBE, responseObserver);
    }

    /**
     */
    public void fetchServerList(org.kjob.remote.protos.RegisterCausa.FetchServerAddressListReq request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_FETCH_SERVER_LIST, responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            METHOD_SERVER_REGISTER,
            asyncUnaryCall(
              new MethodHandlers<
                org.kjob.remote.protos.RegisterCausa.ServerRegisterReporter,
                org.kjob.remote.protos.CommonCausa.Response>(
                  this, METHODID_SERVER_REGISTER)))
          .addMethod(
            METHOD_WORKER_SUBSCRIBE,
            asyncUnaryCall(
              new MethodHandlers<
                org.kjob.remote.protos.RegisterCausa.WorkerSubscribeReq,
                org.kjob.remote.protos.CommonCausa.Response>(
                  this, METHODID_WORKER_SUBSCRIBE)))
          .addMethod(
            METHOD_FETCH_SERVER_LIST,
            asyncUnaryCall(
              new MethodHandlers<
                org.kjob.remote.protos.RegisterCausa.FetchServerAddressListReq,
                org.kjob.remote.protos.CommonCausa.Response>(
                  this, METHODID_FETCH_SERVER_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class RegisterToNameServerStub extends io.grpc.stub.AbstractStub<RegisterToNameServerStub> {
    private RegisterToNameServerStub(io.grpc.Channel channel) {
      super(channel);
    }

    private RegisterToNameServerStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RegisterToNameServerStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new RegisterToNameServerStub(channel, callOptions);
    }

    /**
     */
    public void serverRegister(org.kjob.remote.protos.RegisterCausa.ServerRegisterReporter request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_SERVER_REGISTER, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void workerSubscribe(org.kjob.remote.protos.RegisterCausa.WorkerSubscribeReq request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_WORKER_SUBSCRIBE, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void fetchServerList(org.kjob.remote.protos.RegisterCausa.FetchServerAddressListReq request,
        io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_FETCH_SERVER_LIST, getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class RegisterToNameServerBlockingStub extends io.grpc.stub.AbstractStub<RegisterToNameServerBlockingStub> {
    private RegisterToNameServerBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private RegisterToNameServerBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RegisterToNameServerBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new RegisterToNameServerBlockingStub(channel, callOptions);
    }

    /**
     */
    public org.kjob.remote.protos.CommonCausa.Response serverRegister(org.kjob.remote.protos.RegisterCausa.ServerRegisterReporter request) {
      return blockingUnaryCall(
          getChannel(), METHOD_SERVER_REGISTER, getCallOptions(), request);
    }

    /**
     */
    public org.kjob.remote.protos.CommonCausa.Response workerSubscribe(org.kjob.remote.protos.RegisterCausa.WorkerSubscribeReq request) {
      return blockingUnaryCall(
          getChannel(), METHOD_WORKER_SUBSCRIBE, getCallOptions(), request);
    }

    /**
     */
    public org.kjob.remote.protos.CommonCausa.Response fetchServerList(org.kjob.remote.protos.RegisterCausa.FetchServerAddressListReq request) {
      return blockingUnaryCall(
          getChannel(), METHOD_FETCH_SERVER_LIST, getCallOptions(), request);
    }
  }

  /**
   */
  public static final class RegisterToNameServerFutureStub extends io.grpc.stub.AbstractStub<RegisterToNameServerFutureStub> {
    private RegisterToNameServerFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private RegisterToNameServerFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RegisterToNameServerFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new RegisterToNameServerFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<org.kjob.remote.protos.CommonCausa.Response> serverRegister(
        org.kjob.remote.protos.RegisterCausa.ServerRegisterReporter request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_SERVER_REGISTER, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<org.kjob.remote.protos.CommonCausa.Response> workerSubscribe(
        org.kjob.remote.protos.RegisterCausa.WorkerSubscribeReq request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_WORKER_SUBSCRIBE, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<org.kjob.remote.protos.CommonCausa.Response> fetchServerList(
        org.kjob.remote.protos.RegisterCausa.FetchServerAddressListReq request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_FETCH_SERVER_LIST, getCallOptions()), request);
    }
  }

  private static final int METHODID_SERVER_REGISTER = 0;
  private static final int METHODID_WORKER_SUBSCRIBE = 1;
  private static final int METHODID_FETCH_SERVER_LIST = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final RegisterToNameServerImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(RegisterToNameServerImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SERVER_REGISTER:
          serviceImpl.serverRegister((org.kjob.remote.protos.RegisterCausa.ServerRegisterReporter) request,
              (io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response>) responseObserver);
          break;
        case METHODID_WORKER_SUBSCRIBE:
          serviceImpl.workerSubscribe((org.kjob.remote.protos.RegisterCausa.WorkerSubscribeReq) request,
              (io.grpc.stub.StreamObserver<org.kjob.remote.protos.CommonCausa.Response>) responseObserver);
          break;
        case METHODID_FETCH_SERVER_LIST:
          serviceImpl.fetchServerList((org.kjob.remote.protos.RegisterCausa.FetchServerAddressListReq) request,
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

  private static final class RegisterToNameServerDescriptorSupplier implements io.grpc.protobuf.ProtoFileDescriptorSupplier {
    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return org.kjob.remote.api.CausaGrpcClientGen.getDescriptor();
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (RegisterToNameServerGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RegisterToNameServerDescriptorSupplier())
              .addMethod(METHOD_SERVER_REGISTER)
              .addMethod(METHOD_WORKER_SUBSCRIBE)
              .addMethod(METHOD_FETCH_SERVER_LIST)
              .build();
        }
      }
    }
    return result;
  }
}
