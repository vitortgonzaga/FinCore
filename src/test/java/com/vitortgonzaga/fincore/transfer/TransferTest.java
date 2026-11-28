package com.vitortgonzaga.fincore.transfer;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class TransferTest {

    @Test
    void shouldCreateValidTransfer() {
        // Arrange
        UUID fromAccountId = UUID.randomUUID();
        UUID toAccountId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("2.20");

        // Act
        Transfer transfer = new Transfer(amount, fromAccountId, toAccountId);

        // Assert: confere os valores recebidos, nao apenas "not null"
        assertThat(transfer.getFromAccountId()).isEqualTo(fromAccountId);
        assertThat(transfer.getToAccountId()).isEqualTo(toAccountId);
        assertThat(transfer.getAmount()).isEqualByComparingTo(amount);
        assertThat(transfer.getId()).isNotNull();
        assertThat(transfer.getCreatedAt()).isNotNull();
    }

    @Test
    void shouldRejectZeroAmount() {
        assertThatThrownBy(() -> new Transfer(BigDecimal.ZERO, UUID.randomUUID(), UUID.randomUUID()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Amount must be bigger than zero");
    }

    @Test
    void shouldRejectNegativeAmount() {
        assertThatThrownBy(() -> new Transfer(new BigDecimal("-50"), UUID.randomUUID(), UUID.randomUUID()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Amount must be bigger than zero");
    }

    @Test
    void shouldRejectNullAmount() {
        assertThatThrownBy(() -> new Transfer(null, UUID.randomUUID(), UUID.randomUUID()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Amount must be bigger than zero");
    }

    @Test
    void shouldRejectSameAccountOnBothSides() {
        UUID accountId = UUID.randomUUID();
        // UUID.fromString cria um objeto novo com o mesmo valor: pega o bug do == vs equals
        UUID sameValueDifferentObject = UUID.fromString(accountId.toString());

        assertThatThrownBy(() -> new Transfer(new BigDecimal("10"), accountId, sameValueDifferentObject))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Accounts should be different");
    }

    // Os dois testes abaixo descrevem o comportamento DESEJADO.
    // Com o construtor atual eles devem falhar: faltam as validacoes de null.
    @Test
    void shouldRejectNullFromAccount() {
        assertThatThrownBy(() -> new Transfer(new BigDecimal("10"), null, UUID.randomUUID()))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldRejectNullToAccount() {
        assertThatThrownBy(() -> new Transfer(new BigDecimal("10"), UUID.randomUUID(), null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldRejectAmountWithMoreThanTwoDecimalPlaces() {
        assertThatThrownBy(() -> new Transfer(new BigDecimal("0.001"), UUID.randomUUID(), UUID.randomUUID()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Amount must have at most 2 decimal places");
    }

    @Test
    void shouldNormalizeAmountToTwoDecimalPlaces() {
        Transfer transfer = new Transfer(new BigDecimal("10.5"), UUID.randomUUID(), UUID.randomUUID());

        // isEqualTo (equals) de proposito: queremos provar a ESCALA, nao so o valor
        assertThat(transfer.getAmount()).isEqualTo(new BigDecimal("10.50"));
    }

    @Test
    void shouldAcceptTrailingZerosBeyondTwoDecimalPlaces() {
        Transfer transfer = new Transfer(new BigDecimal("10.500"), UUID.randomUUID(), UUID.randomUUID());

        assertThat(transfer.getAmount()).isEqualTo(new BigDecimal("10.50"));
    }

    @Test
    void shouldNormalizeAmountWithOneDecimalPlace() {
        Transfer transfer = new Transfer(new BigDecimal("10.0"), UUID.randomUUID(), UUID.randomUUID());

        assertThat(transfer.getAmount()).isEqualTo(new BigDecimal("10.00"));
    }
}
