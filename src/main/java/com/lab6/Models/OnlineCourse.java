package com.lab6.Models;

public class OnlineCourse extends Course {
    public String platform;

    public OnlineCourse(String Title, int duration, String platform) {
        super(Title, duration);
        this.platform = platform;

    }

    @Override
    public void showInformation() {
        super.showInformation();
        System.out.println("Platform: " + platform);
    }
}
