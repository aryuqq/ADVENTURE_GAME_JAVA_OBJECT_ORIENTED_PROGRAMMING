package CLASE;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.EtchedBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Grid extends ArrayList<ArrayList<Cell>>{
    final int lungime_tabla;
    final int latime_tabla;
    Character currentCharacter;
    Cell currentCell;

    private static Grid grid ;

    private Grid(int lungime_tabla, int latime_tabla) {
        this.lungime_tabla = lungime_tabla;
        this.latime_tabla = latime_tabla;
    }

    public static Grid getInstance(int lungime_tabla, int latime_tabla) {
//       if (grid == null) {
//           grid = new Grid(lungime_tabla, latime_tabla);
//       }
        grid = new Grid(lungime_tabla, latime_tabla);
        return grid;
    }


    public Character getCurrentCharacter() {
        return currentCharacter;
    }

    public void setCurrentCharacter(Character currentCharacter) {
        this.currentCharacter = currentCharacter;
    }

    public Cell getCurrentCell() {
        return currentCell;
    }

    public void setCurrentCell(Cell currentCell) {
        this.currentCell = currentCell;
    }

    public JPanel createGuiBoard() {
        JPanel boardPanel = new JPanel();
        boardPanel.setBackground(Color.BLACK);
        boardPanel.setBorder(new BevelBorder(BevelBorder.RAISED));
        boardPanel.setLayout(new GridLayout(lungime_tabla, latime_tabla)); // Setăm layout-ul ca fiind GridLayout

        for (int i = 0; i < lungime_tabla; i++) {
            for (int j = 0; j < latime_tabla; j++) {
                Cell cell = this.get(i).get(j);
                JButton cellButton = new JButton();
                cellButton.setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED)); // Linie de delimitare pentru fiecare celulă
                if(cell == grid.getCurrentCell()) {
                    cellButton.setBackground(Color.DARK_GRAY);
                }

                boardPanel.add(cellButton); // Adăugăm celula pe tablă
            }
        }

        return boardPanel;
    }




    public static Grid create_map(int lungime_tabla , int latime_tabla) {
        Grid grid = getInstance(lungime_tabla, latime_tabla);
        ArrayList<ArrayList<Cell>> map = new ArrayList<>();

        for (int i = 0; i < lungime_tabla; i++) {
            ArrayList<Cell> cells = new ArrayList<>();
            for (int j = 0; j < latime_tabla; j++) {
                Cell cell = new Cell(i, j, Cell.CellEntityType.NEVIZITAT);
                cells.add(cell);
            }
            map.add(cells);
        }

        //setare celula distinctive

        //2 celule de tip sancutuare(k = 2)

        int k = 0;
        int random_x;
        int random_y;
        while (k < 3) {
            random_x = (int) (Math.random() * lungime_tabla);
            random_y = (int) (Math.random() * latime_tabla);

            if (map.get(random_x).get(random_y).getType() == Cell.CellEntityType.NEVIZITAT) {
                map.get(random_x).get(random_y).setType(Cell.CellEntityType.SANCTOAR);
                k++;
            }
        }

        //portal

        Cell portalCell = map.get(lungime_tabla - 1).get(latime_tabla - 1); // Poziționăm jucătorul în (0, 0)
        portalCell.setType(Cell.CellEntityType.PORTAL);

        //inamici(alegem 4 inamici vedem daca modificam sau nu )

        k = 0;
        while(k < 5) {
            random_x = (int) (Math.random() * lungime_tabla);
            random_y = (int) (Math.random() * latime_tabla);
            if (map.get(random_x).get(random_y).getType() == Cell.CellEntityType.NEVIZITAT) {
                map.get(random_x).get(random_y).setType(Cell.CellEntityType.INAMIC);
                k++;
            }

        }


        Cell playerCell = map.get(0).get(0); // Poziționăm jucătorul în (0, 0)
        playerCell.setType(Cell.CellEntityType.PUSTIU);
        grid.setCurrentCell(playerCell);

        // Adăugăm mapa în Grid
        grid.addAll(map);
        return grid;

        //pozitia jucatorului // o punem in prima celula mereu vedem daca trebuie schimbat
        // o setam in main
//       random_x = (int) (Math.random() * lungime_tabla);
//       random_y = (int) (Math.random() * latime_tabla);
//       if (map.get(random_x).get(random_y).getType() == Cell.CellEntityType.NEVIZITAT) {
//           map.get(random_x).get(random_y).setType(Cell.CellEntityType.PUSTIU);
//           // cum adaug pozitia playerului
//       }

    }

    public static Grid create_map_harcodat(int lungime_tabla , int latime_tabla){
        Grid grid = getInstance(lungime_tabla, latime_tabla);
        ArrayList<ArrayList<Cell>> map = new ArrayList<>();

        for (int i = 0; i < lungime_tabla; i++) {
            ArrayList<Cell> cells = new ArrayList<>();
            for (int j = 0; j < latime_tabla; j++) {
                Cell cell = new Cell(i, j, Cell.CellEntityType.NEVIZITAT);
                cells.add(cell);
            }
            map.add(cells);
        }

        Cell playerCell = map.get(0).get(0);
        playerCell.setType(Cell.CellEntityType.PUSTIU);
        grid.setCurrentCell(playerCell);

        Cell sanctoarCell1 = map.get(0).get(3);
        sanctoarCell1.setType(Cell.CellEntityType.SANCTOAR);
        Cell sanctoarCell2 = map.get(1).get(3);
        sanctoarCell2.setType(Cell.CellEntityType.SANCTOAR);
        Cell enemyCell = map.get(3).get(4);
        enemyCell.setType(Cell.CellEntityType.INAMIC);
        Cell portalCell = map.get(4).get(4);
        portalCell.setType(Cell.CellEntityType.PORTAL);

        grid.addAll(map);
        return grid;


    }





    // pt test
    public void afiseazaTabla() {
        for (int i = 0; i < lungime_tabla; i++) {
            for (int j = 0; j < latime_tabla; j++) {
                Cell cell = this.get(i).get(j);
                if (currentCell == cell) {
                    System.out.print("P "); // Current player's position
                } else {
                    switch (cell.getType()) {
                        case NEVIZITAT -> System.out.print("N ");
                        case SANCTOAR -> System.out.print("N ");
                        case PORTAL -> System.out.print("F ");
                        case INAMIC -> System.out.print("N ");
                        case PUSTIU -> System.out.print("V "); // Assuming '-' for empty cells
                    }
                }


            }
            System.out.println();
        }
    }

//    throws notAPosibbleMoveException




    public void goEast() throws notAPosibbleMoveException{
        Cell pozitia_veche = grid.getCurrentCell();
        int x_poz_noua = pozitia_veche.getX();
        int y_poz_noua = pozitia_veche.getY() + 1;
        if(y_poz_noua < 0 || y_poz_noua >= latime_tabla ){
            throw new notAPosibbleMoveException();
        }
        Cell pozitia_noua = grid.get(x_poz_noua).get(y_poz_noua);
//       grid.get(x_poz_noua).get(y_poz_noua).setType(Cell.CellEntityType.PUSTIU);
        grid.setCurrentCell(pozitia_noua);
        pozitia_veche.setVizat(true);
        pozitia_veche.setType(Cell.CellEntityType.PUSTIU);
    }

    public void goWest() throws notAPosibbleMoveException{
        Cell pozitia_veche = grid.getCurrentCell();
        int x_poz_noua = pozitia_veche.getX();
        int y_poz_noua = pozitia_veche.getY() - 1;
        if(y_poz_noua <= -1 || y_poz_noua >= latime_tabla ){
            throw new notAPosibbleMoveException();
        }
        Cell pozitia_noua = grid.get(x_poz_noua).get(y_poz_noua);
//       grid.get(x_poz_noua).get(y_poz_noua).setType(Cell.CellEntityType.PUSTIU);
        grid.setCurrentCell(pozitia_noua);
        pozitia_veche.setVizat(true);
        pozitia_veche.setType(Cell.CellEntityType.PUSTIU);

    }

    public void goNorth() throws notAPosibbleMoveException{
        Cell pozitia_veche = grid.getCurrentCell();
        int x_poz_noua = pozitia_veche.getX() - 1;
        int y_poz_noua = pozitia_veche.getY();
        if(x_poz_noua <= -1 || x_poz_noua >= lungime_tabla ){
            throw new notAPosibbleMoveException();
        }
        Cell pozitia_noua = grid.get(x_poz_noua).get(y_poz_noua);
//        grid.get(x_poz_noua).get(y_poz_noua).setType(Cell.CellEntityType.PUSTIU);
        grid.setCurrentCell(pozitia_noua);
        pozitia_veche.setVizat(true);
        pozitia_veche.setType(Cell.CellEntityType.PUSTIU);
    }

    public void goSouth () throws notAPosibbleMoveException{
        Cell pozitia_veche = grid.getCurrentCell();
        int x_poz_noua = pozitia_veche.getX() + 1;
        int y_poz_noua = pozitia_veche.getY();
        if(x_poz_noua <= -1 || x_poz_noua >= lungime_tabla ){
            throw new notAPosibbleMoveException();
        }
        Cell pozitia_noua = grid.get(x_poz_noua).get(y_poz_noua);
//        grid.get(x_poz_noua).get(y_poz_noua).setType(Cell.CellEntityType.PUSTIU);
        grid.setCurrentCell(pozitia_noua);
        pozitia_veche.setVizat(true);
        pozitia_veche.setType(Cell.CellEntityType.PUSTIU);
    }





}
