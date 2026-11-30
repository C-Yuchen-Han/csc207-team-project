package use_case.create_food;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import entity.FoodEvent;
import java.time.LocalDateTime;
import java.util.Set;
import org.junit.jupiter.api.Test;

public class CreateFoodInteractorTest {

  @Test
  void testEmptyTitle() {
    // Input data with an empty title.
    CreateFoodInputData inputData = new CreateFoodInputData(
            "",
            "Free pizza",
            null,
            Set.of(),
            Set.of(),
            false,
            LocalDateTime.now().plusDays(1)
    );

    // Whether the event has been saved.
    final FoodEvent[] savedEvent = {null};
      CreateFoodDataAccessInterface dataAccess =
              new CreateFoodDataAccessInterface() {
                  @Override
                  public void save(FoodEvent event) {
                      savedEvent[0] = event;
                  }
              };

    // Check the correct error message.
    final String[] errorMessage = {null};
    CreateFoodOutputBoundary presenter = new CreateFoodOutputBoundary() {
            @Override
            public void prepareSuccessView(CreateFoodOutputData outputData) {
            }
            @Override
            public void prepareFailView(String message) {
                errorMessage[0] = message;
            }
    };

    // Input validation will fail, so no notification is needed.
    CreateFoodInteractor interactor =
            new CreateFoodInteractor(dataAccess, presenter, null);
    interactor.execute(inputData);

    // Verify that the event was not saved.
    assertEquals("Title cannot be empty", errorMessage[0]);
    assertNull(savedEvent[0]);
  }

  @Test
  void testNullLocation() {

    // Input data without a location.
    CreateFoodInputData inputData = new CreateFoodInputData(
            "Free Pizza",
            "Free pizza at UofT",
            null,
            Set.of(),
            Set.of(),
            false,
            LocalDateTime.now().plusDays(1)
    );

    // Whether the event has been saved.
    final FoodEvent[] savedEvent = {null};
    CreateFoodDataAccessInterface dataAccess =
            new CreateFoodDataAccessInterface() {
                @Override
                public void save(FoodEvent event) {
                    savedEvent[0] = event;
                }
            };

    // Check the error Message.
    final String[] errorMessage = {null};
    CreateFoodOutputBoundary presenter = new CreateFoodOutputBoundary() {
                @Override
                public void prepareSuccessView(CreateFoodOutputData outputData) {
                }
                @Override
                public void prepareFailView(String message) {
                    errorMessage[0] = message;
                }
            };

    // Input validation will fail, so no notification is needed.
    CreateFoodInteractor interactor =
            new CreateFoodInteractor(dataAccess, presenter, null);
    interactor.execute(inputData);

    // Verify that the event was not saved.
    assertEquals("Location is required", errorMessage[0]);
    assertNull(savedEvent[0]);
  }
}

