package org.atatame.diabetesdetectionproject.controller;


import io.swagger.v3.oas.annotations.tags.Tag;
import org.atatame.diabetesdetectionproject.result.Result;
import org.atatame.diabetesdetectionproject.result.ResultEnum;
import org.atatame.diabetesdetectionproject.utils.jwtUtil;
import org.springframework.web.bind.annotation.*;

@Tag(name = "令牌")
@CrossOrigin
@RestController
@RequestMapping("/token")
public class TokenController {

    @GetMapping
    public Result<String> checkToken(@RequestParam String token) {
        if (token == null || token.trim().isEmpty()) {
            return Result.error(ResultEnum.TOKEN_EMPTY);
        }
        if (jwtUtil.validateToken(token)) {
            return Result.ok();
        } else {
            return Result.error(ResultEnum.TOKEN_NOT_VALIDATE);
        }
    }
}
