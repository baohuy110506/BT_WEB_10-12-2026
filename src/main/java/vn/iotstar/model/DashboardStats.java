package vn.iotstar.model;

import java.util.List;

public class DashboardStats {
    private long totalCategories;
    private long totalProducts;
    private long totalAccounts;
    private long totalStock;
    private List<CategoryStat> categoryStats;

    public DashboardStats() {
    }

    public DashboardStats(long totalCategories, long totalProducts, long totalAccounts, long totalStock, List<CategoryStat> categoryStats) {
        this.totalCategories = totalCategories;
        this.totalProducts = totalProducts;
        this.totalAccounts = totalAccounts;
        this.totalStock = totalStock;
        this.categoryStats = categoryStats;
    }

    public long getTotalCategories() {
        return totalCategories;
    }

    public void setTotalCategories(long totalCategories) {
        this.totalCategories = totalCategories;
    }

    public long getTotalProducts() {
        return totalProducts;
    }

    public void setTotalProducts(long totalProducts) {
        this.totalProducts = totalProducts;
    }

    public long getTotalAccounts() {
        return totalAccounts;
    }

    public void setTotalAccounts(long totalAccounts) {
        this.totalAccounts = totalAccounts;
    }

    public long getTotalStock() {
        return totalStock;
    }

    public void setTotalStock(long totalStock) {
        this.totalStock = totalStock;
    }

    public List<CategoryStat> getCategoryStats() {
        return categoryStats;
    }

    public void setCategoryStats(List<CategoryStat> categoryStats) {
        this.categoryStats = categoryStats;
    }
}
