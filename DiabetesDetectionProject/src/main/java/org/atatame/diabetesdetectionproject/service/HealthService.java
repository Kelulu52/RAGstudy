package org.atatame.diabetesdetectionproject.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.atatame.diabetesdetectionproject.mapper.HealthMapper;
import org.atatame.diabetesdetectionproject.mapper.MapStructMapper;
import org.atatame.diabetesdetectionproject.pojo.entiy.UserHealth;
import org.atatame.diabetesdetectionproject.pojo.vo.UserHealthVo;
import org.atatame.diabetesdetectionproject.result.Result;
import org.atatame.diabetesdetectionproject.result.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class HealthService {

    @Autowired
    HealthMapper healthMapper;

    public boolean storeData(String userId,UserHealthVo userHealthVo) {
        UserHealth userHealth = MapStructMapper.INSTANCE.toUserHealth(userHealthVo);
        userHealth.setId(UUID.randomUUID().toString().replaceAll("-", ""));
        userHealth.setUserId(userId);
        userHealth.setCreatedTime(LocalDate.now());
        if(healthMapper.insert(userHealth)<0){
            return false;
        }else{
            return true;
        }
    }

    public List<UserHealth> getData(String userId) {
        LambdaQueryWrapper<UserHealth> queryWrapper = new LambdaQueryWrapper<UserHealth>();
        queryWrapper.eq(UserHealth::getUserId, userId).orderByDesc(UserHealth::getCreatedTime).last("limit 5");
        return healthMapper.selectList(queryWrapper);
    }

    public boolean isParamsEmpty(UserHealthVo userHealthVo) {
        if(userHealthVo.getWeight()==0){
            return true;
        }
        if(userHealthVo.getHeight()==0){
            return true;
        }
        if(userHealthVo.getBloodPressure()==0){
            return true;
        }
        if(userHealthVo.getGlucose()==0){
            return true;
        }
        if(userHealthVo.getInsulin()==0){
            return true;
        }
        return false;
    }
}
