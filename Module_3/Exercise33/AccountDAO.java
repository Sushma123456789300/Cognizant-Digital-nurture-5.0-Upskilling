import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class AccountDAO {

    private static final String URL =
            "jdbc:mysql://localhost:3306/bankdb";

    private static final String USER =
            "root";

    private static final String PASSWORD =
            "******";

    public void transfer(int fromId, int toId, double amount) {

        try {
            Connection con =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            // Start Transaction
            con.setAutoCommit(false);

            String debitQuery =
                    "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";

            String creditQuery =
                    "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";

            PreparedStatement debit =
                    con.prepareStatement(debitQuery);

            debit.setDouble(1, amount);
            debit.setInt(2, fromId);

            debit.executeUpdate();

            PreparedStatement credit =
                    con.prepareStatement(creditQuery);

            credit.setDouble(1, amount);
            credit.setInt(2, toId);

            credit.executeUpdate();

            // Save changes
            con.commit();

            System.out.println("Transfer Successful");

            debit.close();
            credit.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}