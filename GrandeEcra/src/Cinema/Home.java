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

                    System.out.println("\n*-*-*-*-*-*-*-*-* LOGIN *-*-*-*-*-*-*-*-*");

                    System.out.print("USERNAME: ");
                    String usernameInput = input.next();

                    System.out.print("PASSWORD: ");
                    String passwordInput = input.next();

                    if(login("GrandeEcra/Files/GrandeEcra_AdminLogin.csv", usernameInput, passwordInput)){
                        menuAdmin();
                    }else{
                        System.out.println("Credenciais inválidas. ");
                    }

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
            System.out.println("4 - RECEITA POR FILME "); // Deixei pro final, mas fazer primeiro que os mais difíceis
            System.out.println("5 - TOP 3 FILMES COM MAIOR RECEITA ");//Deixar pro final
            System.out.println("6 - RESETAR A LOTAÇÃO DE UMA SALA ");//Deixar pro final
            System.out.println("0 - VOLTAR ");

            System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");

            System.out.print("Opção: ");
            option = input.nextInt();

            switch (option) {
                case 1:
                    subMenuFicheiros();
                    break;

                case 2:

                    if (totalLines("GrandeEcra/Files/GrandeEcra_Bilhetes.csv") == 0){

                        System.out.println("Número total de bilhetes vendidos: 0 ");

                        System.out.println("Receita total: 0 ");

                        System.out.println("Valor médio por bilhete: 0 ");

                    } else {
                        System.out.println("Número total de bilhetes vendidos: " + totalLines("GrandeEcra/Files/GrandeEcra_Bilhetes.csv"));

                        System.out.println("Receita total: " + totalRevenue("GrandeEcra/Files/GrandeEcra_Bilhetes.csv", 10) + "€");

                        System.out.println("Valor médio por bilhete: " + averageTicketPrice("GrandeEcra/Files/GrandeEcra_Bilhetes.csv") + "€");
                    }

                    break;

                case 3:
                    int[] total = totalTicketsRooms("GrandeEcra/Files/GrandeEcra_Bilhetes.csv");

                    System.out.println("\n*-*-*-*-*-*-*-*-* TOTAL DE BILHETES VENDIDOS POR SALA *-*-*-*-*-*-*-*-*");

                    if (totalLines("GrandeEcra/Files/GrandeEcra_Bilhetes.csv") == 0){

                        System.out.println("Mar: 0 ");

                        System.out.println("Sol: 0 ");

                        System.out.println("Terra: 0 ");

                    } else {
                        System.out.println("Mar: " + total[0]);
                        System.out.println("Sol: " + total[1]);
                        System.out.println("Terra: " + total[2]);
                    }

                    double[] totalRevenue = roomsRevenue("GrandeEcra/Files/GrandeEcra_Bilhetes.csv");

                    System.out.println("\n*-*-*-*-*-*-*-*-*-*-*-* VALOR FATURADO POR SALA *-*-*-*-*-*-*-*-*-*-*-*");

                    if (totalLines("GrandeEcra/Files/GrandeEcra_Bilhetes.csv") == 0){

                        System.out.println("Mar: 0.00 € ");

                        System.out.println("Sol: 0.00 € ");

                        System.out.println("Terra: 0.00 € ");

                    } else {
                        System.out.println("Receita total sala Mar: " + totalRevenue[0] + " €");
                        System.out.println("Receita total sala Sol: " + totalRevenue[1] + " €");
                        System.out.println("Receita total sala Terra: " + totalRevenue[2] + " €");
                    }

                    break;

                case 4:
                    // CHAMAR FUNÇÃO DE RECEITA POR FILME
                    break;

                case 5:
                    // TODO CHAMAR FUNÇÃO DOS TOP 3 FILMES COM MAIOR RECEITA - FINAAAAAAAAAAAAAAAAAAAAAAAAAAAL
                    break;

                case 6:
                    // TODO CHAMAR FUNÇÃO DE RESETAR A LOTAÇÃO MÁXIMA DE UMA SALA - FINAAAAAAAAAAAAAAAAAAAAAAAAAAAL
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
                    System.out.println("\n*-*-*-*-*-*-*-*-* GrandeEcra_AdminLogin.csv *-*-*-*-*-*-*-*-*");

                    printFiles("GrandeEcra/Files/GrandeEcra_AdminLogin.csv");
                    break;

                case 2:
                    System.out.println("\n*-*-*-*-*-*-*-*-* GrandeEcra_Bilhetes.csv *-*-*-*-*-*-*-*-*");

                    printFiles("GrandeEcra/Files/GrandeEcra_Bilhetes.csv");
                    break;

                case 3:
                    System.out.println("\n*-*-*-*-*-*-*-*-* GrandeEcra_Cartaz.txt *-*-*-*-*-*-*-*-*");

                    printFiles("GrandeEcra/Files/GrandeEcra_Cartaz.txt");
                    break;

                case 4:
                    System.out.println("\n*-*-*-*-*-*-*-*-* GrandeEcra_Copyright.txt *-*-*-*-*-*-*-*-*");

                    printFiles("GrandeEcra/Files/GrandeEcra_Copyright.txt");
                    break;

                case 5:
                    System.out.println("\n*-*-*-*-*-*-*-*-* GrandeEcra_Filmes.csv *-*-*-*-*-*-*-*-*");

                    printFiles("GrandeEcra/Files/GrandeEcra_Filmes.csv");
                    break;

                case 6:
                    System.out.println("\n*-*-*-*-*-*-*-*-* GrandeEcra_Quiz.csv *-*-*-*-*-*-*-*-*");

                    printFiles("GrandeEcra/Files/GrandeEcra_Quiz.csv");
                    break;

                case 7:
                    System.out.println("\n*-*-*-*-*-*-*-*-* Sala_Mar.csv *-*-*-*-*-*-*-*-*");

                    printFiles("GrandeEcra/Files/Sala_Mar.csv");
                    break;

                case 8:
                    System.out.println("\n*-*-*-*-*-*-*-*-* Sala_Sol.csv *-*-*-*-*-*-*-*-*");

                    printFiles("GrandeEcra/Files/Sala_Sol.csv");
                    break;

                case 9:
                    System.out.println("\n*-*-*-*-*-*-*-*-* Sala_Terra.csv *-*-*-*-*-*-*-*-*");

                    printFiles("GrandeEcra/Files/Sala_Terra.csv");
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
    public static void menuCliente() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);

        int option;

        do {
            System.out.println("\n*-*-*-*-*-*-*-*-* MENU DE CLIENTE *-*-*-*-*-*-*-*-*");

            System.out.println("\n1 - NOVO REGISTRO ");
            System.out.println("2 - CONSULTAR CARTAZ CINEMATOGRÁFICO ");
            System.out.println("3 - PESQUISAR FILMES ");
            System.out.println("4 - VISUALIZAR MAPA DE UMA SALA ");
            System.out.println("5 - RESERVAR BILHETES ");//Deixar pro final
            System.out.println("6 - RECOMENDAR FILMES ");
            System.out.println("7 - QUIZ CINEMATOGRÁFICO ");
            System.out.println("0 - VOLTAR ");

            System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");

            System.out.print("Opção: ");
            option = input.nextInt();

            switch (option) {
                case 1:
                    System.out.println("\n*-*-*-*-*-*-*-*-* CADASTRO DE NOVO CLIENTE *-*-*-*-*-*-*-*-*");

                    userRegistration();
                    break;

                case 2:
                    printFiles("GrandeEcra/Files/GrandeEcra_Cartaz.txt");
                    break;

                case 3:
                    System.out.println("\n*-*-*-*-*-*-*-*-* PESQUISAR FILMES POR GÊNERO *-*-*-*-*-*-*-*-*");

                    System.out.println("Gênero: ");
                    String filmGenre = input.next();

                    System.out.println("\n*-*-*-*-*-*-*-*-*  LISTA DE FILMES *-*-*-*-*-*-*-*-*");

                    filmResearch("GrandeEcra/Files/GrandeEcra_Filmes.csv", filmGenre);

                    break;

                case 4:
                    System.out.println("\n*-*-*-*-*-*-*-*-* VISUALIZAR MAPA DA SALA *-*-*-*-*-*-*-*-*");

                    int room;

                    System.out.println("Sala: ");
                    System.out.println("1 - Mar");
                    System.out.println("1 - Sol");
                    System.out.println("1 - Terra");

                    room = input.nextInt();

                    switch (room){
                        case 1:
                            String[][] roomMap = matrix("GrandeEcra/Files/Sala_Mar.csv");

                            roomLayout(roomMap);

                            break;

                    }


                    break;

                case 5:
                    // CHAMAR FUNÇÃO DE RESERVAR BILHETES - FINAAAAAAAAAAAAAAAAAAAAAAAL
                    break;

                case 6:
                    System.out.println("\n*-*-*-*-*-*-*-*-* RECOMENDAÇÃO DE FILMES *-*-*-*-*-*-*-*-*");

                    System.out.print("Idade:");
                    String age = input.next();

                    System.out.print("Gênero preferido: ");
                    String movieGender = input.next();

                    System.out.print("Tempo disponível: ");
                    String time = input.next();

                    System.out.print("Ano mínimo de lançamento: ");
                    String year = input.next();


                    movieRecomendation(matrix, age, movieGender, time, year);



                    break;

                case 7:
                    public class Quiz {
                        public static void main(String[] args) throws FileNotFoundException{

                        }


                    }
                    break;
            }
        }while (option != 0);
    }


    /**
     *
     * @throws FileNotFoundException
     */
    public static void main(String[] args) throws FileNotFoundException {

        System.out.println("\n*-*-*-*-*-*-*-*-* GRANDE ECRÃ *-*-*-*-*-*-*-*-*");
        System.out.println("\nGrandes histórias merecem um grande ecrã.");

        menuHome();

    }

}
