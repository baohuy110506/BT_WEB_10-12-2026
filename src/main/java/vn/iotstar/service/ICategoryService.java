package vn.iotstar.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.iotstar.entity.Category;

import java.util.List;
import java.util.Optional;

public interface ICategoryService {
    List<Category> findAll();

    Page<Category> findAll(Pageable pageable);

    Page<Category> search(String keyword, Pageable pageable);

    Optional<Category> findById(Long id);

    Optional<Category> findByCategoryName(String categoryName);

    Category save(Category category);

    void delete(Category category);

    void deleteById(Long id);
}
