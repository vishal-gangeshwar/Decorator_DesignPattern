package decorator;

public class VanillaCone implements Icecream{
    private Icecream icecream;

    public VanillaCone(Icecream icecream) {
        this.icecream = icecream;
    }

    public VanillaCone() {
    }

    @Override
    public int getCost() {
        if(icecream==null)
            return 40;
        else
            return icecream.getCost() + 40;
    }

    @Override
    public String getDescription() {
        if(icecream==null)
            return icecream.getCost() + " VanillaCone ";
        else
            return icecream.getDescription() + " VanillaCone ";
    }
}
