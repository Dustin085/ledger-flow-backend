package org.example.ledgerflow.service;

import org.example.ledgerflow.repository.CategoryRepository;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;
    }

    /*
    *  新增一個 category
    * */


    /*
    *  利用 categoryId 撈出 category
    * */
}
