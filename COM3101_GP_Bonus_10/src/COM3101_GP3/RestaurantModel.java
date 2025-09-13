package COM3101_GP3;

import java.awt.Color;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Collections;

public class RestaurantModel {

    private RestaurantController controller;

    /**
     * Set the controller of main class
     *
     * @param controller
     */
    public void setController(RestaurantController controller) {
        this.controller = controller;
    }

    //  List to store all tables in the restaurant
    private List<Table> tables = new ArrayList<Table>();

    //  Hashtable to store waitingNumbers from all queues
    private Hashtable<String, WaitingNumber> waitingNumbers = new Hashtable<String, WaitingNumber>();

    //  Queues to store numbers added to waitingLists if tables are full
    //  Store group between 2 and 4
    private Queue<WaitingNumber> fourWaitList = new LinkedList<>();

    //  Store group 2 or less than 2
    private Queue<WaitingNumber> twoWaitList = new LinkedList<>();

    //  Store group more than 4
    private Queue<WaitingNumber> manyWaitList = new LinkedList<>();

    //  Generate a call number in ascending order of 1, 2, 3... etc with each different waitingLists
    private int fourCallNumber = 0;
    private int twoCallNumber = 0;
    private int manyCallNumber = 0;

    //  Boolean to check if the table is false
    private boolean closed = false;

    /**
     * This method it the constructor of the model
     */
    public RestaurantModel() {
        //  add four-seat tables
        for (int i = 1; i <= 6; i++) {
            tables.add(new Table(i, 4));
        }
        
        //  add two-seat tables
        for (int i = 7; i <= 12; i++) {
            tables.add(new Table(i, 2));
        }
        
        //  add tables from split four-seat tables
        for (int i = 13; i <= 18; i++) {
            tables.add(new Table(i, 2));
        }
    }

    /**
     * This method return values of the tables
     * 
     * @return tables
     */ 
    public List<Table> getTables() {
        return tables;
    }

    /**
     * return Hashtable of waitingNumbers
     * 
     * @return Hashtable of waitingNumbers
     */
    public Hashtable<String, WaitingNumber> getWaitingNumbers() {
        return waitingNumbers;
    }

    /**
     * This method get the capacity of a selected table
     * 
     * @param tableId of the selected table
     * @return capacity of the selected table
     */
    public int getTableCapacity(int tableId) {
        return tables.get(tableId - 1).getCapacity();
    }

    /**
     * This method reset the capacity of a selected table
     * 
     * @param tableId of the selected table
     * @param capacity of the selected table
     */
    public void setTableCapacity(int tableId, int capacity) {
        tables.get(tableId - 1).setCapacity(capacity);
    }

    /**
     * This method return capacity of the selected table
     * 
     * @param tableId of a selected combine table
     * @return capacity of the selected combined table
     */
    public int getCombinedCapacity(int tableId) {
        Table table = tables.get(tableId - 1);
        List<Integer> combinedIds = table.getCombinedTableIds();
        if (combinedIds.isEmpty()) {
            return table.getCapacity();
        }
        int totalCapacity = 0;
        for (int i = 0; i < combinedIds.size(); i++) {
            int id = combinedIds.get(i);
            totalCapacity += tables.get(id - 1).getCapacity();
        }
        return totalCapacity;
    }

    /**
     * This method assign values to the selected table
     * 
     * @param tableId of the selected table
     * @param color of the selected table
     * @param time of the selected table
     * @param people of the selected table
     */
    public void assignTable(int tableId, Color color, LocalTime time, int people) {
        Table table = tables.get(tableId - 1);
        table.setStatus(Table.TableStatus.OCCUPIED);
        table.setColor(color);
        table.setOccupiedTime(time);
        table.setNumberOfPeople(people);
        if (tableId > 12 && tableId <= 18) {
            tables.get(tableId - 1 - 12).setColor(Color.CYAN);
        }
        controller.updateView();
    }

    /**
     * This method assign value to a selected combined table
     * 
     * @param combinedIds of the combined table
     * @param color of the combined table
     * @param time of the combined table
     * @param people of the combined table
     */
    public void assignCombinedTable(List<Integer> combinedIds, Color color, LocalTime time, int people) {
        if (combinedIds.isEmpty()) {
            return;
        }
        int primaryTableId = Collections.min(combinedIds);
        for (int id : combinedIds) {
            Table table = tables.get(id - 1);
            table.setStatus(Table.TableStatus.OCCUPIED);
            table.setColor(color);
            if (id == primaryTableId) {
                table.setNumberOfPeople(people);
                table.setOccupiedTime(time);
            } else {
                table.setNumberOfPeople(0);
                table.setOccupiedTime(null);
            }
        }
        controller.updateView();
    }
    
    /**
     * This method mark a table to be cleaning
     * 
     * @param tableId of the selected table
     */
    public void markAsCleaning(int tableId) {
        Table table = tables.get(tableId - 1);
        table.setStatus(Table.TableStatus.CLEANING);
        
        if (!isFourSeaterSplit(tableId)) {
            //  If the table not is a split table (e.g. table 1a), set the color of its unsplit table to yellow
            table.setColor(Color.YELLOW);
        } else {
            //  If the user choose a split table, set the color of table to orange
            table.setColor(Color.ORANGE);
        }
        if (tableId > 12) {
            // If the user choose a split table (e.g. table 1a), set the color of primary table (e.g. table 1) to orange
            tables.get((tableId - 1) - 12).setColor(Color.ORANGE);
        }
        
        controller.updateView();
    }

    /**
     * This method mark a table to be vacant
     * 
     * @param tableId of the selected table
     */
    public void markAsVacant(int tableId) {
        Table table = tables.get(tableId - 1);
        table.setStatus(Table.TableStatus.VACANT);
        
        if (!isFourSeaterSplit(tableId)) {
            //  If the table is not a split table (e.g. table 1a), set the color of its unsplit table to white
            table.setColor(Color.WHITE);
        } else {
            //  If the user choose a split table, set the color of table to light gray
            table.setColor(Color.LIGHT_GRAY);
        }
        if (tableId > 12) {
            //  If the user choose a split table (e.g. table 1a), set the color of primary table (e.g. table 1) to orange
            tables.get((tableId - 1) - 12).setColor(Color.LIGHT_GRAY);
        }
        
        table.setOccupiedTime(null);
        table.setNumberOfPeople(0);
        controller.updateView();
    }

    /**
     * This method return Boolean to decide whether stop accepting input
     * 
     * @return close Boolean to decide whether stop accepting input
     */
    public boolean isClosed() {
        return closed;
    }
    
    /**
     * This method set the Boolean if the user want to close the restaurant
     * 
     * @param closed (a Boolean to decide whether accepting new customers)
     */
    public void setClosed(boolean closed) {
        this.closed = closed;
    }

    /**
     * This method reset all tables
     */
    public void resetAllTable() {
        for (int i = 0; i < tables.size(); i++) {
            Table table = tables.get(i);
            table.setStatus(Table.TableStatus.VACANT);
            table.setColor(Color.WHITE);
            table.setOccupiedTime(null);
            table.setNumberOfPeople(0);
            table.setCombinedTableIds(new ArrayList<Integer>());
        }
        fourWaitList.clear();
        twoWaitList.clear();
        controller.updateView();
    }

    /**
     *
     * This method combining selected tables
     * 
     * @param tableIds of the combined tables
     * @param color of the combined table
     * @param peopleCount (number of people in the combined table)
     */
    public void combineTables(List<Integer> tableIds, Color color, int peopleCount) {
        int primaryTable = tableIds.get(0);
        for (int i = 1; i < tableIds.size(); i++) {
            if (tableIds.get(i) < primaryTable) {
                primaryTable = tableIds.get(i);
            }
        }
        List<Integer> combinedIds = new ArrayList<Integer>();
        for (int i = 0; i < tableIds.size(); i++) {
            combinedIds.add(tableIds.get(i));
        }
        for (int i = 0; i < tableIds.size(); i++) {
            int tableId = tableIds.get(i);
            Table table = tables.get(tableId - 1);
            table.setCombinedTableIds(combinedIds);
            table.setStatus(Table.TableStatus.VACANT);
            table.setColor(color);
        }
        controller.updateView();
    }

    /**
     * This method return Boolean to check if all the seats were occupied
     *
     * @return Boolean to check if all the seats were occupied
     */
    public boolean isAllSeatOccupied() {

        for (int i = 0; i < 12; i++) {
            if (i < 6) {
                if (isFourSeaterSplit(i + 1)) {
                    //  /Return false when all two-seats are occupied if four-seat table is split
                    if (tables.get(i).getStatus() != Table.TableStatus.OCCUPIED || tables.get(i + 12).getStatus() != Table.TableStatus.OCCUPIED) {
                        return false;
                    }
                    
                } else {
                    //Return false when if unsplit four-seats are occupied
                    if (tables.get(i).getStatus() != Table.TableStatus.OCCUPIED) {
                        return false;
                    }
                }
            }
            if (i >= 6 && i < 12) {
                //Return false when if original two-seats are occupied
                if (tables.get(i).getStatus() != Table.TableStatus.OCCUPIED) {
                    return false;
                }
            }
        }

        return true;
    }

    /**
     * This method return a Boolean to check if all two-seats are occupied
     *
     * @return a Boolean to check if all two-seats are occupied
     */
    public boolean isTwoSeatOccupied() {
        for (int i = 0; i < 12; i++) {
            if (i < 6 && isFourSeaterSplit(i + 1)) {
                //Return false when all two-seats are occupied if four-seat table is split
                if (tables.get(i).getStatus() != Table.TableStatus.OCCUPIED || tables.get(i + 12).getStatus() != Table.TableStatus.OCCUPIED) {
                    return false;
                }
            }
            if (i >= 6 && i < 12) {
                //Return false when if original two-seats are occupied
                if (tables.get(i).getStatus() != Table.TableStatus.OCCUPIED) {
                    return false;
                }
            }
        }
        
        return true;
    }

    /**
     * This methods return a Boolean to check if all unsplit four-seats are occupied
     * 
     * @return a Boolean to check if all unsplit four-seats are occupied
     */
    public boolean isFourSeatOccupied() {
        for (int i = 0; i < 6; i++) {
            if (!isFourSeaterSplit(i + 1)) {
                if (tables.get(i).getStatus() != Table.TableStatus.OCCUPIED) {
                    return false;
                }
            }
        }
        return true;
    }
    
    /**
     * This methods assign customer to fourWaitList if the table are full and 
     * the number is fewer than four and more than two
     * 
     * @param people (number of people between 2 and 4)
     * @return callNumber (with number of people and its callNumber)
     */
    public String assignToFourWaitList(int people) {
        //Generating a call number in ascending order (e.g. A1)
        String callNumber = "A" + fourCallNumber;
        
        WaitingNumber waitNumber = new WaitingNumber(callNumber, people);
        fourWaitList.add(waitNumber);
        waitingNumbers.put(callNumber, waitNumber);
        fourCallNumber++;
        
        return callNumber;
    }
    
    /**
     * This method return the WaitingNumber poll from fourWaitList and removed from the waitingNumbers HashTable
     * 
     * @return the WaitingNumber poll from fourWaitList and removed from the waitingNumbers HashTable
     */
    public WaitingNumber assignFromFourWaitList() {
        WaitingNumber assignedNum = fourWaitList.poll();
        waitingNumbers.remove(assignedNum.getCallNumber());
        return assignedNum;
    }

    /**
     * This method return the top WaitingNumber of fourWaitList
     * 
     * @return the top WaitingNumber of fourWaitList
     */
    public WaitingNumber peekFourWaitList() {
        return fourWaitList.peek();
    }

     /**
     * This method return a Boolean to check if fourWaitList is empty
     * 
     * @return true if fourWaitList is empty
     */
    public boolean isFourWaitListEmpty() {
        return fourWaitList.isEmpty();
    }

    /**
     * This methods assign customer to twoWaitList if the table are full and 
     * the number is not more than two
     * 
     * @param people (number of people no more than 2)
     * @return callNumber (with number of people and its callNumber)
     */
    public String assignToTwoWaitList(int people) {
        //Generating a call number in ascending order (e.g. B1)
        String callNumber = "B" + twoCallNumber;
        
        WaitingNumber waitNumber = new WaitingNumber(callNumber, people);
        twoWaitList.add(waitNumber);
        waitingNumbers.put(callNumber, waitNumber);
        twoCallNumber++;
        
        return callNumber;
    }

    /**
     * This method return the WaitingNumber poll from twoWaitList and removed from the waitingNumbers HashTable
     * 
     * @return the WaitingNumber poll from twoWaitList and removed from the waitingNumbers HashTable
     */
    public WaitingNumber assignFromTwoWaitList() {
        WaitingNumber assignedNum = twoWaitList.poll();
        waitingNumbers.remove(assignedNum.getCallNumber());
        return assignedNum;
    }

    /**
     * This method return the top WaitingNumber of twoWaitList 
     * 
     * @return the top WaitingNumber of twoWaitList 
     */
    public WaitingNumber peekTwoWaitList() {
        return twoWaitList.peek();
    }

    /**
     * This method return a Boolean to check if twoWaitList is empty
     * 
     * @return true if twoWaitList is empty
     */
    public boolean isTwoWaitListEmpty() {
        return twoWaitList.isEmpty();
    }

    /**
     * This methods assign customer to manyWaitList if the table are full and 
     * the number is more than four
     * 
     * @param people (number of people more than 4)
     * @return callNumber (with number of people and its callNumber)
     */
    public String assignToManyWaitList(int people) {
        //Generating a call number in ascending order (e.g. C1)
        String callNumber = "C" + manyCallNumber;
        
        WaitingNumber waitNumber = new WaitingNumber(callNumber, people);
        manyWaitList.add(waitNumber);
        waitingNumbers.put(callNumber, waitNumber);
        manyCallNumber++;

        return callNumber;
    }

    /**
     * This method return the WaitingNumber poll from manyWaitList and removed from the waitingNumbers HashTable
     * 
     * @return the WaitingNumber poll from manyWaitList and removed from the waitingNumbers HashTable
     */
    public WaitingNumber assignFromManyWaitList() {
        WaitingNumber assignedNum = manyWaitList.poll();
        waitingNumbers.remove(assignedNum.getCallNumber());
        return assignedNum;
    }

    /**
     * This method return the top WaitingNumber of twoWaitList 
     * 
     * @return the top WaitingNumber of twoWaitList 
     */
    public WaitingNumber peekManyWaitList() {
        return manyWaitList.peek();
    }

    /**
     * This method return a Boolean to check if manyWaitList is empty
     * 
     * @return true if manyWaitList is empty
     */
    public boolean isManyWaitListEmpty() {
        return manyWaitList.isEmpty();
    }

    /**
     * This method split a four-seat tables to two-seat table
     * 
     * @param tableId of table you want to split into 2 two-seats
     */
    public void splitTable(int tableId) {
        setTableCapacity(tableId, 2);
        controller.updateView();
    }

    /**
     * This method is to return object parameter of a split table
     * 
     * @param tableId of table you have split
     * @return the object parameter of a new split table (e.g. table 1a)
     */
    public Table getSplitTable(int tableId) {
        return tables.get((tableId - 1) + 12);
    }

    /**
     * This method return a Boolean whether a table is split
     * 
     * @param tableId of a four-seat table
     * @return a Boolean whether the table is split
     */
    public boolean isFourSeaterSplit(int tableId) {
        if (tableId <= 6 && tables.get(tableId - 1).getCapacity() == 2) {
            return true;
        }
        return false;
    }

    /**
     * This method combined split tables to normal four-seat table
     * 
     * @param tableId of a split table you want to combine to normal four-seat table
     */
    public void combineSplitTableToNormal(int tableId) {
        Table table = tables.get(tableId - 1);
        table.setStatus(Table.TableStatus.VACANT);
        table.setOccupiedTime(null);
        table.setNumberOfPeople(0);
        table.setColor(Color.WHITE);
        table.setCapacity(4);
        controller.updateView();
    }
}
