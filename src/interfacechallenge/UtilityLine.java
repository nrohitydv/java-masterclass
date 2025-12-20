package interfacechallenge;

public class UtilityLine implements Mappable{
    private String name;
    private UtilityType type;

    public UtilityLine(String name, UtilityType type) {
        this.name = name;
        this.type = type;
    }

    @Override
    public String getLabel() {
        return name + "(" + type + ")";
    }

    @Override
    public String getMarker() {
        return switch (type){
            case GAS -> Color.ORANGE + "" + LineMarker.SOLID;
            case ELECTRICAL -> Color.RED + "" + LineMarker.DASHED;
            case FIBER_OPTIC -> Color.GREEN + "" + LineMarker.DOTTED;
            case WATER -> Color.BLUE + "" + LineMarker.SOLID;
            default -> Color.BLACK + "" + LineMarker.SOLID;
        };
    }
    public String toJSON() {
        return Mappable.super.toJSON() + """
                ,"name":"%s","Utility":"%s"
                """.formatted(name,type);
    }

    @Override
    public Geometry getShape() {
        return Geometry.LINE;
    }
}
enum UtilityType {
    ELECTRICAL,
    FIBER_OPTIC,
    GAS,
    WATER,
}
