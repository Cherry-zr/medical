package com.inspur.ssm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpServletRequest;
import com.inspur.ssm.pojo.DoctorAdvice;
import com.inspur.ssm.mapper.DoctorAdviceMapper;
import com.inspur.ssm.util.Page;
import com.inspur.ssm.util.StringUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/advice")
public class AdviceController {

    @Autowired
    private DoctorAdviceMapper doctorAdviceMapper;

    @RequestMapping("/queryAdviceList")
    public String queryAdviceList(HttpServletRequest request) {
        String daid = request.getParameter("daid");
        String roid = request.getParameter("roid");
        String memberid = request.getParameter("memberid");
        String docid = request.getParameter("docid");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(daid)) {
            params.put("daid", daid);
        }
        if (StringUtil.isNotEmptyString(roid)) {
            params.put("roid", roid);
        }
        if (StringUtil.isNotEmptyString(memberid)) {
            params.put("memberid", memberid);
        }
        if (StringUtil.isNotEmptyString(docid)) {
            params.put("docid", docid);
        }

        Long totalCount = doctorAdviceMapper.getCounts(params);
        Page page = new Page();
        String pageNo = request.getParameter("pageNo");
        if (StringUtil.isNotEmptyString(pageNo)) {
            page.setPageNo(Integer.parseInt(pageNo));
        }
        page.setTotalCount(totalCount);
        
        params.put("startIndex", page.getStartIndex());
        params.put("pageSize", page.getPageSize());
        
        List<DoctorAdvice> adviceList = doctorAdviceMapper.getAdviceList(params);
        
        request.setAttribute("adviceList", adviceList);
        request.setAttribute("page", page);
        return "adviceList";
    }

    @RequestMapping("/toUpdate")
    public String toUpdate(HttpServletRequest request) {
        String id = request.getParameter("id");
        DoctorAdvice advice = doctorAdviceMapper.selectByPrimaryKey(id);
        request.setAttribute("advice", advice);
        return "adviceUpdate";
    }

    @RequestMapping("/update")
    public String update(HttpServletRequest request, DoctorAdvice advice) {
        DoctorAdvice oldAdvice = doctorAdviceMapper.selectByPrimaryKey(advice.getDaid());
        if (oldAdvice == null) {
            request.setAttribute("message", "诊断记录不存在");
            request.setAttribute("advice", advice);
            return "adviceUpdate";
        }
        oldAdvice.setRoid(advice.getRoid());
        oldAdvice.setMemberid(advice.getMemberid());
        oldAdvice.setDocid(advice.getDocid());
        oldAdvice.setResults(advice.getResults());
        oldAdvice.setPrescription(advice.getPrescription());
        oldAdvice.setStatus(advice.getStatus());
        doctorAdviceMapper.updateByPrimaryKey(oldAdvice);
        return "redirect:/advice/queryAdviceList";
    }
}
