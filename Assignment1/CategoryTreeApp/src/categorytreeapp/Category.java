/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package categorytreeapp;

/**
 *
 * @author root
 */
public class Category {
    private int id;
    private String name;
    private Integer parentId;

    
    public Category(int id, String name, Integer parentId) {
        this.id = id;
        this.name = name;
        this.parentId = parentId;
    }


    public int getId() 
    { 
        return id;
    }
    
    public String getName() 
    {
        return name;
    }
    
    public Integer getParentId()
    {
        return parentId;
    }
}