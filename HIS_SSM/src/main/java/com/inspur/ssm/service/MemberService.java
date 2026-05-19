package com.inspur.ssm.service;

import com.inspur.ssm.pojo.Members;
import java.util.List;
import java.util.Map;

public interface MemberService {
    Long getCounts(Map<String, Object> params);
    List<Members> getMemberList(Map<String, Object> params);
    Members selectByPrimaryKey(String memberid);
    int insert(Members member);
    int updateByPrimaryKey(Members member);
    int deleteByPrimaryKey(String memberid);
    int updateBalance(Map<String, Object> params);
}
