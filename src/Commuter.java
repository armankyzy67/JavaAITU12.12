public class Commuter {
    private String name;
    private int age;
    private double balance;

    public Commuter(String name, int age, double balance) {
        this.name = name;
        this.age = age;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void topUp(double amount) {
        balance = balance + amount;
    }

    public boolean pay(double price) {
        if (balance >= price) {
            balance = balance - price;
            return true;
        }
        return false;
    }

    public String toString() {
        return "Commuter " + name + ", age " + age + ", balance " + balance + " tg";
    }
}
