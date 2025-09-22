
package activity3;
import javax.swing.JOptionPane;
import static activity3.Agenda.agenda;
import java.util.HashMap;


public class Activity3 {

  
    public static void main(String[] args) {
               //Activity 3 – Simple agenda with HashMap
//Create a class Agenda.
//Inside it, declare a HashMap<String, String> (key = name, value = phone).
//Add 3 contacts from main.
//Search a contact by name and print the phone number.
    //Agenda a = new Agenda();
    
    //a.getAgenda();
     
    agenda.put("Luis", "123456");
    agenda.put("Sara", "12345678");
    agenda.put("Juan", "12345699");
    
    String search = JOptionPane.showInputDialog(null, "Enter the name of the contact to search", "Search", -1);

        
        if(agenda.containsKey(search)){
            System.out.println("the name is : "+search+" and the phone number is  "+agenda.get(search));
        }else {
            System.out.println("Not found");
        }
        //System.out.println(agenda.keySet());
        
    }
    
}
    

