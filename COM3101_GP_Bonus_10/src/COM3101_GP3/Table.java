package COM3101_GP3;

import java.awt.Color;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Table {

    //  Parameter object for values of tables 
    
    private int id;                                                             
    private int capacity;                                                       
    private TableStatus status;                                                 
    private Color color;
    private LocalTime occupiedTime;
    private int numberOfPeople;
    private List<Integer> combinedTableIds = new ArrayList<>();
    private List<Integer> splitTableIds    = new ArrayList<>();

    public Table(int id, int capacity) {
        this.id = id;
        this.capacity = capacity;
        this.status = TableStatus.VACANT;
        this.color = Color.WHITE;
    }

    public int getId() {
        return id;
    }

    public int getCapacity() {
        return capacity;
    }
    
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    
    public TableStatus getStatus() {
        return status;
    }

    public void setStatus(TableStatus status) {
        this.status = status;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public LocalTime getOccupiedTime() {
        return occupiedTime;
    }

    public void setOccupiedTime(LocalTime time) {
        this.occupiedTime = time;
    }

    public int getNumberOfPeople() {
        return numberOfPeople;
    }

    public void setNumberOfPeople(int num) {
        numberOfPeople = num;
    }

    public enum TableStatus {
        VACANT, OCCUPIED, CLEANING
    }

    public List<Integer> getCombinedTableIds() {
        return combinedTableIds;
    }

    public void setCombinedTableIds(List<Integer> ids) {
        this.combinedTableIds = new ArrayList<>(ids);
    }
    
    public List<Integer> getSplitTableIds(){
        return splitTableIds;
    }
    
    public void setSplitTableIds(List<Integer> ids){
        this.splitTableIds = new ArrayList<>(ids);
    }
}
