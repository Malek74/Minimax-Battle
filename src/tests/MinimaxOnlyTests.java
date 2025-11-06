package tests;

import battle.BattleSolver;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * This class contains tests specifically for the Minimax algorithm
 * (ab = false).
 */
public class MinimaxOnlyTests {

    // Test case from battleTestsPublic
    @Test
    public void test_minimax_a() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "5,3;4,1;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, false, false);
            int expectedScore = 4;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic
    @Test
    public void test_minimax_b() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "5,3;4,1;B;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, false, false);
            int expectedScore = 3;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic
    @Test
    public void test_minimax_c_and_d() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "1,1,2,3,6,7;5,5,3,1;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, false, false);
            int expectedScore = 8;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic
    @Test
    public void test_minimax_e() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "7,3,11,9;2,8,4,10,1,6,5,1;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, false, false);
            int expectedScore = 3;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic
    @Test
    public void test_minimax_f() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "7,3,11,9;2,8,4,10,1,6,5,1;B;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, false, false);
            int expectedScore = -3;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic
    @Test
    public void test_minimax_g() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "1,1,2,3,6,7;5,5,10,1;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, false, false);
            int expectedScore = 7;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic
    @Test
    public void test_minimax_i() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "1,10,5,2,3,5;6,7,3,1,13,4;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, false, false);
            int expectedScore = -4;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic
    @Test
    public void test_minimax_j() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "1,10,5,2,3,5;6,7,3,1,13,4;B;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, false, false);
            int expectedScore = -14;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // ----- NEW TEST CASES -----

    /**
     * New Test Case: Overwhelming victory for Player A.
     */
    @Test
    public void test_minimax_k_overwhelming_victory() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "100,10;1,1;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, false, false);
            int expectedScore = 100; // A attacks B (B health 0), A wins with 100 health.
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    /**
     * New Test Case: Player B's army is empty at the start.
     * This is an immediate terminal state.
     */
    @Test
    public void test_minimax_l_empty_opponent() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "10,10;;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, false, false);
            int expectedScore = 10; // Game is terminal at start, A wins.
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            // We also check that the plan is empty
            assertTrue(sol.startsWith(";"), "Plan should be empty for an immediate terminal state.");
        });
    }

    /**
     * New Test Case: Two strong units vs. one medium unit.
     */
    @Test
    public void test_minimax_m_two_vs_one() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "10,5,10,5;10,10;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, false, false);
            // A(0) -> B(5,10)
            // B(0) -> A(0,5)
            // A(1) -> B(0,10) -> A wins
            // Final health A = 0 + 10 = 10
            int expectedScore = 10;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    /**
     * New Test Case: The exact example from the PDF.
     */
    @Test
    public void test_minimax_n_pdf_example() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "3,1,4,2;3,5;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, false, false);
            // Solution: A(1,0), B(0,1), A(0,0) -> Score 3
            int expectedScore = 3;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }
}