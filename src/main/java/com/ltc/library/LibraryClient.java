package com.ltc.library;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;


public class LibraryClient {
    public static void main(String[] args) {


        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9090)
                .usePlaintext().build();

        LibraryStockServiceGrpc.LibraryStockServiceBlockingStub stub =
                LibraryStockServiceGrpc.newBlockingStub(channel);

        BookStockResponse response =
                stub.checkBookStock(
                        BookStockRequest.newBuilder()
                                .setBookId("1")
                                .build());

        System.out.println("Available: "
                + response.getAvailable());

        System.out.println("Quantity: "
                + response.getQuantity());

        channel.shutdown();
    }
}
