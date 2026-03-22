package com.automation.exercise.tests;

import com.automation.exercise.common.keyword.WebUI;
import com.automation.exercise.model.User;
import com.automation.exercise.pages.Users;
import com.github.javafaker.Faker;
import io.qameta.allure.Description;
import io.qameta.allure.Issue;
import io.qameta.allure.TmsLink;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.log4testng.Logger;

public class POM_UserTest extends BaseTest {
//    private WebUI webUI;
//    private final String BROWSER = "Chrome";
//    private final String URL = "https://demoqa.com/webtables";
//    private Users objUsers;
//    private final Logger logger = Logger.getLogger(UserTest.class);
//
//    @BeforeTest
//    public void beforeTest() {
//        webUI = new WebUI();
//        objUsers = new Users(webUI);
//        webUI.openBrowser(BROWSER, URL);
//        webUI.maximizeWindow();
//    }
//
//    @BeforeMethod
//    public void beforeMethod() {
//        logger.info("================================ Start method ==================================");
//    }

    private String email;

    @DataProvider(name = "US001")
    public Object[] user001Data() {
        Faker faker = new Faker();
        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        User user = User.Builder.aUser().withFirstName(faker.name().firstName())
                .withLastName(faker.name().lastName())
                .withEmail(firstName + lastName + "@synergix.vn")
                .withAge(String.valueOf(faker.random().nextInt(100)))
                .withSalary(String.valueOf(faker.random().nextInt(1000, 5000)))
                .withDepartment(faker.job().position()).build();

        return new Object[]{user};

    }

    @Test(description = "US001_Create_a_user_successfully", dataProvider = "US001")
    @Description("US001_Create_a_user_successfully")
    @Issue("US001-001")
    @TmsLink("US001-001")
    public void US001_Create_a_user_successfully(String firstName, String lastName, String email, String age, String salary, String department) {
        objUsers.addNewUser(firstName, lastName, email, age, salary, department);
        Assert.assertTrue(objUsers.shouldShowFirstName("Lily"));
        Assert.assertTrue(objUsers.shouldShowLastName("Nguyen"));
        Assert.assertTrue(objUsers.shouldShowEmail("lily@gmail.com"));
        Assert.assertTrue(objUsers.shouldShowAge("23"));
        Assert.assertTrue(objUsers.shouldShowSalary("100"));
        Assert.assertTrue(objUsers.shouldShowDepartment("IT"));
    }

    @Test
    public void US002_Edit_a_user_successfully() {
        objUsers.editExistingUser("lily@gmail.com", "Huong", "Pham", "huong@gmail.com", "24", "2000", "PM");
        Assert.assertTrue(objUsers.shouldShowFirstName("Huong"));
        Assert.assertTrue(objUsers.shouldShowLastName("Pham"));
        Assert.assertTrue(objUsers.shouldShowEmail("huong@gmail.com"));
        Assert.assertTrue(objUsers.shouldShowAge("24"));
        Assert.assertTrue(objUsers.shouldShowSalary("2000"));
        Assert.assertTrue(objUsers.shouldShowDepartment("PM"));
    }

    @Test
    public void US003_Delete_a_user_successfully() {
        objUsers.clickDeleteButton("huong@gmail.com");
        Assert.assertFalse(objUsers.shouldShowFirstName("Huong"));
    }

    @Test
    public void US004_Search_an_existing_user() {
        Faker faker = new Faker();
        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        email = firstName + lastName + "@synergix.vn";
        String age = String.valueOf(faker.random().nextInt(100));
        String salary = String.valueOf(faker.random().nextInt(1000, 5000));
        String department = faker.job().position();
        User user = User.Builder.aUser().withFirstName(firstName)
                .withLastName(lastName)
                .withEmail(email)
                .withAge(age)
                .withSalary(salary)
                .withDepartment(department).build();

        objUsers.addNewUser(user);
        objUsers.searchExistingUser(user.getEmail());
        //Assert.assertTrue(objUsers.shouldShowFirstName("Lily"));
    }

    @Test
    public void search_user() {
        objUsers.addNewUser("Lily", "Nguyen", "lily@gmail.com", "23", "100", "IT");

    }


//    @AfterMethod
//    public void tearDown() {
//        logger.info("================================== Tear down ===================================");
//    }
//
//    @AfterTest
//    public void afterTest() {
//        webUI.closeBrowser();
//    }

}
