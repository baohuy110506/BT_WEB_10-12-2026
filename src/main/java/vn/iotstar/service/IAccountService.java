package vn.iotstar.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.iotstar.entity.Account;

import java.util.List;
import java.util.Optional;

public interface IAccountService {
    List<Account> findAll();

    Page<Account> search(String keyword, Pageable pageable);

    Optional<Account> findById(Long id);

    Optional<Account> findByEmail(String email);

    List<Account> findByFullName(String fullName);

    Account save(Account account);

    void deleteById(Long id);
}
