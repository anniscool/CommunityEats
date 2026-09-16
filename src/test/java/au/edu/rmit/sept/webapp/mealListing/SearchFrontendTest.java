//COMMENTING THIS OUT CUZ I THINK I DONT NEED HTMLUNIT TO DO JAVASCRIPT TESTS

//package au.edu.rmit.sept.webapp.mealListing;
//
//import org.htmlunit.WebClient;
//import org.htmlunit.html.HtmlPage;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.web.server.LocalServerPort;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
////reference: https://www.baeldung.com/htmlunit
////https://docs.spring.io/spring-boot/reference/testing/spring-boot-applications.html
////https://htmlunit.sourceforge.io/webclient.html
//
////get spring to start up server. also get it to not load any database stuff
//@SpringBootTest(
//        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
//        properties = {
//        "spring.sql.init.mode=never"}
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
//    //FIRST TEST FINALLY WORKING
//    @Test
//    public void givenAClientThenPageIsOk() throws Exception {
//        HtmlPage page = webClient.getPage("http://localhost:" + port);
//        assertEquals( "CommunityEats", page.getTitleText());
//
//    }
//
//    //test if filter button is clicked, then filter box is displayed
//
//    //test that filter box is closed
//
//    //test that on load, the meal card listing name, cook name, and price are updated
//
//    //test that blank modal content is filled
//
//    //test that new modal content replaces old modal content
//
//}
