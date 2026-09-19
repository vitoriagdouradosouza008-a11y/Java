public class App {

    static void contagem (int n) {
        if(n == 0){
            System.out.println("Fim!");
            return;
        }
        System.out.println(n);
        
        contagem(n - 1);
    }
    public static void main(String[] args) throws Exception {
        contagem(5);
    }
}

