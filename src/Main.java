//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        InvalidSum invalidSum = new InvalidSum();

        System.out.println(invalidSum.isValid("2121212121","212121"));
        invalidSum.findSum();
    }
}