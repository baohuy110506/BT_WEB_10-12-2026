package vn.iotstar;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BtWebApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void homeAndAdminPagesRender() throws Exception {
        mockMvc.perform(get("/")).andExpect(status().isOk());
        mockMvc.perform(get("/admin/categories")).andExpect(status().isOk());
        mockMvc.perform(get("/admin/products")).andExpect(status().isOk());
    }

    @Test
    void restCategoryAndProductSearchWork() throws Exception {
        mockMvc.perform(get("/api/category/search").param("page", "0").param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is(true)))
                .andExpect(jsonPath("$.body.content", not(empty())));

        mockMvc.perform(get("/api/product/search").param("keyword", "Laptop").param("page", "0").param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is(true)))
                .andExpect(jsonPath("$.body.content", not(empty())));
    }

    @Test
    void graphqlProductsOrderByPriceAscAndByCategoryWork() throws Exception {
        String queryPriceAsc = "{\"query\":\"{ productsOrderByPriceAsc { productId productName unitPrice } }\"}";
        mockMvc.perform(post("/graphql")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(queryPriceAsc))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.productsOrderByPriceAsc", not(empty())));

        String queryByCategory = "{\"query\":\"{ productsByCategory(categoryId: 1) { productId productName category { categoryId categoryName } } }\"}";
        mockMvc.perform(post("/graphql")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(queryByCategory))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.productsByCategory", not(empty())));
    }
}
