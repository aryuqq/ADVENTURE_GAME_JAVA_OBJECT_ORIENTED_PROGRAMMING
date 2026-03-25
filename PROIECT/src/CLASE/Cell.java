package CLASE;

public class Cell {
    public enum CellEntityType {
        INAMIC,
        SANCTOAR,
        PORTAL,
        PUSTIU,
        NEVIZITAT

    }

    int x;
    int y;
    boolean vizat;
    CellEntityType type;

    public Cell(int x, int y, CellEntityType type) {
        this.x = x;
        this.y = y;
        this.vizat = false;
        this.type = type;

    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public boolean isVizat() {
        return vizat;
    }

    public void setVizat(boolean vizat) {
        this.vizat = vizat;
    }

    public CellEntityType getType() {
        return type;
    }

    public void setType(CellEntityType type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Cell type= " + type;
    }
}
