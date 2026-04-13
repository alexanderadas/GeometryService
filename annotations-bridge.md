#### Step 4: Annotations Bridge — Declarative Validation Engine

**Annotation Fundamentals**
- Inside the JDK: Inspecting the `@Override` annotation.
- Examining `@Retention(SOURCE)` vs our need for `RUNTIME`.

**Custom Annotations Logic**
- **`@ValidatingShape` (Class Level):** * Using `@Inherited` to automatically recognize all subclasses.
- Implementing custom error templates with placeholders like `{Dim}`.
- **`@PositiveDimension` (Method Level):** * Marking getters for validation.
- Providing human-readable labels (e.g., "Radius", "Width").

 **The Reflection Engine: GeometryValidator**
 **Mechanism:** 
 Using `getDeclaredMethods()` and `method.invoke()` to scan objects at runtime.
- **Smart Results:**
  - **`true`**: Validated successfully.
  - **`false`**: Validation failed (error message printed).
  - **`null`**: Object is not targetable for validation (ignoring).
- **Universal Handling:** Supporting all numeric types via `java.lang.Number`.

**Conclusion**