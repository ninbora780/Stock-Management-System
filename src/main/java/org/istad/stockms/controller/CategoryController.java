package org.istad.stockms.controller;


import lombok.RequiredArgsConstructor;
import org.istad.stockms.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/categories")
public class CategoryController {

    private final CategoryService categoryService;
    @PatchMapping("/{id}/icon")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateCategoryIcon(@PathVariable Integer id, @RequestBody String icon) {
        categoryService.updateCategoryIcon(id, icon);
    }
}