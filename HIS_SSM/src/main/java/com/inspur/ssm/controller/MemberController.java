package com.inspur.ssm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpServletRequest;
import com.inspur.ssm.pojo.Members;
import com.inspur.ssm.service.MemberService;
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

    @RequestMapping("/queryMemberList")
    public String queryMemberList(HttpServletRequest request) {
        String membername = request.getParameter("membername");
        String phone = request.getParameter("phone");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(membername)) {
            params.put("membername", membername);
        }
        if (StringUtil.isNotEmptyString(phone)) {
            params.put("phone", phone);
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
}