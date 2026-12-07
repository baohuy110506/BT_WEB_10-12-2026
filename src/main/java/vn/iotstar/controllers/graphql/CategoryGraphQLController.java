package vn.iotstar.controllers.graphql;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.Product;
import vn.iotstar.model.CategoryInput;
import vn.iotstar.model.CategoryPage;
import vn.iotstar.service.ICategoryService;
import vn.iotstar.service.IProductService;

import java.util.List;

@Controller
public class CategoryGraphQLController {

    private final ICategoryService categoryService;
    private final IProductService productService;

    public CategoryGraphQLController(ICategoryService categoryService, IProductService productService) {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    @QueryMapping
    public List<Category> categories() {
        return categoryService.findAll();
    }

    @QueryMapping
    public Category categoryById(@Argument Long id) {
        return categoryService.findById(id).orElse(null);
    }

    @QueryMapping
    public CategoryPage searchCategories(@Argument String keyword,
                                         @Argument Integer page,
                                         @Argument Integer size) {
        int pageIndex = page != null && page >= 0 ? page : 0;
        int pageSize = size != null && size > 0 ? size : 5;
        Pageable pageable = PageRequest.of(pageIndex, pageSize, Sort.by("categoryId").descending());
        Page<Category> result = categoryService.search(keyword, pageable);
        return new CategoryPage(
                result.getContent(),
                result.getTotalPages(),
                result.getTotalElements(),
                result.getNumber(),
                result.getSize()
        );
    }

    @SchemaMapping(typeName = "Category", field = "products")
    public List<Product> products(Category category) {
        return productService.findByCategoryId(category.getCategoryId());
    }

    @MutationMapping
    public Category createCategory(@Argument CategoryInput input) {
        Category category = new Category();
        category.setCategoryName(input.getCategoryName());
        category.setIcon(input.getIcon());
        return categoryService.save(category);
    }

    @MutationMapping
    public Category updateCategory(@Argument Long id, @Argument CategoryInput input) {
        Category category = categoryService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Category not found: " + id));
        category.setCategoryName(input.getCategoryName());
        if (input.getIcon() != null) {
            category.setIcon(input.getIcon());
        }
        return categoryService.save(category);
    }

    @MutationMapping
    public Boolean deleteCategory(@Argument Long id) {
        if (categoryService.findById(id).isEmpty()) {
            return false;
        }
        categoryService.deleteById(id);
        return true;
    }
}
