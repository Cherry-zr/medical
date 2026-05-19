package com.inspur.ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inspur.ssm.mapper.UserssmMapper;
import com.inspur.ssm.pojo.Userssm;
import com.inspur.ssm.service.UserService;
import java.util.List;
import java.util.Map;

@Service("userService")
public class UserServiceImpl implements UserService {

    @Autowired
    private UserssmMapper userssmMapper;

    @Override
    public Long getCounts(Map<String, Object> params) {
        return userssmMapper.getCounts(params);
    }

    @Override
    public List<Userssm> getUserList(Map<String, Object> params) {
        return userssmMapper.getUserList(params);
    }

    @Override
    public Userssm selectByPrimaryKey(String id) {
        return userssmMapper.selectByPrimaryKey(id);
    }

    @Override
    public int insert(Userssm user) {
        return userssmMapper.insert(user);
    }

    @Override
    public int updateByPrimaryKey(Userssm user) {
        return userssmMapper.updateByPrimaryKey(user);
    }

    @Override
    public int deleteByPrimaryKey(String id) {
        return userssmMapper.deleteByPrimaryKey(id);
    }
}