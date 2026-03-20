package generics.interfacetype;

public class GenCont<T> implements Container<T> {
    private T item;
    @Override
    public void add(T item) {
        this.item=item;
    }

    @Override
    public T get() {
        return item;
    }

    public static void main(String[] args) {
        GenCont<Integer> gc=new GenCont<>();
        gc.add(90);
        System.out.println(gc.get());
    }
}
