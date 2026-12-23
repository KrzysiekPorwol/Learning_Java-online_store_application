package shop.exception;

public class OutOfStockException extends ShopException {
  public OutOfStockException(String productName, int userQuantity, int storeQuantity) {
    super("Not enought items in stock: " + productName + "(requested: " + userQuantity + ", available: " + storeQuantity);
  }
}
