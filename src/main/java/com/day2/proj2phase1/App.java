package com.day2.proj2phase1;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        User user1 = new User(1, "Adam", "adam@gmail.com");
        User user2 = new User(2, "Sam", "sam@gmail.com");

        Ticket ticket1 = new Ticket(1, "Issue with payment system", "There is an issue witht the payment system for users in Australia.", "Severe", user1);
        Ticket ticket2 = new Ticket(1, "Issue with login system", "There is an issue witht the login system for users who are trying to login after crating an account.", "Severe", user2);
        Ticket ticket3 = new Ticket(1, "Bug in product creation", "There is a bug in the product creation page", "Mild", user1);

        ticket1.displayDetails();
        ticket2.displayDetails();
        ticket3.displayDetails();
    }
}
