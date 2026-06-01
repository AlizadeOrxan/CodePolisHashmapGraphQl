package com.ltc.library;

import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.io.IOException;


public class GrpcServer {
    public static void main(String[] args) throws InterruptedException, IOException {


        Server server = ServerBuilder
                .forPort(9090)
                .addService(new LibraryStockServiceImpl())
                .build();

        server.start();

        System.out.println("gRPC server started on port 9090");

        server.awaitTermination();



    }
}
