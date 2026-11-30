package halima.idouaksim.orderservice.commands.controllers;

import halima.idouaksim.orderservice.commands.commands.*;
import halima.idouaksim.orderservice.commands.dto.*;
import halima.idouaksim.orderservice.enums.OrderStatus;

import lombok.RequiredArgsConstructor;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/order")
@RequiredArgsConstructor
public class OrderCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/add")
    public CompletableFuture<String> createOrder(
            @RequestBody OrderRequestDTO request
    ) {

        String orderId = UUID.randomUUID().toString();

        if (request.items() == null ||
                request.items().isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Order items are required"
            );
        }

        List<OrderItemDTO> items = request.items()
                .stream()
                .map(item -> new OrderItemDTO(
                        UUID.randomUUID().toString(),
                        item.productId(),
                        item.quantity(),
                        item.unitPrice(),
                        item.discount()
                ))
                .toList();

        return commandGateway.send(
                new CreateOrderCommand(
                        orderId,
                        request.customerId(),
                        LocalDate.now(),
                        request.deliveryDate(),
                        request.deliveryAddress(),
                        items
                )
        );
    }

    @PutMapping("/status/{id}")
    public CompletableFuture<Void> updateStatus(
            @PathVariable String id,
            @RequestBody UpdateStatusDTO request
    ) {

        return commandGateway.send(
                new UpdateOrderStatusCommand(
                        id,
                        request.status()
                )
        );
    }

    @PutMapping("/cancel/{id}")
    public CompletableFuture<Void> cancelOrder(
            @PathVariable String id
    ) {

        return commandGateway.send(
                new UpdateOrderStatusCommand(
                        id,
                        OrderStatus.ABANDONNEE
                )
        );
    }
}