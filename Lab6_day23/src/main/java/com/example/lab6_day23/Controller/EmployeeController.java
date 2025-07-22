package com.example.lab6_day23.Controller;
import com.example.lab6_day23.ApiResponse.ApiResponse;
import com.example.lab6_day23.Model.Employee;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    ArrayList <Employee> employees = new ArrayList<>();
    @GetMapping("/get")
    public ResponseEntity<?> getEmployees(){
        return ResponseEntity.status(200).body(employees);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEmployee(@RequestBody Employee employee){
        employees.add(employee);
        return ResponseEntity.status(200).body(new ApiResponse("Employee has been added successfully!"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateEmployee(@PathVariable int index, @RequestBody @Valid Employee employee){
        employees.set(index, employee);
        return ResponseEntity.status(200).body("Employee has been updated successfully!");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable String id) {
        for (Employee employee : employees) {
            if (employee.getId().equals(id)) {
                employees.remove(employee);
                return ResponseEntity.status(200).body("Employee has been deleted successfully !");
            }
        }
        return ResponseEntity.status(404).body("Employee is not found !");
    }


    @GetMapping("/get/{position}")
    public ResponseEntity<?> searchByPosition(@PathVariable String position){
        if(!position.equals("supervisor") && !position.equals("coordinator") ){
            return ResponseEntity.status(400).body("invalid position! " );
        }
        ArrayList <Employee> positions = new ArrayList<>();
        for (Employee employee: employees){
            if(employee.getPosition().equals(position)){
                positions.add(employee);
            }
        }
        return ResponseEntity.status(200).body(positions);
    }



    @GetMapping("/get/age/{min}/{max}")
    public ResponseEntity<?> searchByAge(@PathVariable int min, @PathVariable int max){
    if ((min < 16 || min > 80) || (max < 16 || max > 80)){
            return ResponseEntity.status(400).body(new ApiResponse("invalid age range !"));
        }
        ArrayList<Employee> matched = new ArrayList<>();
        for(Employee employee : employees){
            if((employee.getAge()<= max)&&(employee.getAge()>=min)) {
                matched.add(employee);
            }
        }
        return ResponseEntity.status(200).body(matched);
    }


    @PutMapping("/apply-leave/{id}")
    public ResponseEntity<?> applyForLeave(@PathVariable String id) {
        for (Employee employee : employees) {
            if (employee.getId().equals(id)) {
                if (employee.isOnLeave())
                    return ResponseEntity.status(400).body("Employee is already on leave.");

                if (employee.getAnnualLeave() <= 0)
                    return ResponseEntity.status(400).body("No annual leave remaining.");

                employee.setOnLeave(true);
                employee.setAnnualLeave(employee.getAnnualLeave() - 1);
                return ResponseEntity.status(200).body("Leave applied successfully.");
            }
        }
        return ResponseEntity.status(404).body("Employee not found.");
    }

    @GetMapping("/no-leave")
    public ResponseEntity<?> getNoLeaveEmployees() {
        ArrayList<Employee> noLeave = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getAnnualLeave() == 0) {
                noLeave.add(employee);
            }
        }
        return ResponseEntity.status(200).body(noLeave);
    }


    @PutMapping("/promote/{id}/{requesterId}")
    public ResponseEntity<?> promoteEmployee(@PathVariable String id, @PathVariable String requesterId) {
        Employee requester = null;
        Employee target = null;

        for (Employee emp : employees) {
            if (emp.getId().equals(requesterId)) requester = emp;
            if (emp.getId().equals(id)) target = emp;
        }

        if (requester == null || !requester.getPosition().equals("supervisor"))
            return ResponseEntity.status(403).body("Only supervisors can promote.");

        if (target == null)
            return ResponseEntity.status(404).body("Target employee not found.");

        if (target.getAge() < 30)
            return ResponseEntity.status(400).body("Employee must be at least 30 years old.");

        if (target.isOnLeave())
            return ResponseEntity.status(400).body("Employee is on leave and cannot be promoted.");

        target.setPosition("supervisor");
        return ResponseEntity.status(200).body("Employee promoted to supervisor.");
    }


}
