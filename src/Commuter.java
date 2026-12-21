public class Commuter {
    private String name;
    private int age;
    private int balance;

    public Commuter(String name, int age, int balance) {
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

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public void pay(int price) {
        balance = balance - price;
    }

    @Override
    public String toString() {
        return name + ", age " + age + ", balance " + balance;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Commuter)) {
            return false;
        }
        Commuter other = (Commuter) o;
        return name.equals(other.name) && age == other.age;
    }

    @Override
    public int hashCode() {
        return name.hashCode() + age;
    }
}
