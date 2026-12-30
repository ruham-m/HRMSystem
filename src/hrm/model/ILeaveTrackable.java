package hrm.model;

public interface ILeaveTrackable {
    int getAnnualLeaveDays();
    int getLeaveTaken();
    int getLeaveRemaining();
    void takeLeave(int days);
}
