package org.atatame.diabetesdetectionproject.mapper;

import org.atatame.diabetesdetectionproject.pojo.entiy.UserHealth;
import org.atatame.diabetesdetectionproject.pojo.vo.UserHealthVo;
import org.atatame.diabetesdetectionproject.pojo.vo.UserInfoVo;
import org.atatame.diabetesdetectionproject.pojo.entiy.UserInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper//注意！！是mapstruct的注解mapper而不是mybatis的
//用mapstruct，在编译时将类相互映射
public interface MapStructMapper {
    MapStructMapper INSTANCE = Mappers.getMapper(MapStructMapper.class);

    UserInfoVo toUserInfoVo(UserInfo userInfo);

    List<UserInfoVo> toUserInfoVoList(List<UserInfo> userInfoList);

    UserInfo toUserInfo(UserInfoVo userInfoVo);

    UserHealth toUserHealth(UserHealthVo userInfoVo);


}
