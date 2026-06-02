package miniProject;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class bankTest {

    @Test

    void verifyDeposit() {

        Customer c =

                new Customer(

                        1,

                        "Ali",

                        "Male",

                        "99999999");

        SavingsAccount account =

                new SavingsAccount(

                        1001,

                        5000,

                        c);

        account.deposit(1000);

        assertEquals(

                6000,

                account.getBalance());

    }

    @Test

    void verifySavingsWithdrawal() {

        Customer c =

                new Customer(

                        1,

                        "Ali",

                        "Male",

                        "99999999");

        SavingsAccount account =

                new SavingsAccount(

                        1001,

                        5000,

                        c);

        account.withdraw(2000);

        assertEquals(

                3000,

                account.getBalance());

    }

    @Test

    void verifyInvalidWithdrawal() {

        Customer c =

                new Customer(

                        1,

                        "Ali",

                        "Male",

                        "99999999");

        SavingsAccount account =

                new SavingsAccount(

                        1001,

                        1500,

                        c);

        assertThrows(

                IllegalArgumentException.class,

                () -> account.withdraw(1000));

    }

}
