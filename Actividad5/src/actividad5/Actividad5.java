
package actividad5;

import java.util.HashMap;
import java.util.ArrayList;
public class Actividad5 {

    
    public static void main(String[] args) {
       /*Declarar un HashMap<String, Integer>.
Insertar palabras de un ArrayList<String>.
Cuenta cuántas veces aparece cada palabra.
Imprima el resultado.*/
       ArrayList<String> a = new ArrayList();
       a.add("juan");
       a.add("juan");
       a.add("juan");
       a.add("juan");
       a.add("santiago");
       a.add("santiago");
       a.add("samuel");
       
       
       
       HashMap<String,Integer> mapi = new HashMap();
        System.out.println(a.size());
       
       for(int i= 0; i<a.size();i++){
           int count = 0;
           for(int j = 0; j<a.size(); j++){
               if(a.get(i).equals(a.get(j))){
                   count+=1;
               }
               mapi.put(a.get(i),count);
               
                       
           }
          
       }
        
        System.out.println(mapi.toString());
       
    }
    
}
