import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;

import items.AppleItem;
import items.OrangeItem;
import items.ShopItem;

public class ShoppingCartCalculator {

  private final LinkedHashMap<String, Integer> itemAmounts;
  private final LinkedHashMap<String, ShopItem> itemLookup;

  public ShoppingCartCalculator() {
    itemAmounts = new LinkedHashMap<>();

    itemLookup = new LinkedHashMap<>();
    var apple = new AppleItem();
    var orange = new OrangeItem();
    apple.addItemToLookup(itemLookup);
    orange.addItemToLookup(itemLookup);
  }

  public void addItem(final List<String> newItems) {
    for (var newItem: newItems) {
      if (!itemLookup.containsKey(newItem)) {
        throw new RuntimeException("Item " + newItem + " does not exists.");
      }

      itemAmounts.computeIfPresent(newItem, (k, v) -> v + 1);
      itemAmounts.putIfAbsent(newItem, 1);
    }
  }

  public BigDecimal getCartTotal() {
    return itemAmounts.entrySet().stream()
        .map((entry) -> itemLookup.get(entry.getKey()).getCostOfAllItems(entry.getValue()))
        .reduce(BigDecimal::add)
        .orElseThrow(() -> new RuntimeException("Error totalling all items"));
  }
}
