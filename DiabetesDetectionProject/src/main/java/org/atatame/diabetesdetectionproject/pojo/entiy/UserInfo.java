package org.atatame.diabetesdetectionproject.pojo.entiy;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@TableName(value = "user_info")
public class UserInfo {//用户登录的信息
    @TableId(value = "id")
    private String id;

    @TableField(value = "username")
    private String username;

    @TableField(value = "password")
    private String password;

    @TableField(value = "role")
    private Integer role;//0为用户 1为管理员

    @TableField(value = "real_name")
    private String realName;

    @TableField(value = "birthday")
    private LocalDate birthday;

    @TableField(value = "gender")
    private Integer gender;// 0为未知 1为女 2为男

    @TableField(value = "occupation")
    private String occupation;

    @TableField(value = "created_time")
    private LocalDateTime createdTime;

    @TableField(value = "face_img")
    private String faceImg;

    @TableField(value = "status")
    private Integer status;

    @TableLogic
    private byte isDeleted;

}
