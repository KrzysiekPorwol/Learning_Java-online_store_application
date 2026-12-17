package shop.service.productService;

import shop.domain.order.OrderLine;

import java.util.List;

public interface InventoryService {

  void setStock(Long productId, int stock);

  void reserve(List<OrderLine> lines);
}
