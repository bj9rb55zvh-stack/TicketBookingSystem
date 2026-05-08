/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ticketbookingsystem;

public class Admin extends Person {
    private String adminId;

    public Admin(String adminId, String name) {
        super(name);
        this.adminId = adminId;
    }

    public String getAdminId() {
        return adminId;
    }
}