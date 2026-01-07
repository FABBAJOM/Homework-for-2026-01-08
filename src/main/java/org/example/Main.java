package org.example;

import java.util.Arrays;

public class Main {
    public static String[] studentsSort(String[] students)  {
        boolean swap = false;
        String temp;
        for (int i=0; i<students.length-1; i++) {
            for(int p=0; p< students.length-i-1; p++) {
                if(students[p].compareTo(students[p + 1]) > 0){
                    temp = students[p];
                    students[p] = students[p+1];
                    students[p+1] = temp;
                    swap = true;
                }
            }
            if(!swap){
                break;
            }
        }
        return students;
    }


    public static void main(String[] args) {
        System.out.println(Arrays.toString(studentsSort(new String[] {"Ieva", "Karolina", "Monika", "Tadas", "Jonas", "Migle", "Alanija"})));
    }
}