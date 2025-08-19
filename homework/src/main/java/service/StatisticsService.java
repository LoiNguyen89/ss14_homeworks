package service;

import java.util.List;
import java.util.Map;

public interface StatisticsService {
    Double getTotalRevenueCurrentMonth();
    Long getTotalProductsSoldCurrentMonth();
    Map<String, Long> getBestSellingProducts(); // tên sp + số lượng bán
}
