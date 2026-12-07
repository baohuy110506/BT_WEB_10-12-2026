package vn.iotstar.controllers.graphql;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.Product;
import vn.iotstar.model.ProductInput;
import vn.iotstar.model.ProductPage;
import vn.iotstar.service.ICategoryService;
import vn.iotstar.service.IProductService;

import java.sql.Timestamp;
import java.util.List;

@Controller
public class ProductGraphQLController {

    private final IProductService productService;
    private final ICategoryService categoryService;

    public ProductGraphQLController(IProductService productService, ICategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    @QueryMapping
    public List<Product> products() {
        return productService.findAll();
    }

    @QueryMapping
    public Product productById(@Argument Long id) {
        return productService.findById(id).orElse(null);
    }

    @QueryMapping
    public List<Product> productsOrderByPriceAsc() {
        return productService.findAllOrderByPriceAsc();
    }

    @QueryMapping
    public List<Product> productsByCategory(@Argument Long categoryId) {
        return productService.findByCategoryId(categoryId);
    }

    @QueryMapping
    public ProductPage searchProducts(@Argument String keyword,
                                      @Argument Long categoryId,
                                      @Argument Integer page,
                                      @Argument Integer size,
                                      @Argument String sortDir) {
        int pageIndex = page != null && page >= 0 ? page : 0;
        int pageSize = size != null && size > 0 ? size : 5;
        Sort sort = "asc".equalsIgnoreCase(sortDir)
                ? Sort.by("unitPrice").ascending()
                : Sort.by("productId").descending();
        Pageable pageable = PageRequest.of(pageIndex, pageSize, sort);
        Page<Product> result = productService.search(keyword, categoryId, pageable);
        return new ProductPage(
                result.getContent(),
                result.getTotalPages(),
                result.getTotalElements(),
                result.getNumber(),
                result.getSize()
        );
    }

    @MutationMapping
    public Product createProduct(@Argument ProductInput input) {
        Category category = categoryService.findById(input.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found: " + input.getCategoryId()));
        Product product = new Product();
        product.setProductName(input.getProductName());
        product.setQuantity(input.getQuantity());
        product.setUnitPrice(input.getUnitPrice());
        product.setDiscount(input.getDiscount() != null ? input.getDiscount() : 0.0);
        product.setImages(input.getImages());
        product.setDescription(input.getDescription());
        product.setStatus(input.getStatus() != null ? input.getStatus().shortValue() : (short) 1);
        product.setCreateDate(new Timestamp(System.currentTimeMillis()));
        product.setCategory(category);
        return productService.save(product);
    }

    @MutationMapping
    public Product updateProduct(@Argument Long id, @Argument ProductInput input) {
        Product product = productService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));
        Category category = categoryService.findById(input.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found: " + input.getCategoryId()));

        product.setProductName(input.getProductName());
        product.setQuantity(input.getQuantity());
        product.setUnitPrice(input.getUnitPrice());
        product.setDiscount(input.getDiscount() != null ? input.getDiscount() : 0.0);
        if (input.getImages() != null) {
            product.setImages(input.getImages());
        }
        product.setDescription(input.getDescription());
        if (input.getStatus() != null) {
            product.setStatus(input.getStatus().shortValue());
        }
        product.setCategory(category);
        return productService.save(product);
    }

    @MutationMapping
    public Boolean deleteProduct(@Argument Long id) {
        if (productService.findById(id).isEmpty()) {
            return false;
        }
        productService.deleteById(id);
        return true;
    }
}
