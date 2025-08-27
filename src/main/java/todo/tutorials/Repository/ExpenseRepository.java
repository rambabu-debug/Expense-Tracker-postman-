package todo.tutorials.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import todo.tutorials.model.Expense;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense,Long> {
    // This Repositoty is having all really good stuff to working with the database
    // Jpa Repository can transmits the java objects to database rows.

}
