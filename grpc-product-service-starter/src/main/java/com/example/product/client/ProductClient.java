package com.example.product.client;
import com.example.product.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.StatusRuntimeException;

import java.lang.management.ManagementFactory;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
/**
 * TODO: Connect to localhost:9090 using a ManagedChannel and generated stub(s).
 * Implement the unary calls, NOT_FOUND handling, a two-second deadline,
 * server-streaming consumption and graceful channel shutdown.
 */
public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        // TODO: Create ManagedChannel.
        ManagedChannel channel= ManagedChannelBuilder.forAddress(HOST,PORT).usePlaintext().build();
        // TODO: Create generated blocking/asynchronous stub(s).

        // TODO: Test GetProduct and GetAvailableProducts.
        // TODO: Test NOT_FOUND and withDeadlineAfter(2, TimeUnit.SECONDS).
        // TODO: Consume StreamProducts and display products as they arrive.
        // TODO: Shut down the channel in a finally block.
        ProductServiceGrpc.ProductServiceBlockingStub stub = ProductServiceGrpc.newBlockingStub(channel);

        for (int id = 1; id <= 3; id++) {
            System.out.println(stub.getProduct(ProductRequest.newBuilder().setProductId(id).build()));
        }

        ProductListResponse list = stub.getAvailableProducts(ProductListRequest.newBuilder().build());
        for (Product p : list.getProductsList()) {
            System.out.println(p);
        }

        try {
            stub.getProduct(ProductRequest.newBuilder().setProductId(999).build());
        } catch (StatusRuntimeException e) {
            System.out.println(e.getStatus().getCode());
        }

        System.out.println(stub.withDeadlineAfter(2, TimeUnit.SECONDS)
                .getProduct(ProductRequest.newBuilder().setProductId(1).build()));

        Iterator<Product> stream = stub.streamProducts(ProductListRequest.newBuilder().build());
        while (stream.hasNext()) {
            System.out.println(stream.next());
        }

        ProductRequest request = ProductRequest.newBuilder().setProductId(150).build();
        byte[] data = request.toByteArray();
        for (byte value : data) {
            System.out.printf("%02X ", value & 0xFF);
        }
        System.out.println();
        System.out.println(ProductRequest.parseFrom(data).getProductId());

        channel.shutdown();
    }
}
