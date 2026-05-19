package com.inspur.ssm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpServletRequest;
import com.inspur.ssm.pojo.Doctors;
import com.inspur.ssm.service.DoctorsService;
import com.inspur.ssm.service.DepartmentService;
import com.inspur.ssm.service.ParamsService;
import com.inspur.ssm.util.Page;
import com.inspur.ssm.util.StringUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    private DoctorsService doctorsService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private ParamsService paramsService;

    @RequestMapping("/queryDoctorList")
    public String queryDoctorList(HttpServletRequest request) {
        String docid = request.getParameter("docid");
        String name = request.getParameter("name");
        String realname = request.getParameter("realname");
        String departid = request.getParameter("departid");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(docid)) {
            params.put("docid", docid);
        }
        if (StringUtil.isNotEmptyString(name)) {
            params.put("name", name);
        }
        if (StringUtil.isNotEmptyString(realname)) {
            params.put("realname", realname);
        }
        if (StringUtil.isNotEmptyString(departid)) {
            params.put("departid", departid);
        }

        Long totalCount = doctorsService.getCounts(params);
        Page page = new Page();
        String pageNo = request.getParameter("pageNo");
        if (StringUtil.isNotEmptyString(pageNo)) {
            page.setPageNo(Integer.parseInt(pageNo));
        }
        page.setTotalCount(totalCount);
        
        params.put("startIndex", page.getStartIndex());
        params.put("pageSize", page.getPageSize());
        
        List<Doctors> doctorList = doctorsService.getDoctorList(params);
        
        request.setAttribute("doctorList", doctorList);
        request.setAttribute("deptList", departmentService.getAllDept());
        request.setAttribute("page", page);
        return "doctorList";
    }

    @RequestMapping("/toUpdate")
    public String toUpdate(HttpServletRequest request) {
        String id = request.getParameter("id");
        Doctors doctor = doctorsService.selectByPrimaryKey(id);
        request.setAttribute("doctor", doctor);
        request.setAttribute("deptList", departmentService.getAllDept());
        request.setAttribute("sexList", paramsService.getCode("sex", true, "asc"));
        request.setAttribute("positionalList", paramsService.getCode("positional_titles", true, "asc"));
        return "doctorUpdate";
    }

    @RequestMapping("/update")
    public String update(HttpServletRequest request, Doctors doctor) {
        Doctors oldDoctor = doctorsService.selectByPrimaryKey(doctor.getDocid());
        if (oldDoctor == null) {
            request.setAttribute("message", "医生不存在");
            request.setAttribute("doctor", doctor);
            request.setAttribute("deptList", departmentService.getAllDept());
            request.setAttribute("sexList", paramsService.getCode("sex", true, "asc"));
            request.setAttribute("positionalList", paramsService.getCode("positional_titles", true, "asc"));
            return "doctorUpdate";
        }
        oldDoctor.setName(doctor.getName());
        oldDoctor.setPassword(doctor.getPassword());
        oldDoctor.setRole(doctor.getRole());
        oldDoctor.setRealname(doctor.getRealname());
        oldDoctor.setDepartid(doctor.getDepartid());
        oldDoctor.setPositional(doctor.getPositional());
        oldDoctor.setSex(doctor.getSex());
        oldDoctor.setAge(doctor.getAge());
        oldDoctor.setTel(doctor.getTel());
        doctorsService.updateByPrimaryKey(oldDoctor);
        return "redirect:/doctor/queryDoctorList";
    }
}
