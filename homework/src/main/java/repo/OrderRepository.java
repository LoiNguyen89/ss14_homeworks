package repo;

import model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT SUM(o.totalPrice) FROM Order o " +
            "WHERE o.createdAt BETWEEN :start AND :end")
    Double sumTotalByDateRange(@Param("start") LocalDate start,
                               @Param("end") LocalDate end);
}
