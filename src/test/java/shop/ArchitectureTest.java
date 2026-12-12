package shop;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import shop.domain.products.Product;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

@AnalyzeClasses(packages = "shop", importOptions = ImportOption.DoNotIncludeTests.class)
class ArchitectureTest {

  @ArchTest
  static final ArchRule onlyInventoryServiceShouldChangeStock = noClasses()
      .that().doNotHaveSimpleName("InventoryServiceImpl")
      .should().callMethod(Product.class, "changeAvailableItems", int.class)
      .because("stock must change only through InventoryService, which synchronizes all stock updates");
}
