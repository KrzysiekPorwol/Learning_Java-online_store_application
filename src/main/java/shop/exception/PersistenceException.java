package shop.exception;

public class PersistenceException extends RuntimeException {
  private PersistenceException(String message) {
    super(message);
  }

  public static PersistenceException readFile(String value) {
    return new PersistenceException("problem loading data from the " +  value + " file");
  }

  public static PersistenceException writeFile(String value) {
    return new PersistenceException("problem with writing data to a " +  value + " file");
  }

  public static PersistenceException createDir() {
    return new PersistenceException("problem with creating data directory");
  }
}
