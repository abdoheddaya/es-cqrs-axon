package io.github.abdoheddaya.demoescqrsaxon.commande.commands;

import io.github.abdoheddaya.demoescqrsaxon.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class UpdateAccountStatusCommand {

    @TargetAggregateIdentifier
    private String id;
    private AccountStatus status;
}
