package org.example.ledgerflow.service;

import org.example.ledgerflow.dto.category.CategoryResponse;
import org.example.ledgerflow.dto.category.CreateCategoryRequest;
import org.example.ledgerflow.model.Category;
import org.example.ledgerflow.repository.CategoryRepository;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    /*
     *  新增一個 category
     * */
    public CategoryResponse createCategory(CreateCategoryRequest dto) {
        Category category = Category.builder()
                .name(dto.name())
                .type(dto.type())
                .build();

        Category savedCategory = categoryRepository.save(category);

        return convertToResponse(savedCategory);
    }

    /*
     *  利用 categoryId 撈出 category
     * */
    public CategoryResponse getCategoryById(Integer id) {
        Category category = categoryRepository.getReferenceById(id);
        return convertToResponse(category);
    }

    /*
     *  將 Entity 轉換成 Response
     * */
    private CategoryResponse convertToResponse(Category category) {
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getType()
        );
    }
}
