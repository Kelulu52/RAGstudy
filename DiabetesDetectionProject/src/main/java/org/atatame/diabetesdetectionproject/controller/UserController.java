package org.atatame.diabetesdetectionproject.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.atatame.diabetesdetectionproject.mapper.MapStructMapper;
import org.atatame.diabetesdetectionproject.pojo.vo.UserInfoVo;
import org.atatame.diabetesdetectionproject.result.Result;
import org.atatame.diabetesdetectionproject.result.ResultEnum;
import org.atatame.diabetesdetectionproject.service.UserService;
import org.atatame.diabetesdetectionproject.utils.jwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Tag(name = "用户信息管理")
@CrossOrigin
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;


    @Operation(summary = "用户获得当前user信息")
    @GetMapping("/getUser")
    public Result<UserInfoVo> getUser(@RequestHeader("Authorization") String token) {
        String id= jwtUtil.getParam("id",token,String.class);
        return Result.ok(MapStructMapper.INSTANCE.toUserInfoVo(userService.getUserById(id)));
    }

    @Operation(summary = "用户上传头像")
    @PostMapping("/uploadImage")
    public Result<String> uploadImage(@RequestParam MultipartFile file) throws Exception {
        String url=userService.uploadImage(file);
        if(url==null){
            return Result.error();
        }
        return Result.ok(url);
    }

    @Operation(summary = "用户更新自己数据")
    @PostMapping("/updateUser")
    public Result<String> upDateUser(@RequestHeader("Authorization") String token,@RequestBody UserInfoVo userInfoVo) {
        String userId=jwtUtil.getParam("id",token,String.class);
        userInfoVo.setId(userId);
        try{
            if(userService.userUpdateUserInfo(userInfoVo)<0){
                return Result.error();
            }
            return Result.ok();
        } catch (Exception e) {
            return Result.error();
        }

    }

    @Operation(summary = "管理员获得所有user信息")
    @GetMapping("/admin/getAll")
    public Result<List<UserInfoVo>> getAllUser() {
        return Result.ok(MapStructMapper.INSTANCE.toUserInfoVoList(userService.getAllUsers()));
    }

    @Operation(summary = "管理员更新用户状态")
    @PostMapping("/admin/updateUser")
    public Result<String> adminUpdateUser(@RequestBody UserInfoVo userInfoVo) throws Exception {
        if(userInfoVo.getId()==null|| userInfoVo.getId().isEmpty() ||userService.getUserById(userInfoVo.getId())==null) {
            return Result.error(ResultEnum.USER_NOT_EXISTED);
        }
        if(userService.adminUpdateUserInfo(userInfoVo)<0){
            return Result.error();
        };
        return Result.ok();
    }


    @Operation(summary = "管理员添加用户")
    @PostMapping("/admin/addUser")
    public Result<String> adminAddUser(@RequestBody UserInfoVo userInfoVo) {
        if(userInfoVo.getUsername()==null|| userInfoVo.getUsername().isEmpty() ||userInfoVo.getPassword()==null||userInfoVo.getPassword().isEmpty()){
            return Result.error(ResultEnum.ACCOUNT_EMPTY);
        }
        if(userService.isUserNameExist(userInfoVo.getUsername())){
            return Result.error(ResultEnum.USER_EXISTED);
        }
        userService.addUserInfo(MapStructMapper.INSTANCE.toUserInfo(userInfoVo));
        return Result.ok();
    }

    @Operation(summary = "管理员删除用户")
    @DeleteMapping("/admin/deleteUser")
    public Result<String> adminDeleteUser(@RequestParam String id) {
        if(id==null|| id.isEmpty() ||userService.getUserById(id)==null) {
            return Result.error(ResultEnum.USER_NOT_EXISTED);
        }
        if(userService.deleteUser(id)<0){
            return Result.error();
        }
        return Result.ok();
    }

}
