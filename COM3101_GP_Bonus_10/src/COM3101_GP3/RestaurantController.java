package COM3101_GP3;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;

public class RestaurantController {

    private RestaurantModel model;
    private RestaurantView view;

    /**
     * This method is the setter of model
     *
     * @param model
     */
    public void setModel(RestaurantModel model) {
        this.model = model;
    }

    /**
     * This method is the setter of view
     *
     * @param view
     */
    public void setView(RestaurantView view) {
        this.view = view;
        attachListeners();
    }

    /**
     * This method is an attachListeners
     */
    private void attachListeners() {
        view.getBtnGetIn().addActionListener((ActionEvent e) -> {
            handleGetIn();
        });
        view.getBtnClean().addActionListener((ActionEvent e) -> {
            handleClean();
        });
        view.getBtnVacant().addActionListener((ActionEvent e) -> {
            handleVacant();
        });
        view.getBtnClose().addActionListener((ActionEvent e) -> {
            handleClose();
        });
        view.getBtnReset().addActionListener((ActionEvent e) -> {
            handleReset();
        });
        view.getBtnCall().addActionListener((ActionEvent e) -> {
            handleCall();
        });
        view.getBtnCombine().addActionListener((ActionEvent e) -> {
            handleCombine();
        });
        view.getBtnSplit().addActionListener((ActionEvent e) -> {
            handleSplit();
        });
    }

    /**
     * This method initialize the UI in view
     */
    public void initializeView() {
        List<Table> tables = model.getTables();
        for (int i = 0; i < 12; i++) {
            Table table = tables.get(i);
            view.initializeTable(
                    table.getId(),
                    table.getColor(),
                    table.getStatus().toString(),
                    table.getNumberOfPeople(),
                    table.getOccupiedTime()
            );
        }
    }
    
    /**
     * This method update the values shows in table labels (lb_Table) and
     * timeLabel in view
     */
    public void updateView() {
        List<Table> tables = model.getTables();

        for (int i = 0; i < 12; i++) {
            Table table = tables.get(i);
            List<Integer> combinedIds = table.getCombinedTableIds();
            String time = "";
            if (table.getOccupiedTime() != null) {
                time = table.getOccupiedTime().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            }
            int splitTableAmount = 0;
            Table.TableStatus splitTableStatus = null;
            String splitTableTime = "";

            //  Assign value to view if a four-seat is split to 2 two-seats
            if (i < 6) {
                boolean isSplit = model.isFourSeaterSplit(i + 1);
                if (isSplit) {
                    Table splitTable = model.getSplitTable(i + 1);
                    splitTableAmount = splitTable.getNumberOfPeople();
                    splitTableStatus = splitTable.getStatus();
                    if (splitTable.getOccupiedTime() != null) {
                        splitTableTime = splitTable.getOccupiedTime().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
                    }
                }
            }

            //  Initialize texts will be updated in lb_Table and timeTable
            String text = "";
            String timeText = "";
            int fontSize = 12;

            //  Update lb_Tables and timeTables for combine tables
            if (!combinedIds.isEmpty()) {
                int primaryTableId = Collections.min(combinedIds);
                int combinedCapacity = getCombinedCapacity(primaryTableId);

                if (table.getId() == primaryTableId) {
                    text = "Table " + primaryTableId + " (" + table.getStatus() + ", Cap: " + combinedCapacity + ")";
                    if (table.getNumberOfPeople() > 0) {
                        text += " " + table.getNumberOfPeople() + " ppl";
                    }
                    
                    if (view.timeLabelGetText(table.getId()) != null) {
                        if (time != null && !time.isEmpty()) {
                            timeText = "Time: " + time;
                        } else {
                            timeText = "";
                        }
                    }
                } else {
                    text = "Combined to Table " + primaryTableId;
                    if (!timeText.equals("")) {
                        timeText = "";
                    }
                }
            } else {
                //  Update values for tables not combined
                int capacity = getTableCapacity(table.getId());
                text = "Table " + table.getId() + " (" + table.getStatus() + ", Cap: " + capacity + ")";
                if (table.getNumberOfPeople() > 0) {
                    text = text + " " + table.getNumberOfPeople() + " ppl";
                }

                fontSize = 12;

                //  Update values for split tables
                if (splitTableStatus != null) {
                    text = text + "/" + table.getId() + "a (" + splitTableStatus + ", Cap: " + capacity + ")";
                    if (splitTableAmount > 0) {
                        text = text + " " + splitTableAmount + " ppl";
                    }

                    fontSize = 9;

                }

                //  Update timeLabel
                if (view.timeLabelGetText(table.getId()) != null) {
                    if (time != null && !time.isEmpty()) {
                        if (splitTableTime != null && !splitTableTime.isEmpty()) {
                            //  While the table is split and both are not vacant
                            timeText = "Time a: " + time + " / Time b: " + splitTableTime;
                        } else {
                            //  While the table is not split
                            timeText = "Time: " + time;
                        }
                    } else {
                        if (splitTableTime != null && !splitTableTime.isEmpty()) {
                            //  While the table is split and the split table (e.g. table 1a) has value and primary table don't
                            timeText = "Time b: " + splitTableTime;
                        } else {
                            //  If the table is not in VACANT status
                            timeText = "";
                        }
                    }
                }
            }
            view.updateTableStatus(table.getId(), text, timeText, table.getColor(), fontSize);
        }
    }

    /**
     * This methods store how many checkboxes user was clicked
     *
     * @param checkbox
     */
    public void handleCheckboxSelection(JCheckBox checkbox) {
        boolean processingGroupSelection = false;
        if (processingGroupSelection) {
            return;
        }
        int index = -1;
        for (int i = 0; i < view.tableCheckboxes.size(); i++) {
            if (view.tableCheckboxes.get(i) == checkbox) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            return;
        }
        Table table = model.getTables().get(index);
        List<Integer> combinedIds = table.getCombinedTableIds();
        if (combinedIds.isEmpty()) {
            return;
        }
        processingGroupSelection = true;
        boolean isSelected = checkbox.isSelected();
        for (int i = 0; i < combinedIds.size(); i++) {
            int id = combinedIds.get(i);
            JCheckBox cb = view.tableCheckboxes.get(id - 1);
            if (cb != checkbox) {
                cb.setSelected(isSelected);
            }
        }
        processingGroupSelection = false;
    }

    /**
     * This table return the capacity of tables from model
     *
     * @param tableId of selected table
     * @return the capacity of selected table
     */
    public int getTableCapacity(int tableId) {
        return model.getTableCapacity(tableId);
    }

    /**
     * This table return the capacity of combined tables from model
     *
     * @param tableId of selected table
     * @return the total capacity of selected combined table
     */
    public int getCombinedCapacity(int tableId) {
        return model.getCombinedCapacity(tableId);
    }

    /**
     * This method handles get in methods (assign group to tables and assign to
     * appropriate waitList while all table are full
     */
    private void handleGetIn() {
        List<Integer> selected = view.getSelectedTables();
        int getinpeopleResult = 0;

        if (model.isClosed()) {
            view.showMessage("The restaurant is closed. No new customers can be added.");
            view.clearSelectedCheckboxes(view.tableCheckboxes);
            return;
        }

        //  if all tables are occupied --> assign numbers to appropriate call list
        //  tell the user choose which wait list first
        if (model.isAllSeatOccupied()) {
            view.showMessage("All tables are occupied. Adding to waiting list.");

            RestaurantGetinPeopleAmount combineDialog = new RestaurantGetinPeopleAmount();
            getinpeopleResult = JOptionPane.showConfirmDialog(view, combineDialog, "Enter Customer Count", JOptionPane.OK_CANCEL_OPTION);

            try {
                if (getinpeopleResult == JOptionPane.OK_OPTION) {
                    int people = combineDialog.getSelectedAmount();
                    assignToWaitList(people);
                    return;
                }

            } catch (Exception e) {
                //  Continue while user close the dialog or click cancel button
            }
        }

        if (selected.isEmpty()) {
            view.showMessage("No table selected!");
            return;
        }

        //  Handling assign values to combined table
        if (selected.size() > 1) {
            List<Integer> combinedIds = null;
            combineTables(selected, combinedIds, getinpeopleResult);
            return;
        }

        if (selected.size() > 1) {
            view.showMessage("Select exactly one table!");
            view.clearSelectedCheckboxes(view.tableCheckboxes);
            return;
        }

        //  Values of selected tables 
        int tableId = selected.get(0);
        Table table = model.getTables().get(tableId - 1);

        //  Handling assign number to 4-seater (not split)
        if (tableId <= 6 && !model.isFourSeaterSplit(tableId)) {
            if (!model.isFourWaitListEmpty()) {
                view.showMessage("Customers are waiting. Use the Call button to assign them first.");
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                return;
            }

            if (table.getStatus() != Table.TableStatus.VACANT) {
                returnNotVacant(table);
                return;
            }

            assignValuesToFourSeat(getinpeopleResult, tableId);

            view.clearSelectedCheckboxes(view.tableCheckboxes);
            return;
        }

        //  Handling assign number to split 4-seater
        if (tableId <= 6 && model.isFourSeaterSplit(tableId)) {
            if (!model.isTwoWaitListEmpty()) {
                view.showMessage("Customers are waiting. Use the Call button to assign them first.");
                return;
            }
            assignValueToSplitFourSeat(tableId, table, getinpeopleResult);
            return;
        }

        //  Handling assign number to 2-seater
        if (tableId > 6 && tableId <= 12) {
            if (!model.isTwoWaitListEmpty()) {
                view.showMessage("Customers are waiting. Use the Call button to assign them first.");
                return;
            }

            if (table.getStatus() != Table.TableStatus.VACANT) {
                returnNotVacant(table);
                return;
            }

            assignNormalTwoSeat(getinpeopleResult, tableId);

            view.clearSelectedCheckboxes(view.tableCheckboxes);
        }
    }

    /**
     * This method is to assign number of people to suitable wait list while all
     * tables were occupied
     *
     * @param people (number of how many people inside the table)
     */
    private void assignToWaitList(int people) {
        /**
         * People fewer to 2: assign to twoWaitList in model People between 2
         * and 4: assign to fourWaitList in model people more than 4: assign to
         * manyWaitList in model
         */
        if (people <= 2) {
            String callNumber = model.assignToTwoWaitList(people);
            view.addElementToTwoWaitList(callNumber, people);
        } else if (people > 2 && people <= 4) {
            String callNumber = model.assignToFourWaitList(people);
            view.addElementToFourWaitList(callNumber, people);
        } else {
            String callNumber = model.assignToManyWaitList(people);
            view.addElementToManyWaitList(callNumber, people);
        }
        view.clearSelectedCheckboxes(view.tableCheckboxes);
    }

    /**
     * This method to check if the table is combined and perform combine tables
     *
     * @param selected tables selected by users
     * @param combinedIds tableId that tables will be combined
     * @param getinpeopleResult choice of getinpeopleResult dialog
     */
    private void combineTables(List<Integer> selected, List<Integer> combinedIds, int getinpeopleResult) {
        for (int tableId : selected) {
            Table table = model.getTables().get(tableId - 1);
            List<Integer> tableCombinedIds = table.getCombinedTableIds();
            if (combinedIds == null) {
                combinedIds = tableCombinedIds;
            } else if (!combinedIds.equals(tableCombinedIds)) {
                view.showMessage("Selected tables do not belong to the same combined group!");
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                return;
            }
        }

        if (combinedIds != null && !combinedIds.isEmpty()) {
            assignCombineTables(combinedIds, getinpeopleResult);

        }
    }

    /**
     * This method assign values to the combined tables
     *
     * @param combinedIds tableId that tables will be combined
     * @param getinpeopleResult choice of getinpeopleResult dialog
     */
    private void assignCombineTables(List<Integer> combinedIds, int getinpeopleResult) {
        if (!model.isManyWaitListEmpty()) {
            view.showMessage("Customers are waiting. Use the Call button to assign them first.");
            return;
        }

        int primaryTableId = Collections.min(combinedIds);
        Table primaryTable = model.getTables().get(primaryTableId - 1);
        if (primaryTable.getStatus() != Table.TableStatus.VACANT) {
            view.showMessage("The combined table is not vacant!");
            view.clearSelectedCheckboxes(view.tableCheckboxes);
            return;
        }

        int combinedCapacity = getCombinedCapacity(primaryTableId);
        RestaurantGetinPeopleAmount dialog = new RestaurantGetinPeopleAmount();

        getinpeopleResult = JOptionPane.showConfirmDialog(view,
                dialog, "Enter Customer Count", JOptionPane.OK_CANCEL_OPTION);
        if (getinpeopleResult == JOptionPane.OK_OPTION) {
            int people = dialog.getSelectedAmount();
            if (people > combinedCapacity) {
                view.showMessage("Number of people exceeds combined capacity!");
                return;
            }

            if (people > 0) {
                Color color = generateColor();
                model.assignCombinedTable(combinedIds, color, LocalTime.now(), people);
            }
        }
        view.clearSelectedCheckboxes(view.tableCheckboxes);
    }

    /**
     * This method is to unsplit assign values to four seat tables
     *
     * @param getinpeopleResult choice of getinpeopleResult dialog
     * @param tableId selected id of table
     */
    private void assignValuesToFourSeat(int getinpeopleResult, int tableId) {
        RestaurantGetinPeopleAmount combineDialog = new RestaurantGetinPeopleAmount();
        getinpeopleResult = JOptionPane.showConfirmDialog(view, combineDialog, "Enter Customer Count", JOptionPane.OK_CANCEL_OPTION);
        try {
            if (getinpeopleResult == JOptionPane.OK_OPTION) {
                int getInPeople = combineDialog.getSelectedAmount();
                int tableCapacity = getTableCapacity(tableId);
                if (getInPeople > tableCapacity) {
                    view.showMessage("Number of people: " + getInPeople + " exceeds table capacity: " + tableCapacity + "!");
                    return;
                }

                if (getInPeople > 0) {
                    Color color = generateColor();
                    model.assignTable(tableId, color, LocalTime.now(), getInPeople);
                }
            }
        } catch (Exception e) {
            //  Continue while user close the dialog or click cancel button
        }
    }

    /**
     * This method is to assign value to a split four seat tables
     *
     * @param tableId id of selected table
     * @param table selected table
     * @param getinpeopleResult choice of getinpeopleResult dialog
     */
    private void assignValueToSplitFourSeat(int tableId, Table table, int getinpeopleResult) {
        RestaurantGetinPeopleAmount combineDialog = new RestaurantGetinPeopleAmount();
        getinpeopleResult = JOptionPane.showConfirmDialog(view, combineDialog, "Enter Customer Count", JOptionPane.OK_CANCEL_OPTION);
        try {
            if (getinpeopleResult == JOptionPane.OK_OPTION) {
                int getInPeople = combineDialog.getSelectedAmount();
                int tableCapacity = getTableCapacity(tableId);

                if (getInPeople > tableCapacity) {
                    view.showMessage("Number of people: " + getInPeople + " exceeds table capacity: " + tableCapacity + "!");
                    String storeWaitListChoice = view.selectPerformActionTable("Do you want to store this group to waiting list? (Y/N)");
                    storeWaitList(storeWaitListChoice, getInPeople);
                    return;
                }

                //  User choose which split table they want to store (split table should be changed to cyan)
                if (getInPeople > 0) {
                    chooseAssignValueToSplitFour(tableId, table, getInPeople);
                }
            }
        } catch (Exception e) {
            //  Continue while user close the dialog or click cancel button
        }
    }

    /**
     * This method allows user to choose which split table they want to assign
     *
     * @param tableId of selected tables
     * @param table selected tables
     */
    private void chooseAssignValueToSplitFour(int tableId, Table table, int getInPeople) {
        String splitGroupId = view.selectPerformActionTable("Select a group (a for table "
                + tableId + ", b for table " + tableId + "a) you want to assign values");
        switch (splitGroupId.toLowerCase()) {
            case "a":
                if (model.getTables().get(tableId - 1).getStatus() != Table.TableStatus.VACANT) {
                    returnNotVacant(table);
                    return;
                }
                model.assignTable(tableId, Color.CYAN, LocalTime.now(), getInPeople);
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                return;

            case "b":
                if (model.getTables().get((tableId - 1) + 12).getStatus() != Table.TableStatus.VACANT) {
                    returnNotVacant(table);
                    return;
                }
                model.assignTable(tableId + 12, Color.CYAN, LocalTime.now(), getInPeople);
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                return;

            default:
                view.showMessage("Please enter a valid group ID (a/b)!");
                return;
        }
    }

    /**
     * This method assign values to a normal two-seat tables (table seven to
     * table twelve) twelve)
     *
     * @param tableId of selected table
     * @param getinpeopleResult choice of getinpeopleResult dialog
     * @param combineDialog number result of getinpeopleResult dialog
     */
    private void assignNormalTwoSeat(int getinpeopleResult, int tableId) {

        RestaurantGetinPeopleAmount combineDialog = new RestaurantGetinPeopleAmount();
        getinpeopleResult = JOptionPane.showConfirmDialog(view, combineDialog, "Enter Customer Count", JOptionPane.OK_CANCEL_OPTION);

        try {
            if (getinpeopleResult == JOptionPane.OK_OPTION) {
                int getInPeople = combineDialog.getSelectedAmount();
                int tableCapacity = getTableCapacity(tableId);
                
                if (getInPeople > tableCapacity) {
                    view.showMessage("Number of people: " + getInPeople + " exceeds table capacity: " + tableCapacity + "!");

                    String storeWaitListChoice = view.selectPerformActionTable("Do you want to store this group to waiting list? (Y/N)");

                    storeWaitList(storeWaitListChoice, getInPeople);
                    return;
                }

                if (getInPeople > 0) {
                    Color color = generateColor();
                    model.assignTable(tableId, color, LocalTime.now(), getInPeople);
                }
            }
        } catch (Exception e) {
            //  Continue while user close the dialog or click cancel button
        }
    }

    /**
     * This method set a selected table to CLEANING status
     */
    private void handleClean() {
        //  List to store which tables will be cleaned
        List<Integer> tablesToClean = new ArrayList<Integer>();

        //  List to store the selected tables 
        List<Integer> selectedTables = view.getSelectedTables();

        tablesToClean = getTablesToClean(tablesToClean, selectedTables);

        cleanSelectedTables(tablesToClean);

        view.clearSelectedCheckboxes(view.tableCheckboxes);
    }

    /**
     * This table store tables that were selected by users to perform clean
     *
     * @param tablesToClean store tableId that table user wants to clean
     * @param selectedTables tables that user was selected
     * @return updated tablesToClean
     */
    private List<Integer> getTablesToClean(List<Integer> tablesToClean, List<Integer> selectedTables) {
        for (int i = 0; i < selectedTables.size(); i++) {
            int tableId = selectedTables.get(i);
            List<Integer> combinedIds = model.getTables().get(tableId - 1).getCombinedTableIds();
            if (combinedIds.isEmpty()) {
                if (!tablesToClean.contains(tableId)) {
                    tablesToClean.add(tableId);
                }
            } else {
                for (int j = 0; j < combinedIds.size(); j++) {
                    int combinedId = combinedIds.get(j);
                    if (!tablesToClean.contains(combinedId)) {
                        tablesToClean.add(combinedId);
                    }
                }
            }
        }
        return tablesToClean;
    }

    /**
     * This method is to clean the selected tables through ids inside
     * tablesToClean List
     *
     * @param tablesToClean list to store ids of tables need to clean;
     */
    private void cleanSelectedTables(List<Integer> tablesToClean) {
        for (Integer tableId : tablesToClean) {
            if (tableId <= 6 && model.isFourSeaterSplit(tableId)) {
                try {
                    //  If a table is split --> tell user to choose which split table they want to clean
                    //  If success, only the split table is set to vacant
                    String splitGroupId = view.selectPerformActionTable("Select a group (a for table " + tableId + ", b for table " + tableId + "a) you want to clean");
                    
                    switch (splitGroupId.toLowerCase()) {
                        case "a":
                            model.markAsCleaning(tableId);
                            view.clearSelectedCheckboxes(view.tableCheckboxes);
                            return;

                        case "b":
                            model.markAsCleaning(tableId + 12);
                            view.clearSelectedCheckboxes(view.tableCheckboxes);
                            return;
                        default:
                            view.showMessage("Please enter a valid group ID (a/b)!");
                            return;
                    }
                } catch (Exception e) {
                    //  Continue while user close the dialog or click cancel button
                }
            } else {
                //  Other scenarios
                model.markAsCleaning(tableId);
            }
        }
    }

    /**
     * This method set a selected table to VACANT status
     */
    private void handleVacant() {
        //  List to store which tables will be set to VACANT
        List<Integer> tablesToVacant = new ArrayList<Integer>();

        //  List to store the selected tables
        List<Integer> selectedTables = view.getSelectedTables();

        tablesToVacant = setTablesToVacant(tablesToVacant, selectedTables);

        //  Boolean to check if all tables in tablesToVacant are all cleaning
        boolean allCleaning = true;
        for (Integer id : tablesToVacant) {
            Table table = model.getTables().get(id - 1);
            if (table.getStatus() != Table.TableStatus.CLEANING) {
                allCleaning = false;
                break;
            }
        }

        //  Mark all valid tables to VACANT
        if (allCleaning) {
            for (Integer id : tablesToVacant) {
                model.markAsVacant(id);
            }
        } else {
            view.showMessage("All selected tables must be in CLEANING state to be set to VACANT.");
        }
        view.clearSelectedCheckboxes(view.tableCheckboxes);
    }

    /**
     * This method is to return a list with table ids that need to be vacant
     *
     * @param tablesToVacant a list will store tables that will be vacant
     * @param selectedTables table ids that users were selected
     * @return a list with table ids that need to be vacant
     */
    private List<Integer> setTablesToVacant(List<Integer> tablesToVacant, List<Integer> selectedTables) {
        for (int i = 0; i < selectedTables.size(); i++) {
            int tableId = selectedTables.get(i);
            List<Integer> combinedIds = model.getTables().get(tableId - 1).getCombinedTableIds();
            if (combinedIds.isEmpty()) {
                if (!tablesToVacant.contains(tableId)) {

                    //  If the table is split --> user choose table want to vacant
                    //  If success, only the split table is set to vacant
                    if (tableId <= 6 && model.isFourSeaterSplit(tableId)) {
                        String splitGroupId = view.selectPerformActionTable("Select a group (a for table " + tableId + ", b for table " + tableId + "a) you want to set to vacant");
                        try {
                            switch (splitGroupId.toLowerCase()) {
                                case "a":
                                    tablesToVacant.add(tableId);
                                    break;
                                case "b":
                                    tablesToVacant.add(tableId + 12);
                                    break;
                                default:
                                    view.showMessage("Please enter a valid group ID (a/b)!");
                                    break;
                            }
                        } catch (Exception e) {
                            //  Continue while user close the dialog or click cancel button
                        }
                    } else {
                        tablesToVacant.add(tableId);
                    }
                }
            } else {
                for (int j = 0; j < combinedIds.size(); j++) {
                    int combinedId = combinedIds.get(j);
                    if (!tablesToVacant.contains(combinedId)) {
                        tablesToVacant.add(combinedId);
                    }
                }
            }
        }
        return tablesToVacant;
    }

    /**
     * The method to not allow user get in and call after the restaurant close
     */
    private void handleClose() {
        int confirmation = JOptionPane.showConfirmDialog(view, "Are you sure you want to close the restaurant? No new customers will be allowed, and waiting lists will be cleared.", "Confirm Close", JOptionPane.YES_NO_OPTION);
        if (confirmation == JOptionPane.YES_OPTION) {
            model.setClosed(true);

            model.getWaitingNumbers().clear();
            view.clearAllWaitList();
            view.showMessage("Restaurant is now closed. No new customers can be get in, and waiting lists have been cleared.");
        }
        view.clearSelectedCheckboxes(view.tableCheckboxes);
    }

    /**
     * The method to allow user reset all tables
     */
    private void handleReset() {
        int confirmation = JOptionPane.showConfirmDialog(view, "Are you sure you want to end the day?", "Confirm End of Day", JOptionPane.YES_NO_OPTION);
        if (confirmation == JOptionPane.YES_OPTION) {
            model.resetAllTable();
            updateView();
            view.showMessage("Day ended successfully. All tables reset.");
            view.clearAllWaitList();

            model.setClosed(false);

            //  If the table is split --> combine to original four-seat table
            for (int i = 0; i < 6; i++) {
                if (model.isFourSeaterSplit(i + 1)) {
                    model.combineSplitTableToNormal(i + 1);
                }
            }

        }
        view.clearSelectedCheckboxes(view.tableCheckboxes);
    }

    /**
     * Method to assign a value from waitLists
     */
    private void handleCall() {
        //  List to store the selected tables
        List<Integer> selectedTables = view.getSelectedTables();
        if (model.isClosed()) {
            view.showMessage("The restaurant is closed. No new customers can be added.");
            view.clearSelectedCheckboxes(view.tableCheckboxes);
            return;
        }

        try {

            if (model.isFourWaitListEmpty() && model.isTwoWaitListEmpty() && model.isManyWaitListEmpty()) {
                view.showMessage("Currently all waiting lists are empty!");
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                return;
            }

            String assignOptionId = view.selectPerformActionTable("Select a waiting list you want to assign value (a for not more than 4, b for not more than 2, c for more than 4)");

            int tableId = selectedTables.get(0);
            Table table = model.getTables().get(tableId - 1);
            WaitingNumber assignNumber = null;

            switch (assignOptionId.toLowerCase()) {
                //  Assign number from fourWaitList 
                case "a":
                    assignFromFourWaitListOperation(table, tableId, selectedTables, assignNumber);
                    return;

                //  Assign number from twoWaitList 
                case "b":
                    assignFromTwoWaitListOperation(table, tableId, selectedTables, assignNumber);
                    return;

                //  Assign values from manyWaitList  
                //  Can only assign values to combine tables    
                case "c":
                    assignFromManyWaitListOperation(table, selectedTables);
                    return;

                default:
                    view.showMessage("Please enter a valid group ID");
                    return;
            }

        } catch (Exception e) {
            //  Continue while user close the dialog or click cancel button
        }
    }

    /**
     * This method assign values to a vacant four-seat tables from fourWaitList
     *
     * @param table selected table
     * @param tableId id of selected table
     * @param selectedTables list to store chosen tables
     * @param assignNumber WaitingNumber to assign to selected table
     */
    private void assignFromFourWaitListOperation(Table table, int tableId, List<Integer> selectedTables, WaitingNumber assignNumber) {
        if (table.getStatus() != Table.TableStatus.VACANT) {
            returnNotVacant(table);
            return;
        }

        if (model.isFourWaitListEmpty()) {
            view.showMessage("Currently the wait list is empty");
            view.clearSelectedCheckboxes(view.tableCheckboxes);
            return;
        }

        if (selectedTables.size() != 1) {
            view.showMessage("Please select exactly one table to call customers!");
            return;
        }

        assignNumber = model.peekFourWaitList();

        if (assignNumber.getPeople() > table.getCapacity()) {
            view.showMessage("Number of people: " + assignNumber.getPeople() + " exceeds table capacity: " + table.getCapacity() + "!");
            return;
        }

        //  Assign values to unsplit four-seat tables  
        if (tableId <= 6 && !model.isFourSeaterSplit(tableId)) {
            assignFourSeatFromFourWaitList(tableId, assignNumber);
        }
    }

    /**
     * This method assign values from fourWaitList to a vacant four-seat table
     *
     * @param tableId of the selected table
     * @param assignNumber WaitingNumber want to assign to the table
     */
    private void assignFourSeatFromFourWaitList(int tableId, WaitingNumber assignNumber) {
        Color color = generateColor();

        assignNumber = model.assignFromFourWaitList();

        model.assignTable(tableId, color, LocalTime.now(), assignNumber.getPeople());
        view.removeFromFourWaitingList(assignNumber.getCallNumber(), assignNumber.getPeople());
        view.clearSelectedCheckboxes(view.tableCheckboxes);
    }

    /**
     * This method assign values to a vacant tables from twoWaitList
     *
     * @param table table to be assigned
     * @param tableId id of the selected table
     * @param selectedTables tables selected by the user
     * @param assignNumber values ready to be assign
     */
    private void assignFromTwoWaitListOperation(Table table, int tableId, List<Integer> selectedTables, WaitingNumber assignNumber) {
        if (selectedTables.size() != 1) {
            view.showMessage("Please select exactly one table to call customers!");
            return;
        }

        if (model.isTwoWaitListEmpty()) {
            view.showMessage("Currently the wait list is empty");
            view.clearSelectedCheckboxes(view.tableCheckboxes);
            return;
        }

        assignNumber = model.peekTwoWaitList();

        if (assignNumber.getPeople() > table.getCapacity()) {
            view.showMessage("Number of people: " + assignNumber.getPeople() + " exceeds table capacity: " + table.getCapacity() + "!");
            return;
        }

        //  Assign values to unsplit four-seat table 
        if (tableId <= 6 && !model.isFourSeaterSplit(tableId)) {

            assignFromTwoWaitList(table, tableId, assignNumber);
            return;
        }

        //  Assign values to split four-seat table
        if (tableId <= 6 && model.isFourSeaterSplit(tableId)) {
            //  Select a group user want to assign value   
            assignSplitSeatFromTwoWaitList(tableId, assignNumber);
            return;
        }

        //  Assign values to two-seat tables
        if (tableId > 6 && tableId <= 12) {

            assignFromTwoWaitList(table, tableId, assignNumber);
            return;
        }
    }

    /**
     * This method assign values form twoWaitList to unsplit four seat or an
     * original two-seat
     *
     * @param table selected table
     * @param tableId id of selected table
     * @param assignNumber WaitingNumber want to assign to the table
     */
    private void assignFromTwoWaitList(Table table, int tableId, WaitingNumber assignNumber) {
        if (table.getStatus() != Table.TableStatus.VACANT) {
            returnNotVacant(table);
            return;
        }

        Color color = generateColor();

        assignNumber = model.assignFromTwoWaitList();

        model.assignTable(tableId, color, LocalTime.now(), assignNumber.getPeople());
        view.removeFromTwoWaitingList(assignNumber.getCallNumber(), assignNumber.getPeople());
        view.clearSelectedCheckboxes(view.tableCheckboxes);
    }

    /**
     * This method assign values from twoWaitList to a split four-seat
     *
     * @param tableId id of selected table
     * @param assignNumber WaitingNumber want to assign to the table
     */
    private void assignSplitSeatFromTwoWaitList(int tableId, WaitingNumber assignNumber) {
        String splitGroupId = view.selectPerformActionTable("Select a group (a for table " + tableId + ", b for table " + tableId + "a) you want to assign values");
        switch (splitGroupId.toLowerCase()) {
            case "a":
                if (model.getTables().get(tableId - 1).getStatus() != Table.TableStatus.VACANT) {
                    returnNotVacant(model.getTables().get(tableId - 1));
                    return;
                }

                assignNumber = model.assignFromTwoWaitList();

                model.assignTable(tableId, Color.CYAN, LocalTime.now(), assignNumber.getPeople());
                view.removeFromTwoWaitingList(assignNumber.getCallNumber(), assignNumber.getPeople());
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                return;

            case "b":
                if (model.getTables().get((tableId - 1) + 12).getStatus() != Table.TableStatus.VACANT) {
                    returnNotVacant(model.getTables().get((tableId - 1) + 12));
                    return;
                }

                assignNumber = model.assignFromTwoWaitList();

                model.assignTable(tableId + 12, Color.CYAN, LocalTime.now(), assignNumber.getPeople());
                view.removeFromTwoWaitingList(assignNumber.getCallNumber(), assignNumber.getPeople());
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                return;

            default:
                view.showMessage("Please enter a valid group ID (a/b)!");
                return;
        }
    }

    /**
     * This method assign values to a combined table from manyWaitList
     *
     * @param table table to be assigned
     * @param selectedTables tables selected by the user
     */
    private void assignFromManyWaitListOperation(Table table, List<Integer> selectedTables) {
        if (model.isManyWaitListEmpty()) {
            view.showMessage("Currently the wait list is empty");
            view.clearSelectedCheckboxes(view.tableCheckboxes);
            return;
        }

        List<Integer> combinedIds = null;
        for (int id : selectedTables) {
            table = model.getTables().get(id - 1);
            List<Integer> tableCombinedIds = table.getCombinedTableIds();
            if (combinedIds == null) {
                combinedIds = tableCombinedIds;
            } else if (!combinedIds.equals(tableCombinedIds)) {
                view.showMessage("Selected tables do not belong to the same combined group!");
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                return;
            }
        }

        if (combinedIds != null && !combinedIds.isEmpty()) {
            int primaryTableId = Collections.min(combinedIds);
            Table primaryTable = model.getTables().get(primaryTableId - 1);
            if (primaryTable.getStatus() != Table.TableStatus.VACANT) {
                view.showMessage("The combined table is not vacant!");
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                return;
            }

            int combinedCapacity = getCombinedCapacity(primaryTableId);
            WaitingNumber people = model.peekManyWaitList();

            if (people.getPeople() > combinedCapacity) {
                view.showMessage("Number of people exceeds combined capacity!");
                return;
            }

            if (people.getPeople() > 0) {

                people = model.assignFromManyWaitList();

                Color color = generateColor();
                model.assignCombinedTable(combinedIds, color, LocalTime.now(), people.getPeople());

                view.removeFromManyWaitingList(people.getCallNumber(), people.getPeople());
            }

            view.clearSelectedCheckboxes(view.tableCheckboxes);
            return;
        }
    }

    /**
     * combining a table
     */
    private void handleCombine() {
        List<Integer> selectedTables = view.getSelectedTables();

        //  Only 1 table selected & table is split --> combine split table to normal 4-seater
        if (selectedTables.size() < 2) {
            combineSplitTable(selectedTables);
            return;
        }

        //  Exceptions 
        for (int tableId : selectedTables) {
            Table table = model.getTables().get(tableId - 1);
            if (!table.getCombinedTableIds().isEmpty()) {
                view.showMessage("Some tables are already combined!");
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                return;
            }
            if (table.getStatus() != Table.TableStatus.VACANT) {
                view.showMessage("Table " + tableId + " is not vacant!");
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                return;
            }

            if (model.isFourSeaterSplit(tableId)) {
                view.showMessage("Some tables has been split!");
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                return;
            }

        }

        //  Add the capacity of combine table with primary to others 
        int totalCapacity = 0;
        for (int tableId : selectedTables) {
            totalCapacity += getTableCapacity(tableId);
        }

        Color groupColor = generateColor();
        model.combineTables(selectedTables, groupColor, 0);
        updateCombinedTableDisplay(selectedTables);

        view.showMessage("Tables combined successfully! Combined capacity: " + totalCapacity);
        view.clearSelectedCheckboxes(view.tableCheckboxes);
    }

    /**
     * This method combine a split table to a normal four-seat table
     *
     * @param selectedTables the table want to combine to original four-seat
     * table
     */
    private void combineSplitTable(List<Integer> selectedTables) {
        int tableId = selectedTables.get(0);

        if (selectedTables.size() == 1) {

            if ((tableId - 1) < 6 && model.isFourSeaterSplit(tableId)) {

                Table table = model.getTables().get(tableId - 1);
                Table splitTable = model.getSplitTable(tableId);

                if (table.getStatus() != Table.TableStatus.VACANT || splitTable.getStatus() != Table.TableStatus.VACANT) {
                    view.showMessage("Fail to combine! At least one of the split table is not vacant!");
                    view.clearSelectedCheckboxes(view.tableCheckboxes);
                    return;
                }

                model.combineSplitTableToNormal(tableId);

                view.clearSelectedCheckboxes(view.tableCheckboxes);
                return;
            }
        }
        view.showMessage("Select at least 2 tables to combine!");
        view.clearSelectedCheckboxes(view.tableCheckboxes);
        return;
    }

    /**
     * The method update the combined table status
     *
     * @param tableIds that combine with selected table
     */
    private void updateCombinedTableDisplay(List<Integer> tableIds) {
        int primaryTable = tableIds.get(0);
        for (int i = 1; i < tableIds.size(); i++) {
            if (tableIds.get(i) < primaryTable) {
                primaryTable = tableIds.get(i);
            }
        }
        Color groupColor = model.getTables().get(primaryTable - 1).getColor();
        for (int i = 0; i < tableIds.size(); i++) {
            int tableId = tableIds.get(i);
            if (tableId != primaryTable) {
                view.updateCombinedStatus(tableId, primaryTable, groupColor);
            }
        }
    }

    /**
     * The method split a four-seat table to 2 split two-seat tables
     */
    private void handleSplit() {
        List<Integer> selectedTables = view.getSelectedTables();

        List<Integer> combinedIds = new LinkedList<>();
        List<Integer> firstCombinedIds = new LinkedList<>();
        if (selectedTables.isEmpty()) {
            view.showMessage("No table selected!");
            return;
        }

        //  Split a combined table to original status 
        if (selectedTables.size() > 1) {
            splitCombineTable(selectedTables, combinedIds, firstCombinedIds);
            return;
        }

        //  Boolean to check if there are vacant two-seat tables --> if no cannot perform split
        boolean anyTwoVacant = isAnyTwoVacant(combinedIds);
        List<Table> tables = model.getTables();
        for (int i = 6; i < 12; i++) {
            if (tables.get(i).getCapacity() == 2 && tables.get(i).getStatus() == Table.TableStatus.VACANT) {
                anyTwoVacant = true;
                break;
            }

            if (combinedIds.contains(i + 1)) {
                anyTwoVacant = false;
                break;
            }
        }

        //  Perform split operations 
        if (!anyTwoVacant) {
            splitFourTable();
        } else {
            view.showMessage("Two-seat tables available, no need to split");
            view.clearSelectedCheckboxes(view.tableCheckboxes);
        }
    }

    /**
     * This method split combined tables to original status
     *
     * @param selectedTables tables user want to split to
     * @param combinedIds ids of a combined table
     * @param firstCombinedIds ids of a combined table (to compare)
     */
    private void splitCombineTable(List<Integer> selectedTables, List<Integer> combinedIds, List<Integer> firstCombinedIds) {
        firstCombinedIds = model.getTables().get(selectedTables.get(0) - 1).getCombinedTableIds();

        for (int tableId : selectedTables) {
            combinedIds = model.getTables().get(tableId - 1).getCombinedTableIds();
            if (!combinedIds.equals(firstCombinedIds)) {
                view.showMessage("Selected tables are not in the same combined group.");
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                return;
            }
        }

        for (int tableId : firstCombinedIds) {
            Table table = model.getTables().get(tableId - 1);
            if (table.getStatus() != Table.TableStatus.VACANT) {
                view.showMessage("Cannot split a combined table that is occupied/cleaning!");
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                return;
            }
        }

        int confirm = JOptionPane.showConfirmDialog(view, "Are you sure you want to split the combined table?", "Confirm Split", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            for (int tableId : firstCombinedIds) {
                Table table = model.getTables().get(tableId - 1);
                table.setCombinedTableIds(new ArrayList<>());
                table.setStatus(Table.TableStatus.VACANT);
                table.setColor(Color.WHITE);
                table.setOccupiedTime(null);
                table.setNumberOfPeople(0);
            }
            updateView();
        }
        view.clearSelectedCheckboxes(view.tableCheckboxes);
    }
    
    /**
     * This method returns a Boolean whether there are any vacant two-seat tables 
     * 
     * @param combinedIds List of ids which were combined into a combine table
     * @return (false: there are no two-seat table vacant, true: there are two-seat tables vacant)
     */
    private boolean isAnyTwoVacant(List<Integer> combinedIds) {
        boolean anyTwoVacant = false;
        List<Table> tables = model.getTables();
        for (int i = 6; i < 12; i++) {
            if (tables.get(i).getCapacity() == 2 && tables.get(i).getStatus() == Table.TableStatus.VACANT) {
                anyTwoVacant = true;
                break;
            }

            if (combinedIds.contains(i + 1)) {
                anyTwoVacant = false;
                break;
            }
        }

        return anyTwoVacant;
    }
    
    /**
     * This method split a four-seat table to 2 two-seat tables
     */
    private void splitFourTable() {
        List<Integer> selected = view.getSelectedTables();
        if (selected.size() != 1) {
            view.showMessage("Select exactly one table!");
            view.clearSelectedCheckboxes(view.tableCheckboxes);
            return;
        }
        int tableId = selected.get(0);
        Table table = model.getTables().get(tableId - 1);
        if (tableId >= 7 && tableId <= 12) {
            view.showMessage("This is a two-seat table and cannot be split");
            view.clearSelectedCheckboxes(view.tableCheckboxes);
            return;
        }
        if (model.isFourSeaterSplit(tableId)) {
            view.showMessage("The table is already split!");
            view.clearSelectedCheckboxes(view.tableCheckboxes);
        } else {
            if (table.getStatus() != Table.TableStatus.VACANT) {
                returnNotVacant(table);
            } else {
                model.splitTable(tableId);
                view.clearSelectedCheckboxes(view.tableCheckboxes);
            }
        }
    }

    /**
     * This methods helps user to choose which waitList they want to store if
     * the table are not available
     *
     * @param storeWaitListChoice
     * @param getInPeople
     */
    private void storeWaitList(String storeWaitListChoice, int getInPeople) {

        switch (storeWaitListChoice.toLowerCase()) {
            case "y":
                if (getInPeople <= 4) {
                    String callNumber = model.assignToFourWaitList(getInPeople);
                    view.addElementToFourWaitList(callNumber, getInPeople);
                } else if (getInPeople > 4) {
                    String callNumber = model.assignToManyWaitList(getInPeople);
                    view.addElementToManyWaitList(callNumber, getInPeople);
                }
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                break;

            case "n":
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                break;

            default:
                view.showMessage("Please enter a valid id (y/n)");
                view.clearSelectedCheckboxes(view.tableCheckboxes);
                break;
        }
    }

    /**
     * This method return messages while the selected table is not vacant
     *
     * @param table
     */
    private void returnNotVacant(Table table) {
        if (table.getStatus() != Table.TableStatus.VACANT) {
            if (table.getStatus() == Table.TableStatus.OCCUPIED) {
                view.showMessage("This table is already occupied!");
                view.clearSelectedCheckboxes(view.tableCheckboxes);
            } else if (table.getStatus() == Table.TableStatus.CLEANING) {
                view.showMessage("This table is still cleaning, not available!");
                view.clearSelectedCheckboxes(view.tableCheckboxes);
            }
        }
    }

    /**
     * This method generates a color for unsplit and combine tables
     *
     * @return random color
     */
    private Color generateColor() {
        Random random = new Random();
        int red = random.nextInt(256);
        int green = random.nextInt(256);
        int blue = random.nextInt(256);
        Color color = new Color(red, green, blue);

        return color;
    }

}
