/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practice;

/**
 *
 * @author muthi
 */
import java.util.Scanner;
public class Practice {
//code that will user for their name
    public static void main(String[] args) {
        Scanner Input = new Scanner(System.in);
        String name;
        System.out.println("What is your name? ");
        name = Input.next();
        System.out.println("Your name is " + name );
    }
}
