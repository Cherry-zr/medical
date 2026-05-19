package com.inspur.ssm.mapper;

import com.inspur.ssm.pojo.Userssm;
import java.util.List;
import java.util.Map;

public interface UserssmMapper {
    int deleteByPrimaryKey(String id);

    int insert(Userssm record);

    int insertSelective(Userssm record);

    Userssm selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(Userssm record);

    int updateByPrimaryKey(Userssm record);

    Userssm finduser(Userssm userssmQuery);

    List<Userssm> getUserList(Map<String, Object> params);

    Long getCounts(Map<String, Object> params);
}