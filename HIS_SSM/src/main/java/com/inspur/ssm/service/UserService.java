package com.inspur.ssm.service;

import com.inspur.ssm.pojo.Userssm;
import java.util.List;
import java.util.Map;

public interface UserService {
    Long getCounts(Map<String, Object> params);
    List<Userssm> getUserList(Map<String, Object> params);
    Userssm selectByPrimaryKey(String id);
    int insert(Userssm user);
    int updateByPrimaryKey(Userssm user);
    int deleteByPrimaryKey(String id);
}