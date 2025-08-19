package model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // người đặt
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String phone;   // lấy từ user
    private String address; // user chưa có -> sẽ nhập khi checkout

    private LocalDateTime createdAt;

    private Double totalPrice;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderDetail> orderDetails;
}
