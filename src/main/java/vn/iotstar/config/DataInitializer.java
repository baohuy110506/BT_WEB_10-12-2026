package vn.iotstar.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import vn.iotstar.entity.Account;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.Product;
import vn.iotstar.repository.AccountRepository;
import vn.iotstar.repository.CategoryRepository;
import vn.iotstar.repository.ProductRepository;

import java.sql.Timestamp;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final AccountRepository accountRepository;

    public DataInitializer(CategoryRepository categoryRepository,
                           ProductRepository productRepository,
                           AccountRepository accountRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public void run(String... args) {
        if (categoryRepository.count() > 0) {
            return;
        }

        Category laptop = createCategory("Laptop", "https://cdn-icons-png.flaticon.com/512/428/428001.png");
        Category phone = createCategory("Điện thoại", "https://cdn-icons-png.flaticon.com/512/15/15874.png");
        Category tablet = createCategory("Máy tính bảng", "https://cdn-icons-png.flaticon.com/512/644/644458.png");
        Category accessory = createCategory("Phụ kiện", "https://cdn-icons-png.flaticon.com/512/2777/2777142.png");
        Category appliance = createCategory("Gia dụng thông minh", "https://cdn-icons-png.flaticon.com/512/3659/3659898.png");

        categoryRepository.saveAll(List.of(laptop, phone, tablet, accessory, appliance));

        Timestamp now = new Timestamp(System.currentTimeMillis());

        List<Product> products = List.of(
                createProduct("Chuột không dây Logitech M331", 50, 350000.0, 10.0,
                        "https://cdn-icons-png.flaticon.com/512/1063/1063274.png",
                        "Chuột không dây yên tĩnh, pin bền 24 tháng", (short) 1, now, accessory),
                createProduct("Bàn phím cơ Keychron K2", 25, 1850000.0, 5.0,
                        "https://cdn-icons-png.flaticon.com/512/2933/2933245.png",
                        "Bàn phím cơ không dây 75% hỗ trợ Mac và Windows", (short) 1, now, accessory),
                createProduct("Tai nghe Bluetooth Sony WH-CH520", 40, 1290000.0, 15.0,
                        "https://cdn-icons-png.flaticon.com/512/27/27130.png",
                        "Tai nghe chụp tai không dây pin 50 giờ", (short) 1, now, accessory),
                createProduct("Samsung Galaxy A55 5G", 30, 8990000.0, 8.0,
                        "https://cdn-icons-png.flaticon.com/512/15/15874.png",
                        "Màn hình Super AMOLED 120Hz, camera OIS 50MP", (short) 1, now, phone),
                createProduct("iPhone 15 Pro Max 256GB", 15, 29490000.0, 5.0,
                        "https://cdn-icons-png.flaticon.com/512/0/747.png",
                        "Chip A17 Pro, khung Titan siêu nhẹ, camera zoom 5x", (short) 1, now, phone),
                createProduct("Xiaomi Redmi Note 13", 60, 4490000.0, 12.0,
                        "https://cdn-icons-png.flaticon.com/512/15/15874.png",
                        "Màn hình AMOLED 120Hz, sạc nhanh 33W", (short) 1, now, phone),
                createProduct("Laptop Asus Vivobook 15", 20, 13490000.0, 10.0,
                        "https://cdn-icons-png.flaticon.com/512/428/428001.png",
                        "Core i5 Gen 13, RAM 16GB, SSD 512GB NVMe", (short) 1, now, laptop),
                createProduct("MacBook Air M3 13 inch", 12, 26990000.0, 3.0,
                        "https://cdn-icons-png.flaticon.com/512/428/428001.png",
                        "Chip Apple M3 mạnh mẽ, pin 18 tiếng", (short) 1, now, laptop),
                createProduct("Laptop Lenovo ThinkPad E14", 18, 17900000.0, 7.0,
                        "https://cdn-icons-png.flaticon.com/512/428/428001.png",
                        "Độ bền chuẩn quân đội, bàn phím gõ cực êm", (short) 1, now, laptop),
                createProduct("iPad Air M2 11 inch", 22, 16490000.0, 4.0,
                        "https://cdn-icons-png.flaticon.com/512/644/644458.png",
                        "Chip M2, hỗ trợ Apple Pencil Pro", (short) 1, now, tablet),
                createProduct("Samsung Galaxy Tab S9 FE", 28, 9290000.0, 10.0,
                        "https://cdn-icons-png.flaticon.com/512/644/644458.png",
                        "Kèm bút S-Pen, kháng nước IP68", (short) 1, now, tablet),
                createProduct("Máy lọc không khí Xiaomi Smart Air Purifier 4", 35, 3290000.0, 15.0,
                        "https://cdn-icons-png.flaticon.com/512/3659/3659898.png",
                        "Lọc bụi mịn PM2.5, điều khiển qua app Mi Home", (short) 1, now, appliance)
        );

        productRepository.saveAll(products);

        if (accountRepository.count() == 0) {
            Account a1 = createAccount("admin@hcmute.edu.vn", "Nguyễn Hữu Trung", "https://cdn-icons-png.flaticon.com/512/3135/3135715.png", "TP. Hồ Chí Minh", "123456");
            Account a2 = createAccount("baohuy@hcmute.edu.vn", "Bảo Huy", "https://cdn-icons-png.flaticon.com/512/3135/3135715.png", "Thủ Đức, TP.HCM", "123456");
            Account a3 = createAccount("user01@gmail.com", "Trần Minh Anh", "https://cdn-icons-png.flaticon.com/512/3135/3135789.png", "Quận 1, TP.HCM", "123456");
            accountRepository.saveAll(List.of(a1, a2, a3));
        }
    }

    private Category createCategory(String name, String icon) {
        Category c = new Category();
        c.setCategoryName(name);
        c.setIcon(icon);
        return c;
    }

    private Product createProduct(String name, int qty, double price, double discount,
                                  String images, String desc, short status, Timestamp date, Category category) {
        Product p = new Product();
        p.setProductName(name);
        p.setQuantity(qty);
        p.setUnitPrice(price);
        p.setDiscount(discount);
        p.setImages(images);
        p.setDescription(desc);
        p.setStatus(status);
        p.setCreateDate(date);
        p.setCategory(category);
        return p;
    }

    private Account createAccount(String email, String fullName, String images, String address, String password) {
        Account a = new Account();
        a.setEmail(email);
        a.setFullName(fullName);
        a.setImages(images);
        a.setAddress(address);
        a.setPassword(password);
        return a;
    }
}
