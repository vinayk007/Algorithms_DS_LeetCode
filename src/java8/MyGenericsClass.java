package java8;

public class MyGenericsClass<T> {
    private Object[] elements;

    public T get(int index){
        return (T) elements[index];
    }
}
