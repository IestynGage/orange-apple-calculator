package items;

public class AppleItem implements ShopItem {

  private float COST_PER_APPLE = 0.6f;

  @Override
  public Float getCostOfAllItems(final Integer amount) {
    var deals = Math.floor((double) amount / 2);
    return ((float) (deals + amount % 2)) * COST_PER_APPLE;
  }

  @Override
  public String getName() {
    return "apple";
  }
}
