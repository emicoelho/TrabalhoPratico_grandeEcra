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
    public static boolean login(String file, String user, String password) throws FileNotFoundException {

        File fl = new File(file);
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




}
