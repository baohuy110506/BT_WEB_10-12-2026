package vn.iotstar.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.iotstar.entity.Product;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

public interface IProductService {
    List<Product> findAll();

    List<Product> findAllOrderByPriceAsc();

    List<Product> findByCategoryId(Long categoryId);

    Page<Product> search(String keyword, Long categoryId, Pageable pageable);

    Optional<Product> findById(Long id);

    Optional<Product> findByProductName(String productName);

    Optional<Product> findByCreateDate(Timestamp createDate);

    Product save(Product product);

    void delete(Product product);

    void deleteById(Long id);
}
