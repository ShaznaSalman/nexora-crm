package com.nexora.crm.repository;

import com.nexora.crm.data.AbstractRepository;
import com.nexora.crm.data.DataStore;
import com.nexora.crm.model.Contact;
import org.springframework.stereotype.Repository;

@Repository
public class ContactRepository extends AbstractRepository<Contact> {
    public ContactRepository(DataStore store) {
        super(store, "contacts", Contact.class);
    }
}
