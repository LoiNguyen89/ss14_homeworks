package service.Imp;

import lombok.RequiredArgsConstructor;
import model.Category;
import org.springframework.stereotype.Service;
import repo.CategoryRepository;
import service.CategoryService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public void addCategory(Category category) {
        categoryRepository.save(category);
    }
}
