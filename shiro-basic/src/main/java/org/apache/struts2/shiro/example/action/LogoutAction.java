package org.apache.struts2.shiro.example.action;

import java.io.Serial;

public class LogoutAction extends ShiroBaseAction
{
    @Serial
    private static final long serialVersionUID = 1L;

    @Override
    public String execute()
    {
        if (isAuthenticated())
        {
            getShiroUser().logout(); // isAuthenticated = true -> getShiroUser() != null
        }
        
        return SUCCESS;
    }
    
}
