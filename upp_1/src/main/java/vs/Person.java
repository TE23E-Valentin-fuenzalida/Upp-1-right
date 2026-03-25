package vs;

public class Person {
    private String namn;

    public Person(){}
    
    public Person(String namn){
        this.namn=namn;
    }

    public String getNamn() {
        return namn;
    }

    @Override
    public int hashCode() {
        return namn.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person p = (Person) o;
        return this.namn.equals(p.namn);
    }
    @Override
    public String toString() {
        return namn.toString();
    }
}
