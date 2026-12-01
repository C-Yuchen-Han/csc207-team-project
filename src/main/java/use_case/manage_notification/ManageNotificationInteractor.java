package use_case.manage_notification;

import entity.Notification;
import java.util.List;
import java.util.Optional;

/**
 * Handles the management of notifications.
 * Provides operations for retrieving notifications, marking notifications
 * as read, and deleting notifications.
 */
public class ManageNotificationInteractor {

  private final NotificationRepository repository;

  /**
   * Constructs a ManageNotificationInteractor with the specified repository.
   *
   * @param repository the repository used to store and manage notifications
   */

  public ManageNotificationInteractor(
          NotificationRepository repository) {
    this.repository = repository;
  }

  /**
   * Retrieves all notifications from the repository.
   *
   * @return a list of all notifications
   */
  public List<Notification> getNotifications() {
    return repository.findAll();
  }
  // mark notification as read


  /**
   * Marks the specified notification as read.
   * If the notification exists, its read status is updated
   * in the repository. If no notification with the given ID exists,
   * no action is performed.
   *
   * @param notificationId the ID of the notification to mark as read
   */
  public void markAsRead(String notificationId) {

    Optional<Notification> notification =
            repository.findById(notificationId);

    if (notification.isPresent()) {
      notification.get().markAsRead();
      repository.update(notification.get());
    }
  }

  /**
   * Deletes the specified notification from the repository.
   *
   * @param notificationId the ID of the notification to delete
   */
  public void deleteNotification(String notificationId) {
    repository.deleteById(notificationId);
  }
}