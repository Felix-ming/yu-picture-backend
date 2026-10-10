package com.yupi.yupicturebackend.model.dto.user;
import lombok.Data;
import java.io.Serializable;

//会员兑换请求
@Data
public class VipExchangeRequest implements Serializable {
    private String vipCode;
}
