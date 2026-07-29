class node {
    int data;
    node next;

    public node(int data, node next) {
        this.data = data;
        this.next = next;
    }
}

class linkedlist {
    node head;

    void addfirst(int data) {
        node newnode = new node(data, head);
        head = newnode;
    }

    void addlast(int data) {
        node newnode = new node(data, null);
        if (head == null) {
            head = newnode;
            return;
        }
        node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newnode;
    }

    void adddatposition(int index, int data) {
        if (index <= 0 || head == null) {
            addfirst(data);
            return;
        }
        node current = head;
        for (int i = 1; i < index && current.next != null; i++) {
            current = current.next;
        }
        node newnode = new node(data, current.next);
        current.next = newnode;
    }

    void deletefirst() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        head = head.next;
    }

    void deletelast() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
    }

    void deleteatindex(int index) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (index <= 0) {
            deletefirst();
            return;
        }
        node current = head;
        for (int i = 1; i < index && current.next != null; i++) {
            current = current.next;
        }
        if (current.next == null) {
            System.out.println("Index out of bounds");
            return;
        }
        current.next = current.next.next;
    }

    void printAll() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        linkedlist list = new linkedlist();

        list.addfirst(10);
        list.addfirst(5);
        list.addlast(20);
        list.adddatposition(1, 15);
        System.out.print("After adds: ");
        list.printAll();

        list.deletefirst();
        System.out.print("After deletefirst: ");
        list.printAll();

        list.deletelast();
        System.out.print("After deletelast: ");
        list.printAll();

        list.deleteatindex(1);
        System.out.print("After deleteatindex(1): ");
        list.printAll();
    }
}
