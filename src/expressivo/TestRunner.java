package expressivo;

import java.util.Map;

public class TestRunner {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("===== EXPRESSIVO MANUAL TEST RUNNER =====\n");

        test("Number.toString integer", 
             new Number(5).toString(), 
             "5");

        test("Number.toString decimal", 
             new Number(3.14).toString(),
             "3.14");

        test("Add.toString simple", 
             new Add(new Number(2), new Variable("x")).toString(),
             "2.0 + x");

        test("Multiply.toString simple",
             new Multiply(new Variable("x"), new Variable("y")).toString(),
             "x * y");

        test("Multiply.toString nested Add",
             new Multiply(new Add(new Number(1), new Variable("x")), new Variable("y")).toString(),
             "(1.0 + x) * y");

        // equals tests
        test("Number.equals true", 
             new Number(5).equals(new Number(5)), 
             true);

        test("Number.equals false", 
             new Number(5).equals(new Number(3)), 
             false);

        test("Variable.equals true",
             new Variable("x").equals(new Variable("x")),
             true);

        test("Variable.equals false",
             new Variable("x").equals(new Variable("y")),
             false);

        // parse tests
        test("Parse number", 
             Expression.parse("5").equals(new Number(5)),
             true);

        test("Parse variable", 
             Expression.parse("x").equals(new Variable("x")),
             true);

        test("Parse add", 
             Expression.parse("x+y") instanceof Add,
             true);

        test("Parse multiply", 
             Expression.parse("x*y") instanceof Multiply,
             true);

        // differentiation tests
        test("Differentiate number", 
             new Number(5).differentiate("x").equals(new Number(0)), 
             true);

        test("Differentiate matching variable", 
             new Variable("x").differentiate("x").equals(new Number(1)),
             true);

        test("Differentiate non-matching variable", 
             new Variable("y").differentiate("x").equals(new Number(0)),
             true);

        // simplify tests
        test("Simplify number",
             new Number(5).simplify(Map.of()).equals(new Number(5)),
             true);

        test("Simplify variable with environment",
             new Variable("x").simplify(Map.of("x", 3.0)).equals(new Number(3)),
             true);

        // FINAL SUMMARY
        System.out.println("\n=========================================");
        System.out.println("  TOTAL PASSED: " + passed);
        System.out.println("  TOTAL FAILED: " + failed);
        System.out.println("=========================================");

        if (failed == 0) {
            System.out.println("\n🎉 ALL TESTS PASSED SUCCESSFULLY!\n");
        } else {
            System.out.println("\n❌ SOME TESTS FAILED — CHECK ABOVE.\n");
        }
    }

    /* ----------------------------------------------------------------------- */
    /* Helper method for testing */
    /* ----------------------------------------------------------------------- */

    private static void test(String testName, Object actual, Object expected) {
        boolean ok = actual == null ? expected == null : actual.equals(expected);

        if (ok) {
            passed++;
            System.out.println("✓ PASS: " + testName);
        } else {
            failed++;
            System.out.println("✗ FAIL: " + testName);
            System.out.println("   Expected: " + expected);
            System.out.println("   Actual:   " + actual);
        }
    }
}
