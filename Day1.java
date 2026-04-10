import java.util.*;

class dynamicArray {
    private int arr[];
    private int size;
    private int capacity;
    final int initalCap = 16;

    dynamicArray() {
        size = 0;
        arr = new int[initalCap];
        capacity = initalCap;
    }
    public void add(int val){
        if(size==capacity){
            
        }
        arr[size++]=val;
    }
}

class Day1 {
    public static void main(String[] args) {
        int val, pos;
        dynamicArray list = new dynamicArray();
        Scanner scan = new Scanner(System.in);
        while (true) {
            System.out.println("\n ---------- List menu ---------- \n");
            System.out.println("1.Insert at end\n");
            System.out.println("2.Display the list\n");
            System.out.println("3.insert at specified position\n");
            System.out.println("4.delete the specfied position\n");
            System.out.println("5.exit\n");
            System.out.println("\n--------------------\n");
            System.out.println("enter your choise");
            int choice = scan.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("enter the data");
                    val = scan.nextInt();
                    list.add(val);
                    break;
                case 2:
                    list.display();
                    break;
                case 3:
                    System.out.println("enter your position");
                    pos = scan.nextInt();
                    if (pos < 0) {
                        System.out.println("invalid position");
                        break;
                    }
                    System.out.println("enter position");
                    val = scan.nextInt();
                    list.insertAtPos(pos, val);
                    break;
                case 4:
                    System.out.println("enter your position");
                    pos = scan.nextInt();
                    if (pos < 0) {
                        System.out.println("invalid position");
                        break;
                    }
                    list.deleteAtPos(pos);
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("invalid choise");

            }

        }
    }
}