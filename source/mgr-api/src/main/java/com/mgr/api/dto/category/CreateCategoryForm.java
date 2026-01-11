package com.mgr.api.dto.category;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;

@Getter
@Setter
@ApiModel
public class CreateCategoryForm {
    @NotEmpty(message = "name cant not be empty")
    @ApiModelProperty(name = "name", required = true)
    private String name;
}
