import java.util.*;

public class Exam {
    Question[] questions;
    int score = 0;
    Scanner sc = new Scanner(System.in);

    Exam() {
        questions = new Question[] {
            new Question("Java is ___ language?",
                new String[]{"1. Low level","2. OOP","3. Script","4. Machine"}, 2),

            new Question("Size of int?",
                new String[]{"1. 2","2. 4","3. 8","4. 1"}, 2),

            new Question("JVM stands for?",
                new String[]{"1. Java Virtual Machine","2. Java Very Machine",
                             "3. Join VM","4. None"}, 1),

            new Question("Which keyword is used to inherit a class?",
               new String[]{"1. implements","2. extends","3. inherit","4. super"}, 2),

            new Question("Which method is entry point of Java?",
               new String[]{"1. start()","2. run()","3. main()","4. init()"}, 3),

            new Question("Which package is imported by default?",
               new String[]{"1. java.util","2. java.lang","3. java.io","4. java.net"}, 2),

            new Question("Which is not primitive type?",
               new String[]{"1. int","2. float","3. String","4. double"}, 3),

            new Question("Which loop checks condition at last?",
               new String[]{"1. for","2. while","3. do-while","4. if"}, 3),

            new Question("Array index starts from?",
               new String[]{"1. 0","2. 1","3. -1","4. depends"}, 1),

            new Question("Which is used to create object?",
               new String[]{"1. new","2. create","3. object","4. class"}, 1)

        };
    }

    public void startExam() {
        System.out.println("Exam Started! You have 60 seconds\n");

        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                System.out.println("\nTime Over! Auto Submitting...");
                showResult();
                System.exit(0);
            }
        }, 60000);

        for(int i=0; i<questions.length; i++) {
            System.out.println(questions[i].question);

            for(String op : questions[i].options)
                System.out.println(op);

            System.out.print("Your answer: ");
            int ans = sc.nextInt();

            if(ans == questions[i].correct)
                score++;
        }

        timer.cancel();
        showResult();
    }

    void showResult() {
        System.out.println("\nYour Score: " + score + "/" + questions.length);
    }
}
