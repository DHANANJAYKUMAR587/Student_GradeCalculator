import java.util.Scanner;
public class studentGradeCalculator{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int total=0;
        int marks;

        System.out.println("Enter the marks of the 5 subjects: ");
        for(int i=1; i<=5; i++){
            System.out.println("Subject "+ i+ ": ");
            marks= sc.nextInt();

            if(marks<0 || marks>100){
                System.out.println("Invalid marks! Enter again. ");
                i--;
                continue;
            }
            total= total+ marks;
        }
        double percentage=(total / 5.0);
        String grade;

        if(percentage>=90){
            grade="A+";
        }else if(percentage>=80){
            grade="A";
        }else if (percentage>=70){
            grade="B";
        }else if(percentage>=60){
            grade="C";
        }else if(percentage>=50){
            grade="D";
        }else{
            grade="Fail";
        }
        System.out.println(".................Results...................");
        System.out.println("Total Mark87s"+total);
        System.out.println("Percentage: "+percentage+"%");
        System.out.println("Grade: "+ grade);
        sc.close();
    }
}