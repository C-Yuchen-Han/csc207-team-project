package use_case.notification_preferences;

import entity.NotificationPreference;
import java.util.Optional;

/**
 * Handles the management of notification preferences.
 * Provides operations for saving and retrieving a user's
 * notification preferences.
 */
public class NotificationPreferenceInteractor {

  private final NotificationPreferenceRepository repository;

  /**
   * Constructs a NotificationPreferenceInteractor with the specified repository.
   *
   * @param repository the repository used to store and retrieve notification preferences
   */
  public NotificationPreferenceInteractor(
          NotificationPreferenceRepository repository) {
    this.repository = repository;
  }

  /**
   * Saves the specified notification preferences.
   *
   * @param preference the notification preferences to save
   */
  public void savePreferences(NotificationPreference preference) {
    repository.save(preference);
  }


  /**
   * Retrieves the currently saved notification preferences.
   *
   * @return an Optional containing the saved preferences if they exist,
   *         or an empty Optional if no preferences have been saved
   */
  public Optional<NotificationPreference> getPreferences() {
    return repository.findPreference();
  }
}