package shop.repository.productRepository.impl;

import shop.domain.product.Product;
import shop.domain.product.ProductType;
import shop.exception.PersistenceException;
import shop.exception.ProductNotFoundException;
import shop.mapper.ProductMapper;
import shop.repository.productRepository.ProductRepository;
import shop.repository.json.ProductJson;
import tools.jackson.core.JacksonException;
import tools.jackson.core.exc.JacksonIOException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class JsonProductRepositoryImpl implements ProductRepository {

  private final Map<Long, Product> products = new ConcurrentHashMap<>();
  private final AtomicLong nextId = new AtomicLong(1);
  private final Path path;
  private final JsonMapper jsonMapper;

  public JsonProductRepositoryImpl(Path path, JsonMapper jsonMapper) {
    this.path = path;
    this.jsonMapper = jsonMapper;
    readFromFile();
  }

  @Override
  public synchronized void save(Product product) {
    if (product == null) {
      throw new IllegalArgumentException("product cannot be null");
    }
    if (product.getId() == null) {
      product.assignId(nextId.getAndIncrement());
    }
    products.put(product.getId(), product);
    writeToFile();
  }

  @Override
  public synchronized void delete(Long id) {
    if (products.get(id) != null) {
      products.remove(id);
      writeToFile();
    } else {
      throw new ProductNotFoundException(id);
    }
  }

  @Override
  public List<Product> findAll() {
    return List.copyOf(products.values());
  }

  @Override
  public List<Product> findByType(ProductType productType) {
    return products.values()
        .stream()
        .filter(
            product -> product.getProductType() == (productType))
        .toList();
  }

  @Override
  public Optional<Product> findById(Long id) {
    return Optional.ofNullable(products.get(id));
  }

  private void writeToFile() {
    try {
      Files.createDirectories(path.getParent());
    } catch (IOException e) {
      throw PersistenceException.createDir();
    }
    List<ProductJson> productJsons = products.values().stream().map(ProductMapper::toJson).toList();
    try {
      jsonMapper.writeValue(path, productJsons);
    } catch (JacksonIOException e) {
      throw PersistenceException.writeFile("products");
    }
  }

  private void readFromFile() {
    if (Files.notExists(path)) {
      return;
    }
    List<ProductJson> productJsons;
    try {
      //TypeReference - informacja do jacksonaze w pliku jest lista obiektów okreslona w typie zmiennej
      productJsons = jsonMapper.readValue(path, new TypeReference<>() {});
    } catch (JacksonException e) {
      throw PersistenceException.readFile("products");
    }
    List<Product> productsFromJson = productJsons.stream().map(ProductMapper::fromJson).toList();
    productsFromJson.forEach(product -> products.put(product.getId(), product));
    nextId.set(productsFromJson.stream().mapToLong(Product::getId).max().orElse(0) + 1);
  }
}
