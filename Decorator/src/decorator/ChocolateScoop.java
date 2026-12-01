package decorator;

public class ChocolateScoop implements Icecream{
    private Icecream icecream;

    public ChocolateScoop(Icecream icecream) {
        this.icecream = icecream;
    }

    @Override
    public int getCost() {
        return icecream.getCost() + 20;
    }

    @Override
    public String getDescription() {
        return icecream.getDescription() + " ChocolateScoop ";
    }
}
