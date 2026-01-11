package com.mgr.api.dto.category;

import com.mgr.api.dto.ABasicAdminDto;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryDto extends ABasicAdminDto {
    @ApiModelProperty(name = "name")
    private String name;
}
