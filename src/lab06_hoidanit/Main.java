package lab06_hoidanit;

public class Main {
    public static void main(String[] args) {
        Engineer en = new Engineer("IT", "Gia Bảo", 21);
        Manager ma = new Manager(7, "Dapaul", 25);
        Person[] p = {ma, en};

        for (Person per : p){
            per.introduce();
            per.work();
            if (per instanceof Trainable){
                Trainable downcasting = (Trainable) per;
                downcasting.attendTraining("Learn Java Core");
                downcasting.feedback();
            }
            System.out.println();
        }
    }
}

