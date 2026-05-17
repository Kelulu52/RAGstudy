package org.atatame.diabetesdetectionproject.pojo.vo;

import lombok.Data;

import javax.annotation.Nullable;
import java.time.LocalDate;
import java.time.LocalDateTime;


@Data
public class UserInfoVo {

    @Nullable
    private String id;
    @Nullable
    private String username;
    @Nullable
    private String password;
    @Nullable
    private Integer role;//0为用户 1为管理员
    @Nullable
    private String realName;
    @Nullable
    private LocalDate birthday;
    @Nullable
    private Integer gender;// 0为女 1为男
    @Nullable
    private String occupation;
    @Nullable
    private LocalDateTime createdTime;
    @Nullable
    private String faceImg;
    @Nullable
    private Integer status;

}
