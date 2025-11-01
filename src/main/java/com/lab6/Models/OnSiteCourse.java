package com.lab6.Models;

public class OnSiteCourse extends Course {
    public int room;
    public int maxquota;

    public OnSiteCourse(String Title, int duration, int room, int maxquota) {
        super(Title, duration);
        this.room = room;
        this.maxquota = maxquota;

    }
    //
    @Override
    public void showInformation() {
        super.showInformation();
        System.out.println( room+ room);
        System.out.println(maxquota+ maxquota);
    }

}




