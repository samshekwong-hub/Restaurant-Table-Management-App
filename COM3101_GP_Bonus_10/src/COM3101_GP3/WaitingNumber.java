/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package COM3101_GP3;

/**
 *
 * @author Wong Lui William (s226454)
 */
public class WaitingNumber {
    private String callNumber;
    private int people;

    public WaitingNumber(String callNumber, int people) {
        this.callNumber = callNumber;
        this.people = people;
    }

    public String getCallNumber() {
        return callNumber;
    }

    public void setCallNumber(String callNumber) {
        this.callNumber = callNumber;
    }

    public int getPeople() {
        return people;
    }

    public void setPeople(int people) {
        this.people = people;
    }
    
}
