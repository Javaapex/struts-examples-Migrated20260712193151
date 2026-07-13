package org.apache.struts2.shiro.example.action;

import org.apache.shiro.subject.Subject;
import org.apache.struts2.ActionSupport;

import java.io.Serial;

public class ShiroBaseAction extends ActionSupport
{
    @Serial
    private static final long serialVersionUID = 1L;

    private transient Subject shiroUser;

    public boolean isAuthenticated()
    {
        return shiroUser != null && shiroUser.isAuthenticated();
    }

    public Subject getShiroUser()
    {
        return shiroUser;
    }

    public void setShiroUser(Subject shiroUser)
    {
        this.shiroUser = shiroUser;
    }
}
