package Task;
import org.testng.annotations.Test;

public class DependencyTask {

    @Test(enabled = true)
    public void assignLeave() {
        System.out.println("Assign Leave Test Executed");
    }

    @Test(enabled = true)
    public void leaveList() {
        System.out.println("Leave List Test Executed");
    }

    @Test(enabled = true)
    public void applyLeave() {
        System.out.println("Apply Leave Test Executed");
    }

    @Test(enabled = true)
    public void myLeave() {
        System.out.println("My Leave Test Executed");
    }

    @Test(enabled = false)
    public void timesheets() {
        System.out.println("Timesheets Test Executed");
    }

    @Test(enabled = true)
    public void myTimesheet() {
        System.out.println("My Timesheet Test Executed");
    } 
}
