class Mainj {
    static int i;

    public void display() {
        i += 1;
        System.out.println(i);
    }

    public static void main(String args[]) {
        Mainj o1 = new Mainj();
        Mainj o2 = new Mainj();

        o1.display();
        o2.display();
    }
}