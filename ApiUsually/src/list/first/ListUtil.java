package list.first;

public class ListUtil<E> {
    Object[] objects = new Object[10];
    int size = 0;

    public boolean add(E e){
        objects[size] = e;
        size++;
        return true;
    }
    public void get(int index){
        System.out.println(objects[index]);
    }
}
