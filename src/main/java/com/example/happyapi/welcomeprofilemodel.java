package com.example.happyapi;

public class welcomeprofilemodel {
    private int sno;
    private String firstname;
    String Lastname;
    int contactnumber;
    float myfloatnumber;
    public int getSno(){
            return sno;
    }
    public void setSno(int sno) {
        this.sno = sno;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return Lastname;
    }

    public void setLastname(String lastname) {
        Lastname = lastname;
    }

    public int getContactnumber() {
        return contactnumber;
    }

    public void setContactnumber(int contactnumber) {
        this.contactnumber = contactnumber;
    }

    public float getMyfloatnumber() {
        return myfloatnumber;
    }

    public void setMyfloatnumber(float myfloatnumber) {
        this.myfloatnumber = myfloatnumber;
    }
}
