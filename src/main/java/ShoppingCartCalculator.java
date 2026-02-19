import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;

public class ShoppingCartCalculator {

  private LinkedHashMap<String, Integer> subTotals;
  private LinkedHashMap<String, Function<Integer, Float>>  priceLookup;

  public ShoppingCartCalculator() {
    subTotals = new LinkedHashMap<>();
    priceLookup = new LinkedHashMap<>();
    subTotals.put("apple", 0);
    priceLookup.put("apple", (amount) -> {
      var deals = Math.floor((double) amount / 2);
      var total = ((float) (deals + amount % 2)) * 0.6f;
      return total;
    });
    subTotals.put("orange", 0);
    priceLookup.put("orange", (amount) -> {
      var deals = Math.floor((double) amount / 3) * 2;
      var total = ((float) (deals + amount % 3)) * 0.25f;
      return total;
    });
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
    return subTotals.entrySet().stream()
        .map((entry) -> priceLookup.get(entry.getKey()).apply(entry.getValue()))
        .reduce(Float::sum)
        .orElseThrow(() -> new RuntimeException("Error totalling all items"));
  }
}
