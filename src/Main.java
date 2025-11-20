public class Main {
    public static void main(String[] args) {
        Employee rahul=new Employee("Rahul","11/11/2000","01/01/2024");
        System.out.println(rahul);
        System.out.println("has to pay " + rahul.collectPay());
        System.out.println("age of rahul " + rahul.getAge());
        SalariedEmployee ram=new SalariedEmployee("ram","01/01/1999","12/12/2024",40000);
        System.out.println(ram);
        ram.isRetired();
        System.out.println("has to pay " + ram.collectPay());


        HourlyEmployee shyam=new HourlyEmployee("shyam","01/01/1999","23/12/2023",12);
        System.out.println(shyam);
        System.out.println("has to pay " + shyam.collectPay());
        System.out.println("age of shyam " + shyam.getDoublePay());

    }
}
