/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package q1;

/**
 *
 * @author root
 */
public class Q2_person {
    
    private String name, homeAddr, homePhone, bizAddr, bizPhone, fax, cell, pager;

    public Q2_person(String name, String homeAddr, String homePhone, String bizAddr, 
                  String bizPhone, String fax, String cell, String pager) {
        this.name = name;
        this.homeAddr = homeAddr;
        this.homePhone = homePhone;
        this.bizAddr = bizAddr;
        this.bizPhone = bizPhone;
        this.fax = fax;
        this.cell = cell;
        this.pager = pager;
    }

    
    public String getName() { return name; }
    
    public String getCell() { return cell; }

    @Override
    public String toString() {
        return name + " [" + cell + "]";
    }
    
}
