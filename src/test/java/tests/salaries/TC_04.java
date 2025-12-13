package tests.salaries;

import dao.SalariesDao;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import tests.base.BaseTest;

public class TC_04 extends BaseTest {

    private SalariesDao salariesDao;

    @BeforeMethod
    public void setUpDao() {
        salariesDao = new SalariesDao(connection);
    }

    @Test
    public void getSalaryByGender() {
        double averageSalaryMale = salariesDao.getSalaryByGender("M");

        Assert.assertTrue(averageSalaryMale > 0,
                "Erkek calisanlarin maas ortalamasi 0 dan büyük olmali");

    }
}
