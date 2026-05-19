package com.inspur.ssm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpServletRequest;
import com.inspur.ssm.pojo.PaymentDetails;
import com.inspur.ssm.mapper.ParamsMapper;
import com.inspur.ssm.util.Page;
import com.inspur.ssm.util.StringUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private ParamsMapper paramsMapper;

    @RequestMapping("/queryPaymentList")
    public String queryPaymentList(HttpServletRequest request) {
        String memberid = request.getParameter("memberid");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(memberid)) {
            params.put("memberid", memberid);
        }

        Page page = new Page();
        String pageNo = request.getParameter("pageNo");
        if (StringUtil.isNotEmptyString(pageNo)) {
            page.setPageNo(Integer.parseInt(pageNo));
        }
        page.setTotalCount(0L);
        
        request.setAttribute("page", page);
        return "paymentList";
    }
}