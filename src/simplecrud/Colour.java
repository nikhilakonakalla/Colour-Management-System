package simplecrud;

public class Colour {
    private int id;
    private String name;
    private String hexCode;

    public Colour() {}

    public Colour(int id, String name, String hexCode) {
        this.id = id;
        this.name = name;
        this.hexCode = hexCode;
    }

    public Colour(String name, String hexCode) {
        this.name = name;
        this.hexCode = hexCode;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getHexCode() { return hexCode; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setHexCode(String hexCode) { this.hexCode = hexCode; }
}
