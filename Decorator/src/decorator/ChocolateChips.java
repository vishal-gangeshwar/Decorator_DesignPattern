package decorator;

public class ChocolateChips implements Icecream{
    private Icecream icecream;

    public ChocolateChips(Icecream icecream) {
        this.icecream = icecream;
    }

    @Override
    public int getCost() {
        return icecream.getCost() + 20;
    }

    @Override
    public String getDescription() {
        return icecream.getDescription() + " ChocolateChips ";
    }
}
