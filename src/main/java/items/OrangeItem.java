package items;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class OrangeItem implements ShopItem {

  private final BigDecimal COST_PER_ORANGE = new BigDecimal("0.25");

  @Override
  public BigDecimal getCostOfAllItems(final Integer amount) {
    var deals = Math.floor((double) amount / 3) * 2;
    return COST_PER_ORANGE.multiply(BigDecimal.valueOf(deals + amount % 3)).setScale(2, RoundingMode.DOWN);
  }

  @Override
  public String getName() {
    return "orange";
  }
}
