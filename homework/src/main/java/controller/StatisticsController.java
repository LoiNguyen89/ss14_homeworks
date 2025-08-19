package controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import service.StatisticsService;

@Controller
@RequiredArgsConstructor
public class StatisticsController {

    private final StatisticsService statisticsService;

    @GetMapping("/admin/statistics")
    public String showStatistics(Model model) {
        model.addAttribute("totalRevenue", statisticsService.getTotalRevenueCurrentMonth());
        model.addAttribute("totalProducts", statisticsService.getTotalProductsSoldCurrentMonth());
        model.addAttribute("bestSellers", statisticsService.getBestSellingProducts());
        return "statistics"; // sẽ map tới file statistics.html
    }
}
