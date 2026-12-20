# AI code review

AI: ChatGPT
Огноо: 2026-12-20

```diff
diff --git a/src/main/java/mn/edu/must/sqat/Calculator.java b/src/main/java/mn/edu/must/sqat/Calculator.java
index 34ff537..32a4b15 100644
--- a/src/main/java/mn/edu/must/sqat/Calculator.java
+++ b/src/main/java/mn/edu/must/sqat/Calculator.java
@@ -18,8 +18,17 @@ public final class Calculator {
         return a - b;
     }
 
-    // TODO (PR #1): multiply(int a, int b) нэмэх
+    /** Хоёр тоог үржүүлэх. */
+    public int multiply(int a, int b) {
+        return a * b;
+    }
+
+    /** Бүхэл тоон хуваалт. */
+    public int divide(int a, int b) {
+        if (b == 0) {
+            throw new IllegalArgumentException("0-д хуваах боломжгүй");
+        }
+        return a / b;
+    }
 
-    // TODO (PR #1): divide(int a, int b) нэмэх
-    //   - b == 0 үед IllegalArgumentException("0-д хуваах боломжгүй") шидэх
 }
diff --git a/src/test/java/mn/edu/must/sqat/CalculatorTest.java b/src/test/java/mn/edu/must/sqat/CalculatorTest.java
index 85c9fc1..8168669 100644
--- a/src/test/java/mn/edu/must/sqat/CalculatorTest.java
+++ b/src/test/java/mn/edu/must/sqat/CalculatorTest.java
@@ -1,6 +1,7 @@
 package mn.edu.must.sqat;
 
 import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertThrows;
 
 import org.junit.jupiter.api.DisplayName;
 import org.junit.jupiter.api.Test;
@@ -33,7 +34,34 @@ class CalculatorTest {
         assertEquals(-4, calc.subtract(3, 7));
     }
 
-    // TODO (PR #1): multiply, divide-ын тестүүд нэмэх
-    //   - divide(10, 2) == 5
-    //   - divide(x, 0) -> IllegalArgumentException (assertThrows)
+    @Test
+    void multiplyPositive() {
+        assertEquals(12, calc.multiply(3, 4));
+    }
+
+    @Test
+    void multiplyByZero() {
+        assertEquals(0, calc.multiply(5, 0));
+    }
+
+    @Test
+    void multiplyNegative() {
+        assertEquals(-12, calc.multiply(-3, 4));
+    }
+
+    @Test
+    void divideBasic() {
+        assertEquals(5, calc.divide(10, 2));
+    }
+
+    @Test
+    void divideTruncatesNegative() {
+        assertEquals(-3, calc.divide(-7, 2));
+    }
+
+    @Test
+    void divideByZeroThrows() {
+        assertThrows(IllegalArgumentException.class, () -> calc.divide(10, 0));
+    }
+
 }
```

## Олдворууд

- Correctness: Integer overflow-ийн нөхцөлийг тодруулах боломжтой.
- Tests: Exception-ийн мессеж шалгаагүй.
- Tests: Хүртвэр 0 байх нөхцөл тестгүй.
- Readability: Методын нэршил ойлгомжтой.
- Security: Нууц мэдээлэл ашиглаагүй.
- Design: Шинэ үйлдлүүд Calculator класст зөв байрласан.
- Process: Merge хийхээс өмнө CI-ийн үр дүнг шалгах шаардлагатай.
