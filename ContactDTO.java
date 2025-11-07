package com.contact.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

@Data
public class ContactDTO {
    private Integer id; // 编辑时必填，添加时可选

    @NotBlank(message = "姓名不能为空") // 非空校验
    private String name;

    @NotBlank(message = "手机号不能为空") // 非空校验
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "请输入有效的11位手机号") // 手机号格式校验
    private String phone;

    private String email; // 可选字段，无需校验
}