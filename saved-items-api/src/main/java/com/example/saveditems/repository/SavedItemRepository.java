package com.example.saveditems.repository;

import com.example.saveditems.entity.SavedItem;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface SavedItemRepository extends MongoRepository<SavedItem, String> {

    List<SavedItem> findByPlatform(String platform);

    List<SavedItem> findByUrl(String url);
}
