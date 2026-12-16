package pl.wisnia.reflection.initializer.user;

public class Administrator extends User {

    private String rank;

    public void setRank(String rank) {
        this.rank = rank;
    }

    @Override
    public String toString() {
        return "Administrator{" +
                "name='" + this.name + '\'' +
                ", surname='" + this.surname + '\'' +
                ", birthDay=" + this.birthDay +
                ", rank='" + rank +
                '}';
    }
}
