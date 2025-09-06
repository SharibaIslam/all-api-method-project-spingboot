package com.example.npSpringNew.repositories;

import com.example.npSpringNew.entity.Contact;
import com.example.npSpringNew.entity.Offer;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Repository
@Qualifier(value = "GetOfferRepo")
public interface GetOfferRepo extends JpaRepository<Offer,Long> {
/*    @Transactional
    @Modifying*/
    @Query(value = "INSERT INTO offer (_name, _genre) VALUES (:_name, :_genre)", nativeQuery = true)
    public List<Contact> insertComment(@Param("_name") String wallet, @Param("_genre") String email);

    @Query(value = "SELECT n.* FROM offer n WHERE LOWER(n.location) LIKE LOWER(CONCAT('%', :location, '%')) ORDER BY n.ranking ASC",nativeQuery = true)
    List<Offer> findBy_location(@RequestParam("location") String location);

    @Query(value = "SELECT n.* FROM offer n WHERE LOWER(n.name) LIKE LOWER(CONCAT('%', :name, '%')) ORDER BY n.ranking ASC",nativeQuery = true)
    List<Offer> findBy_res(@RequestParam("name") String name);

    @Query(value = "SELECT n.* FROM offer n  ORDER BY n.ranking ASC limit 10",nativeQuery = true)

    List<Offer> findBy_allOffer();

    @Query(value = "SELECT n.* FROM offer n WHERE n.id = :id ORDER BY n.id DESC",nativeQuery = true)
    List<Offer> findBy_id(@RequestParam("id") int id);

    @Query(value = "SELECT n.* FROM offer n WHERE LOWER(n.offer_item_1) LIKE LOWER(CONCAT('%', :items, '%')) or LOWER(n.offer_item_2) LIKE LOWER(CONCAT('%', :items, '%')) or LOWER(n.offer_item_3) LIKE LOWER(CONCAT('%', :items, '%')) or LOWER(n.offer_item_4) LIKE LOWER(CONCAT('%', :items, '%')) or LOWER(n.offer_item_5) LIKE LOWER(CONCAT('%', :items, '%')) ORDER BY n.id DESC",nativeQuery = true)
    List<Offer> findBy_items(@RequestParam("items") String items);


}
