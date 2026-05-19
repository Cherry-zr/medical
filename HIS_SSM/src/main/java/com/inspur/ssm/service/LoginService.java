package com.inspur.ssm.service;

import com.inspur.ssm.pojo.Userssm;

public interface LoginService {
    Userssm finduser(Userssm userssm) throws Exception;
    void updateByPrimaryKey(Userssm user) throws Exception;
}