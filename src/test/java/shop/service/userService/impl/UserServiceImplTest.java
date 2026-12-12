package shop.service.userService.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import shop.domain.users.Role;
import shop.domain.users.User;
import shop.dto.AddressDto;
import shop.dto.CreateUserCommand;
import shop.dto.UserDto;
import shop.exception.UserAlreadyExistsException;
import shop.exception.UserNotFoundException;
import shop.exception.ValidationException;
import shop.repository.userRepository.UserRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

  private final static String EMAIL = "jan@x.pl";

  @Mock
  UserRepository userRepository;

  @Captor
  ArgumentCaptor<User> userCaptor;

  @InjectMocks
  UserServiceImpl userService;

  @Test
  void shouldSaveNewUserWhenEmailIsFree() {
    when(userRepository.existsByEmail(EMAIL)).thenReturn(false);

    userService.register(commandWithEmail(EMAIL));

    verify(userRepository).save(userCaptor.capture());
    User savedUser = userCaptor.getValue();
    assertAll(
        () -> assertThat(savedUser.getName()).isEqualTo("Krzysztof Ibisz"),
        () -> assertThat(savedUser.getEmail()).isEqualTo(EMAIL),
        () -> assertThat(savedUser.getAddress().getCity()).isEqualTo("Radlin"),
        () -> assertThat(savedUser.getAddress().getStreet()).isEqualTo("Sosnowa")
    );
  }

  @Test
  void shouldRegisterNewUserAsCustomer() {
    when(userRepository.existsByEmail(EMAIL)).thenReturn(false);

    userService.register(commandWithEmail(EMAIL));

    verify(userRepository).save(userCaptor.capture());
    assertThat(userCaptor.getValue().getRole()).isEqualTo(Role.CUSTOMER);
  }

  @Test
  void shouldThrowAndNotSaveWhenEmailIsTaken() {
    CreateUserCommand command = commandWithEmail(EMAIL);
    when(userRepository.existsByEmail(EMAIL)).thenReturn(true);

    assertThatThrownBy(() -> userService.register(command))
        .isInstanceOf(UserAlreadyExistsException.class)
        .hasMessageContaining(EMAIL);
    verify(userRepository, never()).save(any());
  }

  @ParameterizedTest(name = "email typed as ''{0}'' is a duplicate of jan@x.pl")
  @ValueSource(strings = {"Jan@X.pl", "JAN@X.PL", "  jan@x.pl  "})
  void shouldTreatEmailAsDuplicate(String typedEmail) {
    CreateUserCommand command = commandWithEmail(typedEmail);
    when(userRepository.existsByEmail(EMAIL)).thenReturn(true);

    assertThatThrownBy(() -> userService.register(command))
        .isInstanceOf(UserAlreadyExistsException.class);
    verify(userRepository, never()).save(any());
  }

  @Test
  void shouldNotSaveWhenRegistrationDataIsInvalid() {
    CreateUserCommand command = commandWithEmail("jan@");

    assertThatThrownBy(() -> userService.register(command))
        .isInstanceOf(ValidationException.class);
    verify(userRepository, never()).save(any());
  }

  @Test
  void shouldReturnUserDtoWithRoleWhenLoginSucceeds() {
    User admin = User.restore("Krzysztof Przekot", EMAIL, "Radlin", "Sosnowa", Role.ADMIN);
    when(userRepository.findByEmail(EMAIL)).thenReturn(Optional.of(admin));

    UserDto result = userService.login(EMAIL);

    assertThat(result).isEqualTo(
        new UserDto("Krzysztof Przekot", EMAIL, new AddressDto("Radlin", "Sosnowa"), Role.ADMIN));
  }

  @Test
  void shouldThrowWhenLoggingInWithUnknownEmail() {
    when(userRepository.findByEmail(EMAIL)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> userService.login(EMAIL))
        .isInstanceOf(UserNotFoundException.class)
        .hasMessageContaining(EMAIL);
  }

  @ParameterizedTest(name = "login typed as ''{0}'' finds jan@x.pl")
  @ValueSource(strings = {"Jan@X.pl", "JAN@X.PL", "  jan@x.pl  "})
  void shouldFindUserWhenLoggingInWithDifferentLetterCase(String typedEmail) {
    User user = User.of("Krzysztof Ibisz", EMAIL, "Radlin", "Sosnowa");
    when(userRepository.findByEmail(EMAIL)).thenReturn(Optional.of(user));

    UserDto result = userService.login(typedEmail);

    assertThat(result.email()).isEqualTo(EMAIL);
  }

  private static CreateUserCommand commandWithEmail(String email) {
    return new CreateUserCommand("Krzysztof Ibisz", email, new AddressDto("Radlin", "Sosnowa"));
  }
}
