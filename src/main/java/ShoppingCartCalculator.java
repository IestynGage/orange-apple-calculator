import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class ShoppingCartCalculator {

  private LinkedHashMap<String, Integer> subTotals;
  private LinkedHashMap<String, Float> priceLookup;

  public ShoppingCartCalculator() {
    subTotals = new LinkedHashMap<>();
    priceLookup = new LinkedHashMap<>();
    subTotals.put("apple", 0);
    priceLookup.put("apple", 0.25f);
    subTotals.put("orange", 0);
    priceLookup.put("orange", 0.60f);
  }

  public void addItem(final List<String> newItems) {
    for (var newItem: newItems) {
      if (!subTotals.containsKey(newItem)) {
        throw new RuntimeException("Can not add item");
      }

      subTotals.computeIfPresent(newItem, (k, v) -> v + 1);
    }
  }

  public float getCartTotal() {
    var cartTotal = BigDecimal.ZERO;
    return subTotals.entrySet().stream()
        .map((entry) -> priceLookup.get(entry.getKey()) * entry.getValue())
        .reduce(Float::sum)
        .orElseThrow(() -> new RuntimeException("Error totalling all items"));
  }
}
