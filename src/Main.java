public class Main {
    public static void main(String[] args) {
        //Task 1
        System.out.println("Task 1");
        for(int i = 1; i <= 10; i++){
            System.out.println(i);
        }
        //Task 2
        System.out.println("Task 2");
        for(int i = 10; i > 0; i--) {
            System.out.println(i);
        }
        //Task 3
        System.out.println("Task 3");
        for(int i = 0; i < 17; i++) {
        if (i%2==0 && i>=2) {
            System.out.println(i);
        }
        }
        //Task 4
        System.out.println("Task 4");
        for(int i = 10; i >= -10; i--) {
            System.out.println(i);
        }
        //Task 5
        System.out.println("Task 5");
        for (int i = 1904; i < 2096; i = i + 4){
            System.out.println(i+ " год является високосным.");
        }
        //Task 6
        System.out.println("Task 6");
        for(int i = 0; i < 99; i++) {
            if (i%7 == 0 && i > 0) {
            System.out.println(i);
            }
        }
        //Task 7
        System.out.println("Task 7");
        int number=1;
        for(int i = 0; i <= 512; i=number) {
            System.out.println(number);
            number = number * 2;
        }
        //Task 8
        System.out.println("Task 8");
        int contribution=29000;
        for(int i = 0; i < 12; i++){
            int amountSavings=contribution+(contribution*i);
            int month=i+1;
            System.out.println("Месяц "+month+", сумма накоплений равна"+amountSavings+" рублей.");
        }
        //Task 9
        System.out.println("Task 9");
        int contribution1=29000;
        for(int i = 0; i < 12; i++){
            double amountSavings1=contribution1+(contribution1*i)+(contribution1*i*0.01);
            int month=i+1;
            System.out.println("Месяц "+month+", сумма накоплений равна"+amountSavings1+" рублей.");
        }
        //Task 10
        System.out.println("Task 10");
        int two=2;
        for(int i = 0; i < 10; i++){
            int multiplicationTable=two*(i+1);
            System.out.println(multiplicationTable);
        }
    }
}