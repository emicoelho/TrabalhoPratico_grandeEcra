package Library;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;

public class FunctionsLibrary {

    /**
     * Function that will validate the user and password.
     * @param path
     * @param password
     * @return true or false
     * @throws FileNotFoundException
     */
    public static boolean login(String path, String user, String password, String regex) throws FileNotFoundException {

        File fl = new File(path);
        Scanner sc = new Scanner(fl);

        while (sc.hasNextLine()) {
            String currentPart = sc.nextLine();
            String[] parts = currentPart.split(regex);

            if (user.equals(parts[0]) && password.equals(parts[1])) {
                return true;
            }
        }

        return false;
    }


    /**
     * Function that prints the files to the console
     *
     * @param path Path to the files
     * @throws FileNotFoundException
     */
    public static void printFiles(String path) throws FileNotFoundException {

        File fl = new File(path);
        Scanner sc = new Scanner(fl);

        while (sc.hasNextLine()) {
            System.out.println(sc.nextLine());
        }

        sc.close();
    }


    /**
     * Function that counts the total number of lines in the file
     * @param path
     * @return Total number of lines
     * @throws FileNotFoundException
     */
    public static int totalLines(String path) throws FileNotFoundException{

        File fl = new File(path);
        Scanner sc = new Scanner(fl);

        sc.nextLine();

        int total = 0;

        while (sc.hasNextLine()){
            sc.nextLine();

            total ++;
        }

        return total;
    }


    /**
     * Function that calculates the total revenue
     * @param path
     * @return Total revenue
     * @throws FileNotFoundException
     */
    public static double totalRevenue(String path, int index, String regex) throws FileNotFoundException{

        File fl = new File(path);
        Scanner sc = new Scanner(fl);

        sc.nextLine();

        String line;

        double total = 0;

        while (sc.hasNextLine()){
            line = sc.nextLine();
            String[] parts = line.split(regex);

            total += Double.parseDouble(parts[index]);
        }

        return total;
    }


    /**
     * Function that calculates the average Ticket price
     * @param path
     * @return average price
     * @throws FileNotFoundException
     */
    public static double averageTicketPrice(String path, int index, String regex) throws FileNotFoundException{

        File fl = new File(path);
        Scanner sc = new Scanner(fl);

        double average = totalRevenue(path, index, regex) / (totalLines(path));

        return average;
    }


    /**
     * Function that calculates the individual total revenue for each room
     * @param path
     * @return Array containing the total revenue for each room
     * @throws FileNotFoundException
     */
    public static double[] roomsRevenue(String path, String regex) throws FileNotFoundException{
        File file = new File(path);
        Scanner sc = new Scanner(file);

        sc.nextLine();

        double mar = 0;
        double sol = 0;
        double terra = 0;

        while (sc.hasNextLine()){
            String currentPart = sc.nextLine();
            String[] parts = currentPart.split(regex);

            if (parts[6].equals("Mar")){
                mar += Double.parseDouble(parts[10]);
            }

            if (parts[6].equals("Sol")){
                sol += Double.parseDouble(parts[10]);
            }

            if (parts[6].equals("Terra")){
                terra += Double.parseDouble(parts[10]);
            }
        }

        return new double[]{mar, sol, terra};

    }


    /**
     * Function that counts the individual total sold tickets for each room.
     * @param path File path
     * @return Array containing the total sales for each room
     * @throws FileNotFoundException
     */
    public static int[] totalTicketsRooms(String path, String regex) throws FileNotFoundException{

        File file = new File(path);
        Scanner sc = new Scanner(file);

        sc.nextLine();

        int mar = 0;
        int sol = 0;
        int terra = 0;

        while (sc.hasNextLine()){
            String currentPart = sc.nextLine();
            String[] parts = currentPart.split(regex);

            if (parts[6].equals("Mar")){
                mar++;
            }

            if (parts[6].equals("Sol")){
                sol++;
            }

            if (parts[6].equals("Terra")){
                terra++;
            }
        }

        return new int[]{mar, sol, terra};
    }


    /**
     * Function that counts the total sold tickets for each movie.
     * @param path File path
     * @param movie Movie tittle
     * @return Total tickets sold
     * @throws FileNotFoundException
     */
    public static int totalTicketsMovie(String path, String movie) throws FileNotFoundException{

        File file = new File(path);
        Scanner sc = new Scanner(file);

        sc.nextLine();

        int tickets = 0;

        while (sc.hasNextLine()){
            String currentPart = sc.nextLine();
            String[] parts = currentPart.split(";");

            if (parts[5].equals(movie)){
                tickets++;
            }

        }

        return tickets;
    }


    /**
     * Function that count the revenue of a movie
     * @param path
     * @return Array containing the total revenue
     * @throws FileNotFoundException
     */
    public static double[] movieRevenue(String path, String movie, String regex) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);

        sc.nextLine();

        double revenue = 0;

        while (sc.hasNextLine()) {
            String currentPart = sc.nextLine();
            String[] parts = currentPart.split(regex);

            if (parts[5].equals(movie)) {
                revenue += Double.parseDouble(parts[10]);
            }

        }

        return new double[]{revenue};

    }


    /**
     * Function that create a fake user registration and displays it in the console.
     */
    public static void userRegistration(){
        Scanner input = new Scanner(System.in);

        String name, cellphoneNumber, email;

        System.out.print("Nome: ");
        name = input.next();

        System.out.print("Contato telefônico: ");
        cellphoneNumber = input.next();

        System.out.print("Email: ");
        email = input.next();

        System.out.println("\nCliente inserido com sucesso! ");

        System.out.println("\n*-*-*-*-*-*-*-*-* DADOS DO CLIENTE *-*-*-*-*-*-*-*-*");

        System.out.println(name);
        System.out.println(cellphoneNumber);
        System.out.println(email);

    }


    /**
     * Function that displays all movies of the movie genre chosen by the user. Ignores the index[0] (idFilme).
     * @param file
     * @param filmGenre
     * @throws FileNotFoundException
     */
    public static void filmResearch(String file, String filmGenre, String regex) throws FileNotFoundException {
        File fl = new File(file);
        Scanner sc = new Scanner(fl);

        boolean found = false;

        while (sc.hasNextLine()) {
            String currentPart = sc.nextLine();
            String[] parts = currentPart.split(regex);

            if (filmGenre.equalsIgnoreCase(parts[2])) {
                for (int i = 1; i < parts.length; i++){
                    System.out.print(parts[i] + " ");
                }
                System.out.println();

                found = true;
            }
        }

        if (found == false){
            System.out.println("Nenhum filme encontrado neste gênero. ");
        }
    }


    /**
     * Function that counts the total number of columns in the file.
     * @param path
     * @return Total number of columns
     * @throws FileNotFoundException
     */
    public static int totalColumnsMatrix(String path) throws FileNotFoundException{
        File fl = new File(path);
        Scanner sc = new Scanner(fl);

        String firstLine = sc.nextLine();
        String[] separateLine = firstLine.split(";");

        return separateLine.length;

    }


    /**
     * Function that counts the total number of lines on the matrix in the file.
     * @param path
     * @return Total number of lines
     * @throws FileNotFoundException
     */
    public static int totalLinesMatrix(String path) throws FileNotFoundException{
        File fl = new File(path);
        Scanner sc = new Scanner(fl);


        int totalLines = 0;

        while (sc.hasNextLine()){
            sc.nextLine();

            totalLines++;
        }

        return totalLines;
    }


    /**
     * Function that  puts the files content into a matrix.
     * @param path
     * @return The file content in a matrix.
     * @throws FileNotFoundException
     */
    public static String[][] matrix(String path) throws FileNotFoundException{

        int totalLines = totalLinesMatrix(path);
        int totalColumns = totalColumnsMatrix(path);

        String[][] matrix = new String[totalLines][totalColumns];

        File fl = new File(path);
        Scanner sc = new Scanner(fl);

        int matrixLine = 0;

        while (sc.hasNextLine()){
            String currentLine = sc.nextLine();
            String[] separateLine = currentLine.split(";");

            for (int i = 0; i < separateLine.length; i++){
                matrix[matrixLine][i] = separateLine[i];
            }

            matrixLine++;
        }
        return matrix;
    }


    /**
     * Function that add header and rows in a matrix.
     * @param path File path
     * @return Matrix with header and rows
     * @throws FileNotFoundException
     */
    public static String[][] matrixHeaders(String path) throws FileNotFoundException{

        String[][] matrix = matrix(path);

        int totalLines = matrix.length + 1; // How many lines the new matrix will have and add +1 to reserves the header space.
        int totalColumns = matrix[0].length +1; // How many columns the new matrix will have and add +1 to reserves the header space.

        String[][] matrixHeaders = new String[totalLines][totalColumns];
        matrixHeaders[0][0] = " "; //Puts a space in the first position to separate the 2 headers.

        for (int line = 0; line < totalLines; line++){
            for (int column = 0; column < totalColumns ; column++){

                if (line == 0 && column > 0){ //Verify that's on the first line and verify that's not on the first column.
                    matrixHeaders[0][column] = String.valueOf(column);
                }

                if (column == 0 && line > 0){ //Verify that's on the first column and verify that's not on the first line.
                    matrixHeaders[line][0] = String.valueOf((char) ('A' + line - 1));  //Converts the number for a char
                }

                if (line > 0 && column > 0) { //Verify if the current position is outside the header lines and columns.

                    if (matrix[line - 1 ][column - 1].equals("0")){ //Changes the zeros to the letter O
                        matrixHeaders[line][column] = "O";
                    }

                    if (matrix[line - 1 ][column - 1].equals("1")){ //Changes the 1 to the letter X
                        matrixHeaders[line][column] = "X";
                    }
                }
            }
        }

        return matrixHeaders;
    }


    /**
     * Function that prints the room map in the console.
     * @param roomMap matrix to be print
     * @throws FileNotFoundException
     */
    public static void roomLayout(String[][] roomMap) throws FileNotFoundException{

        for (int l = 0; l < roomMap.length; l++){

            for (int c = 0; c < roomMap[l].length; c++){
                System.out.print(roomMap[l][c] + " ");
            }

            System.out.println();
        }
    }


    /**
     * Function to calculate the room full capacity
     * @param path File path
     * @return full capacity
     * @throws FileNotFoundException
     */
    public static int roomFullCapacity(String path) throws FileNotFoundException{

        int fullCapacity = totalLinesMatrix(path) * totalColumnsMatrix(path);

        return fullCapacity;
    }


    /**
     * Function that counts number of empty seats and occupied seats.
     * @param path File path
     * @return Total of empty and occupied seats
     * @throws FileNotFoundException
     */
    public static int[] seats(String path) throws FileNotFoundException{

        String[][] matrix = matrix(path);

        int totalO = 0, totalX = 0;

        for (int line = 0; line < matrix.length; line++){
            for (int columns = 0; columns < matrix[0].length; columns++){

                if (matrix[line][columns].equals("0")){
                    totalO++;
                }

                if (matrix[line][columns].equals("1")){
                    totalX++;
                }
            }
        }

        return new int[]{totalO, totalX};
    }



    /**
     * Function to group tickets by film and display the three highest revenues.
     * @param path Ticket history file
     */
    public static void top3(String path) throws FileNotFoundException{
        if (totalLinesMatrix(path) <= 1){
            System.out.println("Sem vendas.");
            return;
        }

        String[][] sales = matrix(path);

        String[] films = new String[sales.length];

        int[] tickets = new int[sales.length];

        long[] revenue = new long[sales.length];

        int totalFilms = 0;

        for (int line = 1; line < sales.length; line++){

            String title = sales[line][5];

            int index = 0;

            while (index < totalFilms && !title.equals(films[index])){
                index++;
            }

            if (index == totalFilms){
                films[index] = title;
                totalFilms++;
            }

            // Keep the ticket count and revenue at the same index as the title.
            tickets[index]++;
            revenue[index] += Math.round(Double.parseDouble(sales[line][10]) * 100);
        }

        boolean[] printed = new boolean[totalFilms];

        for (int position = 1; position <= 3 && position <= totalFilms; position++){

            int best = -1;

            for (int film = 0; film < totalFilms; film++){
                if (printed[film] == false){

                    if (best == -1 || revenue[film] > revenue[best]){
                        best = film;
                    } else if (revenue[film] == revenue[best]){

                        if (films[film].compareToIgnoreCase(films[best]) < 0){
                            best = film;
                        }
                    }
                }
            }
            System.out.println(position + ". " + films[best] + " | " + tickets[best] + " bilhetes | " + String.format("%.2f", revenue[best] / 100.0) + " EUR");
            printed[best] = true;
        }
    }

    /**
     * Function to validate a number entered in the menu.
     * @return Number within the requested range, or -1 for an invalid answer.
     */
    public static int validValue(String text, int min, int max){
        try {
            int value = Integer.parseInt(text);
            if (value >= min && value <= max){
                return value;
            }
        } catch (NumberFormatException e){
            return -1;
        }
        return -1;
    }

    /**
     * Function to find the matrix line for a seat row.
     * @return Line index, or -1 if the row does not exist.
     */
    public static int seatRow(String letter, int totalLines){
        if (letter.length() == 1){
            int line = Character.toUpperCase(letter.charAt(0)) - 'A';
            if (line >= 0 && line < totalLines){
                return line;
            }
        }
        return -1;
    }

    /**
     * Function to mark a free seat in the reservation matrix.
     * @return True if the requested seat was reserved.
     */
    public static boolean reserveSeat(String[][] places, int line, int number){
        if (line < 0 || line >= places.length || number < 1 || number > places[line].length){
            return false;
        }
        int column = number - 1; // Seat 1 is stored in column 0.
        if (places[line][column].equals("0")){
            places[line][column] = "1";
            return true;
        }
        return false;
    }

    /**
     * Function to write the updated seats to the selected room file.
     * @param path Room file path
     */
    public static void saveRoom(String path, String[][] places) throws FileNotFoundException{
        try (java.io.PrintWriter file = new java.io.PrintWriter(path)){
            for (int line = 0; line < places.length; line++){
                for (int column = 0; column < places[line].length; column++){
                    if (column > 0){
                        file.print(";");
                    }
                    file.print(places[line][column]);
                }
                file.println();
            }
            if (file.checkError()){
                throw new IllegalStateException("Erro ao guardar a sala.");
            }
        }
    }

    /**
     * Function to clear the seats and save a confirmed room reset.
     * @return Number of occupied seats released.
     */
    public static int resetRoom(String path, String[][] places) throws FileNotFoundException{
        int released = 0;
        for (int line = 0; line < places.length; line++){
            for (int column = 0; column < places[line].length; column++){
                if (places[line][column].equals("1")){
                    released++;
                    places[line][column] = "0";
                }
            }
        }
        saveRoom(path, places);
        return released;
    }

    /**
     * Function to rank eligible films according to the customer's preferences.
     * @param path Film catalogue file
     */
    public static void movieRecomendation(String path, int age, String movieGender, int time, int year) throws FileNotFoundException{
        String[][] films = matrix(path);
        int[] points = new int[films.length];
        double[] rating = new double[films.length];
        for (int line = 1; line < films.length; line++){
            if (age < Integer.parseInt(films[line][6])){
                points[line] = -1; // Zero points is still eligible.
            } else {
                rating[line] = Double.parseDouble(films[line][7]);
                if (movieGender.equalsIgnoreCase(films[line][2])){
                    points[line] += 30;
                }
                if (time >= Integer.parseInt(films[line][5])){
                    points[line] += 20;
                }
                if (year <= Integer.parseInt(films[line][4])){
                    points[line] += 10;
                }
                if (rating[line] >= 8){
                    points[line] += 20;
                }
                if (rating[line] >= 9){
                    points[line] += 10;
                }
            }
        }
        for (int position = 1; position <= 3; position++){
            int best = -1;
            for (int line = 1; line < films.length; line++){
                if (points[line] >= 0){
                    if (best == -1 || points[line] > points[best]){
                        best = line;
                    } else if (points[line] == points[best]){
                        // Break a score tie by rating, then by title.
                        if (rating[line] > rating[best]){
                            best = line;
                        } else if (rating[line] == rating[best]){
                            if (films[line][1].compareToIgnoreCase(films[best][1]) < 0){
                                best = line;
                            }
                        }
                    }
                }
            }
            if (best == -1){
                if (position == 1){
                    System.out.println("Nenhum filme elegível.");
                }
                break;
            }
            System.out.println(position + ". " + films[best][1] + " | " + films[best][2] + " | "
                    + films[best][5] + " min | Classificação: " + rating[best] + " | " + points[best] + " pontos");
            points[best] = -1;
        }
    }

    /**
     * Function to draw different question indexes for one quiz.
     * @return Selected indexes excluding the header at line 0.
     */
    public static int[] quiz(Random rd, int totalLines, int quantity){
        if (quantity < 0 || quantity >= totalLines){
            throw new IllegalArgumentException("Quantidade de perguntas inválida.");
        }
        int[] selected = new int[quantity];
        boolean[] used = new boolean[totalLines];
        for (int question = 0; question < quantity; question++){
            int index;
            do {
                index = 1 + rd.nextInt(totalLines - 1);
            } while (used[index]);
            used[index] = true;
            selected[question] = index;
        }
        return selected;
    }

    /**
     * Function to calculate the success percentage and display the quiz result.
     */
    public static void quizResult(int correct, int total){
        double percent = 100.0 * correct / total;
        String grade;
        if (percent < 25){
            grade = "Só veio pelas pipocas";
        } else if (percent < 50){
            grade = "Só vê ao domingo à tarde";
        } else if (percent < 75){
            grade = "Cinéfilo de bancada";
        } else if (percent < 100){
            grade = "Spielberg da freguesia";
        } else {
            grade = "Óscar de Ouro";
        }
        System.out.println("Corretas: " + correct + "/" + total + " | Incorretas: " + (total - correct) + "/" + total);
        System.out.println("Percentagem de sucesso: " + String.format("%.2f", percent) + "%");
        System.out.println("Classificação: " + grade);
    }
}
