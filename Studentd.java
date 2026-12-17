class Studentd {

    int rollNo;
    static String college = "HICET";

    public static void main(String[] args) {

        Studentd s1 = new Studentd();
        Studentd s2 = new Studentd();

        s1.rollNo = 101;
        s2.rollNo = 102;

        System.out.println(s1.rollNo);
        System.out.println(s2.rollNo);

        System.out.println(Studentd.college);
    }
}