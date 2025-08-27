package todo.tutorials;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import todo.tutorials.model.Expense;
import todo.tutorials.utils.ExpenseDataLoader;

import java.util.List;

@SpringBootApplication
public class Main implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(Main.class,args);
    }

    @Override
    public void run(String... args) throws Exception {
       List<Expense> expenseList= ExpenseDataLoader.getExpenses();
       expenseList.forEach(System.out::println);
    }
}