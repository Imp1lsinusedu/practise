  import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        LockerRoom room = null;
        while (room == null) {
            room = readLockerRoom(in);
        }
        room.printStatus();

        while (true) {
            String command = in.next();

            if (command.equals("exit")) {
                break;
            } else if (command.equals("put")) {
                String name = in.next();
                if (!in.hasNextInt()) {
                    in.next();
                    System.out.println("Error: a bag size must be a number");
                    continue;
                }
                int size = in.nextInt();
                if (!Student.isValidBagSize(size)) {
                    System.out.println("Error: a bag must have 1-100 l");
                    continue;
                }
                Student student = new Student(name, size);
                locker locker = room.put(student);
                if (locker != null) {
                    System.out.println(name + " - locker " + locker.getNumber()
                            + " (" + locker.getSize() + " l)");
                }
            } else if (command.equals("take")) {
                String name = in.next();
                locker locker = room.take(name);
                if (locker != null) {
                    System.out.println(name + " took the bag from locker " + locker.getNumber());
                }
            } else if (command.equals("where")) {
                String name = in.next();
                locker locker = room.where(name);
                if (locker != null) {
                    System.out.println(name + ": locker " + locker.getNumber());
                }
            } else if (command.equals("status")) {
                room.printStatus();
            } else if (command.equals("report")) {
                room.printReport();
            } else {
                System.out.println("Error: unknown command " + command);
            }
        }
    }

    static LockerRoom readLockerRoom(Scanner in) {
        if (!in.hasNextInt()) {
            in.next();
            System.out.println("Error: the number of lockers must be a number");
            return null;
        }
        int n = in.nextInt();
        if (!LockerRoom.isValidCapacity(n)) {
            System.out.println("Error: the number of lockers must be 1 or more");
            return null;
        }

        LockerRoom room = new LockerRoom(n);
        boolean ok = true;
        for (int i = 0; i < n; i++) {
            if (!in.hasNextInt()) {
                in.next();
                System.out.println("Error: a locker size must be a number");
                return null;
            }
            int size = in.nextInt();
            if (!room.addLocker(size)) {
                ok = false;
            }
        }
        if (!ok) {
            return null;
        }
        return room;
    }
}