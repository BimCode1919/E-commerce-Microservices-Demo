package org.overcode250204.productservice.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.overcode250204.productservice.dtos.ProductDTO;
import org.overcode250204.productservice.entities.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "id", ignore = true)
    Product toEntity(ProductDTO request);

    ProductDTO toResponse(Product product);

    @Mapping(target = "id", ignore = true)
    void updateProduct(ProductDTO request, @MappingTarget Product product);
}
