package com.yupi.yupicturebackend.model.dto.user;


import lombok.Data;

@Data
public class VipCode {
    private String code;

    //是否已经使用
    private boolean hasUsed;
}
