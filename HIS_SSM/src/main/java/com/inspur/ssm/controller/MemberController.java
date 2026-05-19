package com.inspur.ssm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpServletRequest;
import com.inspur.ssm.pojo.Members;
import com.inspur.ssm.service.MemberService;
import com.inspur.ssm.service.ParamsService;
import com.inspur.ssm.util.Page;
import com.inspur.ssm.util.StringUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/member")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @Autowired
    private ParamsService paramsService;

    @RequestMapping("/queryMemberList")
    public String queryMemberList(HttpServletRequest request) {
        String memberid = request.getParameter("memberid");
        String name = request.getParameter("name");
        String realname = request.getParameter("realname");
        String tel = request.getParameter("tel");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(memberid)) {
            params.put("memberid", memberid);
        }
        if (StringUtil.isNotEmptyString(name)) {
            params.put("name", name);
        }
        if (StringUtil.isNotEmptyString(realname)) {
            params.put("realname", realname);
        }
        if (StringUtil.isNotEmptyString(tel)) {
            params.put("tel", tel);
        }

        Long totalCount = memberService.getCounts(params);
        Page page = new Page();
        String pageNo = request.getParameter("pageNo");
        if (StringUtil.isNotEmptyString(pageNo)) {
            page.setPageNo(Integer.parseInt(pageNo));
        }
        page.setTotalCount(totalCount);
        
        params.put("startIndex", page.getStartIndex());
        params.put("pageSize", page.getPageSize());
        
        List<Members> memberList = memberService.getMemberList(params);
        
        request.setAttribute("memberList", memberList);
        request.setAttribute("page", page);
        return "memberList";
    }

    @RequestMapping("/toUpdate")
    public String toUpdate(HttpServletRequest request) {
        String id = request.getParameter("id");
        Members member = memberService.selectByPrimaryKey(id);
        request.setAttribute("member", member);
        request.setAttribute("sexList", paramsService.getCode("sex", true, "asc"));
        return "memberUpdate";
    }

    @RequestMapping("/update")
    public String update(HttpServletRequest request, Members member) {
        Members oldMember = memberService.selectByPrimaryKey(member.getMemberid());
        if (oldMember == null) {
            request.setAttribute("message", "会员不存在");
            request.setAttribute("member", member);
            request.setAttribute("sexList", paramsService.getCode("sex", true, "asc"));
            return "memberUpdate";
        }
        oldMember.setName(member.getName());
        oldMember.setPassword(member.getPassword());
        oldMember.setRole(member.getRole());
        oldMember.setRealname(member.getRealname());
        oldMember.setCredit(member.getCredit());
        oldMember.setSex(member.getSex());
        oldMember.setAge(member.getAge());
        oldMember.setTel(member.getTel());
        oldMember.setBalance(member.getBalance());
        oldMember.setAnaphylaxis(member.getAnaphylaxis());
        memberService.updateByPrimaryKey(oldMember);
        return "redirect:/member/queryMemberList";
    }
}
