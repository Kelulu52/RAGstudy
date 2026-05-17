package org.atatame.diabetesdetectionproject.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.atatame.diabetesdetectionproject.pojo.entiy.UserHealth;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface HealthMapper extends BaseMapper<UserHealth> {
}
