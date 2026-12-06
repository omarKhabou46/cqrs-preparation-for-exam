package com.enset.customerservice.command.aggregate;

import com.enset.customerservice.command.commands.CreateCustomerCommand;
import com.enset.customerservice.command.commands.DeleteCustomerCommand;
import com.enset.customerservice.command.commands.UpdateCustomerCommande;
import com.enset.customerservice.events.CreateCustmerEvent;
import com.enset.customerservice.events.DeleteCustomerEvent;
import com.enset.customerservice.events.UpdateCustomerEvent;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@AllArgsConstructor
@NoArgsConstructor
public class CustmerAggregate {

    @AggregateIdentifier
    private String customerId;



    @CommandHandler
    public CustmerAggregate(CreateCustomerCommand createCustomerCommand) {
        AggregateLifecycle.apply(new CreateCustmerEvent(
                createCustomerCommand.id(),
                createCustomerCommand.name(),
                createCustomerCommand.adresse(),
                createCustomerCommand.email(),
                createCustomerCommand.tel()
        ));
    }

    @EventSourcingHandler
    public void handleCreateCustomerEvent(CreateCustmerEvent createCustmerEvent) {
        customerId = createCustmerEvent.id();
    }

    @CommandHandler
    public String handleUpdateCustomerCommand(UpdateCustomerCommande updateCustomerCommande) {
        AggregateLifecycle.apply(new UpdateCustomerEvent(
                updateCustomerCommande.id(),
                updateCustomerCommande.updateDTO()
        ));
        return updateCustomerCommande.id();
    }

    @EventSourcingHandler
    public void handleUpdateCutomerEvent(UpdateCustomerEvent updateCustomerEvent) {
        customerId = updateCustomerEvent.id();
    }

    @CommandHandler
    public String deleteCustomerCommand(DeleteCustomerCommand deleteCustomerCommand) {
        AggregateLifecycle.apply(new DeleteCustomerEvent(
                deleteCustomerCommand.id()
        ));
        return deleteCustomerCommand.id();
    }

//    @EventSourcingHandler
//    public void handleDeleteCutomerEvent(DeleteCustomerEvent deleteCustomerEvent) {
//        customerId = deleteCustomerEvent.id();
//    }

}
