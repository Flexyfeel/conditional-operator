1 
public class Main {
    public static void main(String[] args) {
        int age = 18;

        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        } else {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");
        }
    }
}
2
public class Main {
    public static void main(String[] args) {
        int temperature = 3;

        if (temperature < 5) {
            System.out.println("На улице " + temperature + " градусов, нужно надеть шапку");
        } else {
            System.out.println("На улице " + temperature + " градусов, можно идти без шапки");
        }
    }
}
3
public class Main {
    public static void main(String[] args) {
        int speed = 65; // можно изменить значение для проверки

        if (speed > 60) {
            System.out.println("Если скорость " + speed + ", то придется заплатить штраф");
        } else {
            System.out.println("Если скорость " + speed + ", то можно ездить спокойно");
        }
    }
}
4
public class Main {
    public static void main(String[] args) {
        int age = 15; // можно изменить значение для проверки

        if (age >= 2 && age <= 6) {
            System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить в детский сад");
        } else if (age >= 7 && age <= 17) {
            System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить в школу");
        } else if (age >= 18 && age <= 24) {
            System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить в университет");
        } else if (age > 24) {
            System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить на работу");
        } else {
            System.out.println("Если возраст человека равен " + age + ", то ему пока никуда не нужно ходить");
        }
    }
}
5
public class Main {
    public static void main(String[] args) {
        int age = 10; // можно изменить значение для проверки
        boolean hasAdult = true; // есть ли взрослый сопровождающий

        if (age < 5) {
            System.out.println("Если возраст ребенка равен " + age + ", то ему нельзя кататься на аттракционе");
        } else if (age >= 5 && age < 14) {
            if (hasAdult) {
                System.out.println("Если возраст ребенка равен " + age + ", то ему можно кататься на аттракционе в сопровождении взрослого");
            } else {
                System.out.println("Если возраст ребенка равен " + age + ", то ему нельзя кататься на аттракционе (требуется взрослый сопровождающий)");
            }
        } else {
            System.out.println("Если возраст ребенка равен " + age + ", то ему можно кататься на аттракционе без сопровождения взрослого");
        }
    }
}
6
public class Main {
    public static void main(String[] args) {
        int passengers = 85; // можно изменить значение для проверки
        int totalSeats = 102;
        int sittingSeats = 60;
        int standingSeats = totalSeats - sittingSeats; // 42 стоячих места

        if (passengers < sittingSeats) {
            System.out.println("В вагоне есть сидячие места. Свободно " + (sittingSeats - passengers) + " сидячих мест");
        } else if (passengers < totalSeats) {
            int availableStanding = totalSeats - passengers;
            System.out.println("В вагоне есть только стоячие места. Свободно " + availableStanding + " стоячих мест");
        } else if (passengers == totalSeats) {
            System.out.println("Вагон полностью забит, все места заняты");
        } else {
            System.out.println("Вагон переполнен! Превышение на " + (passengers - totalSeats) + " человек");
        }
    }
}
7
public class Main {
    public static void main(String[] args) {
        int one = 15;
        int two = 25;
        int three = 10;

        if (one >= two && one >= three) {
            System.out.println("Наибольшее число: " + one);
        } else if (two >= one && two >= three) {
            System.out.println("Наибольшее число: " + two);
        } else {
            System.out.println("Наибольшее число: " + three);
        }
    }
}
