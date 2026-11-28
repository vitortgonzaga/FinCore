package com.vitortgonzaga.fincore.transfer;

import com.vitortgonzaga.fincore.TestcontainersConfiguration;
import com.vitortgonzaga.fincore.account.Account;
import com.vitortgonzaga.fincore.account.AccountRepository;
import jakarta.persistence.PersistenceException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.context.annotation.Import;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@DataJpaTest
@Import(TestcontainersConfiguration.class)
public class TransferRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private TransferRepository transferRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Test
    void shouldSaveTransfer() {
        Account account1 = new Account("Vitor");
        Account savedAccount1 = accountRepository.save(account1);

        Account account2 = new Account("Samantha");
        Account savedAccount2 = accountRepository.save(account2);

        Transfer t = new Transfer(new BigDecimal("2.2"), savedAccount1.getId(), savedAccount2.getId());
        Transfer saved = transferRepository.save(t);

        entityManager.flush();
        entityManager.clear();

        Optional<Transfer> found = transferRepository.findById(saved.getId());
        Transfer persistedFound = found.orElseThrow();

        assertThat(found).isPresent();
        assertThat(persistedFound.getToAccountId()).isEqualTo(savedAccount2.getId());
        assertThat(persistedFound.getFromAccountId()).isEqualTo(savedAccount1.getId());
        assertThat(persistedFound.getAmount()).isEqualTo("2.20");
    }

    @Test
    void shouldRejectTransferWithNonExistentAccounts() {
        Transfer transfer = new Transfer(new BigDecimal("2.20"), UUID.randomUUID(), UUID.randomUUID());
        transferRepository.save(transfer);

        assertThatThrownBy(() -> entityManager.flush())
                .isInstanceOf(PersistenceException.class)
                .hasMessageContaining("transfers_from_account_id_fkey");
    }
}
