package todo.tutorials.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
@Entity
@Data // The @Data annotation for to generate the setters and getters and all type of constructor arguments
public class Expense {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int expenseType;

    private String date;

    private String note;

    private String category;

    private double amount;

    private String account;

}
