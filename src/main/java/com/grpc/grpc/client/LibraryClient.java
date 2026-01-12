package com.grpc.grpc.client;

import com.example.grpc.LibraryServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class LibraryClient implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9090)
                .usePlaintext()
                .build();

        LibraryServiceGrpc.LibraryServiceBlockingStub stub = LibraryServiceGrpc.newBlockingStub(channel);

        System.out.println("\n===== gRPC AVTOMATİK TESTLƏR BAŞLADI =====");

        System.out.println("TEST 1: Kifayət qədər kitab olan hal (K123, say: 2)");
        sendRequest(stub, "K123", 2);

        System.out.println("\nTEST 2: Kitabın olmadığı hal (K124, say: 10)");
        sendRequest(stub, "K124", 10);

        System.out.println("\nTEST 3: Sayın çatmadığı hal (K125, say: 0)");
        sendRequest(stub, "K125", 0);

        System.out.println("==========================================\n");

        channel.shutdown();
    }

    private void sendRequest(LibraryServiceGrpc.LibraryServiceBlockingStub stub, String bookId, int count) {
        com.example.grpc.BookRequest request = com.example.grpc.BookRequest.newBuilder()
                .setBookId(bookId)
                .setQuantityCount(count)
                .build();

        com.example.grpc.BookResponse response = stub.checkBook(request);

        System.out.println("CAVAB: Mövcuddur: " + (response.getIsAvailable() ? "HƏ" : "YOX"));
        System.out.println("Anbarda qalan cəmi: " + response.getRemainingStock());
    }
}
