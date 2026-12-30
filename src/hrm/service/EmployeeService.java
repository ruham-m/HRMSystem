package hrm.service;

import hrm.db.DatabaseManager;
import hrm.model.persons.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeService {

    private List<Employee> cache;

    public List<Employee> findAll() {
        if (cache == null) cache = new ArrayList<>(DatabaseManager.loadEmployees());
        return new ArrayList<>(cache);
    }

    public Employee findById(int id) {
        for (Employee e : findAll()) if (e.getId() == id) return e;
        return null;
    }

    public int nextId() {
        int max = 0;
        for (Employee e : findAll()) max = Math.max(max, e.getId());
        return max + 1;
    }

    public void insert(Employee e) {
        if (cache == null) findAll();
        if (e.getId() <= 0) e.setId(nextId());
        if (findById(e.getId()) != null) {
            throw new IllegalStateException("Duplicate id: " + e.getId());
        }
        cache.add(e);
        DatabaseManager.saveEmployees(cache);
    }

    public void update(Employee e) {
        if (cache == null) findAll();
        for (int i = 0; i < cache.size(); i++) {
            if (cache.get(i).getId() == e.getId()) {
                cache.set(i, e);
                DatabaseManager.saveEmployees(cache);
                return;
            }
        }
        throw new IllegalStateException("Employee not found: " + e.getId());
    }

    public void delete(int id) {
        if (cache == null) findAll();
        cache.removeIf(e -> e.getId() == id);
        DatabaseManager.saveEmployees(cache);
    }

    public void reload() { cache = null; }
}
