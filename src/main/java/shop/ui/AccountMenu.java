package shop.ui;

import lombok.RequiredArgsConstructor;
import shop.dto.AddressDto;
import shop.dto.CreateUserCommand;
import shop.dto.UserDto;
import shop.service.userService.UserService;

import java.util.Optional;

@RequiredArgsConstructor
public class AccountMenu {
  private final ConsoleReader consoleReader;
  private final UserService userService;
  private final Session session;


  void login() {
    System.out.println("Enter your email address: ");
    String email = consoleReader.readString();
    UserDto loggedUser = userService.login(email);
    session.login(loggedUser);
    System.out.println(loggedUser.name() + " has logged in successfully!");
  }

  void register() {
    System.out.println("Enter your first and last name: ");
    String name = consoleReader.readString();
    System.out.println("Enter your email address: ");
    String email = consoleReader.readString();
    System.out.println("Enter your address (city): ");
    String city = consoleReader.readString();
    System.out.println("Enter your address (street): ");
    String street = consoleReader.readString();
    CreateUserCommand command = new CreateUserCommand(name, email, new AddressDto(city, street));
    userService.register(command);
    System.out.println("registration was successful");
  }

  void logout() {
    session.getLoggedUser()
        .ifPresentOrElse(user -> {
          session.logout();
          System.out.println(user.name() + " has successfully logged out!");
        },
        () -> System.out.println("You are not logged in"));
  }
}
