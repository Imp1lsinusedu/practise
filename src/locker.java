public class locker {
    private int size;
    private int number;
    private Student owner;

    public locker(int number, int size) {
        this.owner = null;
        this.size = size;
        this.number = number;
    }

    public static boolean isValidSize(int size) {
        return size >= 1 && size <= 100;
    }

    public boolean isFree() {
        return owner == null;
    }

    public boolean fits(Student student) {
        return student.getBagSize() <= size;
    }

    public boolean put(Student student) {
        if (!isFree()) {
            System.out.println("Error: locker" + number + "is not free");
            return false;
        }
        if (!fits(student)) {
            System.out.println("Error: the bag doest not fit into locker" + number);
            return false;
        }
        owner = student;
        return true;
    }
    public Student take() {
        if (isFree()) {
            System.out.println("Error: locker" + number + "IS alerady free");
            return null;
        }
        Student student = owner;
        owner = null;
        return student;
    }
    public int getEmptySpace(){
        if(isFree()){
            return size;
        }
        return size - owner.getBagSize();
    }
    public int getSize(){
        return size;
    }
    public int getNumber() {
        return number;
    }
    public Student getOwner(){
        return owner;
    }
    public String getInfo() {
        String text = "Locker" + number + "(" + size + "L ):";
        if (isFree()) {
            return text + "free";
        }
        return text + owner.getname() + ", bag" + owner.getBagSize() + "L";
    }
    public String getReportInfo() {
        if (isFree()) {
            return getInfo();
        }
        return getInfo() + ", empty" + getEmptySpace() + "L";
    }
}
