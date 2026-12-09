package vn.iotstar.controllers.graphql;

import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.Product;
import vn.iotstar.model.CategoryStat;
import vn.iotstar.model.DashboardStats;
import vn.iotstar.service.IAccountService;
import vn.iotstar.service.ICategoryService;
import vn.iotstar.service.IProductService;

import java.util.List;

@Controller
public class DashboardGraphQLController {

    private final ICategoryService categoryService;
    private final IProductService productService;
    private final IAccountService accountService;

    public DashboardGraphQLController(ICategoryService categoryService,
                                    IProductService productService,
                                    IAccountService accountService) {
        this.categoryService = categoryService;
        this.productService = productService;
        this.accountService = accountService;
    }

    @QueryMapping
    public DashboardStats dashboardStats() {
        List<Category> categories = categoryService.findAll();
        List<Product> products = productService.findAll();
        long totalAccounts = accountService.findAll().size();

        long totalStock = products.stream()
                .mapToLong(p -> p.getQuantity() != null ? p.getQuantity() : 0)
                .sum();

        List<CategoryStat> stats = categories.stream().map(c -> {
            List<Product> catProducts = productService.findByCategoryId(c.getCategoryId());
            int catStock = catProducts.stream()
                    .mapToInt(p -> p.getQuantity() != null ? p.getQuantity() : 0)
                    .sum();
            return new CategoryStat(c.getCategoryId(), c.getCategoryName(), catProducts.size(), catStock);
        }).toList();

        return new DashboardStats(categories.size(), products.size(), totalAccounts, totalStock, stats);
    }
}
