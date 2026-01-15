package org.overcode250204.productservice.data;

import lombok.RequiredArgsConstructor;
import org.overcode250204.productservice.entities.Product;
import org.overcode250204.productservice.enums.Category;
import org.overcode250204.productservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductDataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (productRepository.count() > 0) return;

        List<Product> products = List.of(
                Product.builder().name("MacBook Air M3 Laptop").description("Ultra-light, high-performance laptop").price(BigDecimal.valueOf(28990000)).category(Category.ELECTRONICS).quantity(20).imageUrl("https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=600&h=400&fit=crop").build(),
                Product.builder().name("Atomic Habits").description("Transform habits, transform life").price(BigDecimal.valueOf(195000)).category(Category.BOOKS).quantity(90).imageUrl("https://m.media-amazon.com/images/I/81sp0P9ORnL._UF1000,1000_QL80_.jpg").build(),
                Product.builder().name("Critical Thinking Toolkit").description("Practical tools for rational thinking and analysis").price(BigDecimal.valueOf(115000)).category(Category.BOOKS).quantity(60).imageUrl("https://media.wiley.com/product_data/coverImage300/63/04706599/0470659963.jpg").build(),
                Product.builder().name("Lay’s Cheese Potato Chips").description("Rich cheesy flavor").price(BigDecimal.valueOf(25000)).category(Category.FOOD).quantity(300).imageUrl("https://i.ebayimg.com/images/g/oTEAAOSwBG5lS41y/s-l1200.png").build(),
                Product.builder().name("Uniqlo Men’s T-Shirt").description("Breathable cotton material").price(BigDecimal.valueOf(299000)).category(Category.CLOTHING).quantity(70).imageUrl("https://pos.nvncdn.com/be5dfe-25943/ps/20250624_nNMN0Koj9F.png?v=1750753072").build(),
                Product.builder().name("Vinamilk Fresh Milk 1L").description("Pure sterilized fresh milk").price(BigDecimal.valueOf(32000)).category(Category.FOOD).quantity(150).imageUrl("https://storage.googleapis.com/sc_pcm_product/prod/2025/1/7/616403-image3.webp").build(),
                Product.builder().name("Hao Hao Instant Noodles").description("Convenient spicy shrimp noodles").price(BigDecimal.valueOf(8000)).category(Category.FOOD).quantity(500).imageUrl("https://hongphatfood.com/wp-content/uploads/2023/12/hao-hao-tomyum-noodle-67g8.jpg").build(),
                Product.builder().name("Oreo Chocolate Cookies").description("Cream-filled chocolate cookies").
                        price(BigDecimal.valueOf(35000)).
                        category(Category.FOOD).quantity(200).
                        imageUrl("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRBGp4oXOswrKZEhwT9CrrC3cLkgrMncRkZDw&s").build(),
                Product.builder().name("Adidas Windbreaker Jacket").
                        description("Lightweight, waterproof, stylish")
                        .price(BigDecimal.valueOf(1890000)).category(Category.CLOTHING)
                        .quantity(25)
                        .imageUrl("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRp9WEwPJh51bi9oWZECIFpFBJ4K5r2GFGnoA&s").build(),
                Product.builder().name("Owen Men’s Dress Shirt")
                        .description("Premium office shirt").price(BigDecimal.valueOf(499000))
                        .category(Category.CLOTHING).quantity(40)
                        .imageUrl("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT2uKBF2yi7UJWv6f1mpb9Br-sizGx5hfShvA&s").build(),
                Product.builder().name("Canon EOS R10 Camera")
                        .description("Professional mirrorless camera")
                        .price(BigDecimal.valueOf(18990000)).category(Category.ELECTRONICS)
                        .quantity(10)
                        .imageUrl("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQeHRueoeeKy34K5dckI069maQ7FL1vviHS0A&s").build(),
                Product.builder().name("JBL Bluetooth Headphones")
                        .description("Wireless noise-cancelling headphones")
                        .price(BigDecimal.valueOf(1590000)).category(Category.ELECTRONICS)
                        .quantity(50)
                        .imageUrl("https://laptop88.vn/media/product/8600_4tjrmvwyfovt158adnic4q7o6kkyutuxl7bccx0p.jpg").build(),
                Product.builder().name("Sharp Air Purifier")
                        .description("Filters fine dust and odors")
                        .price(BigDecimal.valueOf(3990000))
                        .category(Category.ELECTRONICS).quantity(12)
                        .imageUrl("https://healthyair.vn/images/products/2024/10/31/large/sharp-fp-j80ev-h-1_1730364604.png").build(),
                Product.builder().name("Nike Revolution 6 Running Shoes")
                        .description("Comfortable and lightweight running shoes").price(BigDecimal.valueOf(1250000)).category(Category.CLOTHING).quantity(50).imageUrl("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRogHDSbCB9uL-BYFm2wX3eUHF1dmztzBruag&s").build(),
                Product.builder().name("Apple AirPods Pro")
                        .description("Noise-cancelling wireless earbuds")
                        .price(BigDecimal.valueOf(4990000)).category(Category.ELECTRONICS)
                        .quantity(40)
                        .imageUrl("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ-jQz-zyuzenMsvN6pUNGISX0Xkp9S8klu2Q&s").build(),
                Product.builder().name("Samsung 55\" Smart TV")
                        .description("4K UHD Smart TV with vibrant display")
                        .price(BigDecimal.valueOf(10990000)).category(Category.ELECTRONICS)
                        .quantity(25)
                        .imageUrl("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQECIwcP_QcobTGBEY1tnzoUX-FWcJ45tsq6A&s").build(),
                Product.builder().name("Levi’s Denim Jacket").description("Classic denim jacket for all seasons").price(BigDecimal.valueOf(1599000)).category(Category.CLOTHING).quantity(30).imageUrl("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR0namqmp6K6xsrxniptiJ_lb_mo54qPDp_NQ&s").build(),
                Product.builder().name("Sharp Air Purifier FXJ80UW").description("Smart air purifier with HEPA filter").price(BigDecimal.valueOf(3990000)).category(Category.ELECTRONICS).quantity(12).imageUrl("https://m.media-amazon.com/images/I/71eVyogQ7XL._AC_SL1500_.jpg").build()
        );

        productRepository.saveAll(products);
    }
}
