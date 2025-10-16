package gg.tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class initialTest {
    WebDriverWait wait;
    WebDriver driver;
// write a function called oneAway(str1, str2) that takes in two strings
// it will return a boolean
// returns True if the strings are exactly one edit away from each other
// return False in all other cases
// string order matters

// CASE 1: one edit
// make, rake => (1 edit) True
// make, make => (0 edit) False
// ekam, make => (4 edit) False

// make, adamantium => False

// CASE 2: one character added or deleted
// hint: longer string may or may not be str1
// make, mke => (1 character removed) True
// make, mak => (1 character removed) True
// mk, make => (2 character removed) False
// create a client
//var client = HttpClient.newHttpClient();
//    // create a request
//    var request = HttpRequest.newBuilder(
//            URI.create("https://api.nasa.gov/planetary/apod?api_key=DEMO_KEY"))
//            .header("accept", "application/json")
//            .build();
//
//    // use the client to send the request
//    var response = client.send(request, new JsonBodyHandler<>(APOD.class));

//    // Create a neat value object to hold the URL
//    URL url = new URL("https://api.nasa.gov/planetary/apod?api_key=DEMO_KEY");
//
//    // Open a connection(?) on the URL(??) and cast the response(???)
//    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//
//// Now it's "open", we can set the request method, headers etc.
//connection.setRequestProperty("accept", "application/json");
//
//    // This line makes the request
//    InputStream responseStream = connection.getInputStream();
    public boolean oneAway(String a,String b){

       char[] stringA= a.toCharArray();
       char[] stringB= b.toCharArray();
       int differences=0;
        int count=0;

        int St1size=a.length();
        int St2size=b.length();

        boolean greaterthan1;

        boolean oneaway1=false;
        if (a.length() !=b.length()) {
            System.out.println(St1size+"-----st2>"+St2size);
            if(St1size>St2size){

                if(St1size-St2size>1){
                    System.out.println("not here");
                    return false;
                }
                else{
                    for (char current : stringB) {
                        if (current != stringA[count]) {

                            if(stringA[count+1]==current){
                                count+=2;
                            }
                            else{
                                count++;
                            }
                            differences++;
                        }
                    }
                }
            }
            else if(St1size<St2size){

                System.out.println("In second string greater loop");
                if(St2size-St1size>1){
                    return false;
                }
                else{
                    for (char current : stringA) {
                        if (current != stringB[count]) {

                            if(stringB[count+1]==current){
                                count+=2;
                            }
                            else{
                                count++;
                            }
                            differences++;
                        }


                    }
                }
            }



        }
        else {
            for (char current : stringA) {
                if (current != stringB[count]) {
                    differences++;
                }
                count++;

            }
        }


       if(differences>1||differences==0){
           return false;
       }
       else return true;

    }
    @Test
    public void testB() throws InterruptedException {

        System.out.println("One away test "+oneAway("Make","Make"));
    }
//    @Test
//    public void testC() throws InterruptedException {
//        System.out.println("Test C.....");
//    }

}

