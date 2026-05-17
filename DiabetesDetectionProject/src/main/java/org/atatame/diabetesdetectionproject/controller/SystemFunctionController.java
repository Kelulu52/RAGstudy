package org.atatame.diabetesdetectionproject.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.atatame.diabetesdetectionproject.pojo.entiy.SystemFunction;
import org.atatame.diabetesdetectionproject.result.Result;
import org.atatame.diabetesdetectionproject.result.ResultEnum;
import org.atatame.diabetesdetectionproject.service.SystemFunctionService;
import org.atatame.diabetesdetectionproject.utils.jwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "功能菜单管理")
@CrossOrigin
@RestController
@RequestMapping("/function")
public class SystemFunctionController {

    @Autowired
    private SystemFunctionService systemFunctionService;

    @Operation(summary = "当前token权限下的功能")
    @GetMapping("/getFunctionByToken")
    public Result<List<SystemFunction>> getSystemFunctionByToken(@RequestHeader("Authorization") String token) {

        Integer role=jwtUtil.getParam("role",token,Integer.class);//获得token内的id

        List<SystemFunction>list= systemFunctionService.getSystemFunctionByRole(role);
        return Result.ok(list);
    }
}
