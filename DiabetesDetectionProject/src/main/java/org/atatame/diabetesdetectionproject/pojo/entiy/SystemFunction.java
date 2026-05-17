package org.atatame.diabetesdetectionproject.pojo.entiy;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName(value = "system_function")
public class SystemFunction {

    @TableId
    private String id;

    @TableField(value = "parent_id")
    private String parentId;

    @TableField(value = "function_name")
    private String functionName;

    @TableField(value = "router_path")
    private String routerPath;

    @TableField(value = "icon")
    private String icon;

    @TableField(value = "role")
    private String role;

    @TableLogic
    private byte isDeleted;
}
