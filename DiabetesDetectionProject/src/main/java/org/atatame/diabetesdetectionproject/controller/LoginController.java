package org.atatame.diabetesdetectionproject.controller;

import com.wf.captcha.SpecCaptcha;
import io.micrometer.common.util.StringUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.atatame.diabetesdetectionproject.pojo.vo.UserLoginVo;
import org.atatame.diabetesdetectionproject.pojo.vo.captchaVo;
import org.atatame.diabetesdetectionproject.result.Result;
import org.atatame.diabetesdetectionproject.result.ResultEnum;
import org.atatame.diabetesdetectionproject.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.TimeUnit;


@Tag(name="登录管理")
@CrossOrigin
@RestController
@RequestMapping("/login")
public class LoginController {
    @Autowired
    private UserService userLoginService;

    @Autowired
    private StringRedisTemplate template;

    @Operation(summary = "获取验证码")
    @GetMapping("/captcha")
    public Result<captchaVo> getCaptcha() {
        SpecCaptcha specCaptcha = new SpecCaptcha(130, 48, 4);
        specCaptcha.setCharType(SpecCaptcha.TYPE_DEFAULT);
        String code = specCaptcha.text().toLowerCase();
        String key= UUID.randomUUID().toString().replace("-", "");
        String img = specCaptcha.toBase64();

        template.opsForValue().set(key, code,60, TimeUnit.SECONDS);

        captchaVo vo = new captchaVo();
        vo.setKey(key);
        vo.setUrl(img);
        return Result.ok(vo);
    }

    @Operation(summary = "登录")
    @PostMapping
    public Result<String> login(@RequestBody UserLoginVo userLoginVo) {
        String username = userLoginVo.getUsername();
        String password = userLoginVo.getPassword();

        String captchaKey=userLoginVo.getKey();
        String captchaCode=userLoginVo.getCode();

        if(StringUtils.isBlank(username) || StringUtils.isBlank(password)||StringUtils.isBlank(captchaCode)) {
            return Result.error(ResultEnum.ACCOUNT_EMPTY); //用户名密码验证码为空
        }

        String code=template.opsForValue().get(captchaKey);
        if(StringUtils.isBlank(code)) {
            return Result.error(ResultEnum.CAPTCHA_EXPIRED);//验证码过期
        }

        if(!code.equals(captchaCode)) {
            return Result.error(ResultEnum.CAPTCHA_ERROR);//验证码错误
        }
        template.delete(captchaKey);

        if(!userLoginService.isUserNameExist(username)) {
            return Result.error(ResultEnum.USER_NOT_EXISTED);
        }

        if(userLoginService.isBaned(username)) {
            return Result.error(ResultEnum.USER_IS_BANED);
        }

        String login = userLoginService.login(username, password);//查询用户是否存在,存在则返回token

        if(StringUtils.isBlank(login)) {
            return Result.error(ResultEnum.ACCOUNT_PASSWORD_ERROR);
        }else{
            return Result.ok(login);
        }
    }

    @Operation(summary = "注册")
    @PostMapping("/submit")
    public Result<String> register(@RequestBody UserLoginVo userLoginVo) {
        String username = userLoginVo.getUsername();
        String password = userLoginVo.getPassword();

        String captchaKey=userLoginVo.getKey();
        String captchaCode=userLoginVo.getCode();
        if(StringUtils.isBlank(username) || StringUtils.isBlank(password)||StringUtils.isBlank(captchaCode)) {
            return Result.error(ResultEnum.ACCOUNT_EMPTY); //用户名密码验证码为空
        }

        String code=template.opsForValue().get(captchaKey);
        if(StringUtils.isBlank(code)) {
            return Result.error(ResultEnum.CAPTCHA_EXPIRED);//验证码过期
        }

        if(!code.equals(captchaCode)) {
            return Result.error(ResultEnum.CAPTCHA_ERROR);//验证码错误
        }

        if(userLoginService.isUserNameExist(username)) {
            return Result.error(ResultEnum.USER_EXISTED);//用户已存在
        }

        return Result.ok(userLoginService.register(username, password));
    }
}
