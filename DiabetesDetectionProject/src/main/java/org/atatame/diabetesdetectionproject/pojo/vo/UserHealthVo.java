package org.atatame.diabetesdetectionproject.pojo.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

@Data
public class UserHealthVo {
    private int weight;

    private int height;

    private int bloodPressure;

    private int glucose;

    private int insulin;
}
