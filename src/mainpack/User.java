package mainpack;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.math.BigDecimal;

public class User {
    private String login;
    private String passwordHash;
    private BigDecimal balance;

    private String HashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            StringBuilder sd = new StringBuilder();

            for (byte b : hash) {
                sd.append(String.format("%02x", b));
            }
            return sd.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean checkPassword(String password) {
        return HashPassword(password).equals(passwordHash);
    }

    public String getLogin() {
        return login;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public User(String login,String password,BigDecimal balance) {
        this.login = login;
        this.passwordHash = HashPassword(password);
        this.balance = balance;
    }

    private static final BigDecimal MAX_BALANCE = new BigDecimal("50000");
    private static final BigDecimal MIN_BALANCE = new BigDecimal("100");

    public String Deposit(BigDecimal amount) {

        if(amount.compareTo(BigDecimal.ZERO) <= 0) return "! Некорректная сумма !";

        if(amount.add(balance).compareTo(MAX_BALANCE) > 0) return "! Превышен лимит в размере - 50.000 $";

        balance = balance.add(amount);

        return String.format("Вы пополнили: %.02f $. Ваш баланс: %.02f $.",amount,balance);

    }

    public String Winthraw(BigDecimal amount) {

        if(amount.compareTo(BigDecimal.ZERO) <= 0) return "! Некорректные данные !";

        if(amount.compareTo(balance) > 0) return "! Недостаточно средств !";

        if(balance.subtract(amount).compareTo(MIN_BALANCE) < 0) return "! Превышен лимит хранения - 100 $ !";

        balance = balance.subtract(amount);

        return String.format("Вы сняли: %.02f $. Ваш баланс: %.02f $.",amount,balance);
    }
}