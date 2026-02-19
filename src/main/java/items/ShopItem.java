package items;

import java.util.LinkedHashMap;
import java.util.function.Function;

public interface ShopItem {

  Float getCostOfAllItems(final Integer amount);

  String getName();

  default LinkedHashMap<String, ShopItem> addItemToLookup(final LinkedHashMap<String, ShopItem> itemLookup) {
    itemLookup.put(this.getName(), this);
    return itemLookup;
  }
}
