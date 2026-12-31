package org.springwebflow.service;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import org.junit.Test;
import org.springwebflow.model.User;

public class RegistrationServiceTest {

  private final RegistrationService service = new RegistrationService();

  @Test
  public void classifiesAdultsAtEighteen() {
    assertTrue(service.isUserAdult(userBornYearsAgo(18)));
    assertFalse(service.isUserAdult(userBornYearsAgo(17)));
  }

  @Test
  public void classifiesTeensFromFourteenThroughSeventeen() {
    assertTrue(service.isUserTeen(userBornYearsAgo(14)));
    assertTrue(service.isUserTeen(userBornYearsAgo(17)));
    assertFalse(service.isUserTeen(userBornYearsAgo(18)));
  }

  @Test
  public void classifiesChildrenAsYoungerThanFourteen() {
    assertTrue(service.isUserChild(userBornYearsAgo(13)));
    assertFalse(service.isUserChild(userBornYearsAgo(14)));
  }

  @Test
  public void reportsEmailAvailability() {
    User user = userBornYearsAgo(20);
    user.setEmailAddress("ada@example.com");
    service.storeUser(user);

    assertTrue(service.isEmailAvailable("grace@example.com").contains("available"));
    assertTrue(service.isEmailAvailable("ada@example.com").contains("taken"));
  }

  private static User userBornYearsAgo(int years) {
    User user = new User();
    Date dateOfBirth =
        Date.from(LocalDate.now().minusYears(years).atStartOfDay(ZoneId.systemDefault()).toInstant());
    user.setDob(dateOfBirth);
    return user;
  }
}
