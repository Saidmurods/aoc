import java.io.BufferedReader;
import java.io.FileReader;

public class CountZeros {
    private static int position = 50;
    private static int count = 0;

    public void move(String direction){
        char dir = direction.charAt(0);
        int steps = Integer.parseInt(direction.substring(1));
        if (dir == 'R')
            position = (position + steps) % 100;
        else
            position = (position - steps) % 100;
        if(position < 0){

            position += 100;
        }
        if(position == 0)
            count++;
    }
    public void solve() {

        try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\Saidmurod\\IdeaProjects\\aoc\\src\\csv"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(","); // split by comma
                for (String v : values) {
                    move(v);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println(count);
    }
}
