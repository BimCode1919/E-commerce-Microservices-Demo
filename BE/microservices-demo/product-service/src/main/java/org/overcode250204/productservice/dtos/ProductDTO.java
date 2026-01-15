package org.overcode250204.productservice.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;
import org.overcode250204.productservice.enums.Category;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDTO {
    private Long id;

    @NotBlank
    private String name;

    private String description;

    @NotNull
    @PositiveOrZero
    private BigDecimal price;

    @NotNull
    private Category category;

    @NotNull
    private String imageUrl;

    //private String createBy;

    private LocalDateTime createAt;

    private LocalDateTime updateAt;

    private MultipartFile image;

    @NotNull
    @PositiveOrZero
    private Integer quantity;
}
