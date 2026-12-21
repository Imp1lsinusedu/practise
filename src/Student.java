public class Student {
   private String name;
    private int bagSize;

public Student (String name, int bagSize) {
    this.name =  name;
    setBagSize(bagSize);
}

public static boolean isValidBagSize (int size){

    return size >= 1 && size <=100;
}
public boolean setBagSize(int size){
    if(!isValidBagSize(size)){
        System.out.println("Error:The bag size must be between 1-100");
        return false;
    } else {
       this.bagSize=size;
       return true;
    }


}

public String getname(){
    return name;
}
public int getBagSize(){
    return bagSize;
}

}