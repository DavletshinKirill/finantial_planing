package dev.davletshin.eventhandler.service;

public interface CRUDService<T> {
    T createAndUpdate(T entity);
    void delete(T entity);
}
