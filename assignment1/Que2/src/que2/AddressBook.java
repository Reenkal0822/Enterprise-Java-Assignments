/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package que2;
import java.util.ArrayList;

/**
 *
 * @author root
 */


public class AddressBook {

    private ArrayList<Address> list = new ArrayList<>();

    public void add(Address a) {
        list.add(a);
    }

    public Address findByName(String name) {
        for (Address a : list) {
            if (a.getName().equalsIgnoreCase(name)) {
                return a;
            }
        }
        return null;
    }

    public void deleteByName(String name) {
        list.removeIf(a -> a.getName().equalsIgnoreCase(name));
    }

    public ArrayList<Address> getAll() {
        return list;
    }
}
