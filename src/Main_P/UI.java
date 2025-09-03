package Main_P;

import Tools.Util;

import java.util.InputMismatchException;

public class UI {

    public static void startMenu() {

        System.out.println("1. Create");
        System.out.println("2. View");
        System.out.println("3. Search");
        System.out.println("4. Modify");
        System.out.println("5. Delete");
        System.out.println("6. Exit");

        boolean menuRunner = true;

        while (menuRunner) {

            try{

             switch (Util.intScan()){

                 case 1:
                    System.out.println("Inside case 1");
                 case 2:
                     System.out.println("Inside case 2");
                 case 3:
                     System.out.println("Inside case 3");
                 case 4:
                     System.out.println("Inside case 4");
                 case 5:
                     System.out.println("Inside case 5");
                 case 6:
                     menuRunner = false;
                     break;

                 default:

             }


            }
            catch(InputMismatchException e) {
                System.out.println("Error: " + e);
            }



        }
    }
}
