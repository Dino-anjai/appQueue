package appqueue;

import java.util.Scanner;

class Order {

    String nama;
    String item;
    int harga;
    int jumlah;

    Order(String n, String i, int h, int j) {
        nama = n;
        item = i;
        harga = h;
        jumlah = j;
    }

    String getNama() {
        return nama;
    }

    String getItem() {
        return item;
    }

    int getHarga() {
        return harga;
    }

    int getJumlah() {
        return jumlah;
    }
}

class Node {

    Order order;
    Node next;

    Node() {
    }
}

class Queue {

    Node front, rear;
    int count, total;

    Queue() {
    }

    void enqueue(Node OrderNode) {
        if (rear == null) {
            front = rear = OrderNode;
        } else {
            rear.next = OrderNode;
            rear = OrderNode;
        }
        total = total + (OrderNode.order.harga * OrderNode.order.jumlah);
    }

    void dequeue() {
        Node t = front;
        if (t == null) {    //queue kosong ges
            System.out.println("TIDAK ADA BARANG");
        } else if (t.next == null) {     //queue hanya berisi satu item
            front = rear = null;
        } else {
            front = front.next;
            t.next = null;
        }
        if (t == null) {
            System.out.println("BARANG KOSONGG");
        } else {
            System.out.println(t.order.item + " out...");
        }
    }

    void view() {
        Node n = front;
        if (n == null) {
            System.out.println("TIDAK ADA BARANG");
        } else {
            System.out.println("------- Order QUEUE -------");
            for (Node t = front; t != null; t = t.next) {
                System.out.println(" NAMA PEMBELI : " + "[" + t.order.nama + "]");
                System.out.println("[" + t.order.item + "," + t.order.jumlah + "," + t.order.harga * t.order.jumlah + "]");
            }
            System.out.println("---------------------------");
        }
    }
}

public class AppQueue {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue queue = new Queue();
        int choice = 0;
        do {
            System.out.println("-------- App Order --------");
            System.out.println("1. Order\n2. Process\n3. View");
            System.out.println("4. Exit");
            System.out.println("---------------------------");
            System.out.print("Choice = ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Masukkan Nama Pembeli :");
                    String pembeli = sc.next();
                    int orderlagi=0;
                    do {
                    //loop order start here
                    System.out.println("List Barang :");
                    System.out.println("1. Beras\n2. Gula");
                    System.out.println("3. Garam\n4. Minyak");
                    System.out.print("Pilih : ");
                    int barang = sc.nextInt();
                    String item = null;
                    if (barang == 1) {
                        item = "Beras";
                    } else if (barang == 2) {
                        item = "Gula";
                    } else if (barang == 3) {
                        item = "Garam";
                    } else if (barang == 4) {
                        item = "Minyak";
                    }
                    System.out.print("Harga : ");
                    int harga = sc.nextInt();
                    System.out.print("Stock : ");
                    int stock = sc.nextInt();
                    Order ord = new Order(pembeli, item, harga, stock);
                    Node node = new Node();
                    node.order = ord;
                    queue.enqueue(node);
                    System.out.print("Apakah kamu ingin melanjutkan pembelian (1. Yes 2. No) : ");
                    orderlagi = sc.nextInt();
                } while (orderlagi==1);
                    System.out.println("Order Selesai...");
                    //input : Buy 1. Yes 2. No
                    //end loop
                    break;
                case 2:
                    queue.dequeue();
                    break;
                case 3:
                    queue.view();
                    break;
                case 4:
                    System.out.println("THANK YOU.....");
                    break;
            }
        } while (choice != 4);
    }

}
