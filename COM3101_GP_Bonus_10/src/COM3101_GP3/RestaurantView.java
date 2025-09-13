package COM3101_GP3;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class RestaurantView extends javax.swing.JFrame {

    private RestaurantController controller;
    
     // A waiting list to store less or less-than 4 people
    private DefaultListModel<String> fourWaitingListModel = new DefaultListModel<>(); 
    
    // A waiting list to store number less than 2 people
    private DefaultListModel<String> twoWaitingListModel = new DefaultListModel<>();  
    
    // A waiting list to store number more than 4 people (combine table)
    private DefaultListModel<String> manyWaitingListModel = new DefaultListModel<>();  

    /**
     * Setter of the controller
     *
     * @param controller
     */
    public void setController(RestaurantController controller) {
        this.controller = controller;
    }

    /**
     * Constructor of the view class
     */
    public RestaurantView() {
        initComponents();
    }

    public List<JCheckBox> tableCheckboxes = new ArrayList<>();

    /**
     * This method set up available tables
     */
    public void setupTableUI() {
        tableCheckboxes.add(cb_Table1);
        tableCheckboxes.add(cb_Table2);
        tableCheckboxes.add(cb_Table3);
        tableCheckboxes.add(cb_Table4);
        tableCheckboxes.add(cb_Table5);
        tableCheckboxes.add(cb_Table6);
        tableCheckboxes.add(cb_Table7);
        tableCheckboxes.add(cb_Table8);
        tableCheckboxes.add(cb_Table9);
        tableCheckboxes.add(cb_Table10);
        tableCheckboxes.add(cb_Table11);
        tableCheckboxes.add(cb_Table12);

        for (int i = 0; i < tableCheckboxes.size(); i++) {
            final JCheckBox checkbox = tableCheckboxes.get(i);
            checkbox.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    controller.handleCheckboxSelection(checkbox);
                }
            });
        }

        fourWaitList.setModel(fourWaitingListModel);
        twoWaitList.setModel(twoWaitingListModel);
        manyWaitList.setModel(manyWaitingListModel);
    }

    /**
     * This method return labels that will show tables status
     *
     * @param tableId
     * @return getLabelById (change values of lb_Table)
     */
    private JLabel getLabelById(int tableId) {
        switch (tableId) {
            case 1:
                return lb_Table1;
            case 2:
                return lb_Table2;
            case 3:
                return lb_Table3;
            case 4:
                return lb_Table4;
            case 5:
                return lb_Table5;
            case 6:
                return lb_Table6;
            case 7:
                return lb_Table7;
            case 8:
                return lb_Table8;
            case 9:
                return lb_Table9;
            case 10:
                return lb_Table10;
            case 11:
                return lb_Table11;
            case 12:
                return lb_Table12;
            default:
                return null;
        }
    }

    /**
     * This method return labels that will show the time of a table
     *
     * @param tableId
     * @return lb_Time (change times of timeLabels)
     */
    private JLabel getTimeLabelById(int tableId) {
        switch (tableId) {
            case 1:
                return lb_Time1;
            case 2:
                return lb_Time2;
            case 3:
                return lb_Time3;
            case 4:
                return lb_Time4;
            case 5:
                return lb_Time5;
            case 6:
                return lb_Time6;
            case 7:
                return lb_Time7;
            case 8:
                return lb_Time8;
            case 9:
                return lb_Time9;
            case 10:
                return lb_Time10;
            case 11:
                return lb_Time11;
            case 12:
                return lb_Time12;
            default:
                return null;
        }
    }

    /**
     * This method is a getter of get in button
     *
     * @return get in button
     */
    public JButton getBtnGetIn() {
        return bt_GetIn;
    }

    /**
     * This method is a getter of combine button
     *
     * @return combine button
     */
    public JButton getBtnCombine() {
        return bt_Combine;
    }

    /**
     * This method is a getter of split button
     *
     * @return split button
     */
    public JButton getBtnSplit() {
        return bt_Split;
    }

    /**
     * This method is a getter of clean button
     *
     * @return clean button
     */
    public JButton getBtnClean() {
        return bt_Clean;
    }

    /**
     * This method is a getter of vacant button
     *
     * @return vacant button
     */
    public JButton getBtnVacant() {
        return bt_Vacant;
    }

    /**
     * This method is a getter of close button
     *
     * @return close button
     */
    public JButton getBtnClose() {
        return bt_Close;
    }

    /**
     * This method is a getter of reset button
     *
     * @return reset button
     */
    public JButton getBtnReset() {
        return bt_Reset;
    }

    /**
     * This method is a getter of call button
     *
     * @return call button
     */
    public JButton getBtnCall() {
        return bt_Call;
    }

    /**
     * This method initialize the table while have no value assign to any tables
     *
     * @param tableId
     * @param color
     * @param status
     * @param people
     * @param time
     */
    public void initializeTable(int tableId, Color color, String status, 
                                int people, LocalTime time) {
        JLabel label = getLabelById(tableId);

        int capacity = controller.getTableCapacity(tableId);
        String text = "Table " + tableId + " (" + status + ", Cap: " + capacity + ")";
        if (people > 0) {
            text = text + " " + people + " ppl";
        }
        label.setText(text);
        label.setBackground(color);
        label.setForeground(getTextColor(color));
        label.setOpaque(true);

        JLabel timeLabel = getTimeLabelById(tableId);
        if (timeLabel != null) {
            if (time != null) {
                String timeText = time.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
                timeLabel.setText("Time: " + timeText);
            } else {
                timeLabel.setText("");
            }
        }
    }

    /**
     * This method returns a list of selected tables
     *
     * @return list of selected tables
     */
    public List<Integer> getSelectedTables() {
        List<Integer> selected = new ArrayList<Integer>();
        for (int i = 0; i < tableCheckboxes.size(); i++) {
            JCheckBox checkbox = tableCheckboxes.get(i);
            if (checkbox.isSelected()) {
                selected.add(i + 1);
            }
        }
        return selected;
    }

    /**
     * This method clear all the selected checkboxes after actions
     *
     * @param checkboxes
     */
    public void clearSelectedCheckboxes(List<JCheckBox> checkboxes) {
        for (int i = 0; i < checkboxes.size(); i++) {
            checkboxes.get(i).setSelected(false);
        }
    }

    /**
     * This method set the font color of each tables if they are white or black
     *
     * @param backgroundColor of the table
     * @return the font colors of texts
     */
    private Color getTextColor(Color backgroundColor) {
        double red = backgroundColor.getRed() * 0.299;
        double green = backgroundColor.getGreen() * 0.587;
        double blue = backgroundColor.getBlue() * 0.114;
        double luminance = (red + green + blue) / 255;
        if (luminance < 0.5) {
            return Color.WHITE;
        } else {
            return Color.BLACK;
        }
    }

    /**
     * This method allows to show message dialog outside view.class
     *
     * @param message shown in the dialog
     */
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    /**
     * This method update the status of tables form input values
     *
     * @param tableId (tables you want to change status)
     * @param text (changing the texts of tables)
     * @param timeText (time of tables)
     * @param color (background colors)
     * @param fontSize (size of fonts --> change while the table is split)
     */
    public void updateTableStatus(int tableId, String text, String timeText, Color color, int fontSize) {
        JLabel label = getLabelById(tableId);
        label.setText(text);

        label.setBackground(color);
        label.setForeground(getTextColor(color));

        label.setFont(new Font("Segoe", Font.BOLD, fontSize));

        JLabel timeLabel = getTimeLabelById(tableId);
        timeLabel.setText(timeText);
    }
    
    /**
     * This method return text from a time label according to table id
     * 
     * @param tableId 
     * @return texts from timeLabel
     */
    public String timeLabelGetText(int tableId) {
        return getTimeLabelById(tableId).getText();
    }
    
    /**
     * This method update status of a table if they were combined
     *
     * @param tableId of a combined table
     * @param primaryTableId of a table that was shown to combine
     * @param color of all the combined table
     */
    public void updateCombinedStatus(int tableId, int primaryTableId, Color color) {
        JLabel label = getLabelById(tableId);
        label.setText("Combined to Table " + primaryTableId);
        label.setBackground(color);
        label.setForeground(getTextColor(color));
        label.setOpaque(true);

        JLabel timeLabel = getTimeLabelById(tableId);
        if (timeLabel != null) {
            timeLabel.setText("");
        }
    }

    /**
     * This method add object parameter WaitingNumber to a four-seat waiting list model
     *
     * @param callNum from four waiting list
     * @param people number of people in WaitingNumber
     */
    public void addElementToFourWaitList(String callNum, int people) {
        fourWaitingListModel.addElement(callNum + ": " + people);
    }

    /**
     * This method add object parameter WaitingNumber to a two-seat waiting list model
     *
     * @param callNum from two waiting list
     * @param people number of people in WaitingNumber
     */
    public void addElementToTwoWaitList(String callNum, int people) {
        twoWaitingListModel.addElement(callNum + ": " + people);
    }
    
    /**
     * This method add object parameter WaitingNumber to a waiting list model 
     * allows more than 4 people to join 
     * 
     * @param callNum from many waiting list
     * @param people number of people in WaitingNumber
     */
    public void addElementToManyWaitList(String callNum, int people) {
        manyWaitingListModel.addElement(callNum + ": " + people);
    }

    /**
     * This method remove a WaitingNumber from four-seat waiting list model
     * 
     * @param callNum from four waiting list
     * @param people number of people WaitingNumber
     */
    public void removeFromFourWaitingList(String callNum, int people) {
        fourWaitingListModel.removeElement(callNum + ": " + people);
    }

    /**
     * This method remove a WaitingNumber from two-seat waiting list model
     * 
     * @param callNum from two waiting list
     * @param people number of people in WaitingNumber
     */
    public void removeFromTwoWaitingList(String callNum, int people) {
        twoWaitingListModel.removeElement(callNum + ": " + people);
    }
    
    /**
     * This method remove a WaitingNumber from manyWaitingListModel
     * 
     * @param callNum from manyWaitingList
     * @param people number of people in WaitingNumber
     */
    public void removeFromManyWaitingList(String callNum, int people) {
        manyWaitingListModel.removeElement(callNum + ": " + people);
    }
    
    /**
     * This method clear all elements in all of wait lists
     */
    public void clearAllWaitList() {
        fourWaitingListModel.removeAllElements();
        twoWaitingListModel.removeAllElements();
        manyWaitingListModel.removeAllElements();
    }

    //  Select a group need to perform spliting (a or b)
    /**
     * This method show an input dialog allow user to select a group 
     * need to perform choosing groups
     * 
     * @param message about what values they are accepted 
     * @return String values of selecting group choiceS
     */
    public String selectPerformActionTable(String message) {
        return JOptionPane.showInputDialog(message);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSplitPane1 = new javax.swing.JSplitPane();
        jPanel2 = new javax.swing.JPanel();
        bt_GetIn = new javax.swing.JButton();
        bt_Clean = new javax.swing.JButton();
        bt_Vacant = new javax.swing.JButton();
        bt_Reset = new javax.swing.JButton();
        bt_Call = new javax.swing.JButton();
        bt_Combine = new javax.swing.JButton();
        bt_Split = new javax.swing.JButton();
        bt_Close = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        manyWaitList = new javax.swing.JList<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        fourWaitList = new javax.swing.JList<>();
        jScrollPane3 = new javax.swing.JScrollPane();
        twoWaitList = new javax.swing.JList<>();
        manyLabel = new javax.swing.JLabel();
        fourLabel = new javax.swing.JLabel();
        twoLabel = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lb_Table1 = new javax.swing.JLabel();
        lb_Table2 = new javax.swing.JLabel();
        lb_Table3 = new javax.swing.JLabel();
        cb_Table1 = new javax.swing.JCheckBox();
        cb_Table2 = new javax.swing.JCheckBox();
        cb_Table3 = new javax.swing.JCheckBox();
        lb_Table4 = new javax.swing.JLabel();
        cb_Table4 = new javax.swing.JCheckBox();
        lb_Table5 = new javax.swing.JLabel();
        cb_Table5 = new javax.swing.JCheckBox();
        lb_Table6 = new javax.swing.JLabel();
        cb_Table6 = new javax.swing.JCheckBox();
        lb_Table7 = new javax.swing.JLabel();
        lb_Table8 = new javax.swing.JLabel();
        lb_Table9 = new javax.swing.JLabel();
        cb_Table7 = new javax.swing.JCheckBox();
        cb_Table8 = new javax.swing.JCheckBox();
        cb_Table9 = new javax.swing.JCheckBox();
        lb_Table10 = new javax.swing.JLabel();
        cb_Table10 = new javax.swing.JCheckBox();
        lb_Table11 = new javax.swing.JLabel();
        cb_Table11 = new javax.swing.JCheckBox();
        lb_Table12 = new javax.swing.JLabel();
        cb_Table12 = new javax.swing.JCheckBox();
        lb_Time1 = new javax.swing.JLabel();
        lb_Time2 = new javax.swing.JLabel();
        lb_Time3 = new javax.swing.JLabel();
        lb_Time4 = new javax.swing.JLabel();
        lb_Time5 = new javax.swing.JLabel();
        lb_Time6 = new javax.swing.JLabel();
        lb_Time7 = new javax.swing.JLabel();
        lb_Time8 = new javax.swing.JLabel();
        lb_Time9 = new javax.swing.JLabel();
        lb_Time10 = new javax.swing.JLabel();
        lb_Time11 = new javax.swing.JLabel();
        lb_Time12 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel2.setMaximumSize(new java.awt.Dimension(127, 424));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        bt_GetIn.setText("Get in");
        bt_GetIn.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bt_GetIn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bt_GetIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_GetInActionPerformed(evt);
            }
        });
        jPanel2.add(bt_GetIn, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 8, 230, 31));

        bt_Clean.setText("Clean");
        bt_Clean.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bt_Clean.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bt_Clean.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_CleanActionPerformed(evt);
            }
        });
        jPanel2.add(bt_Clean, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 152, 230, 31));

        bt_Vacant.setText("Vacant");
        bt_Vacant.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bt_Vacant.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(bt_Vacant, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 201, 230, 31));

        bt_Reset.setText("Reset");
        bt_Reset.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bt_Reset.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(bt_Reset, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 250, 110, 31));

        bt_Call.setText("Call");
        bt_Call.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bt_Call.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(bt_Call, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 500, 230, 31));

        bt_Combine.setText("Combine");
        bt_Combine.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bt_Combine.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bt_Combine.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_CombineActionPerformed(evt);
            }
        });
        jPanel2.add(bt_Combine, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 57, 230, 31));

        bt_Split.setText("Split");
        bt_Split.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bt_Split.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bt_Split.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_SplitActionPerformed(evt);
            }
        });
        jPanel2.add(bt_Split, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 106, 230, 31));

        bt_Close.setText("Close");
        bt_Close.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        bt_Close.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(bt_Close, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 250, 110, 31));

        jScrollPane1.setViewportView(manyWaitList);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 340, 70, -1));

        jScrollPane2.setViewportView(fourWaitList);

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 340, 70, -1));

        jScrollPane3.setViewportView(twoWaitList);

        jPanel2.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 340, 70, -1));

        manyLabel.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        manyLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        manyLabel.setText(">4");
        jPanel2.add(manyLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 300, 70, 30));

        fourLabel.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        fourLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        fourLabel.setText(">2 &<=4");
        jPanel2.add(fourLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 300, 70, 30));

        twoLabel.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        twoLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        twoLabel.setText("<=2");
        jPanel2.add(twoLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 300, 70, 30));

        jSplitPane1.setRightComponent(jPanel2);

        jPanel1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel1.setMaximumSize(new java.awt.Dimension(868, 424));

        lb_Table1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_Table1.setText("Table1");
        lb_Table1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lb_Table2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_Table2.setText("Table2");
        lb_Table2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lb_Table3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_Table3.setText("Table3");
        lb_Table3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        cb_Table1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cb_Table1ActionPerformed(evt);
            }
        });

        lb_Table4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_Table4.setText("Table4");
        lb_Table4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lb_Table5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_Table5.setText("Table5");
        lb_Table5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lb_Table6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_Table6.setText("Table6");
        lb_Table6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lb_Table7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_Table7.setText("Table7");
        lb_Table7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lb_Table8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_Table8.setText("Table8");
        lb_Table8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lb_Table9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_Table9.setText("Table9");
        lb_Table9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lb_Table10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_Table10.setText("Table10");
        lb_Table10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lb_Table11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_Table11.setText("Table11");
        lb_Table11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lb_Table12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_Table12.setText("Table12");
        lb_Table12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lb_Time1.setToolTipText("");

        lb_Time2.setToolTipText("");

        lb_Time3.setToolTipText("");

        lb_Time4.setToolTipText("");

        lb_Time5.setToolTipText("");

        lb_Time6.setToolTipText("");

        lb_Time7.setToolTipText("");

        lb_Time8.setToolTipText("");

        lb_Time9.setToolTipText("");

        lb_Time10.setToolTipText("");

        lb_Time11.setToolTipText("");

        lb_Time12.setToolTipText("");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lb_Table1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lb_Table2, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lb_Table3, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(cb_Table1)
                        .addGap(6, 6, 6)
                        .addComponent(lb_Time1, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(88, 88, 88)
                        .addComponent(cb_Table2)
                        .addGap(6, 6, 6)
                        .addComponent(lb_Time2, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(101, 101, 101)
                        .addComponent(cb_Table3)
                        .addGap(6, 6, 6)
                        .addComponent(lb_Time3, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lb_Table4, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lb_Table5, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lb_Table6, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(cb_Table4)
                        .addGap(6, 6, 6)
                        .addComponent(lb_Time4, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(88, 88, 88)
                        .addComponent(cb_Table5)
                        .addGap(6, 6, 6)
                        .addComponent(lb_Time5, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(101, 101, 101)
                        .addComponent(cb_Table6)
                        .addGap(6, 6, 6)
                        .addComponent(lb_Time6, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lb_Table7, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lb_Table8, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lb_Table9, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(cb_Table7)
                        .addGap(6, 6, 6)
                        .addComponent(lb_Time7, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(88, 88, 88)
                        .addComponent(cb_Table8)
                        .addGap(6, 6, 6)
                        .addComponent(lb_Time8, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(101, 101, 101)
                        .addComponent(cb_Table9)
                        .addGap(6, 6, 6)
                        .addComponent(lb_Time9, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lb_Table10, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lb_Table11, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lb_Table12, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(cb_Table10)
                        .addGap(6, 6, 6)
                        .addComponent(lb_Time10, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(88, 88, 88)
                        .addComponent(cb_Table11)
                        .addGap(6, 6, 6)
                        .addComponent(lb_Time11, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(101, 101, 101)
                        .addComponent(cb_Table12)
                        .addGap(6, 6, 6)
                        .addComponent(lb_Time12, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lb_Table1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lb_Table2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lb_Table3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cb_Table1)
                    .addComponent(lb_Time1)
                    .addComponent(cb_Table2)
                    .addComponent(lb_Time2)
                    .addComponent(cb_Table3)
                    .addComponent(lb_Time3))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lb_Table4, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lb_Table5, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lb_Table6, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cb_Table4)
                    .addComponent(lb_Time4)
                    .addComponent(cb_Table5)
                    .addComponent(lb_Time5)
                    .addComponent(cb_Table6)
                    .addComponent(lb_Time6))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lb_Table7, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lb_Table8, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lb_Table9, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cb_Table7)
                    .addComponent(lb_Time7)
                    .addComponent(cb_Table8)
                    .addComponent(lb_Time8)
                    .addComponent(cb_Table9)
                    .addComponent(lb_Time9))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lb_Table10, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lb_Table11, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lb_Table12, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cb_Table10)
                    .addComponent(lb_Time10)
                    .addComponent(cb_Table11)
                    .addComponent(lb_Time11)
                    .addComponent(cb_Table12)
                    .addComponent(lb_Time12)))
        );

        jSplitPane1.setLeftComponent(jPanel1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jSplitPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSplitPane1)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bt_CleanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_CleanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bt_CleanActionPerformed

    private void bt_GetInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_GetInActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bt_GetInActionPerformed

    private void bt_CombineActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_CombineActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bt_CombineActionPerformed

    private void bt_SplitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_SplitActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bt_SplitActionPerformed

    private void cb_Table1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cb_Table1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cb_Table1ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_Call;
    private javax.swing.JButton bt_Clean;
    private javax.swing.JButton bt_Close;
    private javax.swing.JButton bt_Combine;
    private javax.swing.JButton bt_GetIn;
    private javax.swing.JButton bt_Reset;
    private javax.swing.JButton bt_Split;
    private javax.swing.JButton bt_Vacant;
    private javax.swing.JCheckBox cb_Table1;
    private javax.swing.JCheckBox cb_Table10;
    private javax.swing.JCheckBox cb_Table11;
    private javax.swing.JCheckBox cb_Table12;
    private javax.swing.JCheckBox cb_Table2;
    private javax.swing.JCheckBox cb_Table3;
    private javax.swing.JCheckBox cb_Table4;
    private javax.swing.JCheckBox cb_Table5;
    private javax.swing.JCheckBox cb_Table6;
    private javax.swing.JCheckBox cb_Table7;
    private javax.swing.JCheckBox cb_Table8;
    private javax.swing.JCheckBox cb_Table9;
    private javax.swing.JLabel fourLabel;
    private javax.swing.JList<String> fourWaitList;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSplitPane jSplitPane1;
    private javax.swing.JLabel lb_Table1;
    private javax.swing.JLabel lb_Table10;
    private javax.swing.JLabel lb_Table11;
    private javax.swing.JLabel lb_Table12;
    private javax.swing.JLabel lb_Table2;
    private javax.swing.JLabel lb_Table3;
    private javax.swing.JLabel lb_Table4;
    private javax.swing.JLabel lb_Table5;
    private javax.swing.JLabel lb_Table6;
    private javax.swing.JLabel lb_Table7;
    private javax.swing.JLabel lb_Table8;
    private javax.swing.JLabel lb_Table9;
    private javax.swing.JLabel lb_Time1;
    private javax.swing.JLabel lb_Time10;
    private javax.swing.JLabel lb_Time11;
    private javax.swing.JLabel lb_Time12;
    private javax.swing.JLabel lb_Time2;
    private javax.swing.JLabel lb_Time3;
    private javax.swing.JLabel lb_Time4;
    private javax.swing.JLabel lb_Time5;
    private javax.swing.JLabel lb_Time6;
    private javax.swing.JLabel lb_Time7;
    private javax.swing.JLabel lb_Time8;
    private javax.swing.JLabel lb_Time9;
    private javax.swing.JLabel manyLabel;
    private javax.swing.JList<String> manyWaitList;
    private javax.swing.JLabel twoLabel;
    private javax.swing.JList<String> twoWaitList;
    // End of variables declaration//GEN-END:variables
}
