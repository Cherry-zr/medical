package com.inspur.ssm.mapper;

import com.inspur.ssm.pojo.Members;
import java.util.List;
import java.util.Map;

public interface MembersMapper {
    int deleteByPrimaryKey(String memberid);

    int insert(Members record);

    int insertSelective(Members record);

    Members selectByPrimaryKey(String memberid);

    int updateByPrimaryKeySelective(Members record);

    int updateByPrimaryKey(Members record);

    List<Members> getMemberList(Map<String, Object> params);

    Long getCounts(Map<String, Object> params);

    int updateBalance(Map<String, Object> params);
}