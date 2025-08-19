package repo;

import model.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {

    @Query("SELECT SUM(od.quantity) FROM OrderDetail od " +
            "WHERE od.order.createdAt BETWEEN :start AND :end")
    Long sumQuantityByDateRange(@Param("start") LocalDateTime start,
                                @Param("end") LocalDateTime end);

    @Query("SELECT od.product.productName, SUM(od.quantity) " +
            "FROM OrderDetail od " +
            "GROUP BY od.product.productName " +
            "ORDER BY SUM(od.quantity) DESC")
    List<Object[]> findBestSellingProducts();

}
