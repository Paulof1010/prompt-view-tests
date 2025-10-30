import org.academiadecodigo.bootcamp.Prompt;
import org.academiadecodigo.bootcamp.scanners.integer.IntegerInputScanner;
import org.academiadecodigo.bootcamp.scanners.string.StringInputScanner;

public class Main {

    public static void main(String[] args) {

        Prompt prompt = new Prompt(System.in, System.out);

        StringInputScanner question1 = new StringInputScanner();
        question1.setMessage("Welcome to the program!\n" +
                "What's your name? ");

        IntegerInputScanner question2 = new IntegerInputScanner();
        question2.setMessage("How old are you? ");

        String name = prompt.getUserInput(question1);

        int age = prompt.getUserInput(question2);

        System.out.println("Hello, " + name + "! You are " + age + " years old.");
    }
}
