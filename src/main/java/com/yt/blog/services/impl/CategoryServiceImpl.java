package com.yt.blog.services.impl;

import com.yt.blog.domain.entities.Category;
import com.yt.blog.repositories.CategoryRepository;
import com.yt.blog.services.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@AllArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    @Override
    public List<Category> listCategories() {
        return categoryRepository.findAllWithPostCount();
    }
}
