package tests.employees;

import dao.EmployeeDao;
import model.Employee;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import tests.base.BaseTest;

import java.util.List;

public class TC_01 extends BaseTest {

    private EmployeeDao employeeDao;

    @BeforeMethod
    public void setUpDao() {
        employeeDao = new EmployeeDao(connection);
    }

    /**
     * List all employees in department D001
     * */
    @Test
    public void test(){

        List<Employee> employees = employeeDao.findEmployeeByDeptNo("d001");

        Assert.assertFalse(employees.isEmpty(), "Bu department no da calisan bulunmamaktadir");

        Assert.assertEquals(employees.getFirst().getDept_no(), "d001",
                "Gelen ilk kayitli calisan d001 nolu department a ait degil");
    }
}
