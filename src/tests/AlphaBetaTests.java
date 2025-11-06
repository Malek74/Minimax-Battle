package tests;

import battle.BattleSolver;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * This class contains tests specifically for the Minimax algorithm
 * with Alpha-Beta Pruning (ab = true).
 */
public class AlphaBetaTests {

    // Test case from battleTestsPublic
    @Test
    public void test_alphabeta_a() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "5,3;4,1;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, true, false);
            int expectedScore = 4;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic
    @Test
    public void test_alphabeta_b() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "5,3;4,1;B;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, true, false);
            int expectedScore = 3;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic
    @Test
    public void test_alphabeta_c() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "1,1,2,3,6,7;5,5,3,1;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, true, false);
            int expectedScore = 8;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic
    @Test
    public void test_alphabeta_d() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "1,1,2,3,6,7;5,5,3,1;B;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, true, false);
            int expectedScore = 3;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic
    @Test
    public void test_alphabeta_e() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "7,3,11,9;2,8,4,10,1,6,5,1;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, true, false);
            int expectedScore = 3;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic
    @Test
    public void test_alphabeta_f() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "7,3,11,9;2,8,4,10,1,6,5,1;B;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, true, false);
            int expectedScore = -3;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic
    @Test
    public void test_alphabeta_g() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "11,2,12,3,9,8,13,14;1,4,6,10,7,9,5,2;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, true, false);
            int expectedScore = 30;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic (duplicate of minimax_h)
    @Test
    public void test_alphabeta_h() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "1,1,1,1,2,3,6,7;5,5,10,1;B;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, true, false);
            int expectedScore = -2;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic
    @Test
    public void test_alphabeta_i() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "1,10,5,2,3,5;6,7,3,1,13,4;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, true, false);
            int expectedScore = -4;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // Test case from battleTestsPublic
    @Test
    public void test_alphabeta_j() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "1,1,1,1,2,3,6,7;5,5,10,1;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, true, false);
            int expectedScore = 8;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    // ----- NEW TEST CASES -----

    /**
     * New Test Case: The PDF's example, but with alpha-beta.
     */
    @Test
    public void test_alphabeta_k_pdf_example() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "3,1,4,2;3,5;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, true, false);
            int expectedScore = 3;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    /**
     * New Test Case: A long, simple chase (deep tree) to test pruning.
     */
    @Test
    public void test_alphabeta_l_deep_tree() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            String initialState = "10,1;10,1;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, true, false);
            int expectedScore = 1; // A starts, so A gets the last hit.
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    /**
     * New Test Case: A wide tree (target selection) for A.
     */
    @Test
    public void test_alphabeta_m_wide_tree_A() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            // A should attack B(0) (5,2) first, as it's more dangerous.
            // Path 1 (A->B0): A(19,10), B(0,2), B(5,1) -> A wins, Score 19
            // Path 2 (A->B1): A(18,10), B(5,2), B(0,1) -> A wins, Score 18
            String initialState = "20,10;5,2,5,1;A;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, true, false);
            int expectedScore = 19;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }

    /**
     * New Test Case: A wide tree (target selection) for B.
     */
    @Test
    public void test_alphabeta_n_wide_tree_B() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {
            // B is MAX.
            // Path 1 (B0->A): A(18,10) ... A wins, A's health 12. Score for B = -12
            // Path 2 (B1->A): A(19,10) ... A wins, A's health 13. Score for B = -13
            // B (MAX) will choose Path 1 to get the highest score (-12).
            String initialState = "20,10;5,2,5,1;B;";
            BattleSolver b = new BattleSolver();
            String sol = b.solve(initialState, true, false);
            int expectedScore = -12;
            BattleGameChecker.ValidationResult validation = BattleGameChecker.validateSolution(initialState, sol, expectedScore, true);
            assertTrue(validation.isValid, "Valid solution should pass validation: " + validation.errorMessage);
        });
    }


    //-------------------------------alpha beta vs minimax tests-----------------------------------------
    // This is the most important test for alpha-beta.
    @Test
    public void test1_ndoesExpanded() {
        Assertions.assertTimeoutPreemptively(Duration.ofSeconds(100), () -> {

            String [] initialStrings = {"5,3;4,1;A;",
                    "5,3;4,1;B;",
                    "1,1,2,3,6,7;5,5,3,1;A;",
                    "1,1,2,3,6,7;5,5,3,1;B;",
                    "7,3,11,9;2,8,4,10,1,6,5,1;A;",
                    "7,3,11,9;2,8,4,10,1,6,5,1;B;",
                    "1,10,5,2,3,5;6,7,3,1,13,4;A;",
                    "1,10,5,2,3,5;6,7,3,1,13,4;B;"
            };

            ArrayList<Integer> nodesExpanded_minimax = new ArrayList<Integer>();
            ArrayList<Integer> nodesExpanded_alphabeta = new ArrayList<Integer>();
            boolean success = false;

            for (String init_str : initialStrings) {
                BattleSolver b1 = new BattleSolver();
                String sol1 = b1.solve(init_str, false, false);
                long nodesExpanded1 = Long.parseLong(sol1.split(";")[2]);
                System.out.println("Minimax nodes: " + nodesExpanded1);

                BattleSolver b2 = new BattleSolver();
                String sol2 = b2.solve(init_str, true, false);
                long nodesExpanded2 = Long.parseLong(sol2.split(";")[2]);
                System.out.println("Alpha-Beta nodes: " + nodesExpanded2);


                if (nodesExpanded1 > nodesExpanded2) {
                    success = true;
                    // We don't break, we want to check all of them
                    // But if one is successful, that's enough to pass
                }
                
                // This case fails the test (pruning was worse or equal)
                if (nodesExpanded1 < nodesExpanded2) {
                    success = false;
                    break; 
                }
            }

            assertTrue(success, "Alpha-Beta pruning must expand fewer nodes than standard Minimax in at least one case, and never more.");
        });
    }
}