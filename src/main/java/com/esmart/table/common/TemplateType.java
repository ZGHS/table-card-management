package com.esmart.table.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

// 模板类型枚举
@AllArgsConstructor
@Getter
public enum TemplateType {
    PUBLIC(0, "公共模板"),
    CUSTOM(1, "自定义模板");
    private final Integer code;
    private final String desc;
    // 构造方法、getter 省略
}
