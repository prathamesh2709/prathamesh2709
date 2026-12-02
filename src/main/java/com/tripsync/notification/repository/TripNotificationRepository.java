package com.tripsync.notification.repository;

import com.tripsync.notification.entity.TripNotification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TripNotificationRepository extends JpaRepository<TripNotification,Long> {
    List<TripNotification> findAllByRecipientIdOrderByCreatedAtDesc(Long recipientId);
    Optional<TripNotification> findByIdAndRecipient_Id(Long notificationId,Long recipientId);
    List<TripNotification> findAllByRecipient_IdOrderByCreatedAtDesc(Long recipientId);

}
