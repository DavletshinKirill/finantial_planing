package dev.davletshin.coreservice.web.mappers;

public interface Mappable<E, D> {
    D toDTO(E entity);
    E toEntity(D dto);
}
