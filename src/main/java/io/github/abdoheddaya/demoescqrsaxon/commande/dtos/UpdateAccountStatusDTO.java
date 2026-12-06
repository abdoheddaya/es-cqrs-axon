package io.github.abdoheddaya.demoescqrsaxon.commande.dtos;

import io.github.abdoheddaya.demoescqrsaxon.enums.AccountStatus;

public record UpdateAccountStatusDTO(String accountId, AccountStatus status) {
}
