package com.example.loose;


public class AppMain {
    public static void main(String[] args) {
        NotificationService emailService=new EmailNotificationService();
        NotificationService smsService= new SMSNotificationService();

        UserService userService=new UserService(smsService);
        UserService userService1=new UserService(emailService);

        userService1.notifyUser("order Processed!");
        userService.notifyUser("order Processed!");

        /*
        Constructor Injection-Dependency is provided via constructor
        Setter Injection-Dependency is provided via setter method
        Field Injection-Dependency is assigned directly to a field
        */

    }
}
