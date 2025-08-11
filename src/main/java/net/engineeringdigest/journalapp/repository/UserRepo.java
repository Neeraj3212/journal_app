package net.engineeringdigest.journalapp.repository;

import net.engineeringdigest.journalapp.entity.JournalEntry;
import net.engineeringdigest.journalapp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends MongoRepository<User, ObjectId> {
    // This interface will extend the MongoRepository to provide CRUD operations
    // For now, we can leave it empty or add some basic methods

    User findByUserName(String username);

    void deleteByUserName(String userName);

}
