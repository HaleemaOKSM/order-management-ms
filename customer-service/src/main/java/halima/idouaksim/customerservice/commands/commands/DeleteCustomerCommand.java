package halima.idouaksim.customerservice.commands.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record DeleteCustomerCommand(
        @TargetAggregateIdentifier
        String id
) {
}