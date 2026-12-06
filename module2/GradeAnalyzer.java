import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class GradeAnalyzer
{
    public static double calculateAverage(ArrayList<Integer> scores)
    {
        if (scores.isEmpty())
        {
            return 0.0;
        }

        int total = 0;

        for (int score : scores)
        {
            total += score;
        }

        return (double) total / scores.size();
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

    public static void main(String[] args)
    {
        ArrayList<Integer> scores = new ArrayList<>();

        try (Scanner scanner = new Scanner(new File("scores.txt")))
        {
            while (scanner.hasNextInt())
            {
                scores.add(scanner.nextInt());
            }
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Could not find scores.txt");
            return;
        }

        if (scores.isEmpty())
        {
            System.out.println("No scores found in scores.txt");
            return;
        }

        double average = calculateAverage(scores);

        System.out.println("Number of scores: " + scores.size());
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Highest: " + Collections.max(scores));
        System.out.println("Lowest: " + Collections.min(scores));
        System.out.println("Letter grade for the average: " + letterGrade(average));
    }
}
