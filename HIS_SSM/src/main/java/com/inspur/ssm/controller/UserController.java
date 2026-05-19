package com.inspur.ssm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import javax.servlet.http.HttpServletRequest;
import com.inspur.ssm.pojo.Userssm;
import com.inspur.ssm.service.UserService;
import com.inspur.ssm.service.ParamsService;
import com.inspur.ssm.util.Page;
import com.inspur.ssm.util.StringUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private ParamsService paramsService;

    @RequestMapping("/queryUserList")
    public String findUserList(HttpServletRequest request, @ModelAttribute("userssm") Userssm userssm) {
        List<Map<String, Object>> roleList = paramsService.getCode("system_role", true, "asc");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(userssm.getId())) {
            params.put("id", userssm.getId());
        }
        if (StringUtil.isNotEmptyString(userssm.getUsername())) {
            params.put("username", userssm.getUsername());
        }
        if (StringUtil.isNotEmptyString(userssm.getRole())) {
            params.put("role", userssm.getRole());
        }

        Long totalCount = userService.getCounts(params);
        Page page = new Page();
        String pageNo = request.getParameter("pageNo");
        if (StringUtil.isNotEmptyString(pageNo)) {
            page.setPageNo(Integer.parseInt(pageNo));
        }
        page.setTotalCount(totalCount);
        
        params.put("startIndex", page.getStartIndex());
        params.put("pageSize", page.getPageSize());
        
        List<Userssm> users = userService.getUserList(params);
        
        request.setAttribute("userList", users);
        request.setAttribute("roleList", roleList);
        request.setAttribute("page", page);
        return "adminList";
    }

    @RequestMapping("/toAdd")
    public String toAdd(HttpServletRequest request) {
        List<Map<String, Object>> roleList = paramsService.getCode("system_role", true, "asc");
        request.setAttribute("roleList", roleList);
        return "adminAdd";
    }

    @RequestMapping("/add")
    public String add(HttpServletRequest request, Userssm userssm) {
        try {
            userssm.setId(java.util.UUID.randomUUID().toString().replace("-", "").substring(0, 16));
            userssm.setCreatedate(new java.util.Date());
            userService.insert(userssm);
            return "redirect:/user/queryUserList";
        } catch (Exception e) {
            request.setAttribute("message", "添加失败：" + e.getMessage());
            return "adminAdd";
        }
    }

    @RequestMapping("/toUpdate")
    public String toUpdate(HttpServletRequest request) {
        String id = request.getParameter("id");
        Userssm user = userService.selectByPrimaryKey(id);
        List<Map<String, Object>> roleList = paramsService.getCode("system_role", true, "asc");
        request.setAttribute("user", user);
        request.setAttribute("roleList", roleList);
        return "adminUpdate";
    }

    @RequestMapping("/update")
    public String update(HttpServletRequest request, Userssm userssm) {
        try {
            userService.updateByPrimaryKey(userssm);
            return "redirect:/user/queryUserList";
        } catch (Exception e) {
            request.setAttribute("message", "修改失败：" + e.getMessage());
            return "adminUpdate";
        }
    }

    @RequestMapping("/delete")
    public String delete(HttpServletRequest request) {
        String id = request.getParameter("id");
        try {
            userService.deleteByPrimaryKey(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/user/queryUserList";
    }
}