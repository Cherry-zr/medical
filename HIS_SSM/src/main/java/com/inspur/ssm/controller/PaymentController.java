package com.inspur.ssm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpServletRequest;
import com.inspur.ssm.pojo.PaymentDetails;
import com.inspur.ssm.mapper.PaymentDetailsMapper;
import com.inspur.ssm.util.Page;
import com.inspur.ssm.util.StringUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentDetailsMapper paymentDetailsMapper;

    @RequestMapping("/queryPaymentList")
    public String queryPaymentList(HttpServletRequest request) {
        String memberid = request.getParameter("memberid");
        String userid = request.getParameter("userid");
        String rechargemethod = request.getParameter("rechargemethod");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(memberid)) {
            params.put("memberid", memberid);
        }
        if (StringUtil.isNotEmptyString(userid)) {
            params.put("userid", userid);
        }
        if (StringUtil.isNotEmptyString(rechargemethod)) {
            params.put("rechargemethod", rechargemethod);
        }

        Long totalCount = paymentDetailsMapper.getCounts(params);
        Page page = new Page();
        String pageNo = request.getParameter("pageNo");
        if (StringUtil.isNotEmptyString(pageNo)) {
            page.setPageNo(Integer.parseInt(pageNo));
        }
        page.setTotalCount(totalCount);

        params.put("startIndex", page.getStartIndex());
        params.put("pageSize", page.getPageSize());
        List<PaymentDetails> paymentList = paymentDetailsMapper.getPaymentList(params);
        
        request.setAttribute("paymentList", paymentList);
        request.setAttribute("page", page);
        return "paymentList";
    }
}
