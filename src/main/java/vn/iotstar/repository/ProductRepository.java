package vn.iotstar.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.iotstar.entity.Product;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByProductName(String productName);

    Optional<Product> findByCreateDate(Timestamp createDate);

    List<Product> findAllByOrderByUnitPriceAsc();

    List<Product> findByCategoryCategoryId(Long categoryId);

    List<Product> findByCategoryCategoryIdOrderByUnitPriceAsc(Long categoryId);

    Page<Product> findByProductNameContainingIgnoreCase(String keyword, Pageable pageable);

    Page<Product> findByCategoryCategoryId(Long categoryId, Pageable pageable);

    Page<Product> findByCategoryCategoryIdAndProductNameContainingIgnoreCase(Long categoryId, String keyword, Pageable pageable);
}
