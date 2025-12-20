package interfacechallenge;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Mappable> mappables = new ArrayList<>();
        mappables.add(new Building(UsageType.GOVERNMENT,"New parliament building"));
        mappables.add(new Building(UsageType.SPORT,"New cricket stadium"));
        mappables.add(new Building(UsageType.ENTERTAINMENT,"New IMX treature"));
        mappables.add(new UtilityLine("college syreet",UtilityType.FIBER_OPTIC));
        mappables.add(new UtilityLine("new street kathmandu",UtilityType.WATER));
        mappables.add(new UtilityLine("Koshi dam",UtilityType.ELECTRICAL));
        for(Mappable mappable : mappables){
            Mappable.mapIt(mappable);
        }

    }
}
