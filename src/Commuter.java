import java.util.Objects;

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
        if (age > 0) {
            this.age = age;
        }
    }

    public double getBalance() {
        return balance;
    }

    public void topUp(double amount) {
        if (amount > 0) {
            balance = balance + amount;
        }
    }

    public boolean pay(double price) {
        if (balance >= price) {
            balance = balance - price;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Commuter " + name + ", age " + age + ", balance " + balance + " tg";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Commuter other = (Commuter) o;
        return age == other.age && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
