package com.videorental;

import org.junit.Test;
import org.junit.jupiter.api.Assertions;

public class CustomerTest {
    @Test
    public void sample(){
        Customer customer = new Customer("Sejin");

        customer.addRental(
                new Rental(new Movie("title", Movie.REGULAR)
                        , 10));
        customer.addRental(
                new Rental(new Movie("헤일메리", Movie.NEW_RELEASE)
                        ,55));
        String receipt = customer.statement();
        System.out.println(receipt);
        Assertions.assertEquals(
                "Rental Record for Sejin\n" +
                        "\t14.0(title)\n" +
                        "\t165.0(헤일메리)\n" +
                        "Amount owed is 179.0\n" +
                        "You earned 3 frequent renter pointers", receipt
        );
    }

    @Test
    public void returnNewCustomer(){
        Customer customer = new Customer("Yongchan");
        Assertions.assertNotNull(customer);
    }

    @Test
    public void statementForNoRental(){
        // arrange
        Customer customer = new Customer("Yongchan");

        // act
        String statement = customer.statement();

        // assert
        Assertions.assertEquals("Rental Record for Yongchan\n"
            +"Amount owed is 0.0\n"
            +"You earned 0 frequent renter pointers", statement);
    }

    @Test
    public void statementForRegularMovieRentalForLessThan3Days(){
        // arrange
        Customer customer = new Customer("Yongchan");
        Movie movie = new Movie("Jurassic Park", Movie.REGULAR);
        int daysRented = 2;
        Rental rental = new Rental(movie, daysRented);
        customer.addRental(rental);

        // act
        String statement = customer.statement();

        // assert
        Assertions.assertEquals("Rental Record for Yongchan\n"
                +"\t2.0(Jurassic Park)\n"
                +"Amount owed is 2.0\n"
                +"You earned 1 frequent renter pointers", statement);
    }
    @Test
    public void statementForRegularMovieRentalForMoreThan2Days(){
        // arrange
        Customer customer = new Customer("Yongchan");
        Movie movie = new Movie("Jurassic Park", Movie.REGULAR);
        int daysRented = 3;
        Rental rental = new Rental(movie, daysRented);
        customer.addRental(rental);

        // act
        String statement = customer.statement();

        // assert
        Assertions.assertEquals("Rental Record for Yongchan\n"
                +"\t3.5(Jurassic Park)\n"
                +"Amount owed is 3.5\n"
                +"You earned 1 frequent renter pointers", statement);
    }
    @Test
    public void statementForNewReleaseMovie(){
        // arrange
        Customer customer = new Customer("Yongchan");
        Movie movie = new Movie("Project Hail Mary", Movie.NEW_RELEASE);
        int daysRented = 1;
        Rental rental = new Rental(movie, daysRented);
        customer.addRental(rental);

        // act
        String statement = customer.statement();

        // assert
        Assertions.assertEquals("Rental Record for Yongchan\n"
                +"\t3.0(Project Hail Mary)\n"
                +"Amount owed is 3.0\n"
                +"You earned 1 frequent renter pointers", statement);
    }
    @Test
    public void statementForChildrensMovieRentalMoreThan3Days(){
        // arrange
        Customer customer = new Customer("Yongchan");
        Movie movie = new Movie("Pokemon", Movie.CHILDRENS);
        int daysRented = 4;
        Rental rental = new Rental(movie, daysRented);
        customer.addRental(rental);

        // act
        String statement = customer.statement();

        // assert
        Assertions.assertEquals("Rental Record for Yongchan\n"
                +"\t3.0(Pokemon)\n"
                +"Amount owed is 3.0\n"
                +"You earned 1 frequent renter pointers", statement);
    }
    @Test
    public void statementForChildrensMovieRentalLessThan4Days(){
        // arrange
        Customer customer = new Customer("Yongchan");
        Movie movie = new Movie("Pokemon", Movie.CHILDRENS);
        int daysRented = 3;
        Rental rental = new Rental(movie, daysRented);
        customer.addRental(rental);

        // act
        String statement = customer.statement();

        // assert
        Assertions.assertEquals("Rental Record for Yongchan\n"
                +"\t1.5(Pokemon)\n"
                +"Amount owed is 1.5\n"
                +"You earned 1 frequent renter pointers", statement);
    }
    @Test
    public void statementForNewReleaseMovieRentalMoreThan1Day(){
        // arrange
        Customer customer = new Customer("Yongchan");
        Movie movie = new Movie("Project Hail Mary", Movie.NEW_RELEASE);
        int daysRented = 2;
        Rental rental = new Rental(movie, daysRented);
        customer.addRental(rental);

        // act
        String statement = customer.statement();

        // assert
        Assertions.assertEquals("Rental Record for Yongchan\n"
                +"\t6.0(Project Hail Mary)\n"
                +"Amount owed is 6.0\n"
                +"You earned 2 frequent renter pointers", statement);
    }
    @Test
    public void statementForFewMovieRental(){
        // arrange
        Customer customer = new Customer("Yongchan");
        Movie regularMovie = new Movie("Jurassic Park", Movie.REGULAR);
        Movie newReleaseMovie = new Movie("Project Hail Mary", Movie.NEW_RELEASE);
        Movie childrensMovie = new Movie("Pokemon", Movie.CHILDRENS);
        customer.addRental(new Rental(regularMovie, 1));
        customer.addRental(new Rental(newReleaseMovie, 4));
        customer.addRental(new Rental(childrensMovie, 4));

        String statement = customer.statement();

        Assertions.assertEquals("Rental Record for Yongchan\n"
                +"\t2.0(Jurassic Park)\n"
                +"\t12.0(Project Hail Mary)\n"
                +"\t3.0(Pokemon)\n"
                +"Amount owed is 17.0\n"
                +"You earned 4 frequent renter pointers", statement);
    }
}
