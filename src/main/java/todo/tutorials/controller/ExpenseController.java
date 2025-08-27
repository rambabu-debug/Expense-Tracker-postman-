package todo.tutorials.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import todo.tutorials.model.Expense;
import todo.tutorials.service.ExpenseService;
import todo.tutorials.utils.ExpenseDataLoader;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class ExpenseController {
    private static final String FiLE_PATH ="myDatabase.json";
    private final ExpenseService expenseService;
    public ExpenseController(ExpenseService expenseService){
        this.expenseService = expenseService;
    }
    @GetMapping("expenses/day/{date}")
    public ResponseEntity<List<Expense>> getExpenseByDay(@PathVariable("date") String date){
        return ResponseEntity.ok(expenseService.getExpenseByDay(date));
    }

    @GetMapping("expenses/categories/{categories}/month")
    public ResponseEntity<List<Expense>> getExpenseByCategoryAndMonth(@PathVariable("categories") String category,
                                                                      @RequestParam String month){
        return ResponseEntity.ok(expenseService.getExpenseByCategoryAndMonth(category,month));
    }

@GetMapping("/expenses/categories")
    public ResponseEntity<List<String>> getAllExpenseCategories(){
    List<String> categories = expenseService.getAllExpenseCategories();
    if(categories.isEmpty()){
        return  ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }
    return ResponseEntity.ok(categories);

    }
    @GetMapping("/expenses/{id}")
    public ResponseEntity<Optional<Expense>> getById(@PathVariable Long id){
        return ResponseEntity.ok(expenseService.getExpenseById(id));
    }
    @PostMapping("/expenses")
    public ResponseEntity<Expense> addExpense(@RequestBody Expense expense){

        Expense newExpense = expenseService.addExpense(expense);
        return new ResponseEntity<>(newExpense,HttpStatus.CREATED);
    }

    ObjectMapper mapper = new ObjectMapper();

    public List<Expense> readFromFile() throws IOException {
        File file = new File(FiLE_PATH);
        if(!file.exists()){
            return new ArrayList<>();
        }
        return mapper.readValue(file, new TypeReference<List<Expense>>() {
        });
    }

    @GetMapping("/expenses") //show all whatever in the dummy/duplicate database which we are created.
    public ResponseEntity<List<Expense>> showAll() {
        try {
            List<Expense> expenses = readFromFile();  // Read all expenses from JSON
            if (expenses.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
            }
            return ResponseEntity.ok(expenses);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
@PutMapping("/expenses/{id}")
    public ResponseEntity<Expense> updateExpense(@PathVariable("id") Long id,
                                                 @RequestBody Expense expense){
        expense.setId(id);
        boolean isUpdated = expenseService.updateExpense(expense);
        if(isUpdated){
            return new ResponseEntity<>(expense,HttpStatus.OK);

        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
}
@DeleteMapping("/expenses/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id){
        boolean isDeleted = expenseService.deleteExpense(id);
        if(isDeleted){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
}

}
