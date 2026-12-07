
abstract class Attendance {

    int employeeId;
    String employeeName;

    Attendance(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    abstract double calculateWorkingHours();

    void displayAttendance() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Working Hours: " + calculateWorkingHours());
    }
}

class OfficeAttendance extends Attendance {

    double loginTime;
    double logoutTime;
    double breakHours;

    OfficeAttendance(int employeeId, String employeeName,
                     double loginTime, double logoutTime,
                     double breakHours) {

        super(employeeId, employeeName);
        this.loginTime = loginTime;
        this.logoutTime = logoutTime;
        this.breakHours = breakHours;
    }

    double calculateWorkingHours() {
        return logoutTime - loginTime - breakHours;
    }
}

class RemoteAttendance extends Attendance {

    double totalTasksHours;
    double meetingHours;

    RemoteAttendance(int employeeId, String employeeName,
                     double totalTasksHours, double meetingHours) {

        super(employeeId, employeeName);
        this.totalTasksHours = totalTasksHours;
        this.meetingHours = meetingHours;
    }

    double calculateWorkingHours() {
        return totalTasksHours + meetingHours;
    }
}

public class AttendanceApp {

    public static void main(String[] args) {

        OfficeAttendance office = new OfficeAttendance(
            101, "Keerthi", 9.0, 18.0, 1.0
        );

        RemoteAttendance remote = new RemoteAttendance(
            102, "Siri", 6.0, 2.0
        );

        System.out.println("OFFICE ATTENDANCE REPORT");
        office.displayAttendance();

        System.out.println("\nREMOTE ATTENDANCE REPORT");
        remote.displayAttendance();
    }
}
