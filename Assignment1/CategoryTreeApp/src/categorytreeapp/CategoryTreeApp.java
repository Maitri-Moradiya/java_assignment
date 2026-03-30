/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package categorytreeapp;

/**
 *
 * @author root
 */
import java.util.*;

public class CategoryTreeApp {

    public static void main(String[] args) {
        // Step 1: Initialize the list using the Category class
        List<Category> data = new ArrayList<>();
        data.add(new Category(1, "Clothing", null));
        data.add(new Category(2, "Male Clothing", 1));
        data.add(new Category(3, "Female Clothing", 1));
        data.add(new Category(4, "Shirts", 2));
        data.add(new Category(5, "Dress Material", 3));
        data.add(new Category(6, "Trousers", 2));
        data.add(new Category(7, "Gowns", 3));
        data.add(new Category(8, "Silk Dress Material", 5));
        data.add(new Category(9, "T-Shirts", 4));
        data.add(new Category(10, "Full-Arm Shirts", 4));
        data.add(new Category(11, "Patiala-Dress", 5));

        // Step 2: Map ParentID to a List of Children
        Map<Integer, List<Category>> hierarchyMap = new HashMap<>();
        for (Category cat : data) {
            hierarchyMap.computeIfAbsent(cat.getParentId(), k -> new ArrayList<>()).add(cat);
        }

        // Step 3: Print
        System.out.println("--- CATEGORY HIERARCHY ---");
        printTree(null, 0, hierarchyMap);
    }

    private static void printTree(Integer parentId, int level, Map<Integer, List<Category>> map) {
        List<Category> children = map.get(parentId);
        if (children == null) return;

        for (Category child : children) {
            String indent = "    ".repeat(level);
            System.out.println(indent + (level > 0 ? "|-- " : "") + child.getName());
            
            // Recursive call
            printTree(child.getId(), level + 1, map);
        }
    }
}
