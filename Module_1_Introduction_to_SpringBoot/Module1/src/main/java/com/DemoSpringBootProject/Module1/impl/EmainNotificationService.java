package com.DemoSpringBootProject.Module1.impl;

import com.DemoSpringBootProject.Module1.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("EmailNotif")
public class EmainNotificationService implements NotificationService {


    @Override
    public void send(String message) {
        System.out.println("Email sending... " + message);
    }
}
