package java8;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class FuncInterfaceImpl {
    public static void main(String[] args) {
        System.out.println("main");
        List<Integer> arr = Arrays.asList(1,3,4,6,7,8,9,10,11,13,15,18,35,100);
//        runnableInterface();

        MyFuncInterface funcInterface = (a, b) -> a + b;
        System.out.println(funcInterface.myAbstract(3, 4));
 /*       Runnable;
        Callable;
        Supplier;
        Function;
        Predicate
    */
    }

    public static boolean runnableInterface(){
        Runnable runnable = () -> System.out.println("HB");
        runnable.run();

        return true;
    }

}