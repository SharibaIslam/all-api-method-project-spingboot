package com.example.npSpringNew.repositories;

import com.example.npSpringNew.entity.OTPEntity;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

@Repository
@Qualifier(value = "ReadOTPRepository")
public interface ReadOTPRepository extends JpaRepository<OTPEntity,Long> {
    /*@Transactional
    @Modifying*/
    @Query(value = "SELECT n.otp FROM otp n WHERE n.mobile = :wallet ORDER BY n.id DESC limit 1",nativeQuery = true)
    public String findBy_mobile(@RequestParam("wallet") String wallet);

}
