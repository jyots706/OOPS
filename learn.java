package basicjava;
import java.util.Arrays;
import java.util.Scanner;
public class learn {
    public static void main(String[] args) {
//    Arrays:-
//    int phys=97;
//    int chem = 98;
//    int eng=95;
//    int[] marks=new int [3];
//    marks[0]=97;
//    marks [1]=98;
//    marks[2]=95;
//    System.out.println(marks[0]);
//    Arrays.sort(marks);
//    System.out.println(marks[0]);
//        GUESS MY NUMBER
//        Scanner sc=new Scanner(System.in);
//        int mynum= (int)(Math.random()*100);
//        int num=0;
//        do {
//            System.out.println("Guess a random number:  ");
//            num = sc.nextInt();
//            if (num == mynum) {
//                System.out.println("woah...correct number");
//                break;
//            }
//            else if (num > mynum) {
//                System.out.println("Your number is max ");
//            }
//            else {
//                System.out.println("Your number is min");
//            }
//        }while(num>=0);
//        System.out.println("My number was: ");
//        System.out.println(mynum);
//LEAP YEAR
//        Scanner sc= new Scanner(System.in);
//        System.out.println("Enter year: ");
//        int n=sc.nextInt();
//        if((n %4==0 && n%100!=0) || n%400==0){
//            System.out.println("yes");
//        }
//        else {
//            System.out.println("No");
//        }
//        Scanner sc= new Scanner(System.in);
//        System.out.println("Enter number ");
//        int sp=sc.nextInt();
//        System.out.println("CP");
//        int cp=sc.nextInt();
//        if(sp>cp){
//            int profit=sp-cp;
//            System.out.println(profit+" ka profit hua he");
//        }
//        else {
//            int loss=cp-sp;
//            System.out.println(loss+" ka loss hua he");
//        }
//        CHECK AREA IS GREATER THAN PERIMETER OR NOT
//        Scanner sc= new Scanner(System.in);
//        System.out.println("Enter length ");
//        int l=sc.nextInt();
//        System.out.println("Enter width ");
//        int w=sc.nextInt();
//        int area = l*w;
//        int perimeter = 2*(l+w);
//        if(area > perimeter){
//            System.out.println("Area is greater than perimeter");
//        }
//        else{
//            System.out.println("Area is less than perimeter");
//        }
//        Scanner sc = new Scanner(System.in);
//        int n=sc.nextInt();
        //        GP - 1,2,4,8,16...
//        int a=1,r=2;
//        for(  int i=1;i<=n;i++){
//              System.out.println(a);
//              a*=r;
//        }
//        FIND GREATEST FACTOR
//        Scanner sc = new Scanner(System.in);
//        int n=sc.nextInt();
//        int hf=1;
//        for(int i=n-1;i>=1;i--) {
//            if (n % i== 0) {
//                hf = i;
//                break;
//            }
//        }
//        System.out.println(hf);
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number");
        int n=sc.nextInt();
        if(n==10){
            System.out.println("O");
        }
        else if(n==9){
            System.out.println("A+");
        }
        else if(n==8){
            System.out.println("A");
        }
        else if(n==7){
            System.out.println("B+");
        }
        else if(n==6){
            System.out.println("B");
        }
        else{
            System.out.println("Fail");
        }

    }
}

