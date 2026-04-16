import java.security.Provider;

public class main {
    public static void main(String[] args) {
        BmiService service = new BmiService();
        int index = service.Calculate(1.87, 98);

        System.out.println(index); // 28
    }
}
