package com.example.bharat_ecab_user.Model;

public class Model_Ride_Near_You {

    String text,text1,text2,text3;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getText1() {
        return text1;
    }

    public void setText1(String text1) {
        this.text1 = text1;
    }

    public String getText2() {
        return text2;
    }

    public void setText2(String text2) {
        this.text2 = text2;
    }

    public String getText3() {
        return text3;
    }

    public void setText3(String text3) {
        this.text3 = text3;
    }

    public Model_Ride_Near_You(String text, String text1, String text2, String text3) {
        this.text = text;
        this.text1 = text1;
        this.text2 = text2;
        this.text3 = text3;
    }
}
