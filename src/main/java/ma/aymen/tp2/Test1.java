package ma.aymen.tp2;

/** Test 1: simple question to Gemini. */
public class Test1 {
    public static void main(String[] args) {
        System.out.println(ModelFactory.create().chat("Quelle est la capitale du Maroc ?"));
    }
}
