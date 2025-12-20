package interfacechallenge;

public interface Mappable {
    String JSON_PROPERTY= """
            "properties":{%s}
            """;
    String getLabel();
    String getMarker();
    Geometry getShape();
    static void mapIt(Mappable mappable){
        System.out.print(JSON_PROPERTY.formatted(mappable.toJSON()));;
    }
    default String toJSON(){
        return """
                "type":"%s", "label":"%s", "marker":"%s"
                """.formatted(getShape(),getLabel(),getMarker());
    }

}
enum Geometry {
    POINT,
    LINE,
    POLYGON,
}
enum Color{BLACK,BLUE,GREEN,ORANGE,RED};
enum PointMarker{CIRCLE,PUSH_PIN,SQUARE,TRIANGLE,STAR};
enum LineMarker{DASHED,SOLID,DOTTED};