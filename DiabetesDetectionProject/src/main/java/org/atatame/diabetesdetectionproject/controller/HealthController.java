package org.atatame.diabetesdetectionproject.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.atatame.diabetesdetectionproject.pojo.entiy.UserHealth;
import org.atatame.diabetesdetectionproject.pojo.vo.UserHealthVo;
import org.atatame.diabetesdetectionproject.result.Result;
import org.atatame.diabetesdetectionproject.result.ResultEnum;
import org.atatame.diabetesdetectionproject.service.HealthService;
import org.atatame.diabetesdetectionproject.utils.jwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Tag(name="健康管理")
@CrossOrigin
@RestController
@RequestMapping("/health")
public class HealthController {

    @Autowired
    private HealthService healthService;

    @Operation(summary = "存储健康数据")
    @PostMapping("/storeData")
    public Result<String> storeData(@RequestHeader("Authorization")String token,@RequestBody UserHealthVo userHealthVo){
        String id= jwtUtil.getParam("id",token,String.class);
        if(healthService.isParamsEmpty(userHealthVo)){
            return Result.error(ResultEnum.PARAMS_EMPTY);
        }
        if(healthService.storeData(id,userHealthVo)){
            return Result.ok();
        }
        return Result.error();
    }

    @Operation(summary = "获得健康数据")
    @GetMapping("/getData")
    public Result<List<UserHealth>> getData(@RequestHeader("Authorization")String token){
        String id= jwtUtil.getParam("id",token,String.class);
        return Result.ok(healthService.getData(id));
    }
}
