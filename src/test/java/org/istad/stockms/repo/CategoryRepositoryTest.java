package org.istad.stockms.repo;

import lombok.extern.slf4j.Slf4j;
import org.istad.stockms.model.Category;
import org.istad.stockms.repository.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
@Slf4j
public class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void testUpdateCategoryIcon(){
        Integer id = 1;
        String icon = "electronic.png";
        categoryRepository.updateCategoryIcon(id , icon);

    }

    @Test
    void testFilterCategories() {

        String name = "nic";
        Sort sort = Sort.by(Sort.Direction.ASC, "name");
        List<Category> categories =
                categoryRepository.filterCategories(name, sort);

        categories.forEach(category -> {
            IO.println("Category found: " + category.getId() + " - " + category.getName());
        });
    }
}