package vn.iotstar.controllers.api;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vn.iotstar.entity.Account;
import vn.iotstar.model.Response;
import vn.iotstar.service.IAccountService;
import vn.iotstar.service.IStorageService;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/account")
public class AccountApiController {

    private final IAccountService accountService;
    private final IStorageService storageService;

    public AccountApiController(IAccountService accountService, IStorageService storageService) {
        this.accountService = accountService;
        this.storageService = storageService;
    }

    @GetMapping
    public ResponseEntity<Response> getAllAccounts() {
        return new ResponseEntity<>(new Response(true, "Thành công", accountService.findAll()), HttpStatus.OK);
    }

    @GetMapping(path = "/search")
    public ResponseEntity<Response> searchAccounts(
            @RequestParam(name = "keyword", required = false, defaultValue = "") String keyword,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size) {
        Pageable pageable = PageRequest.of(Math.max(page, 0), Math.max(size, 1), Sort.by("id").descending());
        Page<Account> result = accountService.search(keyword, pageable);
        return new ResponseEntity<>(new Response(true, "Thành công", result), HttpStatus.OK);
    }

    @PostMapping(path = "/addAccount")
    public ResponseEntity<Response> addAccount(
            @RequestParam("email") String email,
            @RequestParam("fullName") String fullName,
            @RequestParam(value = "address", defaultValue = "") String address,
            @RequestParam("password") String password,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
            @RequestParam(value = "images", required = false) String imagesUrl) {
        Optional<Account> existing = accountService.findByEmail(email.trim());
        if (existing.isPresent()) {
            return new ResponseEntity<>(new Response(false, "Email đã tồn tại trong hệ thống", null), HttpStatus.BAD_REQUEST);
        }

        Account account = new Account();
        account.setEmail(email.trim());
        account.setFullName(fullName.trim());
        account.setAddress(address.trim());
        account.setPassword(password);

        if (imageFile != null && !imageFile.isEmpty()) {
            String filename = storageService.getStorageFilename(imageFile, UUID.randomUUID().toString());
            storageService.store(imageFile, filename);
            account.setImages("/uploads/" + filename);
        } else if (imagesUrl != null && !imagesUrl.isBlank()) {
            account.setImages(imagesUrl.trim());
        }

        Account saved = accountService.save(account);
        return new ResponseEntity<>(new Response(true, "Thêm tài khoản thành công", saved), HttpStatus.OK);
    }

    @PutMapping(path = "/updateAccount")
    public ResponseEntity<Response> updateAccount(
            @RequestParam("id") Long id,
            @RequestParam("email") String email,
            @RequestParam("fullName") String fullName,
            @RequestParam(value = "address", defaultValue = "") String address,
            @RequestParam(value = "password", required = false) String password,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
            @RequestParam(value = "images", required = false) String imagesUrl) {
        Optional<Account> opt = accountService.findById(id);
        if (opt.isEmpty()) {
            return new ResponseEntity<>(new Response(false, "Không tìm thấy tài khoản", null), HttpStatus.BAD_REQUEST);
        }

        Account account = opt.get();
        account.setEmail(email.trim());
        account.setFullName(fullName.trim());
        account.setAddress(address.trim());
        if (password != null && !password.isBlank()) {
            account.setPassword(password);
        }

        if (imageFile != null && !imageFile.isEmpty()) {
            String filename = storageService.getStorageFilename(imageFile, UUID.randomUUID().toString());
            storageService.store(imageFile, filename);
            account.setImages("/uploads/" + filename);
        } else if (imagesUrl != null && !imagesUrl.isBlank()) {
            account.setImages(imagesUrl.trim());
        }

        Account updated = accountService.save(account);
        return new ResponseEntity<>(new Response(true, "Cập nhật tài khoản thành công", updated), HttpStatus.OK);
    }

    @DeleteMapping(path = "/deleteAccount")
    public ResponseEntity<Response> deleteAccount(@RequestParam("id") Long id) {
        if (accountService.findById(id).isEmpty()) {
            return new ResponseEntity<>(new Response(false, "Không tìm thấy tài khoản", null), HttpStatus.BAD_REQUEST);
        }
        accountService.deleteById(id);
        return new ResponseEntity<>(new Response(true, "Xóa tài khoản thành công", null), HttpStatus.OK);
    }
}
