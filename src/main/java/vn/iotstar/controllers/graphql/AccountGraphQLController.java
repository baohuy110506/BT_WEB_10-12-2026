package vn.iotstar.controllers.graphql;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import vn.iotstar.entity.Account;
import vn.iotstar.model.AccountInput;
import vn.iotstar.model.AccountPage;
import vn.iotstar.service.IAccountService;

import java.util.List;

@Controller
public class AccountGraphQLController {

    private final IAccountService accountService;

    public AccountGraphQLController(IAccountService accountService) {
        this.accountService = accountService;
    }

    @QueryMapping
    public List<Account> accounts() {
        return accountService.findAll();
    }

    @QueryMapping
    public Account accountById(@Argument Long id) {
        return accountService.findById(id).orElse(null);
    }

    @QueryMapping
    public List<Account> accountsByFullName(@Argument String fullName) {
        return accountService.findByFullName(fullName);
    }

    @QueryMapping
    public AccountPage searchAccounts(@Argument String keyword,
                                      @Argument Integer page,
                                      @Argument Integer size) {
        int pageIndex = page != null && page >= 0 ? page : 0;
        int pageSize = size != null && size > 0 ? size : 5;
        Pageable pageable = PageRequest.of(pageIndex, pageSize, Sort.by("id").descending());
        Page<Account> result = accountService.search(keyword, pageable);
        return new AccountPage(
                result.getContent(),
                result.getTotalPages(),
                result.getTotalElements(),
                result.getNumber(),
                result.getSize()
        );
    }

    @MutationMapping
    public Account createAccount(@Argument AccountInput input) {
        Account account = new Account();
        account.setEmail(input.getEmail());
        account.setFullName(input.getFullName());
        account.setImages(input.getImages());
        account.setAddress(input.getAddress());
        account.setPassword(input.getPassword() != null && !input.getPassword().isBlank() ? input.getPassword() : "123456");
        return accountService.save(account);
    }

    @MutationMapping
    public Account updateAccount(@Argument Long id, @Argument AccountInput input) {
        Account account = accountService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Account not found: " + id));
        account.setEmail(input.getEmail());
        account.setFullName(input.getFullName());
        if (input.getImages() != null) {
            account.setImages(input.getImages());
        }
        account.setAddress(input.getAddress());
        if (input.getPassword() != null && !input.getPassword().isBlank()) {
            account.setPassword(input.getPassword());
        }
        return accountService.save(account);
    }

    @MutationMapping
    public Boolean deleteAccountById(@Argument Long id) {
        if (accountService.findById(id).isEmpty()) {
            return false;
        }
        accountService.deleteById(id);
        return true;
    }
}
