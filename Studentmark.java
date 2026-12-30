public class Studentmark {
    public static void main(String args[]) {
        int s1 = 90, s2 = 85, s3 = 80;
        int avg;

        avg = (s1 + s2 + s3) / 3;

        System.out.println("Subject 1 = " + s1);
        System.out.println("Subject 2 = " + s2);
        System.out.println("Subject 3 = " + s3);
        System.out.println("Average = " + avg);

        if (avg > 90)
            System.out.println("Distinction");
        else if (avg >= 85)
            System.out.println("First Class");
        else if (avg >= 75)
            System.out.println("Second Class");
        else if (avg >= 60)
            System.out.println("Third Class");
        else if (avg < 35)
            System.out.println("Fail");
        else
            System.out.println("Pass");
    }
}

