package com.mgr.api.controller;

import com.mgr.api.dto.ApiMessageDto;
import com.mgr.api.dto.ResponseListDto;
import com.mgr.api.dto.category.CategoryDto;
import com.mgr.api.dto.category.CreateCategoryForm;
import com.mgr.api.dto.category.UpdateCategoryForm;
import com.mgr.api.exception.NotFoundException;
import com.mgr.api.mapper.CategoryMapper;
import com.mgr.api.model.Category;
import com.mgr.api.repository.CategoryRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/v1/category")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@Slf4j
public class CategoryController extends ABasicController {
    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CategoryMapper categoryMapper;

    @PostMapping(value = "/create", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasRole('CAT_C')")
    public ApiMessageDto<String> create(@Valid @RequestBody CreateCategoryForm form) {
        ApiMessageDto<String> apiMessageDto = new ApiMessageDto<>();
        Category category = categoryMapper.fromCreateCategoryFormToEntity(form);
        categoryRepository.save(category);
        apiMessageDto.setMessage("Create category success");
        return apiMessageDto;
    }

    @PutMapping(value = "/update", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasRole('CAT_C')")
    public ApiMessageDto<String> update(@Valid @RequestBody UpdateCategoryForm form) {
        ApiMessageDto<String> apiMessageDto = new ApiMessageDto<>();
        Category category = categoryRepository.findById(form.getId())
                .orElseThrow(() -> new NotFoundException("Category not found", "ERROR-CATEGORY-0000"));
        categoryMapper.mappingUpdateCategoryFormToEntity(form, category);
        categoryRepository.save(category);
        apiMessageDto.setMessage("Update category success");
        return apiMessageDto;
    }

    @GetMapping(value = "/get/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasRole('CAT_C')")
    public ApiMessageDto<CategoryDto> get(@PathVariable("id") Long id) {
        ApiMessageDto<CategoryDto> apiMessageDto = new ApiMessageDto<>();
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found", "ERROR-CATEGORY-0000"));
        apiMessageDto.setData(categoryMapper.fromEntityToCategoryDto(category));
        apiMessageDto.setMessage("Get category success");
        return apiMessageDto;
    }

    @GetMapping(value = "/list", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasRole('CAT_C')")
    public ApiMessageDto<ResponseListDto<CategoryDto>> list(Pageable pageable) {
        ApiMessageDto<ResponseListDto<CategoryDto>> apiMessageDto = new ApiMessageDto<>();
        Page<Category> categories = categoryRepository.findAll(pageable);
        ResponseListDto<CategoryDto> responseListDto = new ResponseListDto(categoryMapper.fromEntityToCategoryDtoList(categories.getContent()), categories.getTotalElements(), categories.getTotalPages());
        apiMessageDto.setData(responseListDto);
        apiMessageDto.setMessage("List category success");
        return apiMessageDto;
    }

    @GetMapping(value = "/auto-complete", produces = MediaType.APPLICATION_JSON_VALUE)
    public ApiMessageDto<ResponseListDto<CategoryDto>> autoComplete(Pageable pageable) {
        ApiMessageDto<ResponseListDto<CategoryDto>> apiMessageDto = new ApiMessageDto<>();
        Page<Category> categories = categoryRepository.findAll(pageable);
        ResponseListDto<CategoryDto> responseListDto = new ResponseListDto(categoryMapper.fromEntityToCategoryDtoList(categories.getContent()), categories.getTotalElements(), categories.getTotalPages());
        apiMessageDto.setData(responseListDto);
        apiMessageDto.setMessage("List category success");
        return apiMessageDto;
    }

    @GetMapping(value = "/delete/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasRole('CAT_C')")
    public ApiMessageDto<String> delete(@PathVariable("id") Long id) {
        ApiMessageDto<String> apiMessageDto = new ApiMessageDto<>();
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found", "ERROR-CATEGORY-0000"));
        categoryRepository.delete(category);
        apiMessageDto.setMessage("Delete category success");
        return apiMessageDto;
    }
}
