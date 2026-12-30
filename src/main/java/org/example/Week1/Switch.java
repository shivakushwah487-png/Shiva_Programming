package org.example.Week1;

class Switch {
    public static void main(String[] args)
    {
        int num = 100;
        switch (num) {
        case 10:
            System.out.println("It is 5");
            break;
        case 20:
            System.out.println("It is 10");
            break;
        case 45:
            System.out.println("It is 15");
            break;
        case 80:
            System.out.println("It is 20");
            break;
        case 100:
            System.out.println("It is 100");
            break;
        default:
            System.out.println("Not present");
        }
    }
}