package edwardramirez.infrastructure.adapters.product;

import edwardramirez.domain.entities.Product;

public class ProductMapper {

    public static Product toDomain(ProductEntity product) {
        Product domain = new Product();

        domain.setId(product.getId());
        domain.setTypeProduct(product.getTypeProduct());
        domain.setProductName(product.getProductName());
        domain.setPrice(product.getPrice());
        domain.setStock(product.getStock());
        domain.setContainIVA(product.isContainIVA());
        domain.calculateIVA();

        return domain;
    }

    public static ProductEntity toEntityJPA(Product domain) {
        ProductEntity entity = new ProductEntity();

        entity.setId(domain.getId());
        entity.setTypeProduct(domain.getTypeProduct());
        entity.setProductName(domain.getProductName());
        entity.setPrice(domain.getPrice());
        entity.setStock(domain.getStock());
        entity.setContainIVA(domain.isContainIVA());
        entity.setPriceIVA(domain.getPriceIVA());

        return entity;
    }
}
