package com.library.app;

import com.library.service.LibraryService;
import com.library.service.RecommendationService;

import java.util.Scanner;

public class LibraryApp {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        LibraryService libraryService=new LibraryService();
        RecommendationService recommendationService=new RecommendationService();

        while(true)
        {
            System.out.println("\nSMART LIBRARY SYSTEM");
            System.out.println("1 Add Book");
            System.out.println("2 View Books");
            System.out.println("3 Borrow Book");
            System.out.println("4 Recommend Books By Genre");
            System.out.println("5 Exit");

            int choice=sc.nextInt();
            sc.nextLine();

            switch(choice)
            {

                case 1:
                    System.out.println("Enter title:");
                    String title=sc.nextLine();

                    System.out.println("Enter author:");
                    String author=sc.nextLine();

                    System.out.println("Enter genre:");
                    String genre=sc.nextLine();

                    libraryService.addBook(title,author,genre);
                    break;

                case 2:
                    libraryService.showBooks();
                    break;

                case 3:
                    System.out.println("Enter user id:");
                    int uid=sc.nextInt();

                    System.out.println("Enter book id:");
                    int bid=sc.nextInt();

                    libraryService.borrowBook(uid,bid);
                    break;

                case 4:
                    System.out.println("Enter preferred genre:");
                    String g=sc.nextLine();

                    recommendationService.recommendBooksByGenre(g);
                    break;

                case 5:
                    System.exit(0);

            }

        }

    }
}