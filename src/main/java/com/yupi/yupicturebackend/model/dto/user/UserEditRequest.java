package com.yupi.yupicturebackend.model.dto.user;

import lombok.Data;

import java.util.Date;


@Data
public class UserEditRequest {
    private Long id;
    /**
     * 账号
     */
    private String userAccount;

    /**
     * 用户昵称
     */
    private String userName;

    /**
     * 用户头像
     */
    private String userAvatar;

    /**
     * 用户简介
     */
    private String userProfile;

    /**
     * 用户邮箱
     */
    private String userEmail;

    /**
     * 用户手机号
     */
    private String userPhone;

    /**
     * 用户生日
     */
    private Date birthday;

}
