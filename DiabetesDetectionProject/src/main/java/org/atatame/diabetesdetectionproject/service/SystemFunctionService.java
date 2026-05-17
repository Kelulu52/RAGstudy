package org.atatame.diabetesdetectionproject.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.atatame.diabetesdetectionproject.mapper.SystemFunctionMapper;
import org.atatame.diabetesdetectionproject.mapper.UserInfoMapper;
import org.atatame.diabetesdetectionproject.pojo.entiy.SystemFunction;
import org.atatame.diabetesdetectionproject.pojo.entiy.UserInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SystemFunctionService {

    @Autowired
    SystemFunctionMapper systemFunctionMapper;


    public List<SystemFunction> getSystemFunctionByRole(int role) {
        LambdaQueryWrapper<SystemFunction> SFWrapper = new LambdaQueryWrapper<>();

        SFWrapper.le(SystemFunction::getRole,role);//菜单权限小于用户时可以显示
        return systemFunctionMapper.selectList(SFWrapper);
    }
}
