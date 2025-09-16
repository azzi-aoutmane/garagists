package org.jobintech.database.entities;

 abstract public class BaseUser {

    private  String firstName ;
    private  String lastName ;
    private  String email ;
    private String userName ;
    private  String telephon ;

     public void setUserName(String userName) {
         this.userName = userName;
     }

     public void setTelephon(String telephon) {
         this.telephon = telephon;
     }

     public String getUserName() {
         return userName;
     }

     public String getTelephon() {
         return telephon;
     }

     public void setFirstName(String firstName) {
         this.firstName = firstName;
     }

     public void setLastName(String lastName) {
         this.lastName = lastName;
     }

     public void setEmail(String email) {
         this.email = email;
     }

     public void setPassword(String password) {
         this.password = password;
     }

     public String getPassword() {
         return password;
     }

     public String getEmail() {
         return email;
     }

     public String getLastName() {
         return lastName;
     }

     public String getFirstName() {
         return firstName;
     }

     private  String password ;
 }
