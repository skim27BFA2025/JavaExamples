public class Challenge {
    import java.io.*;
import java.util.*;


    /* Change this class name to a meaningful name for one record from the dataset. */
    class Data


    {
        // Add at least 3 attributes found in the data file
         private String name;
         private String country;
         private String event;
         private String medal;
        // Add a constructor that initializes the attributes
        public Challnege(String name,String country,String event,String medal)
        {
            this.name=name;
            this.country=country;
            this.event=event;;
            this.medal=medal;
        }

        // Add any getters and toString methods that you need
        public String toString()
        {
            System.out.println("Name:" + name + "Nationality: " + country +"Event: "+ event + "Medal: " + medal);
        }

    }

    /* Change this class name to a meaningful name for the whole dataset. */
    public class Data
    {
        // Declare an array of your class type

        // Write a method to read in the data (it may throw an exception).
        // Use a while loop to split each row into attributes.
        //     Create a new  object from the attributes.
        //     and save it into the array.

        // Write a method that does something with the data
        // with a for loop, for example
        // find the object with a min or max attribute value
        // or print out all the objects of a certain attribute value.

        public static void main(String[] args) throws IOException
        {
            Data obj = new Data(); // change to your class name
            // Call your method to read in the data

            // Call your method to do something with the data

        }
    }

}
