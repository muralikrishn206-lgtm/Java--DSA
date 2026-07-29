interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class MultiFunctionMachine implements Printable, Scannable {
    @Override
    public void print() {
        System.out.println("Printing document...");
    }

    @Override
    public void scan() {
        System.out.println("Scanning document...");
    }
}

public class multiple {
    public static void main(String[] args) {
        MultiFunctionMachine mfm = new MultiFunctionMachine();
        mfm.print();
        mfm.scan();
    }
}
