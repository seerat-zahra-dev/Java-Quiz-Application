/*Name:  Seerat Zahra 
Description: Programming Fundamentals PROJECT - QUIZ APPLICATION
*/
package pf_project_semester1;
import java.util.*;
import java.io.*;
/**
 *
 * @author Microsoft
 */
public class PF_PROJECT_SEMESTER1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner input = new Scanner(System.in);
        int choice = 0;
        int choice2;

        do {
          try {
            System.out.println("===============!! WELCOME :) !!=============");
            System.out.println("===============!!QUIZ  MENU!!===============");
            System.out.println("|        1)Start            2)Exit         |");
            System.out.println("===============!!QUIZ  MENU!!===============");
            System.out.println("Enter Choice: ");
            choice = input.nextInt();

              if (choice == 2) {
                System.out.println("Program Ended");
                }
                else {
                switch (choice) {
                    case 1: {
                      take_quiz();
                      do {
                       try {
                        System.out.println("===============!!QUIZ  MENU!!===============");
                        System.out.println("|1)Take Quiz Again           2)Exit        |");
                        System.out.println("===============!!QUIZ  MENU!!===============");
                        System.out.println("Enter Choice: ");
                        choice2 = input.nextInt();
                         if (choice2 == 1) 
                         {
                           take_quiz();
                          }
                         else if (choice2 == 2) 
                          {
                            System.out.println("=======THANK YOU FOR TAKING THE QUIZ========");
                            choice = 2;
                          }
                         else 
                           {
                             System.out.println("Invalid Selection!!! Please Enter 1 to Take the Quiz and 2 to Exit");
                           }
                            }
                           catch (InputMismatchException r) {
                            System.out.println("Invalid Input!! Please enter a number \n" + r.getMessage());
                            input.nextLine();
                            choice2 = 0;
                            }
                      } while (choice2 != 2);
                      break;
                    }
                     default: 
                     {
                       System.out.println("Invalid Selection!!! Please Enter 1 to Take the Quiz and 2 to Exit");
                       break;
                     }
                    }
                }
            }
            catch (InputMismatchException r) 
            {
                System.out.println("Invalid Input!! Please enter a number \n" + r.getMessage());
                input.nextLine();
            }
            catch (ArrayIndexOutOfBoundsException r) 
            {
                System.out.println("Error!! " + r.getMessage());
            }
        } while (choice != 2);
    }
    public static void take_quiz() {
        Scanner input = new Scanner(System.in);
        String Question = "";
        String[] Options = new String[4];
        String feedback;
        int answer;
        int score = 0;
        String Incorrect_Question = "";

        try {
         Scanner reader = new Scanner(new File("Questions.txt"));
         Scanner reader1 = new Scanner(new File("Options.txt"));
         Scanner reader2 = new Scanner(new File("Answers.txt"));
     
            while (reader.hasNextLine()) {
                Question = reader.nextLine();
                System.out.println("\n" + Question);

                  for (int j = 0; j < 4; j++)
                  {
                  Options[j] = reader1.nextLine();
                    System.out.println(Options[j]);
                }
                answer = reader2.nextInt();
                System.out.println("\nEnter your Answer Number: ");
                int ans = input.nextInt();
                if (ans == answer) {
                    score++;
                }
                else 
                {
                  Incorrect_Question = Incorrect_Question+ "\nQuestion: " + Question+ "\nCorrect Answer: " 
                 + Options[answer - 1] + "\n";
                }
            }
           if (score >= 13)
             feedback="Excellent! Outstanding performance!";
           else if (score >= 10)
             feedback="Very Good! Keep it up!";
            else if (score >= 7)
            feedback="Good! You are doing well!";
           else if (score >= 4)
            feedback="Fair! You need more practice.";
            else
              feedback="Needs Improvement! Don't give up.";

            System.out.println("\n================ RESULT ================");
            System.out.println("\nYour Score is " + score + " out of 15");
            System.out.println("\n==========Incorrect Questions==========");
            System.out.println(Incorrect_Question);
            System.out.println("=======================================");
            System.out.println("\n=============== FEEDBACK ===============");
            System.out.println(feedback);
            System.out.println("\n\n\n");
            reader.close();
            reader1.close();
            reader2.close();
        }
        catch (IOException r) 
        {
            System.out.println("Error!! " + r.getMessage());
        }

        catch (InputMismatchException r) 
        {            
            System.out.println("Invalid Input!! Please enter a number \n" + r.getMessage());
            input.nextLine();
        }
        catch (ArrayIndexOutOfBoundsException r) 
        {
            System.out.println("Error!! " + r.getMessage());
        }
    
    }
    
}
