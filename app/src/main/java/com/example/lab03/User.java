package com.example.lab03;

public class User {
    //Attibute
    private String Username;
    private String email;
    private String role;
    private int age;
    private String dateLogin;

    //getter
    public String getUsername() {
        return Username;
    }
    public String getEmail() {
        return email;
    }
    public String getRole() {
        return role;
    }
    public int getAge() {
        return age;
    }
    public String getDateLogin() {
        return dateLogin;
    }

    //setter
    public void setUsername(String Username) {
        this.Username = Username;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setRole(String role) {
        this.role = role;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setDateLogin(String dateLogin) {
        this.dateLogin = dateLogin;
    }



    //Method
    public void login(){
        System.out.println(Username + " logged in.");
    }
    public void logout(){
        System.out.println(Username + " logged out.");
    }
    public void updateProfile(){
        System.out.println("Profile updated for " + Username);
    }
    public void write(){
        System.out.println(Username + " is writing a note.");
    }
    public void changePassword(){
        System.out.println("Password changed for " + Username);
    }
    public void resetPassword(){
        System.out.println("Password reset for " + Username);
    }
}