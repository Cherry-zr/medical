package com.inspur.ssm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpServletRequest;
import com.inspur.ssm.pojo.RegisterOrder;
import com.inspur.ssm.service.RegisterService;
import com.inspur.ssm.service.DepartmentService;
import com.inspur.ssm.service.DoctorsService;
import com.inspur.ssm.util.Page;
import com.inspur.ssm.util.StringUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/register")
public class RegisterController {

    @Autowired
    private RegisterService registerService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private DoctorsService doctorsService;

    @RequestMapping("/queryOrderList")
    public String queryOrderList(HttpServletRequest request) {
        String memberid = request.getParameter("memberid");
        String status = request.getParameter("status");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(memberid)) {
            params.put("memberid", memberid);
        }
        if (StringUtil.isNotEmptyString(status)) {
            params.put("status", status);
        }

        Long totalCount = registerService.getCounts(params);
        Page page = new Page();
        String pageNo = request.getParameter("pageNo");
        if (StringUtil.isNotEmptyString(pageNo)) {
            page.setPageNo(Integer.parseInt(pageNo));
        }
        page.setTotalCount(totalCount);
        
        params.put("startIndex", page.getStartIndex());
        params.put("pageSize", page.getPageSize());
        
        List<RegisterOrder> orders = registerService.getOrderList(params);
        
        request.setAttribute("orderList", orders);
        request.setAttribute("page", page);
        return "registerList";
    }

    @RequestMapping("/toAdd")
    public String toAdd(HttpServletRequest request) {
        request.setAttribute("deptList", departmentService.getAllDept());
        return "registerAdd";
    }

    @RequestMapping("/add")
    public String add(HttpServletRequest request) {
        String memberid = request.getParameter("memberid");
        String departid = request.getParameter("departid");
        String docid = request.getParameter("docid");
        
        RegisterOrder order = new RegisterOrder();
        order.setRoid(java.util.UUID.randomUUID().toString().replace("-", "").substring(0, 16));
        order.setMemberid(memberid);
        order.setDepartid(departid);
        order.setDocid(docid);
        order.setRotime(new java.util.Date());
        order.setStatus("01");
        order.setOptime(new java.util.Date());
        
        try {
            registerService.insert(order);
            return "redirect:/register/queryOrderList";
        } catch (Exception e) {
            request.setAttribute("message", "挂号失败：" + e.getMessage());
            return "registerAdd";
        }
    }

    @RequestMapping("/getDoctorsByDept")
    public String getDoctorsByDept(HttpServletRequest request) {
        String departid = request.getParameter("departid");
        List<Map<String, Object>> doctors = doctorsService.getDoctorsByDept(departid);
        request.setAttribute("doctors", doctors);
        return "doctorSelect";
    }
}