package Cinema;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static Library.FunctionsLibrary.*;


public class Home {

    /**
     * Function that displays the INITIAL MENU and offers the user the option to choose between ADMIN and CLIENTE
     */
    public static void menuHome() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);

        int option;

        do {

            System.out.println("\n*-*-*-*-*-*-*-*-* MENU INICIAL *-*-*-*-*-*-*-*-*");

            System.out.println("\n1 - ADMIN ");
            System.out.println("2 - CLIENTE ");
            System.out.println("0 - SAIR ");

            System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");

            System.out.print("Opção: ");
            option = input.nextInt();

            switch (option) {
                case 1:
                    //System.out.print("USERNAME: ");
                    //String usernameInput = input.next();

                    //System.out.print("PASSWORD: ");
                    //String passwordInput = input.next();

                    //if(login("Files/GrandeEcra_AdminLogin.csv", usernameInput, passwordInput)){
                        //menuAdmin();
                    //}else{
                        //System.out.println("Credenciais inválidas. ");
                    //}


                    menuAdmin();

                    break;

                case 2:
                    menuCliente();
                    break;

                case 0:
                    System.out.println("Adeus! ");
                    break;

                default:
                    System.out.println("Opção inválida. ");
                    System.out.println("Por favor tente novamente! ");
                    break;
            }
        }while (option != 0);
    }


    /**
     * Function that displays the ADMIN MENU and offers the user the options
     */
    public static void menuAdmin() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);

        int option;

        do {
            System.out.println("\n*-*-*-*-*-*-*-*-* MENU DE ADMIN *-*-*-*-*-*-*-*-*");

            System.out.println("\n1 - CONSULTAR FICHEIROS ");
            System.out.println("2 - ESTATÍSTICAS GERAIS DE VENDA ");
            System.out.println("3 - RECEITA POR SALA ");
            System.out.println("4 - RECEITA POR FILME ");
            System.out.println("5 - TOP 3 FILMES COM MAIOR RECEITA ");
            System.out.println("6 - RESETAR A LOTAÇÃO DE UMA SALA ");
            System.out.println("0 - VOLTAR ");

            System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");

            System.out.print("Opção: ");
            option = input.nextInt();

            switch (option) {
                case 1:
                    subMenuFicheiros();
                    break;

                case 2:

                    if (totalLines("Files/GrandeEcra_Bilhetes.csv") == 0){

                        System.out.println("Número total de bilhetes vendidos: 0 ");

                        System.out.println("Receita total: 0 ");

                        System.out.println("Valor médio por bilhete: 0 ");

                    } else {
                        System.out.println("Número total de bilhetes vendidos: " + totalLines("Files/GrandeEcra_Bilhetes.csv"));

                        System.out.println("Receita total: " + totalRevenue("Files/GrandeEcra_Bilhetes.csv", 10) + "€");

                        //System.out.println("Valor médio por bilhete: " + averageTicketPrice("Files/GrandeEcra_Bilhetes.csv") + "€");
                    }

                    break;

                case 3:
                    int[] total = totalTicketsRooms("Files/GrandeEcra_Bilhetes.csv");

                    System.out.println("Mar: " + total[0]);
                    System.out.println("Sol: " + total[1]);
                    System.out.println("Terra: " + total[2]);





                    break;

                case 4:
                    // CHAMAR FUNÇÃO DE RECEITA POR FILME
                    break;

                case 5:
                    // CHAMAR FUNÇÃO DOS TOP 3 FILMES COM MAIOR RECEITA
                    break;

                case 6:
                    // CHAMAR FUNÇÃO DE RESETAR A LOTAÇÃO MÁXIMA DE UMA SALA
                    break;

            }
        }while (option != 0);
    }


    /**
     * Function that displays the CONSULTAR FICHEIROS SUBMENU and offers the user the options
     */
    public static void subMenuFicheiros() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);

        int option;

        do {
            System.out.println("\n*-*-*-*-*-*-*-*-* SUBMENU DE CONSULTA DE FICHEIROS *-*-*-*-*-*-*-*-*");

            System.out.println("\n1 - GrandeEcra_AdminLogin ");
            System.out.println("2 - GrandeEcra_Bilhetes ");
            System.out.println("3 - GrandeEcra_Cartaz ");
            System.out.println("4 - GrandeEcra_Copyright ");
            System.out.println("5 - GrandeEcra_Filmes ");
            System.out.println("6 - GrandeEcra_Quiz ");
            System.out.println("7 - Sala_Mar ");
            System.out.println("8 - Sala_Sol ");
            System.out.println("9 - Sala_Terra ");
            System.out.println("0 - VOLTAR ");

            System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");

            System.out.print("Opção: ");
            option = input.nextInt();

            switch (option) {
                case 1:
                    printFiles("Files/GrandeEcra_AdminLogin.csv");
                    break;

                case 2:
                    printFiles("Files/GrandeEcra_Bilhetes.csv");
                    break;

                case 3:
                    printFiles("Files/GrandeEcra_Cartaz.txt");
                    break;

                case 4:
                    printFiles("Files/GrandeEcra_Copyright.txt");
                    break;

                case 5:
                    printFiles("Files/GrandeEcra_Filmes.csv");
                    break;

                case 6:
                    printFiles("Files/GrandeEcra_Quiz.csv");
                    break;

                case 7:
                    printFiles("Files/Sala_Mar.csv");
                    break;

                case 8:
                    printFiles("Files/Sala_Sol.csv");
                    break;

                case 9:
                    printFiles("Files/Sala_Terra.csv");
                    break;

                case 0:
                    System.out.println("Voltar.");
                    break;

                default:
                    System.out.println("Opção inválida. ");
                    System.out.println("Por favor tente novamente! ");
                    break;
            }
        }while (option != 0);
    }


    /**
     * Function that displays the CLIENTE MENU and offers the user the options
     */
    public static void menuCliente(){

        Scanner input = new Scanner(System.in);

        int option;

        do {
            System.out.println("\n*-*-*-*-*-*-*-*-* MENU DE CLIENTE *-*-*-*-*-*-*-*-*");

            System.out.println("\n1 - NOVO REGISTRO ");
            System.out.println("2 - CONSULTAR CARTAZ CINEMATOGRÁFICO ");
            System.out.println("3 - PESQUISAR FILMES ");
            System.out.println("4 - VISUALIZAR MAPA DE UMA SALA ");
            System.out.println("5 - RESERVAR BILHETES ");
            System.out.println("6 - RECOMENDAR FILMES ");
            System.out.println("7 - QUIZ CINEMATOGRÁFICO ");
            System.out.println("0 - VOLTAR ");

            System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");

            System.out.print("Opção: ");
            option = input.nextInt();

            switch (option) {
                case 1:
                    // CHAMAR FUNÇÃO DE NOVO REGISTRO
                    break;

                case 2:
                    // CHAMAR FUNÇÃO DE CONSULTAR CARTAZ CINEMATOGRÁFICO
                    break;

                case 3:
                    // CHAMAR FUNÇÃO DE PESQUISAR FILMES
                    break;

                case 4:
                    // CHAMAR FUNÇÃO DE VISUALIZAR MAPA DE UMA SALA
                    break;

                case 5:
                    // CHAMAR FUNÇÃO DE RESERVAR BILHETES
                    break;

                case 6:
                    // CHAMAR FUNÇÃO DE RECOMENDAR FILMES
                    break;

                case 7:
                    // CHAMAR FUNÇÃO DE QUIZ CINEMATOGRÁFICO
                    break;
            }
        }while (option != 0);
    }


    /**
     *
     * @throws FileNotFoundException
     */
    public static void main() throws FileNotFoundException {

        System.out.println("\n*-*-*-*-*-*-*-*-* GRANDE ECRÃ *-*-*-*-*-*-*-*-*");
        System.out.println("\nGrandes histórias merecem um grande ecrã.");

        menuHome();

    }

}
