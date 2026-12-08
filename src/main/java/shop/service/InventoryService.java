package shop.service;

import shop.exception.ProductNotFoundException;
import shop.exception.ValidationException;

public interface InventoryService {

  void setStock(Long productId, int stock);
}
