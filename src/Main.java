public class Main {
    public static void main(String[] args) {
        String text = " Маша, Света, Дима, Олег";
        String[]names = text.split(",");
        for (String name:names){
            System.out.println(name);
        }
    }
}