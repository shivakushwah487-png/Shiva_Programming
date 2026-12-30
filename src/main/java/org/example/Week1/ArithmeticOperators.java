package org.example.Week1;

class array {
    public static void main(String[] args) {
        String[] shiva = new String[6];
        shiva[0] = "vishal";
        shiva[1] = "shalash";
        shiva[2] = "shalu";
        shiva[3] = "vinay";
        shiva[4] = "vishal";
        shiva[5] = "vikash";
        System.out.println(shiva[0] + " " + shiva[1]);
        for (int i = 0; i < shiva.length; i++) {
            System.out.println(shiva[i]);
        }
    }
}