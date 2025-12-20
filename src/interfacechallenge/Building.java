package interfacechallenge;

public class Building implements Mappable{
    private String name;
    private UsageType type;

    public Building(UsageType type, String name) {
        this.type = type;
        this.name = name;
    }

    @Override
    public String getLabel() {
        return name + "(" + type + ")";
    }

    @Override
    public String toJSON() {
        return Mappable.super.toJSON() + """
                ,"name":"%s","Usage":"%s"
                """.formatted(name,type);
    }

    @Override
    public String getMarker() {
        return switch (type) {
            case ENTERTAINMENT -> Color.GREEN +""+ PointMarker.TRIANGLE;
            case GOVERNMENT -> Color.RED +""+ PointMarker.STAR;
            case SPORT -> Color.BLUE +""+ PointMarker.SQUARE;
            case RESIDENTIAL -> Color.ORANGE +""+ PointMarker.PUSH_PIN;
            default -> Color.BLACK + ""+ PointMarker.CIRCLE;
        };

    }

    @Override
    public Geometry getShape() {
        return Geometry.POINT;
    }
}
enum UsageType{
    SPORT,
    ENTERTAINMENT,
    GOVERNMENT,
    RESIDENTIAL
}
