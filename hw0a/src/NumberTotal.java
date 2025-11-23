/**
 * Exercise sourced from Practice-It by the University of Washington.
 * Original problems available at: https://practiceit.cs.washington.edu/
 *
 * @author Erik Kizior
 */

// TODO: What is the output of the following program?
public class NumberTotal {
    public static void main(String[] args) {
        int total = 25;
        for (int number = 1; number <= (total / 2); number++) {
            total = total - number;
            System.out.println(total + " " + number);
        }
    }
}

/* Before running the code, type your answer below.

initial total = 25;  number = 1
total  output   number  number <= (total/2)number    
25      null       1            True                  
24      24 1       2            True
22      22 2       3            True
19      19 3       4            True
15      15 4       5            True
10      10 5       6            False
Then, click the green play button to check your work. */