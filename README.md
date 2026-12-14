# SE-423-L Lab 11: Employee Management System (Maven + JUnit 5 + GitHub Actions CI/CD)

**Student Name:** Zohaib Malik  
**Registration ID:** 2023787  
**Repository:** https://github.com/zohaibkhan745/Employee-Management-System  

## Build & Test Commands
```powershell
.\mvnw.cmd clean compile test package
```

## Features
- `Employee` model with annual salary (`monthlySalary * 12`) and tiered bonus (`10%` for `< Rs. 100,000`, `15%` for `>= Rs. 100,000`), plus validation for invalid salary/name inputs.
- Automated JUnit 5 unit tests in `EmployeeTest`.
- GitHub Actions workflow in `.github/workflows/ci.yml` triggered on `push` and `pull_request` to `main`.
