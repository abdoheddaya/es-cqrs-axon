package io.github.abdoheddaya.demoescqrsaxon.query.dtos;

import io.github.abdoheddaya.demoescqrsaxon.query.entities.Account;
import io.github.abdoheddaya.demoescqrsaxon.query.entities.AccountOperation;

import java.util.List;

public record AccountStatementResponseDTO(
        Account account, List<AccountOperation> operations){}
