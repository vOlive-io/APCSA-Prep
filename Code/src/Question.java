public class Question {
    private String prompt;
    private String[] answers;
    private String correct;
    public Question(String p, String[] a, String c) {
        prompt = p;
        answers = a;
        correct = c;
    }
    public String getCorrect() {return correct;}
    public boolean isRight(String input) {
        if(input.toUpperCase().equals(correct)) {return true;}
        return false;
    }
    @Override public String toString() {
        String output = prompt + "\n" +
                "(A) " + answers[0] + "\n" +
                "(B) " + answers[1] + "\n" +
                "(C) " + answers[2] + "\n" +
                "(D) " + answers[3] + "\n" +
                "Your answer: ";
        return output;
    }
}
