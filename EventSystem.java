import java.io.*;
import java.util.Scanner;
class Event {
    int id;
    String name, date, venue;
    int participants;
    boolean urgent;

    Event(int id, String name, String date, int participants, String venue, boolean urgent) {
        this.id=id;
        this.name = name;
        this.date = date;
        this.participants = participants;
        this.venue = venue;
        this.urgent = urgent;

    }

    public String toString() {
        return id + "," + name + "," + date + "," + participants + "," + venue + "," + urgent;
    }
}

class Node {
    Event data;
    Node next;

    Node(Event e) {
        data = e;
        next = null;
    }
}

class LinkedList {
    Node head;

    void insert(Event e) {
        Node newNode = new Node(e);
        if (head == null)
            head = newNode;
        else {
            Node temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newNode;
        }

    }

    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data.toString());
            temp = temp.next;
        }
    }

    int size() {
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    // Array of object
    Event[] toArray() {
        int n = size();
        Event[] a = new Event[n];
        Node temp = head;

        for (int i = 0; i < n; i++) {
            a[i] = new Event(
                    temp.data.id,
                    temp.data.name,
                    temp.data.date,
                    temp.data.participants,
                    temp.data.venue,
                    temp.data.urgent
            );
            temp = temp.next;
        }
        return a;
    }
}


class Stack {
    Event[] stack = new Event[100];
    int top = -1;

    void push(Event e) {
        stack[++top] = e;
    }

    Event pop() {
        if (top == -1) return null;
        return stack[top--];
    }
}


class Queue {
    Event[] arr = new Event[5];
    int front = 0, rear = -1, size = 0;

    void enqueue(Event e) {
        if (size == arr.length) {
            System.out.println("Queue Full -> Switch to Circular Queue");
            return;
        }
        arr[++rear] = e;
        size++;
    }

    Event dequeue() {
        if (size == 0) return null;
        Event e = arr[front++];
        size--;
        return e;
    }
}


class CircularQueue {
    Event[] arr = new Event[5];
    int front = 0, rear = 0, size = 0;

    void enqueue(Event e) {
        if (size == arr.length) {
            System.out.println("Circular Queue Full");
            return;
        }
        arr[rear] = e;
        rear = (rear + 1) % arr.length;
        size++;
    }

    Event dequeue() {
        if (size == 0) return null;
        Event e = arr[front];
        front = (front + 1) % arr.length;
        size--;
        return e;
    }
}

class PriorityQueue {
    Event[] heap = new Event[100];
    int size = 0;

    void insert(Event e) {
        heap[size] = e;
        int i = size++;
        while (i > 0 && heap[i].participants > heap[(i - 1) / 2].participants) {
            Event temp = heap[i];
            heap[i] = heap[(i - 1) / 2];
            heap[(i - 1) / 2] = temp;
            i = (i - 1) / 2;
        }
    }

    Event remove() {
        if (size == 0) return null;
        Event root = heap[0];
        heap[0] = heap[--size];

        int i = 0;
        while (2 * i + 1 < size) {
            int left = 2 * i + 1, right = 2 * i + 2;
            int largest = left;

            if (right < size && heap[right].participants > heap[left].participants)
                largest = right;

            if (heap[i].participants >= heap[largest].participants)
                break;

            Event temp = heap[i];
            heap[i] = heap[largest];
            heap[largest] = temp;

            i = largest;
        }
        return root;
    }
}


class HashTable {
    Event[] table = new Event[10];

    int hash(int key) {
        return key % 10;
    }

    void insert(Event e) {
        int index = hash(e.id);
        while (table[index] != null) {
            index = (index + 1) % 10;
        }
        table[index] = e;
    }

    void display() {
        for (int i = 0; i < 10; i++) {
            if (table[i] != null)
                System.out.println(i + " -> " + table[i].toString());
        }
    }
}



public class EventSystem {
    static LinkedList list = new LinkedList();
    static Stack undoStack = new Stack();
    static Queue queue = new Queue();
    static CircularQueue cqueue = new CircularQueue();
    static PriorityQueue pqueue = new PriorityQueue();
    static HashTable hash = new HashTable();

    static int autoId = 1;

    static void saveToFile() {
        try {
            FileWriter fw = new FileWriter("events.txt");
            Node temp = list.head;
            while (temp != null) {
                fw.write(temp.data.toString() + "\n");
                temp = temp.next;
            }
            fw.close();
        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }

    static void saveEventDetails(Event e, double price, int duration) {
        try {
            FileWriter fw = new FileWriter("event_details.txt", true);
            fw.write(e.id + "," + e.name + "," + price + "," + duration + "\n");
            fw.close();
        } catch (Exception ex) {
            System.out.println("Error writing event details");
        }
    }

    static void loadFromFile() {
        try {
            File file = new File("events.txt");

            if (!file.exists()) return;

            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(",");

                Event e = new Event(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Integer.parseInt(data[3]),
                        data[4],
                        Boolean.parseBoolean(data[5])
                );

                list.insert(e);
                autoId = Math.max(autoId, e.id + 1);
            }

            sc.close(); 
        } catch (Exception e) {
            System.out.println("Error loading file");
        }
    }

    static void linearSearch(String name) {
        Node temp = list.head;
        while (temp != null) {
            if (temp.data.name.equals(name)) {
                System.out.println("Found: " + temp.data);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Not Found");
    }

    static void binarySearch(int id) {
        Event[] arr = list.toArray();

        for (int i = 0; i < arr.length; i++)
            for (int j = 0; j < arr.length - i - 1; j++)
                if (arr[j].id > arr[j + 1].id) {
                    Event t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;
                }

        int l = 0, r = arr.length - 1;
        while (l <= r) {
            int mid = (l + r) / 2;
            if (arr[mid].id == id) {
                System.out.println("Found: " + arr[mid]);
                return;
            } else if (arr[mid].id < id) l = mid + 1;
            else r = mid - 1;
        }
        System.out.println("Not Found");
    }

    // ================= MAIN =================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        loadFromFile();

        while (true) {
            System.out.println("========== WELCOME TO KLH Event Management==========");
            System.out.println("================ Choose a Service =================");
            System.out.println("‖ ----------------------------------------------- ‖");
            System.out.println("‖ |   Option  |                 Service         | ‖");
            System.out.println("‖ |-----------|---------------------------------| ‖");
            System.out.println("‖ |     1     |              Add Record         | ‖");
            System.out.println("‖ |     2     |                 Display         | ‖");
            System.out.println("‖ |     3     |                Search           | ‖");
            System.out.println("‖ |     4     |                Sort             | ‖");
            System.out.println("‖ |     5     |                Process          | ‖");
            System.out.println("‖ |     6     |                 undo            | ‖");
            System.out.println("‖ |     7     |                 Hash            | ‖");
            System.out.println("‖ |     8     |               Priority          | ‖");
            System.out.println("‖ |     9     |                 Save            | ‖");
            System.out.println("‖ |     10    |                 Exit            | ‖");
            System.out.println("‖ ----------------------------------------------- ‖");
            System.out.println("===================================================");
            System.out.println("Enter Your Service");
            int ch;
            try {
                ch = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid choice!");
                sc.nextLine();
                continue;
            }

            switch (ch) {
                case 1:
                    try {
                        System.out.println("Enter Event Name:");
                        String name = sc.next();

                        System.out.println("Enter Event Date (dd-mm-yyyy):");
                        String date = sc.next();

                        System.out.println("Enter Number of Participants:");
                        int part = sc.nextInt();

                        System.out.println("Enter Venue:");
                        String venue = sc.next();

                        System.out.println("Is it Urgent? (true/false):");
                        boolean urgent = sc.nextBoolean();

                        System.out.println("Enter Price:");
                        double price = sc.nextDouble();

                        System.out.println("Enter Duration (in hours):");
                        int duration = sc.nextInt();

                        int id = autoId++;  

                        Event e = new Event(id, name, date, part, venue, urgent);

                        list.insert(e);
                        undoStack.push(e);
                        queue.enqueue(e);
                        if (urgent) pqueue.insert(e);

                        saveEventDetails(e, price, duration);

                        System.out.println("Event Added Successfully with ID: " + e.id);

                    } catch (Exception ex) {
                        System.out.println("Invalid Input!");
                        sc.nextLine();
                    }
                    break;

                case 2:
                    list.display();
                    break;

                case 3:
                    System.out.println("1.ID 2.Name");
                    int op = sc.nextInt();
                    if (op == 1) binarySearch(sc.nextInt());
                    else linearSearch(sc.next());
                    break;

                case 4:
                    System.out.println("Sorted by Bubble");
                    binarySearch(-1);
                    break;

                case 5:
                    Event processed;
                    if (pqueue.size > 0) {
                        processed = pqueue.remove();
                    } else {
                        processed = queue.dequeue();
                    }

                    if (processed != null) {
                        System.out.println("Processed: " + processed);
                        hash.insert(processed);
                    }
                    break;

                case 6:
                    Event undone = undoStack.pop();
                    if (undone != null)
                        System.out.println("Undo: " + undone);
                    break;

                case 7:
                    hash.display();
                    break;

                case 8:
                    Event pe = pqueue.remove();
                    if (pe != null)
                        System.out.println("Priority processed: " + pe);
                    break;

                case 9:
                    saveToFile();
                    System.out.println("Saved!");
                    break;

                case 10:
                    return;
            }
            sc.close();
        }
        
    }
  
}