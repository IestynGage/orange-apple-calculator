package items;

public class OrangeItem implements ShopItem {


  @Override
  public Float getCostOfAllItems(final Integer amount) {
    var deals = Math.floor((double) amount / 3) * 2;
    return ((float) (deals + amount % 3)) * 0.25f;
  }

  @Override
  public String getName() {
    return "orange";
  }
}
