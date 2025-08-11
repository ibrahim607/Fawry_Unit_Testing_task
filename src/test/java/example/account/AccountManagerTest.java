package example.account;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class AccountManagerTest {

    @Test
    void givenCustomerWithSufficientBalance_whenWithdraw_thenSucceed() {
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(1000);

        // Act
        String result = am.withdraw(c, 500);

        // Assert
        Assertions.assertEquals("success", result);
        Assertions.assertEquals(500, c.getBalance());
    }

    @Test
    void givenCreditAllowedCustomerWithinCreditLimit_whenWithdraw_thenSucceed(){
        AccountManager accountManager = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(1000);
        customer.setCreditAllowed(true);

        String result = accountManager.withdraw(customer , 1500);


        assertThat(result).isEqualTo("success");
        assertThat(customer.getBalance()).isEqualTo(-500);
    }

    @Test
    void givenVipCustomerExceedingCreditLimit_whenWithdraw_thenSucceed(){
        AccountManager accountManager = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(1000);
        customer.setVip(true);

        String result = accountManager.withdraw(customer,3000);

        assertThat(result).isEqualTo("success");
        assertThat(customer.getBalance()).isEqualTo(-2000);
    }

    @Test
    void givenNonCreditAllowedNorVipExceedingBalance_whenWithdraw_thenFail(){
        AccountManager accountManager = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(1000);

        String result = accountManager.withdraw(customer,2000);

        assertThat(result).isEqualTo("insufficient account balance");
    }

    @Test
    void givenCreditAllowedExceedingCreditLimit_whenWithdraw_thenFail(){
        AccountManager accountManager = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(1000);
        customer.setCreditAllowed(true);

        String result = accountManager.withdraw(customer,3000);

        assertThat(result).isEqualTo("maximum credit exceeded");
    }

    @Test
    void givenVipCustomerWithExactBalanceAfterWithdrawal_whenWithdraw_thenSucceed(){
        AccountManager accountManager = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(1000);
        customer.setVip(true);

        String result = accountManager.withdraw(customer,1000);

        assertThat(result).isEqualTo("success");
        assertThat(customer.getBalance()).isEqualTo(0);
    }

    @Test
    void givenWithdrawalAmountIsNegative_whenWithdraw_thenFail(){
        AccountManager accountManager = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(1000);

        String result = accountManager.withdraw(customer,-1000);

        assertThat(result).isEqualTo("Please enter a valid withdrawal amount");
        assertThat(customer.getBalance()).isEqualTo(1000);
    }

    @Test
    void givenCreditAllowedWhenRemainingBalanceEqualsZero_whenWithdraw_thenSucceed(){
        AccountManager accountManager = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(1000);
        customer.setCreditAllowed(true);

        String result = accountManager.withdraw(customer,2000);

        assertThat(result).isEqualTo("success");
        assertThat(customer.getBalance()).isEqualTo(-1000);
    }

}
