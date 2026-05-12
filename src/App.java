
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Operacoes op = new Operacoes();
        int opcao = 0;

        Scanner sc = new Scanner(System.in);
        do{
        op.menu();
        opcao = sc.nextInt();
        sc.nextLine();

        switch (opcao) {
            case 1:
                op.cadastrarAluno();
                break;
            case 2:
                op.exibirRelatorio();
                break;
            case 3:
                break;
            default:
                break;
        }
        opcao = sc.nextInt();
        sc.nextLine();
        }while(opcao != 0);

        sc.close();

    }

}
