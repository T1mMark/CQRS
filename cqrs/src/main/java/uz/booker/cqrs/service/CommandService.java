package uz.booker.cqrs.service;

public interface CommandService<T> {

    void create(T object);

}
