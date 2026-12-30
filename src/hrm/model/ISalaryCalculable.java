package hrm.model;

public interface ISalaryCalculable {
    double getGrossSalary();
    double getTax();
    double getPension();
    double getNetSalary();
}
