import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scan = new Scanner(System.in); // Move outside loop to avoid leaks
        while(true) {
            System.out.println("APCSA Prep!");
            System.out.println("1 - MCQ Practice");
            System.out.println("2 - Statistics");
            System.out.print("Choice: ");

            if(!scan.hasNextInt()) { scan.next(); continue; } // Handle non-integer input
            int input = scan.nextInt();

            switch (input) {
                case 1:
                    MCQ();
                    break;
                case 2:
                    System.out.println("Stats coming soon...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
    public static ArrayList<Question> loadQuestions(String filePath) {
        ArrayList<Question> list = new ArrayList<>();
        try (Scanner fileScanner = new Scanner(new File(filePath))) {
            StringBuilder content = new StringBuilder();
            while (fileScanner.hasNextLine()) {
                content.append(fileScanner.nextLine());
            }

            String raw = content.toString().trim();
            // Remove outer brackets
            if (raw.startsWith("[")) raw = raw.substring(1);
            if (raw.endsWith("]")) raw = raw.substring(0, raw.length() - 1);

            // Split by objects - this regex handles potential newlines between objects
            String[] objects = raw.split("\\}\\s*,\\s*\\{");

            for (String obj : objects) {
                // Updated keys to match your JSON exactly
                String prompt = extractValue(obj, "question");
                String correct = extractValue(obj, "correctAnswer");

                // Extract the array inside "options": [...]
                int startArr = obj.indexOf("[") + 1;
                int endArr = obj.lastIndexOf("]"); // Use lastIndexOf in case of nested structures
                String answersRaw = obj.substring(startArr, endArr);

                // Split options by "," but handle the quotes
                String[] answers = answersRaw.split("\",\\s*\"");

                for(int i=0; i<answers.length; i++) {
                    // Clean up any remaining quotes or escaped newlines
                    answers[i] = answers[i].replace("\"", "").replace("\\n", "\n").trim();
                }

                list.add(new Question(prompt, answers, correct));
            }
        } catch (Exception e) {
            System.out.println("Error loading JSON: " + e.getMessage());
            e.printStackTrace(); // This will tell you exactly which line failed
        }
        return list;
    }
    private static String extractValue(String json, String key) {
        try {
            // Look for "key": "
            String search = "\"" + key + "\": \"";
            int start = json.indexOf(search) + search.length();
            int end = json.indexOf("\"", start);

            // If the key isn't followed by a quote (like for arrays), this might fail,
            // but for 'question' and 'correctAnswer', it works perfectly.
            return json.substring(start, end).replace("\\n", "\n");
        } catch (Exception e) {
            return "Missing " + key;
        }
    }
    public static void MCQ() {
        ArrayList<Question> questions = loadQuestions(".idea/ques.json");

        int practice = 10;
        Scanner scan = new Scanner(System.in);
        while(practice > 0) {
            int key = (int) (Math.random() * questions.size());
            Question current = questions.get(key);

            System.out.print(current); // Uses your toString()
            String answer = scan.nextLine();

            if(current.isRight(answer)) {
                System.out.println("Correct!");
            } else {
                // Ensure your Question class has a public String getCorrect() method!
                System.out.println("Wrong! The answer was " + current.getCorrect() + "!");
            }
            for (int i = 0; i < 50; i++) {
                try {
                    Thread.sleep(50);
                    System.out.print(".");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            System.out.print("\n\n");
            practice--;
        }
    }
}