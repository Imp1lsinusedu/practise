public class LockerRoom {
    private locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        lockers = new locker[capacity];
        count = 0;
    }

    public static boolean isValidCapacity(int capacity) {
        return capacity >= 1;
    }

    public boolean addLocker(int size) {
        if (count == lockers.length) {
            System.out.println("Error: there is no place for a new locker");
            return false;
        }
        if (!locker.isValidSize(size)) {
            System.out.println("Error: a locker size must be 1-100");
            return false;
        }
        lockers[count] = new locker(count + 1, size);
        count++;
        return true;
    }
    public locker put(Student student) {
        if (findlockerOf(student.getname()) != null) {
            System.out.println("Error: " + student.getname() + " already has a locker");
            return null;
        }locker best = null;
        for (int i = 0; i < count; i++) {
            locker locker = lockers[i];
            if (locker.isFree() && locker.fits(student)) {
                if (best == null || locker.getSize() < best.getSize()) {
                    best = locker;
                }
            }
        }
        if (best == null) {
            System.out.println("Error: no free locker for " + student.getname());
            return null;
        }
        best.put(student);
        return best;
    }
    public locker take(String name) {
        locker locker = where(name);
        if (locker == null) {
            return null;
        }
        locker.take();
        return locker;
    }
    public locker where(String name) {
        locker locker = findlockerOf(name);
        if (locker == null) {
            System.out.println("Error: " + name + " has no locker");
        }
        return locker;
    }
    private locker findlockerOf(String name) {
        for (int i = 0; i < count; i++) {
            Student owner = lockers[i].getOwner();
            if (owner != null && owner.getname().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }
    public void printStatus() {
        for (int i = 0; i < count; i++) {
            System.out.println(lockers[i].getInfo());
        }
    }
    public void printReport() {
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            locker locker = lockers[i];
            System.out.println(locker.getReportInfo());
            if (locker.isFree()) {
                freeVolume += locker.getSize();
            } else {
                occupied++;
                occupiedVolume += locker.getSize();
                bagsVolume += locker.getOwner().getBagSize();
                emptyVolume += locker.getEmptySpace();
            }
        }

        System.out.println("Occupied lockers: " + occupied + " of " + count);
        System.out.println("Free volume: " + freeVolume + " L");
        System.out.println("Occupied volume: " + occupiedVolume + " L (bags " + bagsVolume
                + " L, empty " + emptyVolume + " L)");
    }
}
