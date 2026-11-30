package Library;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FunctionsLibrary {

    /**
     * Function that will validate the user and password.
     * @param file
     * @param user
     * @param password
     * @return true or false
     * @throws FileNotFoundException
     */
    public static boolean login(String path, String user, String password) throws FileNotFoundException {

        File fl = new File(path);
        Scanner sc = new Scanner(fl);

        while (sc.hasNextLine()) {
            String currentPart = sc.nextLine();
            String[] parts = currentPart.split(";"); //Mudar o regex pra um parâmetro?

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

        File file = new File(path);
        Scanner sc = new Scanner(file);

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

        File file = new File(path);
        Scanner sc = new Scanner(file);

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
    public static double totalRevenue(String path, int index) throws FileNotFoundException{

        File file = new File(path);
        Scanner sc = new Scanner(file);

        sc.nextLine();

        String line;

        double total = 0;

        while (sc.hasNextLine()){
            line = sc.nextLine();
            String[] parts = line.split(";");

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
    public static double averageTicketPrice(String path) throws FileNotFoundException{

        File file = new File(path);
        Scanner sc = new Scanner(file);

        double average = 0;

        //average = totalRevenue(path) / (totalLines(path)); //Deixar só com 2 casas decimais

        return average;
    }


    /**
     * Function that calculates the individual total revenue for each room
     * @param path
     * @return Array containing the total revenue for each room
     * @throws FileNotFoundException
     */
    public static double[] roomsRevenue(String path) throws FileNotFoundException{
        File file = new File(path);
        Scanner sc = new Scanner(file);

        sc.nextLine();

        double mar = 0;
        double sol = 0;
        double terra = 0;

        while (sc.hasNextLine()){
            String currentPart = sc.nextLine();
            String[] parts = currentPart.split(";");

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
     * Function that counts the individual total sales of tickets for each room
     * @param path
     * @return Array containing the total sales for each room
     * @throws FileNotFoundException
     */
    public static int[] totalTicketsRooms(String path) throws FileNotFoundException{

        File file = new File(path);
        Scanner sc = new Scanner(file);

        sc.nextLine();

        int mar = 0;
        int sol = 0;
        int terra = 0;

        while (sc.hasNextLine()){
            String currentPart = sc.nextLine();
            String[] parts = currentPart.split(";");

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
    public static void filmResearch(String file, String filmGenre) throws FileNotFoundException {
        File fl = new File(file);
        Scanner sc = new Scanner(fl);

        boolean found = false;

        while (sc.hasNextLine()) {
            String currentPart = sc.nextLine();
            String[] parts = currentPart.split(";"); //Mudar o regex pra um parâmetro?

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
     * Function that puts the files in a matrix.
     * @param path
     * @return Matrix with file content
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
     * Function that prints the room map in the console.
     * @param roomMap matrix to be print
     * @throws FileNotFoundException
     */
    public static void roomLayout(String[][] roomMap) throws FileNotFoundException{

        for (int l = 0; l < roomMap.length; l++){

            for (int c = 0; c < roomMap[l].length; c++){
                System.out.print(roomMap[l][c] + "\t | ");
            }

            System.out.println();
        }
    }



    public static void movieRecomendation(String[][] matrix, String age, String gender, String time, String year) {

        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Time: " + time);
        System.out.println("Year: " + year);

        for (int i = 0; i < matrix.length; i++){

            if (matrix[i][6].equals(age)){
                System.out.println(matrix[i][1] + "|" + matrix[i][0]);
            }
        }










    }


















}
