package com.videorental;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class CustomerTest {
    public static final String NAME = "Yongchan";
    public static final String TITLE = "Title";
    Customer customer = new Customer(NAME);

    private Rental createRentalFor(int daysRented, int priceCode) {
        Movie movie = getMovie(priceCode);
        Rental rental = new Rental(movie, daysRented);
        return rental;
    }

    private Movie getMovie(int priceCode) {
        switch (priceCode){
            case Movie.REGULAR:
                return new RegularMovie(TITLE);
            case Movie.NEW_RELEASE:
                return new NewReleaseMovie(TITLE);
            case Movie.CHILDRENS:
                return new ChildrenMovie(TITLE);
            default:
                return null;
        }
    }

//    @Test
//    public void sample(){
//        Customer customer = new Customer("Sejin");
//
//        customer.addRental(
//                new Rental(new Movie("title", Movie.REGULAR)
//                        , 10));
//        customer.addRental(
//                new Rental(new Movie("헤일메리", Movie.NEW_RELEASE)
//                        ,55));
//        String receipt = customer.statement();
//        System.out.println(receipt);
//        Assertions.assertEquals(
//                "Rental Record for Sejin\n" +
//                        "\t14.0(title)\n" +
//                        "\t165.0(헤일메리)\n" +
//                        "Amount owed is 179.0\n" +
//                        "You earned 3 frequent renter pointers", receipt
//        );
//    }

    @Test
    public void returnNewCustomer(){
        Assertions.assertNotNull(customer);
    }

    @Test
    public void statementForNoRental(){
        // assert
        Assertions.assertEquals("Rental Record for Yongchan\n"
            +"Amount owed is 0.0\n"
            +"You earned 0 frequent renter pointers", customer.statement());
    }

    @Test
    public void statementForRegularMovieRentalForLessThan3Days(){
        customer.addRental(createRentalFor(2, Movie.REGULAR));

        // assert
        Assertions.assertEquals("Rental Record for Yongchan\n"
                +"\t2.0(Title)\n"
                +"Amount owed is 2.0\n"
                +"You earned 1 frequent renter pointers", customer.statement());
    }

    @Test
    public void statementForRegularMovieRentalForMoreThan2Days(){
        // arrange
        customer.addRental(createRentalFor(3, Movie.REGULAR));

        // assert
        Assertions.assertEquals("Rental Record for Yongchan\n"
                +"\t3.5(Title)\n"
                +"Amount owed is 3.5\n"
                +"You earned 1 frequent renter pointers", customer.statement());
    }
    @Test
    public void statementForNewReleaseMovie(){
        // arrange
        customer.addRental(createRentalFor(1, Movie.NEW_RELEASE));

        // assert
        Assertions.assertEquals("Rental Record for Yongchan\n"
                +"\t3.0(Title)\n"
                +"Amount owed is 3.0\n"
                +"You earned 1 frequent renter pointers", customer.statement());
    }
    @Test
    public void statementForChildrensMovieRentalMoreThan3Days(){
        // arrange
        customer.addRental(createRentalFor(4, Movie.CHILDRENS));

        // assert
        Assertions.assertEquals("Rental Record for Yongchan\n"
                +"\t3.0(Title)\n"
                +"Amount owed is 3.0\n"
                +"You earned 1 frequent renter pointers", customer.statement());
    }
    @Test
    public void statementForChildrensMovieRentalLessThan4Days(){
        // arrange
        Rental rental = createRentalFor(3, Movie.CHILDRENS);
        customer.addRental(rental);


        // assert
        Assertions.assertEquals("Rental Record for Yongchan\n"
                +"\t1.5(Title)\n"
                +"Amount owed is 1.5\n"
                +"You earned 1 frequent renter pointers", customer.statement());
    }
    @Test
    public void statementForNewReleaseMovieRentalMoreThan1Day(){
        // arrange
        customer.addRental(createRentalFor(2, Movie.NEW_RELEASE));

        // assert
        Assertions.assertEquals("Rental Record for Yongchan\n"
                +"\t6.0(Title)\n"
                +"Amount owed is 6.0\n"
                +"You earned 2 frequent renter pointers", customer.statement());
    }
    @Test
    public void statementForFewMovieRental(){
        // arrange
        customer.addRental(createRentalFor(1, Movie.REGULAR));
        customer.addRental(createRentalFor(4, Movie.NEW_RELEASE));
        customer.addRental(createRentalFor(4, Movie.CHILDRENS));

        Assertions.assertEquals("Rental Record for Yongchan\n"
                +"\t2.0(Title)\n"
                +"\t12.0(Title)\n"
                +"\t3.0(Title)\n"
                +"Amount owed is 17.0\n"
                +"You earned 4 frequent renter pointers", customer.statement());
    }

    @Disabled
    @Test
    public void statementForPriceCodeChange(){
        Movie movie = getMovie(Movie.NEW_RELEASE);
        movie.setPriceCode(Movie.REGULAR);
        customer.addRental(new Rental(movie, 2));

        // assert
        Assertions.assertEquals("Rental Record for Yongchan\n"
                +"\t2.0(Title)\n"
                +"Amount owed is 2.0\n"
                +"You earned 1 frequent renter pointers", customer.statement());
    }
}
