package vn.iotstar;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BtWebApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void homeAndAdminPagesRender() throws Exception {
        mockMvc.perform(get("/")).andExpect(status().isOk());
        mockMvc.perform(get("/admin/categories")).andExpect(status().isOk());
        mockMvc.perform(get("/admin/products")).andExpect(status().isOk());
        mockMvc.perform(get("/admin/accounts")).andExpect(status().isOk());
        mockMvc.perform(get("/admin/dashboard")).andExpect(status().isOk());
    }

    @Test
    void restCategoryProductAndAccountSearchWork() throws Exception {
        mockMvc.perform(get("/api/category/search").param("page", "0").param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is(true)))
                .andExpect(jsonPath("$.body.content", not(empty())));

        mockMvc.perform(get("/api/product/search").param("keyword", "Laptop").param("page", "0").param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is(true)))
                .andExpect(jsonPath("$.body.content", not(empty())));

        mockMvc.perform(get("/api/account/search").param("keyword", "hcmute").param("page", "0").param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is(true)))
                .andExpect(jsonPath("$.body.content", not(empty())));
    }

    @Test
    void graphqlProductsAndDashboardStatsWork() throws Exception {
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

        String queryStats = "{\"query\":\"{ dashboardStats { totalCategories totalProducts totalAccounts totalStock categoryStats { categoryId categoryName productCount totalStock } } }\"}";
        mockMvc.perform(post("/graphql")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(queryStats))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.dashboardStats.totalCategories", greaterThan(0)))
                .andExpect(jsonPath("$.data.dashboardStats.totalProducts", greaterThan(0)))
                .andExpect(jsonPath("$.data.dashboardStats.totalAccounts", greaterThan(0)));
    }

    @Test
    void graphqlCategoryAndAccountMutationsWork() throws Exception {
        String createCategoryMutation = "{\"query\":\"mutation { createCategory(input: { categoryName: \\\"TestCat\\\", icon: \\\"icon.png\\\" }) { categoryId categoryName } }\"}";
        MvcResult catResult = mockMvc.perform(post("/graphql")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createCategoryMutation))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.createCategory.categoryName", is("TestCat")))
                .andReturn();

        JsonNode catJson = objectMapper.readTree(catResult.getResponse().getContentAsString());
        String catId = catJson.path("data").path("createCategory").path("categoryId").asText();

        String deleteCategoryMutation = "{\"query\":\"mutation { deleteCategory(id: " + catId + ") }\"}";
        mockMvc.perform(post("/graphql")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(deleteCategoryMutation))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.deleteCategory", is(true)));

        String createAccountMutation = "{\"query\":\"mutation { createAccount(input: { email: \\\"test_gql@example.com\\\", fullName: \\\"Test User\\\", address: \\\"HCM\\\", password: \\\"123456\\\" }) { id email fullName } }\"}";
        MvcResult accResult = mockMvc.perform(post("/graphql")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createAccountMutation))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.createAccount.email", is("test_gql@example.com")))
                .andReturn();

        JsonNode accJson = objectMapper.readTree(accResult.getResponse().getContentAsString());
        String accId = accJson.path("data").path("createAccount").path("id").asText();

        String deleteAccountMutation = "{\"query\":\"mutation { deleteAccountById(id: " + accId + ") }\"}";
        mockMvc.perform(post("/graphql")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(deleteAccountMutation))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.deleteAccountById", is(true)));
    }
}
