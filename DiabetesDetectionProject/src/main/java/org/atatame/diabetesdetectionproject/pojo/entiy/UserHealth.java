package org.atatame.diabetesdetectionproject.pojo.entiy;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;

@Data
@TableName(value = "user_health")
public class UserHealth {

    @TableId
    private String id;

    @TableField(value = "user_id")
    private String userId;

    @TableField(value = "weight")
    private int weight;

    @TableField(value = "height")
    private int height;

    @TableField(value = "blood_pressure")
    private int bloodPressure;

    @TableField(value = "glucose")
    private int glucose;

    @TableField(value = "insulin")
    private int insulin;

    @TableField(value = "created_time")
    private LocalDate createdTime;

    @TableLogic
    private byte isDeleted;
}
