
//捕获异常练习



class bankaccount {
    private int accountNumber;
    private String accountHolder;
    private int balance;

    public bankaccount(int accountNumber, String accountHolder, int balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void deposit(int amount)  {
        // TODO: 检查金额是否有效，如果无效抛出InvalidAmountException
        // 有效则更新余额
        try {
            if (amount < 0) {
                throw new InvalidAmountException("存款金额不能为负数");
            }
            balance += amount;
            System.out.println("存款成功！当前余额：" + balance);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println("抓到错误了");
        } finally {
            System.out.println("执行完毕");
        }
    }

    void withdraw(int amount)  {
        // TODO: 检查金额是否有效，检查余额是否充足
        // 根据情况抛出相应的异常，或更新余额
        try {
            if (amount < 0)  {
                throw new InvalidAmountException("不能是负数");
            } else if (amount > balance) {
                throw new InsufficientFundsException("余额不足");
            } else {
                balance -= amount;
            }
        } catch (InvalidAmountException e1) {
            System.out.println(e1.getMessage());
        } catch(InsufficientFundsException e2) {
            System.out.println(e2.getMessage());
        } finally {
            System.out.println("全部执行完成");
        }
    }

    public int getBalance() {
        return balance;
    }

    public String getAccountInfo() {
        return "账号：" + accountNumber + "，持有人：" + accountHolder + "，余额：" + balance;
    }
}

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

public class demo3 {
    public static void main(String[] args) {
        bankaccount acc = new bankaccount(123456,"donk", 1000);
        acc.deposit(20);
        acc.withdraw(30);
            acc.deposit(-10);


    }
}
