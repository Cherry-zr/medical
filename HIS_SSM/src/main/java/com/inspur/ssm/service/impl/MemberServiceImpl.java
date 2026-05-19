package com.inspur.ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inspur.ssm.mapper.MembersMapper;
import com.inspur.ssm.pojo.Members;
import com.inspur.ssm.service.MemberService;
import java.util.List;
import java.util.Map;

@Service("memberService")
public class MemberServiceImpl implements MemberService {

    @Autowired
    private MembersMapper membersMapper;

    @Override
    public Long getCounts(Map<String, Object> params) {
        return membersMapper.getCounts(params);
    }

    @Override
    public List<Members> getMemberList(Map<String, Object> params) {
        return membersMapper.getMemberList(params);
    }

    @Override
    public Members selectByPrimaryKey(String memberid) {
        return membersMapper.selectByPrimaryKey(memberid);
    }

    @Override
    public int insert(Members member) {
        return membersMapper.insert(member);
    }

    @Override
    public int updateByPrimaryKey(Members member) {
        return membersMapper.updateByPrimaryKey(member);
    }

    @Override
    public int deleteByPrimaryKey(String memberid) {
        return membersMapper.deleteByPrimaryKey(memberid);
    }

    @Override
    public int updateBalance(Map<String, Object> params) {
        return membersMapper.updateBalance(params);
    }
}
