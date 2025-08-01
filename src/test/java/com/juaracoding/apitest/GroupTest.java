package com.juaracoding.apitest;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.juaracoding.apitest.models.Group;
import com.juaracoding.apitest.services.GroupService;

public class GroupTest {
    @Test()
    public void tc0001() throws InterruptedException {
        Thread.sleep(2000);
        GroupService service = new GroupService();
        Group groupTest1 = service.all("Token cacfc0d749cea7f1b872284fed7c6480caa4e893");
        Assert.assertEquals(groupTest1.getStatusCode(), 200);
    }

    @Test()
    public void tc0002() throws InterruptedException {
        Thread.sleep(2000);
        GroupService service = new GroupService();
        Group groupTest1 = service.all("");
        Assert.assertEquals(groupTest1.getStatusCode(), 401);
    }

    @Test()
    public void tc0003() throws InterruptedException {
        Thread.sleep(2000);
        GroupService service = new GroupService();
        Group group = service.get("cacfc0d749cea7f1b872284fed7c6480caa4e893", 2);

        
        Assert.assertEquals(group.getStatusCode(), 401);

    }

}
