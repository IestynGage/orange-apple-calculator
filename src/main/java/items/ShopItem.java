package items;

import java.math.BigDecimal;
import java.util.LinkedHashMap;

public interface ShopItem {

  BigDecimal getCostOfAllItems(final Integer amount);

  String getName();

  default LinkedHashMap<String, ShopItem> addItemToLookup(final LinkedHashMap<String, ShopItem> itemLookup) {
    itemLookup.put(this.getName(), this);
    return itemLookup;
  }
}
