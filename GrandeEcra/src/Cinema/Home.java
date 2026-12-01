package Cinema;

import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;
import static Library.FunctionsLibrary.*;
import static Library.FunctionsLibrary.quizResult;
import static Library.FunctionsLibrary.reserveSeat;
import static Library.FunctionsLibrary.resetRoom;
import static Library.FunctionsLibrary.saveRoom;
import static Library.FunctionsLibrary.seatRow;
import static Library.FunctionsLibrary.validValue;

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

                    if(login("GrandeEcra/Files/GrandeEcra_AdminLogin.csv", usernameInput, passwordInput, ";")){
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
                    printFiles("GrandeEcra/Files/GrandeEcra_Copyright.txt");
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

                    if (totalLines("GrandeEcra/Files/GrandeEcra_Bilhetes.csv") == 0){

                        System.out.println("Número total de bilhetes vendidos: 0 ");

                        System.out.println("Receita total: 0 ");

                        System.out.println("Valor médio por bilhete: 0 ");

                    } else {
                        System.out.println("Número total de bilhetes vendidos: " + totalLines("GrandeEcra/Files/GrandeEcra_Bilhetes.csv"));

                        System.out.println("Receita total: " + totalRevenue("GrandeEcra/Files/GrandeEcra_Bilhetes.csv", 10, ";") + "€");

                        System.out.println("Valor médio por bilhete: " + averageTicketPrice("GrandeEcra/Files/GrandeEcra_Bilhetes.csv", 10, ";") + "€");
                    }

                    break;

                case 3:
                    int[] total = totalTicketsRooms("GrandeEcra/Files/GrandeEcra_Bilhetes.csv", ";");

                    System.out.println("\n*-*-*-*-*-*-*-*-* TOTAL DE BILHETES VENDIDOS POR SALA *-*-*-*-*-*-*-*-*");

                    if (totalLines("GrandeEcra/Files/GrandeEcra_Bilhetes.csv") == 0){

                        System.out.println("Mar: 0 ");

                        System.out.println("Sol: 0 ");

                        System.out.println("Terra: 0 ");

                    } else {
                        System.out.println("Mar: " + String.format("%.2f", (double)total[0]));
                        System.out.println("Sol: " + String.format("%.2f", (double)total[1]));
                        System.out.println("Terra: " + String.format("%.2f", (double)total[2]));
                    }

                    double[] totalRevenue = roomsRevenue("GrandeEcra/Files/GrandeEcra_Bilhetes.csv", ";");

                    System.out.println("\n*-*-*-*-*-*-*-*-*-*-*-* VALOR FATURADO POR SALA *-*-*-*-*-*-*-*-*-*-*-*");

                    if (totalLines("GrandeEcra/Files/GrandeEcra_Bilhetes.csv") == 0){

                        System.out.println("Mar: 0.00 € ");

                        System.out.println("Sol: 0.00 € ");

                        System.out.println("Terra: 0.00 € ");

                    } else {
                        System.out.println("Receita total sala Mar: " + String.format("%.2f",totalRevenue[0]) + " €");
                        System.out.println("Receita total sala Sol: " + String.format("%.2f",totalRevenue[1]) + " €");
                        System.out.println("Receita total sala Terra: " + String.format("%.2f",totalRevenue[2]) + " €");
                    }
                    break;

                case 4:
                    System.out.println("\n*-*-*-*-*-*-*-*-* RECEITA POR FILME *-*-*-*-*-*-*-*-*");

                    System.out.print("Título do filme: ");
                    String movie = input.next();

                    int totalTickets = totalTicketsMovie("GrandeEcra/Files/GrandeEcra_Bilhetes.csv", movie);

                    System.out.println("Bilhetes vendidos: " + totalTickets);

                    double[] revenue = movieRevenue("GrandeEcra/Files/GrandeEcra_Bilhetes.csv", movie, ";");

                    System.out.println("Receita total: " + revenue[0] + " €");

                    break;

                case 5:
                    top3("GrandeEcra/Files/GrandeEcra_Bilhetes.csv");
                    break;

                case 6:
                    System.out.println("1 - Mar ");
                    System.out.println("2 - Sol ");
                    System.out.println("3 - Terra ");

                    System.out.print("Sala: ");

                    int roomOption = validValue(input.next(), 1, 3);

                    while (roomOption == -1){

                        System.out.print("Valor inválido. Tente novamente: ");

                        roomOption = validValue(input.next(), 1, 3);
                    }

                    String[] roomNames = {"Mar", "Sol", "Terra"};

                    String roomName = roomNames[roomOption - 1];

                    String path = "GrandeEcra/Files/Sala_" + roomName + ".csv";

                    String[][] places = matrix(path);

                    System.out.print("Confirma a reposição da lotação? (S/N): ");

                    String confirmation = input.next();

                    while (!confirmation.equalsIgnoreCase("S") && !confirmation.equalsIgnoreCase("N")){

                        System.out.print("Escolha S ou N: ");
                        confirmation = input.next();
                    }

                    if (confirmation.equalsIgnoreCase("S")){
                        int released = resetRoom(path, places);
                        int capacity = roomFullCapacity(path);

                        System.out.println(released + " lugares libertados.");
                        System.out.println("Sala " + roomName + ": " + capacity + " lugares disponíveis de " + capacity + ".");

                    } else {
                        System.out.println("Operação cancelada.");
                    }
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
            System.out.println("5 - RESERVAR BILHETES ");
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

                    filmResearch("GrandeEcra/Files/GrandeEcra_Filmes.csv", filmGenre, ";");

                    break;

                case 4:
                    System.out.println("\n*-*-*-*-*-*-*-*-* VISUALIZAR MAPA DA SALA *-*-*-*-*-*-*-*-*");

                    int room;

                    System.out.println("Sala: ");
                    System.out.println("1 - Mar");
                    System.out.println("2 - Sol");
                    System.out.println("3 - Terra");

                    room = input.nextInt();

                    switch (room) {
                        case 1:
                            System.out.println("\n*-*-*-*-*-*-*-*-* MAPA DA SALA MAR *-*-*-*-*-*-*-*-*");

                            roomLayout(matrixHeaders("GrandeEcra/Files/Sala_Mar.csv"));

                            System.out.println("Lotação total: " + roomFullCapacity("GrandeEcra/Files/Sala_Mar.csv") + "lugares.");

                            int[] seatsMar = seats("GrandeEcra/Files/Sala_Mar.csv");

                            int totalO = seatsMar[0];
                            int totalX = seatsMar[1];

                            System.out.println("Quantidade de lugares livres: " + totalO);
                            System.out.println("Quantidade de lugares ocupados: " + totalX);

                            System.out.println("Taxa de ocupação: " + (double) totalX * 100 / roomFullCapacity("GrandeEcra/Files/Sala_Mar.csv") + "% ");

                            break;

                        case 2:
                            System.out.println("\n*-*-*-*-*-*-*-*-* MAPA DA SALA SOL *-*-*-*-*-*-*-*-*");

                            roomLayout(matrixHeaders("GrandeEcra/Files/Sala_Sol.csv"));

                            System.out.println("Lotação total: " + roomFullCapacity("GrandeEcra/Files/Sala_Sol.csv") + "lugares.");

                            int[] seatsSol = seats("GrandeEcra/Files/Sala_Sol.csv");

                            int totalOO = seatsSol[0];
                            int totalXX = seatsSol[1];

                            System.out.println("Quantidade de lugares livres: " + totalOO);
                            System.out.println("Quantidade de lugares ocupados: " + totalXX);

                            System.out.println("Taxa de ocupação: " + (double) totalXX * 100 / roomFullCapacity("GrandeEcra/Files/Sala_Sol.csv") + "% ");
                            break;

                        case 3:

                            System.out.println("\n*-*-*-*-*-*-*-*-* MAPA DA SALA TERRA *-*-*-*-*-*-*-*-*");

                            roomLayout(matrixHeaders("GrandeEcra/Files/Sala_Terra.csv"));

                            System.out.println("Lotação total: " + roomFullCapacity("GrandeEcra/Files/Sala_Terra.csv") + "lugares.");

                            int[] seatsTerra = seats("GrandeEcra/Files/Sala_Terra.csv");

                            int totalOT = seatsTerra[0];
                            int totalXT = seatsTerra[1];

                            System.out.println("Quantidade de lugares livres: " + totalOT);
                            System.out.println("Quantidade de lugares ocupados: " + totalXT);

                            System.out.println("Taxa de ocupação: " + (double) totalXT * 100 / roomFullCapacity("GrandeEcra/Files/Sala_Terra.csv") + "% ");
                            break;

                        default:
                            System.out.println("Sala inválida!");

                            break;
                    }
                    break;

                case 5:
                    System.out.println("1 - Mar ");
                    System.out.println("2 - Sol ");
                    System.out.println("3 - Terra ");
                    System.out.print("Sala: ");


                    int roomOption = validValue(input.next(), 1, 3);

                    while (roomOption == -1){
                        System.out.print("Valor inválido. Tente novamente: ");
                        roomOption = validValue(input.next(), 1, 3);
                    }

                    String[] roomNames = {"Mar", "Sol", "Terra"};

                    String roomName = roomNames[roomOption - 1];

                    String path = "GrandeEcra/Files/Sala_" + roomName + ".csv";

                    String[][] places = matrix(path);

                    roomLayout(matrixHeaders(path));

                    int freeSeats = seats(path)[0];

                    if (freeSeats == 0){
                        System.out.println("Sala cheia.");
                        break;
                    }

                    System.out.print("Quantidade de bilhetes: ");

                    int quantity = validValue(input.next(), 1, freeSeats);

                    while (quantity == -1){
                        System.out.print("Valor inválido. Tente novamente: ");
                        quantity = validValue(input.next(), 1, freeSeats);
                    }

                    String[] reserved = new String[quantity];

                    int count = 0;

                    while (count < quantity){
                        System.out.print("Fila: ");

                        String letter = input.next().toUpperCase();

                        int line = seatRow(letter, places.length);

                        if (line == -1){
                            System.out.println("Fila inválida.");

                        } else {
                            System.out.print("Lugar: ");

                            int number = validValue(input.next(), 1, places[line].length);

                            while (number == -1){
                                System.out.print("Valor inválido. Tente novamente: ");
                                number = validValue(input.next(), 1, places[line].length);
                            }

                            if (reserveSeat(places, line, number)){
                                reserved[count] = letter + number;
                                count++;

                            } else {
                                System.out.println("Lugar indisponível. Escolha outro lugar.");
                            }
                        }
                    }
                    saveRoom(path, places);

                    System.out.println("Reserva concluída. Sala " + roomName + " | Lugares: " + String.join(", ", reserved) + " | Total: " + quantity);
                    break;

                case 6:
                    System.out.println("\n*-*-*-*-*-*-*-*-* RECOMENDAÇÃO DE FILMES *-*-*-*-*-*-*-*-*");

                    System.out.print("Idade:");
                    int age = validValue(input.next(), 0, Integer.MAX_VALUE);
                    while (age == -1){
                        System.out.print("Valor inválido. Tente novamente: ");
                        age = validValue(input.next(), 0, Integer.MAX_VALUE);
                    }
                    input.nextLine();

                    System.out.print("Gênero preferido: ");
                    String movieGender = input.nextLine().trim();

                    System.out.print("Tempo disponível: ");
                    int time = validValue(input.next(), 0, Integer.MAX_VALUE);
                    while (time == -1){
                        System.out.print("Valor inválido. Tente novamente: ");
                        time = validValue(input.next(), 0, Integer.MAX_VALUE);
                    }

                    System.out.print("Ano mínimo de lançamento: ");
                    int year = validValue(input.next(), 0, Integer.MAX_VALUE);
                    while (year == -1){
                        System.out.print("Valor inválido. Tente novamente: ");
                        year = validValue(input.next(), 0, Integer.MAX_VALUE);
                    }

                    movieRecomendation("GrandeEcra/Files/GrandeEcra_Filmes.csv", age, movieGender, time, year);

                    break;

                case 7:
                    Random rd = new Random();

                    String[][] allQuestions = matrix("GrandeEcra/Files/GrandeEcra_Quiz.csv");

                    System.out.println("\n*-*-*-*-*-*-*-*-* MODALIDADE *-*-*-*-*-*-*-*-*");

                    System.out.println("1 - Curta-Metragem ");
                    System.out.println("2 - Longa-Metragem ");
                    System.out.println("3 - Saga-Completa ");

                    int choice = validValue(input.next(), 1, 3);

                    while (choice == -1){
                        System.out.print("Valor inválido. Tente novamente: ");
                        choice = validValue(input.next(), 1, 3);
                    }

                    int[] sizes = {5, 10, 20};

                    int totalQuestions = sizes[choice - 1];

                    int[] selected = quiz(rd, allQuestions.length, totalQuestions);

                    int correct = 0;

                    for (int question = 0; question < totalQuestions; question++){

                        int index = selected[question];

                        System.out.println("Pergunta " + (question + 1) + " de " + totalQuestions + ": " + allQuestions[index][0]);

                        for (int answerOption = 1; answerOption <= 4; answerOption++){
                            System.out.println(answerOption + ". " + allQuestions[index][answerOption]);
                        }

                        System.out.print("Resposta: ");

                        int answer = validValue(input.next(), 1, 4);

                        while (answer == -1){
                            System.out.print("Valor inválido. Tente novamente: ");
                            answer = validValue(input.next(), 1, 4);
                        }

                        int solution = Integer.parseInt(allQuestions[index][5]);

                        if (answer == solution){
                            correct++;
                            System.out.println("Resposta correta!");

                        } else {
                            System.out.println("Resposta incorreta. A resposta correta é " + allQuestions[index][solution]);
                        }
                    }

                    quizResult(correct, totalQuestions);

                    break;
                case 0:
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + option);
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

