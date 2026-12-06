package io.github.abdoheddaya.demoescqrsaxon.commande.dtos;

public record CreditAccountRequestDTO(String accountId, double amount, String currency) {
}
