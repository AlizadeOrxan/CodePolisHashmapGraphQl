package com.ltc.library;

import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
public class LibraryStockServiceImpl extends LibraryStockServiceGrpc.LibraryStockServiceImplBase{


    @Override
    public void checkBookStock(
            BookStockRequest request,
            StreamObserver<BookStockResponse> responseObserver) {

        int quantity = request.getBookId().equals("1") ? 5 : 0;

        BookStockResponse response =
                BookStockResponse.newBuilder()
                        .setAvailable(quantity > 0)
                        .setQuantity(quantity)
                        .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
