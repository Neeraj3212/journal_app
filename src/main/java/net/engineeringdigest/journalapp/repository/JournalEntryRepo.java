package net.engineeringdigest.journalapp.repository;

import net.engineeringdigest.journalapp.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalEntryRepo extends MongoRepository<JournalEntry, ObjectId> {
    // This interface will extend the MongoRepository to provide CRUD operations
    // for JournalEntry entities. We can add custom query methods if needed.
    // For now, we can leave it empty or add some basic methods

}
