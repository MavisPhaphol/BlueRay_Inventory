import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner userInput=new Scanner(System.in);
        BlueRayCollection blueRayCollection=new BlueRayCollection();
        int menuOption=-1;
        while (menuOption!=0){
            System.out.println("0. Quit\n1. Add BlueRay to collection\n2. See collection");
            menuOption=userInput.nextInt();
            if(menuOption==1){
                userInput.nextLine();
                System.out.println("What is the title?");
                String title=userInput.nextLine();
                System.out.println("What is the director?");
                String director=userInput.nextLine();
                System.out.println("What is the year of release?");
                int year=userInput.nextInt();
                System.out.println("What is the cost?");
                double cost=userInput.nextDouble();
                System.out.println();
                blueRayCollection.add(title,director,year,cost);
            }
            else if(menuOption==2){
                blueRayCollection.show_all();
                System.out.println();
            }
        }
    }
}