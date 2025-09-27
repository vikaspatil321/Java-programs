//Java program to find put data countris ,states and List
import java.util.*;
class CountryStateCityInsertion  {
   public static void main(String[] args){  
     //Create map to store country data
     
     Map<String, Map<String,List<String>>> countryData  = new HashMap<>();
     
     //Create map to store state data
     
     Map<String, List<String>> stateMap = new HashMap<>();
     
     
     //create List of cities;
     
     List<String> citiesList = new ArrayList<>();
     citiesList.add("mumbai");
     citiesList.add("pune");
     citiesList.add("nagpur");
     
     stateMap.put("Maharashtra",citiesList);
     
     countryData.put("India",stateMap);
     
     for(String country: countryData.keySet()){
         System.out.println("cointry name is " +country) ;
          Map<String, List<String>> map = countryData.get(country);
          System.out.println("country map is "+country+": "+countryData.get(country));
          
          for(String state: map.keySet()){
              System.out.println("state name is " +state) ;  
               System.out.println("state map is "+state+": "+map.get(state));
            List<String> cityList =  map.get(state);
            
            for(String city: cityList){
                System.out.println(city);
            }
            
          }
     }
     
   } 
}