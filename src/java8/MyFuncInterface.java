package java8;

public interface MyFuncInterface {
    static int count = 0;
    int   myAbstract(int a, int b);

    default void myDefault(){
        System.out.println("my default");
    }

    static int myStatic(){
        return count;
    }
}
