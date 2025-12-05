import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner scanner = new Scanner(System.in);

        int escolha = 0;

        Reserva[] reservas = new Reserva[10];
        int contador = 0;

        do {
            System.out.printf("Menu principal! - Opções. ");
            System.out.printf("1 - Cadastrar nova reserva. ");
            System.out.printf("2 - Listar reservas. ");
            System.out.printf("3 - Buscar reserva por nome de hóspede. ");
            System.out.printf("4 - Ordenar reservas por número de dias (ordem decrescente). ");
            System.out.printf("5 - Sair. ");

            escolha = scanner.nextInt();
            scanner.nextLine();

            switch (escolha) {
                case 1:
                    if (contador < 10) {
                        reservas[contador] = new Reserva();

                        System.out.print("Digite o nome do hóspede: ");
                        String nome = scanner.nextLine();
                        reservas[contador].setNome(nome);

                        System.out.print("Digite o tipo de estadia: ");
                        String tipo = scanner.nextLine();
                        reservas[contador].setTipo(tipo);

                        System.out.print("Digite o tempo de estadia em dias: ");
                        int tempo = scanner.nextInt();
                        scanner.nextLine();
                        reservas[contador].setDias(tempo);

                        System.out.print("Digite o valor da diária: ");
                        double diaria = scanner.nextDouble();
                        scanner.nextLine();
                        reservas[contador].setValor(diaria);

                        System.out.print("Hóspede cadastrado com sucesso! ");

                        contador++;
                    } else {
                        System.out.print("Número máximo de hóspedes! ");
                    }
                break;

                case 2:
                    for (int i = 0; i < reservas.length; i++) {
                        if (reservas[i] != null) {
                            System.out.print("Hóspede" + (i+1) + ": " + reservas[i].toString() + " ");
                            System.out.print("Valor total das reservas: " + reservas[i].valorTotal() + " ");
                        }
                    }
                break;

                case 3:
                    System.out.print("Digite o nome do hóspede que está procurando: ");
                    String nome = scanner.nextLine();

                    for (int i = 0; i < reservas.length; i++) {
                        if (reservas[i] != null) {
                            if (reservas[i].getNome().equals(nome)) {
                                System.out.print("Hóspede: " + reservas[i].toString() + " ");
                            } else {
                                System.out.print("Hóspede não encontrado! ");
                            }
                        }
                    }
                break;

                case 4:
                    for (int i = 0; i < reservas.length; i++) {
                        if (reservas[i] != null) {
                            for (int j = i; j < reservas.length; j++) {
                                if (reservas[j] != null) {
                                    if (reservas[i].getDias() < reservas[j].getDias()) {
                                        Reserva aux = reservas[i];
                                        reservas[i] = reservas[j];
                                        reservas[j] = aux;
                                    }
                                }
                            }
                        }
                    }

                    for (int i = 0; i < reservas.length; i++) {
                        if (reservas[i] != null) {
                            System.out.print("Hóspede" + (i+1) + ": " + reservas[i].toString() + " ");
                            System.out.print("Valor total das reservas: " + reservas[i].valorTotal() + " ");
                        }
                    }
                break;

                default:
            }
        } while (escolha == 1 || escolha == 2 || escolha == 3 || escolha == 4);

        scanner.close();
    }
}