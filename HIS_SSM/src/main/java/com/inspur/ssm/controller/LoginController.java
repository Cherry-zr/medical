package com.inspur.ssm.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import com.inspur.ssm.pojo.Userssm;
import com.inspur.ssm.service.LoginService;

@Controller
public class LoginController {

    @Autowired
    private LoginService loginService;

    @RequestMapping("/")
    public String index() {
        return "login";
    }

    @RequestMapping("/login")
    public String login(HttpServletRequest request, Userssm userssm) {
        try {
            Userssm user = loginService.finduser(userssm);
            if (user != null) {
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                return "index";
            } else {
                request.setAttribute("message", "用户名或密码错误");
                return "login";
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("message", e.getMessage());
            return "login";
        }
    }

    @RequestMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "login";
    }

    @RequestMapping("/userpwdupdate")
    public String toUpdatePwd() {
        return "userpwdupdate";
    }

    @RequestMapping("/updatePwd")
    public String updatePwd(HttpServletRequest request, HttpSession session) {
        String password1 = request.getParameter("password1");
        String password2 = request.getParameter("password2");
        String password3 = request.getParameter("password3");

        if (password1 == null || "".equals(password1) || 
            password2 == null || "".equals(password2) || 
            password3 == null || "".equals(password3)) {
            request.setAttribute("message", "请输入原始密码、新密码和确认密码信息！");
            return "userpwdupdate";
        }

        if (!password2.equals(password3)) {
            request.setAttribute("message", "请输入相同的新密码和确认密码！");
            return "userpwdupdate";
        }

        Userssm user = (Userssm) session.getAttribute("user");
        if (user != null) {
            if (!password1.equals(user.getPassword())) {
                request.setAttribute("message", "原始密码不正确！");
                return "userpwdupdate";
            }
            user.setPassword(password2);
            try {
                loginService.updateByPrimaryKey(user);
                session.invalidate();
                return "login";
            } catch (Exception e) {
                request.setAttribute("message", "密码修改失败：" + e.getMessage());
                return "userpwdupdate";
            }
        }
        return "login";
    }
}
