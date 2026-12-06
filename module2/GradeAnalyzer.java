import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class GradeAnalyzer
{
    public static void main(String[] args)
    {
        File file = new File("scores.txt");
        int count = 0;
        int total = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        try (Scanner scanner = new Scanner(file))
        {
            while (scanner.hasNextInt())
            {
                int score = scanner.nextInt();
                total += score;
                count++;

                if (score > highest)
                {
                    highest = score;
                }

                if (score < lowest)
                {
                    lowest = score;
                }
            }
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Could not find scores.txt");
            return;
        }

        if (count == 0)
        {
            System.out.println("No scores found in scores.txt");
            return;
        }

        double average = (double) total / count;

        System.out.println("Number of scores: " + count);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
        System.out.println("Letter grade for the average: " + letterGrade(average));
    }

    public static String letterGrade(double average)
    {
        if (average >= 90)
        {
            return "A";
        }
        else if (average >= 80)
        {
            return "B";
        }
        else if (average >= 70)
        {
            return "C";
        }
        else if (average >= 60)
        {
            return "D";
        }
        else
        {
            return "F";
        }
    }
}
