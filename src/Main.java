import java.util.Scanner;

class Lab2{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        // Problem 3
//            double w = 4.5, h = 7.9;
//            double area = w*h;
//            double per = 2*(w+h);
//            System.out.printf("%.2f \n", area);
//            System.out.println(per);

        // problem 4

//            float r, l;
//            float pi = 3.14f;
//            System.out.printf("Enter the radius and the length of a cylinder: ");
//            r = input.nextFloat();
//            l = input.nextFloat();
//            double area = Math.pow(r, 2)*pi;
//            double vol = area*l;
//            System.out.printf("Area: %.2f \n", area);
//            System.out.printf("Volume is %.2f \n", vol);


        // problem 5
//            double side, area, volume, len;
//            System.out.printf("Enter length of the side and heaight: ");
//            side = input.nextDouble();
//            len = input.nextDouble();
//            area = Math.sqrt(3)/4* Math.pow(side, 2);
//            volume = area*len;
//            System.out.println("The area: "+area);
//            System.out.println("The volume: "+volume);

        // problem 6
//            double cost, taxRate, tax, tipR = 18, tip, taxtip;
//            System.out.println("Enter the cost of meal: ");
//            cost = input.nextDouble();
//            System.out.println("Enter the tax rate: ");
//            taxRate = input.nextDouble();
//            tax = cost/100*taxRate;
//            tip = cost/100*tipR;
//            taxtip = tax+tip;
//            System.out.printf("Tax amount %.2f \n", tax);
//            System.out.printf("Tip amount %.2f \n", tip);
//            System.out.printf("Tax and tip total amount %.2f \n", taxtip);


        // problem 7
//            double dis, mpg, ppg, cost;
//            System.out.println("Enter the driving distance: ");
//            dis = input.nextDouble();
//            System.out.println("Enter the miles per gallon: ");
//            mpg = input.nextDouble();
//            System.out.println("Enter the price per gallon: ");
//            ppg = input.nextDouble();
//            cost = dis/mpg*ppg;
//            System.out.printf("The cost of the driving: $ %.2f \n", cost);

        // problem 8
//            System.out.println("Enter 4-digit number: ");
//            int num = input.nextInt();
//            int sum = num%10000/1000+num%1000/100+num%100/10+num%10;
//            System.out.println("Sum: "+sum);

        // problem 9
        int a, b, c;
        System.out.println("Enter three integer numbers: ");
        a = input.nextInt();
        b = input.nextInt();
        c = input.nextInt();
        int max = Math.max(a, Math.max(b, c));
        int min = Math.min(a, Math.min(b, c));
        int mid = a+b+c-min - max;
        System.out.println(min+" "+mid+" "+max);









    }
}