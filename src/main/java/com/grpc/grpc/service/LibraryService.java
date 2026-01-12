package com.grpc.grpc.service;

import com.example.grpc.BookRequest;
import com.example.grpc.BookResponse;
import com.example.grpc.LibraryServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

import java.awt.print.Book;
import java.util.HashMap;
import java.util.Map;

@GrpcService
public class LibraryService extends LibraryServiceGrpc.LibraryServiceImplBase {
    private final Map<String, Integer> books = new HashMap<>(){{
        put("K123",5);
        put("K124", 10);
        put("K125", 0);
    }};

    @Override
    public void checkBook(BookRequest request, StreamObserver<BookResponse> responseObserver) {
        String bookId = request.getBookId();
        int requestedQty = request.getQuantityCount();
        int currentStock = books.getOrDefault(bookId, 0);
        boolean isAvailable = currentStock >= requestedQty && requestedQty > 0;

        BookResponse response = BookResponse.newBuilder()
                .setIsAvailable(isAvailable)
                .setRemainingStock(currentStock - requestedQty)
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();

    }
}
