package service.Imp;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import repo.OrderDetailRepository;
import repo.OrderRepository;
import service.StatisticsService;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StatisticsServiceImpl implements StatisticsService {

    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;

    @Override
    public Double getTotalRevenueCurrentMonth() {
        YearMonth currentMonth = YearMonth.now();
        LocalDate start = currentMonth.atDay(1);
        LocalDate end = currentMonth.atEndOfMonth();

        Double revenue = orderRepository.sumTotalByDateRange(start, end);
        return revenue != null ? revenue : 0.0;
    }

    @Override
    public Long getTotalProductsSoldCurrentMonth() {
        YearMonth currentMonth = YearMonth.now();
        LocalDate start = currentMonth.atDay(1);
        LocalDate end = currentMonth.atEndOfMonth();

        Long total = orderDetailRepository.sumQuantityByDateRange(start, end);
        return total != null ? total : 0L;
    }

    @Override
    public Map<String, Long> getBestSellingProducts() {
        List<Object[]> results = orderDetailRepository.findBestSellingProducts();

        Map<String, Long> bestSellers = new HashMap<>();
        for (Object[] row : results) {
            String productName = (String) row[0];
            Long quantity = ((Number) row[1]).longValue();
            bestSellers.put(productName, quantity);
        }

        return bestSellers;
    }
}
