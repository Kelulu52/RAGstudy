package org.atatame.diabetesdetectionproject.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import org.atatame.diabetesdetectionproject.mapper.UserInfoMapper;
import org.atatame.diabetesdetectionproject.pojo.entiy.UserInfo;
import org.atatame.diabetesdetectionproject.pojo.vo.UserInfoVo;
import org.atatame.diabetesdetectionproject.utils.jwtUtil;
import org.atatame.diabetesdetectionproject.utils.minioUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class UserService {
    @Autowired
    private UserInfoMapper mapper;

    @Autowired
    private minioUtil minioUtil ;

    public String login(String username, String password) {

        LambdaQueryWrapper<UserInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserInfo::getUsername, username)
                .eq(UserInfo::getPassword, password);

        UserInfo user = mapper.selectOne(wrapper);
        if (user == null) {
            return null;
        }
        Map<String, Object> claims = Map.of(
                "id", user.getId(),
                "role", user.getRole()
        );

        return jwtUtil.generateToken(claims);
    }

    public String register(String username, String password) {
        UserInfo user = new UserInfo();
        String id= UUID.randomUUID().toString().replace("-", "");
        user.setId(id);
        user.setUsername(username);
        user.setPassword(password);
        user.setCreatedTime(LocalDateTime.now());
        mapper.insert(user);
        return id;
    }

    public String registerAdmin(String username, String password) {
        UserInfo user = new UserInfo();
        String id= UUID.randomUUID().toString().replace("-", "");
        user.setId(id);
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(1);
        mapper.insert(user);
        return id;
    }

    public boolean isUserExist(String id){
        LambdaQueryWrapper<UserInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserInfo::getId, id);
        return mapper.selectCount(wrapper) > 0;
    }

    public boolean isUserNameExist(String username) {
        LambdaQueryWrapper<UserInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserInfo::getUsername, username);
        return mapper.selectCount(wrapper) > 0;
    }

    public boolean isBaned(String username) {
        LambdaQueryWrapper<UserInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(UserInfo::getStatus).eq(UserInfo::getUsername, username);
        Integer status=mapper.selectOne(wrapper).getStatus();
        return status==0;
    }

    public List<UserInfo> getAllUsers() {
        return mapper.selectList(null);
    }

    public int deleteUser(String id) {
        return mapper.deleteById(id);
    }

    public UserInfo getUserById(String id) {
        return mapper.selectById(id);
    }

    public String uploadImage(MultipartFile file) throws Exception {
        return minioUtil.uploadImage(file);
    }

    public int userUpdateUserInfo(UserInfoVo userInfo) throws Exception {
        if(userInfo.getFaceImg()!=null||!userInfo.getFaceImg().isEmpty()) {
            LambdaQueryWrapper<UserInfo> wrapper = new LambdaQueryWrapper<>();
            wrapper.select(UserInfo::getFaceImg).eq(UserInfo::getId, userInfo.getId());
            String url=mapper.selectOne(wrapper).getFaceImg();
            minioUtil.deleteImage(url);
        }
        UpdateWrapper<UserInfo> updateWrapper = updateWrapper(userInfo,false);

        return mapper.update(updateWrapper); // 执行更新
    }

    public int adminUpdateUserInfo(UserInfoVo userInfo) throws Exception {
        UpdateWrapper<UserInfo> updateWrapper = updateWrapper(userInfo,true);

        return mapper.update(updateWrapper); // 执行更新
    }

    public void addUserInfo(UserInfo userInfo) {
        String id= UUID.randomUUID().toString().replace("-", "");
        userInfo.setId(id);
        mapper.insert(userInfo);
    }

    public UpdateWrapper<UserInfo> updateWrapper(UserInfoVo userInfo,boolean isAdmin) {
        UpdateWrapper<UserInfo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", userInfo.getId());

        // 只有字段不为null且不为空字符串时才设置更新
        if (userInfo.getUsername() != null && !userInfo.getUsername().isEmpty()) {
            updateWrapper.set("username", userInfo.getUsername());
        }
        if (userInfo.getPassword() != null && !userInfo.getPassword().isEmpty()) {
            updateWrapper.set("password", userInfo.getPassword());
        }
        if (isAdmin&&userInfo.getRole() != null) {
            updateWrapper.set("role", userInfo.getRole());
        }
        if (userInfo.getRealName() != null && !userInfo.getRealName().isEmpty()) {
            updateWrapper.set("real_name", userInfo.getRealName());
        }
        if (userInfo.getBirthday() != null) {
            updateWrapper.set("birthday", userInfo.getBirthday());
        }
        if (userInfo.getGender() != null&&userInfo.getGender()>0) {
            updateWrapper.set("gender", userInfo.getGender());
        }
        if (userInfo.getOccupation() != null && !userInfo.getOccupation().isEmpty()) {
            updateWrapper.set("occupation", userInfo.getOccupation());
        }
        if (userInfo.getFaceImg() != null && !userInfo.getFaceImg().isEmpty()) {
            updateWrapper.set("face_img", userInfo.getFaceImg());
        }
        if (isAdmin&&userInfo.getStatus() != null) {
            updateWrapper.set("status", userInfo.getStatus());
        }

        return updateWrapper;
    }
}
