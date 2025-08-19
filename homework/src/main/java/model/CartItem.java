package model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CartItem {
    private Long id;          // id sản phẩm
    private Product product;  // sản phẩm
    private Integer quantity; // số lượng

    public CartItem(Product product, int i) {
    }
}
