package baigioi1.business;

public interface Manage <T>{
    public void add(T item);

    public void update(int index, T item);

    public void delete(int index);

    public void display();
}

