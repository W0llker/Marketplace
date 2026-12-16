package ru.petproect.marketplace.service.api;

public interface CrudApi<REQ, RESP> {
    RESP save(REQ req);

    RESP update(REQ req);

    void delete(Long id);

    RESP findById(Long id);
}
