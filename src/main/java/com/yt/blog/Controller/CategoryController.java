package com.yt.blog.Controller;

import com.yt.blog.domain.dtos.CategoryDto;
import com.yt.blog.domain.entities.Category;
import com.yt.blog.mappers.CategoryMapper;
import com.yt.blog.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;
    @GetMapping
    public ResponseEntity<List<CategoryDto>> ListCategories(){
    List<CategoryDto> categories = categoryService.listCategories()
            .stream().map(category -> categoryMapper.toDto(category))
            .toList();
    return ResponseEntity.ok(categories);
    }

    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(){

    }
}
