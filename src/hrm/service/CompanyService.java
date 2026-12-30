package hrm.service;

import hrm.db.DatabaseManager;
import hrm.model.Company;

public class CompanyService {

    public Company load()              { return DatabaseManager.loadCompany(); }
    public void    save(Company c)     { DatabaseManager.saveCompany(c); }
}
