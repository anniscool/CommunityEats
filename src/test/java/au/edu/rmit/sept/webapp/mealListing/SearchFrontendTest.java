//package au.edu.rmit.sept.webapp.mealListing;
//
//import org.htmlunit.WebClient;
//import org.htmlunit.html.HtmlElement;
//import org.htmlunit.html.HtmlPage;
//import org.htmlunit.html.HtmlButton;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.web.server.LocalServerPort;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.junit.jupiter.api.Assertions.assertFalse;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
////this test file exists to specifically test javascript found in the search.html and xxx.html files
//
////reference: https://www.baeldung.com/htmlunit
////https://docs.spring.io/spring-boot/reference/testing/spring-boot-applications.html
////https://htmlunit.sourceforge.io/webclient.html
////https://htmlunit.sourceforge.io/apidocs/org/htmlunit/html/HtmlPage.html
//
////get spring to start up server. also get it to not load any database stuff
//@SpringBootTest(
//        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
//        //loading up the database was messing up before but now ig its not???? maybe cuz refactor db
//        //,properties = {"spring.sql.init.mode=never"}
//)
//public class SearchFrontendTest {
//    private WebClient webClient;
//
//    @LocalServerPort //get spring to deal with the port.
//    private int port;
//
//    @BeforeEach
//    public void init() throws Exception {
//        webClient = new WebClient();
//        webClient.getOptions().setThrowExceptionOnScriptError(false); //stop bootstrap from throwing error
//    }
//
//    @AfterEach
//    public void close() throws Exception {
//        webClient.close();
//    }
//
////    //FIRST TEST FINALLY WORKING
////    @Test
////    public void givenAClientThenPageIsOk() throws Exception {
////        HtmlPage page = webClient.getPage("http://localhost:" + port);
////        assertEquals( "CommunityEats", page.getTitleText());
////    }
//
//    //test if filter button is clicked, then filter box is displayed
////    @Test
////    public void shouldOpenFilterBoxIfFilterButtonClicked() throws Exception {
////        HtmlPage page = webClient.getPage("http://localhost:" + port + "/search");
////
////        HtmlElement filterBoxButton = page.getFirstByXPath("//button[@id='filterResultsButton']");
////        HtmlPage newPage = filterBoxButton.click(); //click the button
////
////        assertTrue(newPage.getHtmlElementById("filter").isDisplayed());
////
////    }
//
//    //test that filter box is closed after clicking the button twice
//    @Test
//    public void shouldCloseFilterBoxIfFilterButtonClickedAgain() throws Exception {
//        HtmlPage page = webClient.getPage("http://localhost:" + port + "/search");
//
//        HtmlElement filterBoxButton = page.getFirstByXPath("//button[@id='filterResultsButton']");
//        HtmlPage newPage = filterBoxButton.click(); //click the button
//        HtmlPage newPage2 = filterBoxButton.click(); //click the button again
//
//        assertFalse(newPage2.getHtmlElementById("filter").isDisplayed()); //should be false
//    }
//
//    //this test is failing miserably...bootstrap not working cuz i turned it off in this file -> modal cant open  -> test fails cuz modal not there.
////    //test that new modal content replaces old modal content
////    @Test
////    public void shouldUpdateOldModalContentWithNewContent () throws Exception {
////        HtmlPage page = webClient.getPage("http://localhost:" + port + "/search");
////
////        //click the meal listing link with id 1. check its data
////        HtmlElement mealListing1 = page.getFirstByXPath("//a[@id='1']");
////        HtmlPage clickMealListing = mealListing1.click(); //js should update the modal
////
////        //get the modal content and test if listing and modal have same content
////        HtmlElement mealModal = clickMealListing.getHtmlElementById("mealModal");
////
////        HtmlElement mealModalName = clickMealListing.getHtmlElementById("mealModalName");
////
////        assertTrue(mealModalName.getTextContent().contains("Chicken Adobo"));
////        assertTrue(mealListing1.getTextContent().contains("Chicken Adobo")
////            && mealModal.getTextContent().contains("Chicken Adobo"));
////
////        //click x button of that meal listing modal
////        HtmlElement exitButton = clickMealListing.getFirstByXPath("//p[@data-bs-dismiss='modal']");
////        HtmlPage clickExitButton = exitButton.click();
////
////        //click next meal listing. check its data. ik this will return true
////        HtmlElement mealListing2 = clickExitButton.getFirstByXPath("//a[@id='2']");
////        //assertTrue(mealListing2.getTextContent().contains("Pork Sinigang"));
////
////        //assert the listing names are different.
////    }
//
//}