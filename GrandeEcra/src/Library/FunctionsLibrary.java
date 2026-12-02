package Library;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Random;
import java.util.Scanner;

public class FunctionsLibrary {

    /**
     * Function that will validate the user and password.
     *
     * @param path
     * @param password
     * @return true or false
     * @throws FileNotFoundException
     */
    public static boolean login(String path, String user, String password, String regex) throws FileNotFoundException {

        File fl = new File(path);
        Scanner sc = new Scanner(fl);

        // Reads the file while there are lines left to read.
        while (sc.hasNextLine()) {
            String currentPart = sc.nextLine();
            // Splits the line into fields using the separator passed as a parameter.
            String[] parts = currentPart.split(regex);

            // Checks both fields on the same line: username and password.
            if (user.equals(parts[0]) && password.equals(parts[1])) {
                return true;
            }
        }

        // Only reaches this point if no matching credentials were found.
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
            // Reads and prints one line at a time.
            System.out.println(sc.nextLine());
        }

        sc.close();
    }


    /**
     * Function that counts the total number of lines in the file
     *
     * @param path
     * @return Total number of lines
     * @throws FileNotFoundException
     */
    public static int totalLines(String path) throws FileNotFoundException {

        File fl = new File(path);
        Scanner sc = new Scanner(fl);

        // Skips the header to count only the records.
        sc.nextLine();

        int total = 0;

        while (sc.hasNextLine()) {
            sc.nextLine();

            // Increments the counter for each record read.
            total++;
        }

        return total;
    }


    /**
     * Function that calculates the total revenue
     *
     * @param path
     * @return Total revenue
     * @throws FileNotFoundException
     */
    public static double totalRevenue(String path, int index, String regex) throws FileNotFoundException {

        File fl = new File(path);
        Scanner sc = new Scanner(fl);

        // Skips the header before converting numeric values.
        sc.nextLine();

        String line;

        double total = 0;

        while (sc.hasNextLine()) {
            line = sc.nextLine();
            String[] parts = line.split(regex);

            // Converts the field at the specified index to double and adds it to the total.
            total += Double.parseDouble(parts[index]);
        }

        return total;
    }


    /**
     * Function that calculates the average Ticket price
     *
     * @param path
     * @return average price
     * @throws FileNotFoundException
     */
    public static double averageTicketPrice(String path, int index, String regex) throws FileNotFoundException {

        File fl = new File(path);
        Scanner sc = new Scanner(fl);

        // Reuses two functions: total revenue divided by the number of records.
        double average = totalRevenue(path, index, regex) / (totalLines(path));

        return average;
    }


    /**
     * Function that calculates the individual total revenue for each room
     *
     * @param path
     * @return Array containing the total revenue for each room
     * @throws FileNotFoundException
     */
    public static double[] roomsRevenue(String path, String regex) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);

        // Skips the sales history header.
        sc.nextLine();

        double mar = 0;
        double sol = 0;
        double terra = 0;

        while (sc.hasNextLine()) {
            String currentPart = sc.nextLine();
            String[] parts = currentPart.split(regex);

            // Index 6 identifies the room; index 10 contains the ticket price.
            if (parts[6].equals("Mar")) {
                mar += Double.parseDouble(parts[10]);
            }

            if (parts[6].equals("Sol")) {
                sol += Double.parseDouble(parts[10]);
            }

            if (parts[6].equals("Terra")) {
                terra += Double.parseDouble(parts[10]);
            }
        }

        // Returns the three totals in an array: Mar (0), Sol (1), Terra (2).
        return new double[]{mar, sol, terra};

    }


    /**
     * Function that counts the individual total sold tickets for each room.
     *
     * @param path File path
     * @return Array containing the total sales for each room
     * @throws FileNotFoundException
     */
    public static int[] totalTicketsRooms(String path, String regex) throws FileNotFoundException {

        File file = new File(path);
        Scanner sc = new Scanner(file);

        // Skips the header so it is not counted as a sale.
        sc.nextLine();

        int mar = 0;
        int sol = 0;
        int terra = 0;

        while (sc.hasNextLine()) {
            String currentPart = sc.nextLine();
            String[] parts = currentPart.split(regex);

            // Each record matching the room represents one ticket sold.
            if (parts[6].equals("Mar")) {
                mar++;
            }

            if (parts[6].equals("Sol")) {
                sol++;
            }

            if (parts[6].equals("Terra")) {
                terra++;
            }
        }

        // The order of the results identifies each room by its index.
        return new int[]{mar, sol, terra};
    }


    /**
     * Function that counts the total sold tickets for each movie.
     *
     * @param path  File path
     * @param movie Movie tittle
     * @return Total tickets sold
     * @throws FileNotFoundException
     */
    public static int totalTicketsMovie(String path, String movie) throws FileNotFoundException {

        File file = new File(path);
        Scanner sc = new Scanner(file);

        sc.nextLine();

        int tickets = 0;

        while (sc.hasNextLine()) {
            String currentPart = sc.nextLine();
            String[] parts = currentPart.split(";");

            // Compares the given title with the title field in the sales history.
            if (parts[5].equals(movie)) {
                tickets++;
            }

        }

        return tickets;
    }


    /**
     * Function that count the revenue of a movie
     *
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

            // Adds only the ticket prices for the selected movie.
            if (parts[5].equals(movie)) {
                revenue += Double.parseDouble(parts[10]);
            }

        }

        // Returns an array with one element: the accumulated revenue.
        return new double[]{revenue};

    }


    /**
     * Function that create a fake user registration and displays it in the console.
     */
    public static void userRegistration() {
        Scanner input = new Scanner(System.in);

        // Temporarily stores the data entered by the customer.
        String name, cellphoneNumber, email;

        System.out.print("Nome: ");
        name = input.next();

        System.out.print("Contato telefônico: ");
        cellphoneNumber = input.next();

        System.out.print("Email: ");
        email = input.next();

        // Simulates registration: the data is displayed but not saved to a file.
        System.out.println("\nCliente inserido com sucesso! ");

        System.out.println("\n*-*-*-*-*-*-*-*-* DADOS DO CLIENTE *-*-*-*-*-*-*-*-*");

        System.out.println(name);
        System.out.println(cellphoneNumber);
        System.out.println(email);

    }


    /**
     * Function that displays all movies of the movie genre chosen by the user. Ignores the index[0] (idFilme).
     *
     * @param file
     * @param filmGenre
     * @throws FileNotFoundException
     */
    public static void filmResearch(String file, String filmGenre, String regex) throws FileNotFoundException {
        File fl = new File(file);
        Scanner sc = new Scanner(fl);

        // Flag indicating whether at least one movie matches the genre.
        boolean found = false;

        while (sc.hasNextLine()) {
            String currentPart = sc.nextLine();
            String[] parts = currentPart.split(regex);

            // Compares genres without distinguishing uppercase and lowercase letters.
            if (filmGenre.equalsIgnoreCase(parts[2])) {
                // Starts at index 1 to skip the movie ID.
                for (int i = 1; i < parts.length; i++) {
                    System.out.print(parts[i] + " ");
                }
                System.out.println();

                found = true;
            }
        }

        // Displays the message only if no match was found.
        if (found == false) {
            System.out.println("Nenhum filme encontrado neste gênero. ");
        }
    }


    /**
     * Function that counts the total number of columns in the file.
     *
     * @param path
     * @return Total number of columns
     * @throws FileNotFoundException
     */
    public static int totalColumnsMatrix(String path) throws FileNotFoundException {
        File fl = new File(path);
        Scanner sc = new Scanner(fl);

        // Uses the first line to determine the number of columns.
        String firstLine = sc.nextLine();
        String[] separateLine = firstLine.split(";");

        // The number of elements after splitting is the number of columns.
        return separateLine.length;

    }


    /**
     * Function that counts the total number of lines on the matrix in the file.
     *
     * @param path
     * @return Total number of lines
     * @throws FileNotFoundException
     */
    public static int totalLinesMatrix(String path) throws FileNotFoundException {
        File fl = new File(path);
        Scanner sc = new Scanner(fl);


        // Counts all lines, including the header if present.
        int totalLines = 0;

        while (sc.hasNextLine()) {
            sc.nextLine();

            totalLines++;
        }

        return totalLines;
    }


    /**
     * Function that  puts the files content into a matrix.
     *
     * @param path
     * @return The file content in a matrix.
     * @throws FileNotFoundException
     */
    public static String[][] matrix(String path) throws FileNotFoundException {

        // Gets the dimensions before creating the matrix.
        int totalLines = totalLinesMatrix(path);
        int totalColumns = totalColumnsMatrix(path);

        String[][] matrix = new String[totalLines][totalColumns];

        File fl = new File(path);
        Scanner sc = new Scanner(fl);

        // Tracks the matrix row where the file data will be stored.
        int matrixLine = 0;

        while (sc.hasNextLine()) {
            String currentLine = sc.nextLine();
            // Splits the current line into an array of fields.
            String[] separateLine = currentLine.split(";");

            // Loops through the fields and stores each in its corresponding column.
            for (int i = 0; i < separateLine.length; i++) {
                matrix[matrixLine][i] = separateLine[i];
            }

            // Moves to the next matrix row after filling the current one.
            matrixLine++;
        }
        return matrix;
    }


    /**
     * Function that add header and rows in a matrix.
     *
     * @param path File path
     * @return Matrix with header and rows
     * @throws FileNotFoundException
     */
    public static String[][] matrixHeaders(String path) throws FileNotFoundException {

        // Loads the original matrix before adding the headers.
        String[][] matrix = matrix(path);

        int totalLines = matrix.length + 1; // How many lines the new matrix will have and add +1 to reserves the header space.
        int totalColumns = matrix[0].length + 1; // How many columns the new matrix will have and add +1 to reserves the header space.

        String[][] matrixHeaders = new String[totalLines][totalColumns];
        matrixHeaders[0][0] = " "; //Puts a space in the first position to separate the 2 headers.

        // The outer loop goes through the rows and the inner loop goes through the columns.
        for (int line = 0; line < totalLines; line++) {
            for (int column = 0; column < totalColumns; column++) {

                if (line == 0 && column > 0) { //Verify that's on the first line and verify that's not on the first column.
                    // Numbers the seats starting at 1.
                    matrixHeaders[0][column] = String.valueOf(column);
                }

                if (column == 0 && line > 0) { //Verify that's on the first column and verify that's not on the first line.
                    // Adds an offset to the character A to generate the row letters.
                    matrixHeaders[line][0] = String.valueOf((char) ('A' + line - 1));  //Converts the number for a char
                }

                if (line > 0 && column > 0) { //Verify if the current position is outside the header lines and columns.

                    // Subtracts 1 from both indexes because the new matrix has an extra row and column.
                    if (matrix[line - 1][column - 1].equals("0")) { //Changes the zeros to the letter O
                        matrixHeaders[line][column] = "O";
                    }

                    if (matrix[line - 1][column - 1].equals("1")) { //Changes the 1 to the letter X
                        matrixHeaders[line][column] = "X";
                    }
                }
            }
        }

        return matrixHeaders;
    }


    /**
     * Function that prints the room map in the console.
     *
     * @param roomMap matrix to be print
     * @throws FileNotFoundException
     */
    public static void roomLayout(String[][] roomMap) throws FileNotFoundException {

        // Loops through each row of the room map.
        for (int l = 0; l < roomMap.length; l++) {

            for (int c = 0; c < roomMap[l].length; c++) {
                System.out.print(roomMap[l][c] + " ");
            }

            // Starts a new line only after printing all columns in the current row.
            System.out.println();
        }
    }


    /**
     * Function to calculate the room full capacity
     *
     * @param path File path
     * @return full capacity
     * @throws FileNotFoundException
     */
    public static int roomFullCapacity(String path) throws FileNotFoundException {

        // Multiplies the number of rows by the number of seats per row.
        int fullCapacity = totalLinesMatrix(path) * totalColumnsMatrix(path);

        return fullCapacity;
    }


    /**
     * Function that counts number of empty seats and occupied seats.
     *
     * @param path File path
     * @return Total of empty and occupied seats
     * @throws FileNotFoundException
     */
    public static int[] seats(String path) throws FileNotFoundException {

        String[][] matrix = matrix(path);

        // Keeps separate counters for free and occupied seats.
        int totalO = 0, totalX = 0;

        for (int line = 0; line < matrix.length; line++) {
            for (int columns = 0; columns < matrix[0].length; columns++) {

                if (matrix[line][columns].equals("0")) {
                    totalO++;
                }

                if (matrix[line][columns].equals("1")) {
                    totalX++;
                }
            }
        }

        // Index 0 stores free seats and index 1 stores occupied seats.
        return new int[]{totalO, totalX};
    }


    /**
     * Function to group tickets by film and display the three highest revenues.
     *
     * @param path Ticket history file
     */
    public static void top3(String path) throws FileNotFoundException {
        // Exits the function if the file contains only a header or no lines.
        if (totalLinesMatrix(path) <= 1) {
            System.out.println("Sem vendas.");
            return;
        }

        String[][] sales = matrix(path);

        // The three arrays are parallel: the same index represents the same movie.
        String[] films = new String[sales.length];

        int[] tickets = new int[sales.length];

        long[] revenue = new long[sales.length];

        // Counts only the distinct movie titles already stored.
        int totalFilms = 0;

        // Starts at row 1 to skip the sales header.
        for (int line = 1; line < sales.length; line++) {

            String title = sales[line][5];

            int index = 0;

            // Searches the stored movie titles until a match is found or the end is reached.
            while (index < totalFilms && !title.equals(films[index])) {
                index++;
            }

            // Adds a new movie if the end is reached without finding a match.
            if (index == totalFilms) {
                films[index] = title;
                totalFilms++;
            }

            // Keep the ticket count and revenue at the same index as the title.
            tickets[index]++;
            // Converts euros to cents and rounds them to accumulate integer values.
            revenue[index] += (Double.parseDouble(sales[line][10]) * 100);
        }

        // Marks movies already displayed to avoid repeating them in the ranking.
        boolean[] printed = new boolean[totalFilms];

        // Displays up to three movies, or fewer if there are fewer distinct titles.
        for (int position = 1; position <= 3 && position <= totalFilms; position++) {

            // -1 means no candidate has been selected in this iteration yet.
            int best = -1;

            for (int film = 0; film < totalFilms; film++) {
                if (printed[film] == false) {

                    // Selects the first valid candidate or replaces it with one with higher revenue.
                    if (best == -1 || revenue[film] > revenue[best]) {
                        best = film;
                    } else if (revenue[film] == revenue[best]) {

                        // If revenues are equal, selects the title that comes first alphabetically.
                        if (films[film].compareToIgnoreCase(films[best]) < 0) {
                            best = film;
                        }
                    }
                }
            }
            // Divides cents by 100.0 to convert back to euros and formats to two decimal places.
            System.out.println(position + ". " + films[best] + " | " + tickets[best] + " bilhetes | " + String.format("%.2f", revenue[best] / 100.0) + " EUR");
            printed[best] = true;
        }
    }

    /**
     * Function to validate a number entered in the menu.
     *
     * @return Number within the requested range, or -1 for an invalid answer.
     */
    public static int validValue(String text, int min, int max) {
        try {
            // Tries to convert the entered text to an integer.
            int value = Integer.parseInt(text);
            if (value >= min && value <= max) {
                return value;
            }
            // Catches inputs that cannot be converted to int.
        } catch (NumberFormatException e) {
            return -1;
        }
        // Also returns -1 when the number is outside the allowed range.
        return -1;
    }

    /**
     * Function to find the matrix line for a seat row.
     *
     * @return Line index, or -1 if the row does not exist.
     */
    public static int seatRow(String letter, int totalLines) {
        if (letter.length() == 1) {
            // Converts the letter to an index: A = 0, B = 1, C = 2, etc.
            int line = Character.toUpperCase(letter.charAt(0)) - 'A';
            if (line >= 0 && line < totalLines) {
                return line;
            }
        }
        return -1;
    }

    /**
     * Function to mark a free seat in the reservation matrix.
     *
     * @return True if the requested seat was reserved.
     */
    public static boolean reserveSeat(String[][] places, int line, int number) {
        // Checks the bounds before accessing the seat in the matrix.
        if (line < 0 || line >= places.length || number < 1 || number > places[line].length) {
            return false;
        }
        int column = number - 1; // Seat 1 is stored in column 0.
        // Only changes the seat if it is free (0); 1 represents an occupied seat.
        if (places[line][column].equals("0")) {
            places[line][column] = "1";
            return true;
        }
        return false;
    }

    /**
     * Function to write the updated seats to the selected room file.
     *
     * @param path Room file path
     */
    public static void saveRoom(String path, String[][] places) throws FileNotFoundException {
        // Opens the file for writing, replacing its contents; closes it automatically at the end of the try block.
        PrintWriter file = new PrintWriter(path);
            for (int line = 0; line < places.length; line++) {
                for (int column = 0; column < places[line].length; column++) {
                    // Writes the separator before each column except the first.
                    if (column > 0) {
                        file.print(";");

                        file.print(places[line][column]);
                    }
                    // Ends the file line after writing all seats in the row.
                    file.println();
                }
                // Checks whether a writing error occurred.
                if (file.checkError()) {
                    throw new IllegalStateException("Erro ao guardar a sala.");
                }
            }
        }

        /**
         * Function to clear the seats and save a confirmed room reset.
         * @return Number of occupied seats released.
         */
        public static int resetRoom (String path, String[][]places) throws FileNotFoundException {
            int released = 0;
            for (int line = 0; line < places.length; line++) {
                for (int column = 0; column < places[line].length; column++) {
                    // Counts only occupied seats and marks them as free.
                    if (places[line][column].equals("1")) {
                        released++;
                        places[line][column] = "0";
                    }
                }
            }
            // Saves the updated matrix to the room file.
            saveRoom(path, places);
            return released;
        }

        /**
         * Function to rank eligible films according to the customer's preferences.
         * @param path Film catalogue file
         */
        public static void movieRecomendation (String path,int age, String movieGender,int time, int year) throws
        FileNotFoundException {
            String[][] films = matrix(path);
            // The array indexes correspond to the rows of the movie matrix.
            int[] points = new int[films.length];
            double[] rating = new double[films.length];
            for (int line = 1; line < films.length; line++) {
                // Excludes movies whose minimum age is higher than the customer's age.
                if (age < Integer.parseInt(films[line][6])) {
                    points[line] = -1; // Zero points is still eligible.
                } else {
                    rating[line] = Double.parseDouble(films[line][7]);
                    // Adds 30 points if the genre matches the preference.
                    if (movieGender.equalsIgnoreCase(films[line][2])) {
                        points[line] += 30;
                    }
                    // Adds 20 points if the movie duration does not exceed the available time.
                    if (time >= Integer.parseInt(films[line][5])) {
                        points[line] += 20;
                    }
                    // Adds 10 points if the release year is equal to or later than the given year.
                    if (year <= Integer.parseInt(films[line][4])) {
                        points[line] += 10;
                    }
                    // Rating points are cumulative: a rating of 9 earns 30 points.
                    if (rating[line] >= 8) {
                        points[line] += 20;
                    }
                    if (rating[line] >= 9) {
                        points[line] += 10;
                    }
                }
            }
            // Repeats the search for the best candidate up to three times.
            for (int position = 1; position <= 3; position++) {
                int best = -1;
                for (int line = 1; line < films.length; line++) {
                    // Skips movies excluded by age or already displayed.
                    if (points[line] >= 0) {
                        // Selects the movie with the highest score among eligible candidates.
                        if (best == -1 || points[line] > points[best]) {
                            best = line;
                        } else if (points[line] == points[best]) {
                            // Break a score tie by rating, then by title.
                            if (rating[line] > rating[best]) {
                                best = line;
                            } else if (rating[line] == rating[best]) {
                                if (films[line][1].compareToIgnoreCase(films[best][1]) < 0) {
                                    best = line;
                                }
                            }
                        }
                    }
                }
                // Stops the ranking loop if there are no more candidates.
                if (best == -1) {
                    if (position == 1) {
                        System.out.println("Nenhum filme elegível.");
                    }
                    break;
                }
                System.out.println(position + ". " + films[best][1] + " | " + films[best][2] + " | "
                        + films[best][5] + " min | Classificação: " + rating[best] + " | " + points[best] + " pontos");
                // Marks the displayed movie as excluded to avoid repeating it.
                points[best] = -1;
            }
        }

        /**
         * Function to draw different question indexes for one quiz.
         * @return Selected indexes excluding the header at line 0.
         */
        public static int[] quiz (Random rd,int totalLines, int quantity){
            // Validates the quantity, considering that row 0 is the header.
            if (quantity < 0 || quantity >= totalLines) {
                throw new IllegalArgumentException("Quantidade de perguntas inválida.");
            }
            int[] selected = new int[quantity];
            // Each position indicates whether the question at that index has already been selected.
            boolean[] used = new boolean[totalLines];
            for (int question = 0; question < quantity; question++) {
                int index;
                do {
                    // Draws an index between 1 and totalLines - 1, excluding the header.
                    index = 1 + rd.nextInt(totalLines - 1);
                    // Repeats the draw while the index has already been used.
                } while (used[index]);
                // Marks the index as used and stores it in the question array.
                used[index] = true;
                selected[question] = index;
            }
            return selected;
        }

        /**
         * Function to calculate the success percentage and display the quiz result.
         */
        public static void quizResult ( int correct, int total){
            // Uses 100.0 to ensure floating-point division.
            double percent = 100.0 * correct / total;
            String grade;
            // Checks the ranges in ascending order; only one branch is executed.
            if (percent < 25) {
                grade = "Só veio pelas pipocas";
            } else if (percent < 50) {
                grade = "Só vê ao domingo à tarde";
            } else if (percent < 75) {
                grade = "Cinéfilo de bancada";
            } else if (percent < 100) {
                grade = "Spielberg da freguesia";
            } else {
                grade = "Óscar de Ouro";
            }
            // Calculates incorrect answers by subtracting correct answers from the total.
            System.out.println("Corretas: " + correct + "/" + total + " | Incorretas: " + (total - correct) + "/" + total);
            System.out.println("Percentagem de sucesso: " + String.format("%.2f", percent) + "%");
            System.out.println("Classificação: " + grade);
        }
    }