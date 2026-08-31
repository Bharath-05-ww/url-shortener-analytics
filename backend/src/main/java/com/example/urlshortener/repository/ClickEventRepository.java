package com.example.urlshortener.repository;

import com.example.urlshortener.model.ClickEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ClickEventRepository extends JpaRepository<ClickEventEntity, Long> {

    List<ClickEventEntity> findByShortCodeOrderByEventTimeDesc(String shortCode);

    long countByShortCode(String shortCode);

    @Query("SELECT c.country, COUNT(c) FROM ClickEventEntity c " +
           "WHERE c.shortCode = :shortCode GROUP BY c.country ORDER BY COUNT(c) DESC")
    List<Object[]> countByCountry(@Param("shortCode") String shortCode);

    @Query("SELECT c.referrerDomain, COUNT(c) FROM ClickEventEntity c " +
           "WHERE c.shortCode = :shortCode GROUP BY c.referrerDomain ORDER BY COUNT(c) DESC")
    List<Object[]> countByReferrer(@Param("shortCode") String shortCode);

    @Query("SELECT c.device, COUNT(c) FROM ClickEventEntity c " +
           "WHERE c.shortCode = :shortCode GROUP BY c.device ORDER BY COUNT(c) DESC")
    List<Object[]> countByDevice(@Param("shortCode") String shortCode);

    @Query(value = "SELECT DATE(event_time) as day, COUNT(*) as clicks FROM click_events " +
                    "WHERE short_code = :shortCode GROUP BY DATE(event_time) ORDER BY day ASC",
           nativeQuery = true)
    List<Object[]> countByDay(@Param("shortCode") String shortCode);
}