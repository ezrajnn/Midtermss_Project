import Movie.Select;
import Movie.Type;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

            Select movie_1 = new Select(1,"Harry Potter and the Prisoner of Azkaban", "350");
            Select movie_2 = new Select(2,"Harry Potter and the Goblet of Fire", "390");
            Select movie_3 = new Select(3,"Harry Potter and the Half-Blood Prince", "350");
            Select movie_4 = new Select(4,"Harry Potter and the Order of the Phoenix", "300");
            Select movie_5 = new Select(5,"Harry Potter and the Deathly Hallows", "450");

        System.out.println("Welcome to the Harry Potter Movie Ticketing Program");
        System.out.println(movie_1.getId() + ".) " + movie_1.getName() + " | " + "Price: " + movie_1.getPrice());
        System.out.println(movie_2.getId() + ".) " + movie_2.getName() + " | " + "Price: " + movie_2.getPrice());
        System.out.println(movie_3.getId() + ".) " + movie_3.getName() + " | " + "Price: " + movie_3.getPrice());
        System.out.println(movie_4.getId() + ".) " + movie_4.getName() + " | " + "Price: " + movie_4.getPrice());
        System.out.println(movie_5.getId() + ".) " + movie_5.getName() + " | " + "Price: " + movie_5.getPrice());


        System.out.println("Input choice: ");
        int choice = scnr.nextInt();

        System.out.println("Choose movie type: " + "\n" + "1.) IMAX" + " " + "2.) 3D" + " " + "3.) IMAX3D" );

        int type = scnr.nextInt();



switch (choice) {

    case 1:
        System.out.println(movie_1.getId() + ".) " + movie_1.getName() + " " + "Price: " + movie_1.getPrice());


        System.out.println("You chose: " + type + scnr.nextLine());

        break;

    case 2:
        System.out.println(movie_2.getId() + ".) " + movie_2.getName() + " " + "Price: " + movie_2.getPrice());


        System.out.println("You chose: " + type + scnr.nextLine());

        break;

    case 3:
        System.out.println(movie_3.getId() + ".) " + movie_3.getName() + " " + "Price: " + movie_3.getPrice());


        System.out.println("You chose: " + type + scnr.nextLine());

        break;

    case 4:
        System.out.println(movie_4.getId() + ".) " + movie_4.getName() + " " + "Price: " + movie_4.getPrice());


        System.out.println("You chose: " + type + scnr.nextLine());


        break;

    case 5:
        System.out.println(movie_5.getId() + ".) " + movie_5.getName() + " " + "Price: " + movie_5.getPrice());


        System.out.println("You chose: " + type + scnr.nextInt());
break;
}
        Type type_1 = new Type("IMAX", "100");
        Type type_2 = new Type("3D","200");
        Type type_3 = new Type("IMAX 3D", "250");
        String [] tayp1 = {type_1.getName(), type_1.getPrice()} ;
        String [] tayp2 = {type_2.getName(), type_2.getPrice()};
        String [] tayp3 = {type_3.getName(), type_3.getPrice()};


        if (type==1) {
    System.out.println(tayp1[0] + " " + "Price: " +tayp1[1]);

}

else if (type==2) {
    System.out.println(tayp2[0] + " " + "Price: " + tayp2[1]);
}
else if (type==3) {
    System.out.println(tayp3[0] + " " + "Price: " + tayp3[1]);
}
else {
    System.out.println("ERROR");
        }


        System.out.println("Quantity of Ticket(s)" );
        type = type + scnr.nextInt();
        System.out.println("Tickets Quantity: " + type);



    }
}
