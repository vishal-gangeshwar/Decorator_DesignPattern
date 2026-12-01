import decorator.*;

void main() {
    Icecream icecream = new ChocolateChips(
                                new ChocolateScoop(
                                        new VanillaScoop(
                                                new VanillaCone(
                                                        new ChocolateChips(
                                                                new ChocolateCone())))));
    System.out.println(icecream.getCost());
    System.out.println(icecream.getDescription());
}

// Icecream -> ChocolateCone -> 10, ChocolateCone
// Icecream -> VanillaScoop[30, VanillaScoop] -> 40, ChocolateCone + VanillaScoop
// Icecream -> OrangeCone[20, OrangeCone] -> 60, ChocolateCone + VanillaScoop + OrangeCone
// Icecream -> ChocolcateScoop[30, ChocolcateScoop] -> 90, ChocolateCone + VanillaScoop + OrangeCone + ChocolateScoop

// Cone -> has to be base, it can be a topping : ex: VanillaCone + ChocoSyrup + ChocolateCone
// anything else -> can't be base - ex: ChocoSyrup, ChocoScoop,... cannot be a base

// Base -> means there is no Icecream prior to it, first part of the icecream
// So - to create a ChocolateCone - it is not mandatory to pass Icecream object - it can have empty constructor as well.


// Topping -> there was some icecream[base] prior to it
