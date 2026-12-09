package vn.iotstar.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.iotstar.entity.Account;
import vn.iotstar.repository.AccountRepository;
import vn.iotstar.service.IAccountService;

import java.util.List;
import java.util.Optional;

@Service
public class AccountServiceImpl implements IAccountService {

    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public List<Account> findAll() {
        return accountRepository.findAll();
    }

    @Override
    public Page<Account> search(String keyword, Pageable pageable) {
        if (keyword == null || keyword.isBlank()) {
            return accountRepository.findAll(pageable);
        }
        String kw = keyword.trim();
        return accountRepository.findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(kw, kw, pageable);
    }

    @Override
    public Optional<Account> findById(Long id) {
        return accountRepository.findById(id);
    }

    @Override
    public Optional<Account> findByEmail(String email) {
        return accountRepository.findByEmail(email);
    }

    @Override
    public List<Account> findByFullName(String fullName) {
        return accountRepository.findByFullNameContainingIgnoreCase(fullName);
    }

    @Override
    public Account save(Account account) {
        return accountRepository.save(account);
    }

    @Override
    public void deleteById(Long id) {
        accountRepository.deleteById(id);
    }
}
