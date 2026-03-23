package com.example.ruralquest

import androidx.compose.ui.text.buildAnnotatedString
import com.example.ruralquest.api.RetrofitClient

object LessonProvider {

    fun getPages(grade: String, subject: String, chapter: String): List<LessonContent> {
        return when (subject) {
            "Mathematics" -> getMathPages(grade, chapter)
            "Science" -> getSciencePages(grade, chapter)
            "English" -> getEnglishPages(grade, chapter)
            "Social Studies" -> getSocialStudiesPages(grade, chapter)
            "Hindi" -> getHindiPages(grade, chapter)
            "Telugu" -> getTeluguPages(grade, chapter)
            else -> getFallbackPages(grade, subject, chapter)
        }
    }

    private fun getMathPages(grade: String, chapter: String): List<LessonContent> {
        return when (grade) {
            "8" -> when (chapter) {
                "Rational Numbers" -> createFourPages("8", "Mathematics", 
                    "Grade 8 Mathematics - Rational Numbers", "Rational Numbers",
                    "A rational number is any number that can be written as p/q.", "Concept: Properties of rational numbers.", R.drawable.ic_book_icon,
                    "Addition and Multiplication properties.", "Additive and Multiplicative Inverse.", R.drawable.ic_target,
                    "Rational numbers between two numbers.", "Number line representation.", R.drawable.ic_sparkle,
                    "Used in dividing sharing resources and probability.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Rational Number: p/q form where p, q are integers and q ≠ 0.",
                        "Closure Property: Sum, difference, and product are always rational.",
                        "Commutative Property: a + b = b + a; a × b = b × a.",
                        "Associative Property: (a + b) + c = a + (b + c); (a × b) × c = a × (b × c).",
                        "Role of Zero (0): The additive identity for rational numbers.",
                        "Role of One (1): The multiplicative identity for rational numbers.",
                        "Additive Inverse (Negative): a/b + (-a/b) = 0.",
                        "Multiplicative Inverse (Reciprocal): a/b × b/a = 1.",
                        "Distributive Property: a(b + c) = ab + ac.",
                        "Rational Numbers between any two: Large number of rationals exist.",
                        "Representing on Number Line: Fixed intervals based on denominator q.",
                        "Simplify all fractions and expressions to their lowest terms."
                    ))
                "Linear Equations in One Variable" -> createFourPages("8", "Mathematics", 
                    "Grade 8 Mathematics - Linear Equations", "Linear Equations",
                    "Equations with variable having power 1.", "Concept: Solving equations with linear expressions.", R.drawable.ic_book_icon,
                    "Equations with variables on both sides.", "Reducing equations to simpler form.", R.drawable.ic_target,
                    "Solving word problems logically.", "Cross multiplication techniques.", R.drawable.ic_sparkle,
                    "Used in finding unknown prices or ages.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Linear Equation: Algebraic equation with maximum degree 1.",
                        "LHS and RHS: Left Hand Side must equal Right Hand Side.",
                        "Transposition: Term changes sign when moving across '=' sign.",
                        "Variable on both sides: Bring all variable terms to one side.",
                        "Equations Reducible to Linear: Cross multiplication (a/b = c/d → ad = bc).",
                        "Solving Word Problems: Read carefully and form an equation.",
                        "Check result: Substitute value of variable back into equation.",
                        "Balanced Scale: Same operation (+,-,×,÷) on both sides keeps it equal.",
                        "Number of solutions: A linear equation in one variable has a unique solution.",
                        "Ages and Prices: Common themes for linear equation problems.",
                        "Double check calculations for any sign errors.",
                        "Check if your answer makes sense in the context of the problem."
                    ))
                "Understanding Quadrilaterals" -> createFourPages("8", "Mathematics", 
                    "Grade 8 Mathematics - Quadrilaterals", "Quadrilaterals",
                    "Polygons and their classification.", "Concept: Angle sum property of polygons.", R.drawable.ic_book_icon,
                    "Parallelogram and its special types.", "Properties of Rhombus and Rectangle.", R.drawable.ic_target,
                    "Square and Trapezium properties.", "Kinds of Quadrilaterals.", R.drawable.ic_sparkle,
                    "Used in land measurement and architecture.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Quadrilateral: Four-sided polygon.",
                        "Angle Sum Property: Sum of interior angles is 360°.",
                        "Exterior Angle: Sum of exterior angles of any polygon is 360°.",
                        "Regular Polygon: All sides and all angles are equal.",
                        "Interior Angle (n-sided): (n-2) × 180° / n.",
                        "Parallelogram: Opposite sides equal and parallel; diagonals bisect each other.",
                        "Rhombus: All sides equal; diagonals bisect each other at 90°.",
                        "Rectangle: All angles are 90°; diagonals are equal.",
                        "Square: All sides equal and all angles are 90°.",
                        "Trapezium: One pair of opposite sides are parallel.",
                        "Kite: Two pairs of equal adjacent sides.",
                        "Diagonal Property: A diagonal divides a parallelogram into two congruent triangles."
                    ))
                "Practical Geometry" -> createFourPages("8", "Mathematics", 
                    "Grade 8 Mathematics - Practical Geometry", "Practical Geometry",
                    "Constructing quadrilaterals uniquely.", "Concept: 4 sides and 1 diagonal requirement.", R.drawable.ic_book_icon,
                    "Constructing when 2 diagonals are given.", "Constructing when 2 adjacent sides given.", R.drawable.ic_target,
                    "Constructing when 3 sides and 2 angles given.", "Special constructions (Squares/Rhombus).", R.drawable.ic_sparkle,
                    "Vital for engineering and design.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Unique Quadrilateral: At least 5 measurements are needed for a unique construction.",
                        "Case 1: Four sides and a diagonal (SSS + SSS triangles).",
                        "Case 2: Two diagonals and three sides.",
                        "Case 3: Two adjacent sides and three angles.",
                        "Case 4: Three sides and two included angles.",
                        "Construction Tip: Always draw a rough sketch first.",
                        "Locus: The path of all points that satisfy a condition.",
                        "Perpendicular Bisector: Divides a line segment into two equal parts at 90°.",
                        "Angle Bisector: Divides an angle into two equal angles.",
                        "Compass usage: Use precise arcs to find vertices.",
                        "Check measurements: Ensure the final figure matches the problem statement.",
                        "Visualize the problem using a rough diagram or graph."
                    ))
                "Data Handling" -> createFourPages("8", "Mathematics", 
                    "Grade 8 Mathematics - Data Handling", "Data Handling",
                    "Organizing data using Tally marks.", "Concept: Bar graphs and double bar graphs.", R.drawable.ic_book_icon,
                    "Grouping data and Histograms.", "Circle graphs or pie charts representation.", R.drawable.ic_target,
                    "Chance and Probability experiments.", "Finding outcomes and probability.", R.drawable.ic_sparkle,
                    "Essential for statistics and weather forecasting.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Raw Data: Data in its original, unorganized form.",
                        "Frequency Distribution: Table showing number of times an observation occurs.",
                        "Class Interval: Grouping data into ranges (0-10, 10-20).",
                        "Histogram: Graphical display of grouped data using bars.",
                        "Pie Chart: Circular graph. Angle of sector = (Value / Total) × 360°.",
                        "Outcome: A possible result of a random experiment.",
                        "Sample Space: Set of all possible outcomes.",
                        "Probability P(E): Number of favorable outcomes / Total outcomes.",
                        "Equally Likely Outcomes: Outcomes having same chance of occurring.",
                        "Sum of Probabilities: All individual outcome probabilities add up to 1.",
                        "Range: Max value - Min value.",
                        "Tally Marks: Grouping data in sets of 5 for easy counting."
                    ))
                "Squares & Square Roots" -> createFourPages("8", "Mathematics", 
                    "Grade 8 Mathematics - Squares & Square Roots", "Squares & Square Roots",
                    "A perfect square is a number obtained by multiplying an integer by itself.", "Concept: Finding square roots by factorization.", R.drawable.ic_book_icon,
                    "Properties of perfect squares.", "Square root by division method.", R.drawable.ic_target,
                    "Pythagorean triplets and applications.", "Estimating square roots.", R.drawable.ic_sparkle,
                    "Used in area calculations and Pythagoras theorem.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Perfect Square: A number of the form n² (e.g., 1, 4, 9, 16, 25, 36...).",
                        "Property: Perfect squares end in 0, 1, 4, 5, 6, or 9.",
                        "Sum of First n Odd Numbers: 1 + 3 + 5 + ... + (2n-1) = n².",
                        "Pythagorean Triplets: (3,4,5), (5,12,13), (8,15,17). For m>1: 2m, m²-1, m²+1.",
                        "Square Root: The inverse operation of squaring. √25 = 5.",
                        "Prime Factorization Method: Express number as product of prime pairs.",
                        "Long Division Method: Used for large numbers and decimal square roots.",
                        "√(a × b) = √a × √b; √(a/b) = √a / √b.",
                        "Between two consecutive squares n² and (n+1)², there are 2n non-perfect integers.",
                        "Digital Root Test: If digital root is not 1, 4, 7, or 9 → not a perfect square.",
                        "Estimating: √300 lies between √289(=17) and √324(=18).",
                        "Simplify all fractions and expressions to their lowest terms."
                    ))
                "Cubes & Cube Roots" -> createFourPages("8", "Mathematics", 
                    "Grade 8 Mathematics - Cubes & Cube Roots", "Cubes & Cube Roots",
                    "Cube of a number: n³ = n × n × n.", "Concept: Perfect cubes and their properties.", R.drawable.ic_book_icon,
                    "Finding cube roots by prime factorization.", "Hardy-Ramanujan numbers.", R.drawable.ic_target,
                    "Cubes of negative numbers and applications.", "Volume of cubic structures.", R.drawable.ic_sparkle,
                    "Volume of cubic structures uses this math.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Cube: n³ = n × n × n (e.g., 5³ = 125).",
                        "Perfect Cubes: Numbers that can be expressed as n³ for integer n.",
                        "First 10 Cubes: 1, 8, 27, 64, 125, 216, 343, 512, 729, 1000.",
                        "Cube of Negative: (-n)³ = -n³ (always negative).",
                        "Cube of Even is Even; Cube of Odd is Odd.",
                        "Hardy-Ramanujan Number: 1729 = 12³ + 1³ = 10³ + 9³.",
                        "Cube Root: Inverse of cubing. ∘∛27 = 3.",
                        "Prime Factorization: Group prime factors in triplets to find cube root.",
                        "∘∛(a × b) = ∘∛a × ∘∛b.",
                        "Volume of Cube: V = side³ (Uses cube concept directly).",
                        "If n³ ends in 1, n ends in 1; n³ ends in 8, n ends in 2.",
                        "Check if your answer makes sense in the context of the problem."
                    ))
                "Comparing Quantities" -> createFourPages("8", "Mathematics", 
                    "Grade 8 Mathematics - Comparing Quantities", "Comparing Quantities",
                    "Ratios, percentages for comparison.", "Concept: Profit, loss, discount, and tax.", R.drawable.ic_book_icon,
                    "Simple Interest and Compound Interest.", "Sales tax, Value Added Tax (VAT), GST.", R.drawable.ic_target,
                    "Compounding over multiple periods.", "Applications in banking and finance.", R.drawable.ic_sparkle,
                    "Very important for banking and daily finances.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Ratio: Comparing two quantities of the same kind (a:b).",
                        "Percentage: Per cent means per hundred. x% = x/100.",
                        "Profit: Selling Price (SP) > Cost Price (CP); Profit = SP - CP.",
                        "Loss: Cost Price > Selling Price; Loss = CP - SP.",
                        "Profit%: (Profit/CP) × 100; Loss%: (Loss/CP) × 100.",
                        "Discount: Reduction on Marked Price (MP). Discount = MP - SP.",
                        "Discount%: (Discount/MP) × 100.",
                        "Simple Interest: SI = (P × R × T) / 100.",
                        "Compound Interest: A = P(1 + R/100)ⁿ; CI = A - P.",
                        "Sales Tax/VAT/GST: Tax = SP × Tax Rate / 100.",
                        "Amount = Principal + Interest (for S.I.).",
                        "Half-yearly compounding: Rate halved, Time doubled."
                    ))
                "Algebraic Expressions & Identities" -> createFourPages("8", "Mathematics", 
                    "Grade 8 Mathematics - Algebraic Expressions & Identities", "Algebraic Expressions & Identities",
                    "Terms, factors, and coefficients.", "Concept: Like and unlike terms.", R.drawable.ic_book_icon,
                    "Multiplying monomials and polynomials.", "Standard algebraic identities.", R.drawable.ic_target,
                    "Applying identities for simplification.", "Foundation for quadratic equations.", R.drawable.ic_sparkle,
                    "Foundation for higher mathematics and physics.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Term: Product of constant and variable(s) (e.g., 3x²y).",
                        "Coefficient: Numerical factor of a term (e.g., 3 in 3xy).",
                        "Monomial (1 term), Binomial (2 terms), Trinomial (3 terms), Polynomial (many terms).",
                        "Like Terms: Same variable parts (e.g., 3x and 5x). Unlike: 3x and 3y.",
                        "Identity 1: (a + b)² = a² + 2ab + b².",
                        "Identity 2: (a - b)² = a² - 2ab + b².",
                        "Identity 3: (a + b)(a - b) = a² - b².",
                        "Identity 4: (x + a)(x + b) = x² + (a+b)x + ab.",
                        "Identity 5: (a + b + c)² = a² + b² + c² + 2ab + 2bc + 2ca.",
                        "Monomial × Monomial: Multiply coefficients and add exponents of same variable.",
                        "Monomial × Polynomial: Use distributive property.",
                        "Always verify identity by expanding brackets."
                    ))
                "Visualising Solid Shapes" -> createFourPages("8", "Mathematics", 
                    "Grade 8 Mathematics - Visualising Solid Shapes", "Visualising Solid Shapes",
                    "Views of 3D objects (Top, Front, Side).", "Concept: Euler's formula for polyhedra.", R.drawable.ic_book_icon,
                    "Mapping space around us.", "Faces, Edges, and Vertices of solids.", R.drawable.ic_target,
                    "Cross-sections of solids.", "Drawing 3D shapes on 2D paper.", R.drawable.ic_sparkle,
                    "Useful in 3D modeling and architecture.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Polyhedron: A 3D shape with flat faces (Cube, Cuboid, Pyramid).",
                        "Non-Polyhedron: Curved surface solids (Sphere, Cylinder, Cone).",
                        "Euler's Formula: F + V - E = 2 (for any polyhedron).",
                        "Cuboid: F=6, V=8, E=12.",
                        "Triangular Prism: F=5, V=6, E=9.",
                        "Triangular Pyramid (Tetrahedron): F=4, V=4, E=6.",
                        "Square Pyramid: F=5, V=5, E=8.",
                        "Prism: Has two identical polygonal bases connected by rectangular faces.",
                        "Pyramid: Has a polygonal base and triangular lateral faces meeting at a point.",
                        "Three Views: Front view, Side view, Top view to describe a 3D object.",
                        "Map: Uses scale to represent large areas; different from picture.",
                        "Visualize the problem using a rough diagram or graph."
                    ))
                "Mensuration" -> createFourPages("8", "Mathematics", 
                    "Grade 8 Mathematics - Mensuration", "Mensuration",
                    "Area of trapezium and polygons.", "Concept: Surface area of cube and cuboid.", R.drawable.ic_book_icon,
                    "Volume of cube, cuboid, and cylinder.", "Total and Lateral surface area.", R.drawable.ic_target,
                    "Applications in construction.", "Real-world volume calculations.", R.drawable.ic_sparkle,
                    "Used to calculate material required for building boxes or tanks.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Area of Trapezium: A = ½ × (sum of parallel sides) × height.",
                        "Area of General Quadrilateral: A = ½ × diagonal × (sum of perpendiculars).",
                        "Area of Rhombus: A = ½ × d₁ × d₂.",
                        "Surface Area of Cuboid: TSA = 2(lb + bh + hl).",
                        "Surface Area of Cube: TSA = 6a².",
                        "Lateral SA of Cuboid: LSA = 2h(l + b).",
                        "Lateral SA of Cube: LSA = 4a².",
                        "Volume of Cuboid: V = l × b × h.",
                        "Volume of Cube: V = a³.",
                        "Volume of Cylinder: V = πr²h; CSA = 2πrh; TSA = 2πr(r+h).",
                        "Area of Circle: A = πr²; Circumference = 2πr.",
                        "Always write the final answer with appropriate units."
                    ))
                "Exponents & Powers" -> createFourPages("8", "Mathematics", 
                    "Grade 8 Mathematics - Exponents & Powers", "Exponents & Powers",
                    "Laws of exponents (integral powers).", "Concept: Negative exponents and reciprocals.", R.drawable.ic_book_icon,
                    "Powers with negative exponents.", "Expressing in standard form.", R.drawable.ic_target,
                    "Comparing very large or small numbers.", "Scientific notation applications.", R.drawable.ic_sparkle,
                    "Essential for astronomy and microscopic biology.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Law 1 (Product): aᵐ × aⁿ = aᵐ⁺ⁿ.",
                        "Law 2 (Quotient): aᵐ / aⁿ = aᵐ⁻ⁿ.",
                        "Law 3 (Power of Power): (aᵐ)ⁿ = aᵐⁿ.",
                        "Law 4 (Power of Product): aᵐ × bᵐ = (ab)ᵐ.",
                        "Law 5 (Power of Quotient): (a/b)ᵐ = aᵐ / bᵐ.",
                        "Zero Exponent: a⁰ = 1 (for any non-zero a).",
                        "Negative Exponent: a⁻ⁿ = 1/aⁿ.",
                        "Reciprocal: a⁻¹ = 1/a.",
                        "Standard Form: A number written as m × 10ⁿ (where 1 ≤ m < 10).",
                        "Very Large: Speed of light = 3 × 10⁸ m/s.",
                        "Very Small: Size of plant cell = 1.275 × 10⁻⁵ m.",
                        "Compare numbers by comparing the power of 10 first."
                    ))
                "Direct & Inverse Proportions" -> createFourPages("8", "Mathematics", 
                    "Grade 8 Mathematics - Direct & Inverse Proportions", "Direct & Inverse Proportions",
                    "Two quantities varying together.", "Concept: Direct proportion – increase together.", R.drawable.ic_book_icon,
                    "Inverse proportion – one increases, other decreases.", "Identifying direct vs inverse variation.", R.drawable.ic_target,
                    "Applications in speed, work, and cost.", "Solving proportion problems.", R.drawable.ic_sparkle,
                    "Crucial for business planning and speed-time graphs.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Direct Proportion: Two quantities x and y are directly proportional if x/y = k (constant).",
                        "Direct Notation: x ∝ y (x increases as y increases; x decreases as y decreases).",
                        "Direct Formula: x₁/y₁ = x₂/y₂.",
                        "Inverse Proportion: Two quantities x and y are inversely proportional if xy = k (constant).",
                        "Inverse Notation: x ∝ 1/y (x increases as y decreases).",
                        "Inverse Formula: x₁ × y₁ = x₂ × y₂.",
                        "Speed & Time: Speed ∝ 1/Time (for same distance). Inversely proportional.",
                        "Workers & Time: More workers = Less time to finish (Inverse).",
                        "Cost & Items: Cost ∝ Number of items (Direct).",
                        "Unitary Method: Find value of one unit, then multiply for required units.",
                        "Check if your answer makes sense in the context of the problem.",
                        "Always write the final answer with appropriate units."
                    ))
                "Factorisation" -> createFourPages("8", "Mathematics", 
                    "Grade 8 Mathematics - Factorisation", "Factorisation",
                    "Expressing an expression as product of its factors.", "Concept: Common factor method.", R.drawable.ic_book_icon,
                    "Factorisation by regrouping terms.", "Using algebraic identities.", R.drawable.ic_target,
                    "Division of polynomials.", "Factorising trinomials.", R.drawable.ic_sparkle,
                    "Simplifies complex equations in algebra.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Factorisation: Process of writing an expression as a product of factors.",
                        "Method 1 - Common Factor: ab + ac = a(b+c).",
                        "Method 2 - Regrouping: ax + bx + ay + by = x(a+b) + y(a+b) = (a+b)(x+y).",
                        "Method 3 - Using Identities: a² + 2ab + b² = (a+b)².",
                        "Identity: a² - 2ab + b² = (a-b)².",
                        "Identity: a² - b² = (a+b)(a-b).",
                        "Identity: x² + (a+b)x + ab = (x+a)(x+b).",
                        "Division of Monomial by Monomial: Divide coefficients; subtract exponents.",
                        "Division of Polynomial by Monomial: Divide each term separately.",
                        "Cannot divide by Zero: Division by 0 is undefined.",
                        "Verify by multiplying factors to get original expression.",
                        "Always simplify to lowest terms."
                    ))
                "Introduction to Graphs" -> createFourPages("8", "Mathematics", 
                    "Grade 8 Mathematics - Introduction to Graphs", "Introduction to Graphs",
                    "Types: Bar graphs, pie charts, line graphs.", "Concept: The Cartesian coordinate system.", R.drawable.ic_book_icon,
                    "Plotting points and reading coordinates.", "Linear graphs and applications.", R.drawable.ic_target,
                    "Interpreting real-life data from graphs.", "Graphical representation of equations.", R.drawable.ic_sparkle,
                    "Used universally in science, economics, and reports.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Cartesian Plane: A plane with two perpendicular number lines (axes).",
                        "x-axis: Horizontal line; y-axis: Vertical line.",
                        "Origin (O): The intersection of x-axis and y-axis, denoted (0,0).",
                        "Coordinate: An ordered pair (x, y). x = abscissa, y = ordinate.",
                        "Quadrant I: (+,+); Q II: (-,+); Q III: (-,-); Q IV: (+,-).",
                        "Bar Graph: Displays data using bars of uniform width.",
                        "Pie Chart: Circular diagram; Angle = (Value/Total) × 360°.",
                        "Line Graph: Points connected by straight lines to show trends over time.",
                        "Histogram: Special bar graph for continuous class intervals (no gaps).",
                        "Reading Graphs: Identify axes labels, scale, and data points.",
                        "Linear Graph: Graph of a linear equation is always a straight line.",
                        "Every point on the x-axis has y=0; every point on y-axis has x=0."
                    ))
                else -> getFallbackPages(grade, "Math", chapter)
            }
            "9" -> when (chapter) {
                "Number Systems" -> createFourPages("9", "Mathematics", 
                    "Grade 9 Mathematics - Number Systems", "Number Systems",
                    "Rational and irrational numbers.", "Concept: Representing irrationals on number line.", R.drawable.ic_book_icon,
                    "Real numbers and their decimal expansions.", "Operations on real numbers.", R.drawable.ic_target,
                    "Laws of exponents for real numbers.", "Rationalize the denominator.", R.drawable.ic_sparkle,
                    "Rationalize the denominator.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Rational Numbers: Can be expressed as p/q where q ≠ 0.",
                        "Irrational Numbers: Cannot be expressed as p/q; decimals are non-terminating non-recurring.",
                        "Every real number is represented by a unique point on the number line.",
                        "Rational + Irrational = Irrational; Rational × Irrational = Irrational.",
                        "Radicals: Identical to nth roots; ⁿ√a = a^(1/n).",
                        "Rationalization: Multiplying by conjugate to remove radical from denominator.",
                        "Laws of Exponents: aᵐ × aⁿ = aᵐ⁺ⁿ; (aᵐ)ⁿ = aᵐⁿ; aᵐ/aⁿ = aᵐ⁻ⁿ.",
                        "Pure Surd: A surd having no rational factor other than unity.",
                        "Decimal expansion of rational numbers is either terminating or non-terminating recurring.",
                        "Decimal expansion of irrational numbers is non-terminating non-recurring.",
                        "Double check calculations for any sign errors.",
                        "Simplify all fractions and expressions to their lowest terms."
                    ))
                "Polynomials" -> createFourPages("9", "Mathematics", 
                    "Grade 9 Mathematics - Polynomials", "Polynomials",
                    "Polynomials in one variable.", "Concept: Remainder and Factor theorems.", R.drawable.ic_book_icon,
                    "Remainder and Factor theorems.", "Algebraic identities expansion.", R.drawable.ic_target,
                    "Factorization of quadratic and cubic.", "Zeroes of a polynomial.", R.drawable.ic_sparkle,
                    "Factorization of polynomials.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Degree of Polynomial: Highest power of the variable x.",
                        "Zeroes of Polynomial: Values of x for which p(x) = 0.",
                        "Remainder Theorem: If p(x) is divided by (x-a), the remainder is p(a).",
                        "Factor Theorem: (x-a) is a factor of p(x) if p(a) = 0.",
                        "Identity 1: (x+a)(x+b) = x² + (a+b)x + ab.",
                        "Identity 2: (a+b+c)² = a² + b² + c² + 2ab + 2bc + 2ca.",
                        "Identity 3: (a+b)³ = a³ + b³ + 3ab(a+b).",
                        "Identity 4: (a-b)³ = a³ - b³ - 3ab(a-b).",
                        "Identity 5: a³ + b³ + c³ - 3abc = (a+b+c)(a² + b² + c² - ab - bc - ca).",
                        "If a+b+c = 0, then a³ + b³ + c³ = 3abc.",
                        "Double check calculations for any sign errors.",
                        "Factorize by splitting the middle term or using identities."
                    ))
                "Coordinate Geometry" -> createFourPages("9", "Mathematics", 
                    "Grade 9 Mathematics - Coordinate Geometry", "Coordinate Geometry",
                    "Cartesian system and coordinates.", "Concept: Plotting points in the plane.", R.drawable.ic_book_icon,
                    "Abscissa and Ordinate.", "Quadrants and Axes properties.", R.drawable.ic_target,
                    "Origin and its properties.", "Signs of coordinates in quadrants.", R.drawable.ic_sparkle,
                    "Quadrants and Axes.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Cartesian Plane: Determined by two perpendicular lines (X-axis and Y-axis).",
                        "Origin: The point of intersection of axes (0, 0).",
                        "Abscissa: The x-coordinate of a point.",
                        "Ordinate: The y-coordinate of a point.",
                        "Coordinates: Written as (x, y); x first, then y.",
                        "Quadrant I: (+, +); Quadrant II: (-, +).",
                        "Quadrant III: (-, -); Quadrant IV: (+, -).",
                        "Points on X-axis: Always have y-coordinate zero (x, 0).",
                        "Points on Y-axis: Always have x-coordinate zero (0, y).",
                        "Distance from Y-axis is the x-coordinate; Distance from X-axis is the y-coordinate.",
                        "Visualize the problem using a rough diagram or graph.",
                        "Check if your answer makes sense in the context of the problem."
                    ))
                "Linear Equations in Two Variables" -> createFourPages("9", "Mathematics", 
                    "Grade 9 Mathematics - Linear Equations in Two Variables", "Linear Equations in Two Variables",
                    "Form ax + by + c = 0.", "Concept: Graph of a linear equation.", R.drawable.ic_book_icon,
                    "Solutions of linear equations.", "Equations of lines parallel to axes.", R.drawable.ic_target,
                    "Equation of X-axis and Y-axis.", "Finding intercepts.", R.drawable.ic_sparkle,
                    "Finding solutions for equations.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Linear Equation: ax + by + c = 0 where a, b, c are real numbers and a, b ≠ 0.",
                        "A linear equation in two variables has infinitely many solutions.",
                        "The graph of every linear equation in two variables is a straight line.",
                        "Equation of X-axis: y = 0; Equation of Y-axis: x = 0.",
                        "Graph of x = a: Line parallel to Y-axis.",
                        "Graph of y = a: Line parallel to X-axis.",
                        "Graph of y = mx: Line passing through the origin.",
                        "Intercept Form: x/a + y/b = 1 (where a and b are intercepts).",
                        "Every point on the line satisfies the equation of the line.",
                        "Any point (h, k) satisfies ax + by + c = 0 if ah + bk + c = 0.",
                        "Visualize the problem using a rough diagram or graph.",
                        "Simplify all fractions and expressions to their lowest terms."
                    ))
                "Introduction to Euclid's Geometry" -> createFourPages("9", "Mathematics", 
                    "Grade 9 Mathematics - Introduction to Euclid's Geometry", "Introduction to Euclid's Geometry",
                    "Axioms and Postulates of Euclid.", "Concept: Equivalent versions of Euclid's fifth postulate.", R.drawable.ic_book_icon,
                    "History and basic definitions.", "Postulates vs Axioms.", R.drawable.ic_target,
                    "Points, lines, and planes.", "Logical reasoning in geometry.", R.drawable.ic_sparkle,
                    "Basic definitions of point, line, and plane.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Axioms: Basic assumptions not specific to geometry.",
                        "Postulates: Basic assumptions specific to geometry.",
                        "Axiom 1: Things equal to the same thing are equal to one another.",
                        "Axiom 2: If equals are added to equals, the wholes are equal.",
                        "Postulate 1: A straight line may be drawn from any point to any other point.",
                        "Postulate 2: A terminated line can be produced indefinitely.",
                        "Postulate 3: A circle can be drawn with any center and any radius.",
                        "Postulate 4: All right angles are equal to one another.",
                        "Postulate 5: The parallel postulate regarding lines and a transversal.",
                        "Equivalent Postulate: For every line l and point P not on l, there is a unique line through P parallel to l.",
                        "Geometry means 'Earth measurement'.",
                        "Check if your answer makes sense in the context of the problem."
                    ))
                "Lines and Angles" -> createFourPages("9", "Mathematics", 
                    "Grade 9 Mathematics - Lines and Angles", "Lines and Angles",
                    "Basic terms and definitions.", "Concept: Pairs of angles and parallel lines.", R.drawable.ic_book_icon,
                    "Transversal and parallel lines.", "Angle sum property of triangles.", R.drawable.ic_target,
                    "Exterior angle theorem.", "Vertically opposite angles.", R.drawable.ic_sparkle,
                    "Exterior angle property.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Point, Line, and Plane: Basic undefined terms of geometry.",
                        "Collinear Points: Three or more points lying on the same line.",
                        "Linear Pair Axiom: If a ray stands on a line, then the sum of two adjacent angles is 180°.",
                        "Vertically Opposite Angles: If two lines intersect, these angles are equal.",
                        "Transversal: A line that intersects two or more lines at distinct points.",
                        "Parallel Lines & Transversal: Corresponding, Alternate Interior, and Co-interior angle properties.",
                        "Angle Sum Property: The sum of the angles of a triangle is 180°.",
                        "Exterior Angle Property: If a side of a triangle is produced, the exterior angle so formed is equal to the sum of the two interior opposite angles.",
                        "Acute (0<θ<90), Right (θ=90), Obtuse (90<θ<180), Straight (θ=180), Reflex (180<θ<360).",
                        "Complementary Angles (Sum=90), Supplementary Angles (Sum=180).",
                        "Double check calculations for any sign errors.",
                        "Visualize the problem using a rough diagram or graph."
                    ))
                "Triangles" -> createFourPages("9", "Mathematics", 
                    "Grade 9 Mathematics - Triangles", "Triangles",
                    "Congruence of triangles.", "Concept: Criteria for congruence (SAS, ASA).", R.drawable.ic_book_icon,
                    "SSS, AAS, and RHS criteria.", "Properties of Isosceles triangles.", R.drawable.ic_target,
                    "Inequalities in a triangle.", "Side-angle relationship.", R.drawable.ic_sparkle,
                    "Inequalities in a triangle.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Congruent Triangles: Two triangles are congruent if they are copies of each other.",
                        "SAS Congruence: Side-Angle-Side relationship.",
                        "ASA Congruence: Angle-Side-Angle relationship.",
                        "AAS Congruence: Angle-Angle-Side relationship.",
                        "SSS Congruence: Side-Side-Side relationship.",
                        "RHS Congruence: Right angle-Hypotenuse-Side relationship (for right triangles).",
                        "Isosceles Property: Angles opposite to equal sides of a triangle are equal.",
                        "Triangle Inequality: The sum of any two sides of a triangle is greater than the third side.",
                        "Angle-Side Relation: In any triangle, the side opposite to the larger angle is longer.",
                        "CPCT: Corresponding Parts of Congruent Triangles are equal.",
                        "Visualize the problem using a rough diagram or graph.",
                        "Check if your answer makes sense in the context of the problem."
                    ))
                "Quadrilaterals" -> createFourPages("9", "Mathematics", 
                    "Grade 9 Mathematics - Quadrilaterals", "Quadrilaterals",
                    "Angle sum property of a quadrilateral.", "Concept: Types and properties of parallelograms.", R.drawable.ic_book_icon,
                    "Mid-point theorem and its converse.", "Theorems on parallelograms.", R.drawable.ic_target,
                    "Condition for a parallelogram.", "Relationship between diagonals.", R.drawable.ic_sparkle,
                    "Sufficient conditions for a quadrilateral to be a parallelogram.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Angle Sum Property: The sum of the four angles of a quadrilateral is 360°.",
                        "Parallelogram: A quadrilateral in which both pairs of opposite sides are parallel.",
                        "Theorem: A diagonal of a parallelogram divides it into two congruent triangles.",
                        "Theorem: In a parallelogram, opposite sides are equal and opposite angles are equal.",
                        "Theorem: The diagonals of a parallelogram bisect each other.",
                        "Rhombus: A parallelogram where all sides are equal; diagonals bisect at 90°.",
                        "Rectangle: A parallelogram where one (and thus all) angle is 90°; diagonals are equal.",
                        "Square: A parallelogram with all sides equal and all angles 90°.",
                        "Mid-point Theorem: The line segment joining the mid-points of two sides of a triangle is parallel to the third side and half of it.",
                        "Converse of Mid-point Theorem: A line through the mid-point of one side of a triangle parallel to another side bisects the third side.",
                        "Double check calculations for any sign errors.",
                        "Visualize the problem using a rough diagram or graph."
                    ))
                "Circles" -> createFourPages("9", "Mathematics", 
                    "Grade 9 Mathematics - Circles", "Circles",
                    "Circles and related terms.", "Concept: Angle subtended by an arc of a circle.", R.drawable.ic_book_icon,
                    "Cyclic quadrilaterals properties.", "Perpendicular from center to chord.", R.drawable.ic_target,
                    "Chords and their distance from center.", "Congruent arcs and chords.", R.drawable.ic_sparkle,
                    "Properties of chords and their distances from center.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Circle: Collection of all points in a plane which are at a fixed distance (radius) from a fixed point (center).",
                        "Chord Theorem: Equal chords subtend equal angles at the center.",
                        "Perpendicular Theorem: The perpendicular from the center of a circle to a chord bisects the chord.",
                        "Distance Theorem: Equal chords of a circle are equidistant from the center.",
                        "Angle Theorem: The angle subtended by an arc at the center is double the angle subtended by it at any point on the remaining part of the circle.",
                        "Segment Theorem: Angles in the same segment of a circle are equal.",
                        "Semicircle Property: Angle in a semicircle is a right angle.",
                        "Cyclic Quadrilateral: A quadrilateral where all four vertices lie on a circle.",
                        "Cyclic Quad Property: The sum of either pair of opposite angles of a cyclic quadrilateral is 180°.",
                        "Congruent Circles: Circles with the same radius.",
                        "Double check calculations for any sign errors.",
                        "Visualize the problem using a rough diagram or graph."
                    ))
                "Heron's Formula" -> createFourPages("9", "Mathematics", 
                    "Grade 9 Mathematics - Heron's Formula", "Heron's Formula",
                    "Area of a triangle - by Heron's formula.", "Concept: Application of Heron's formula in finding area of quadrilaterals.", R.drawable.ic_book_icon,
                    "Calculating semi-perimeter.", "Area of equilateral and isosceles.", R.drawable.ic_target,
                    "Finding area using three sides.", "Area of quadrilaterals by splitting.", R.drawable.ic_sparkle,
                    "Useful when height of triangle is unknown.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Heron's Formula: Area = √[s(s-a)(s-b)(s-c)] where a, b, c are sides.",
                        "Semi-perimeter (s): s = (a + b + c) / 2.",
                        "Area of Equilateral Triangle: (√3/4) × a².",
                        "Area of Isosceles Triangle: (b/4) × √(4a² - b²) where b is base and a is equal side.",
                        "Area of Right-angled Triangle: ½ × base × height.",
                        "Triangle Height (h): h = (2 × Area) / base.",
                        "Area of Quadrilateral: Can be found by dividing it into two triangles and applying Heron's formula to both.",
                        "Perimeter: Total length of the boundary of a closed figure.",
                        "Unit of Area: Expressed in square units (e.g., cm², m²).",
                        "Pythagorean Theorem: a² + b² = c² (often needed to find a missing side).",
                        "Double check calculations for any sign errors.",
                        "Check if your answer makes sense in the context of the problem."
                    ))
                "Surface Areas and Volumes" -> createFourPages("9", "Mathematics", 
                    "Grade 9 Mathematics - Surface Areas and Volumes", "Surface Areas and Volumes",
                    "Surface area of cone and sphere.", "Concept: Volume of cone and sphere.", R.drawable.ic_book_icon,
                    "Total vs Curved surface area.", "Real world applications.", R.drawable.ic_target,
                    "Surface area of a hemisphere.", "Volume of a hemisphere.", R.drawable.ic_sparkle,
                    "Real world applications for storage tanks and balls.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Right Circular Cone: CSA = πrl; TSA = πr(l + r).",
                        "Volume of Cone: V = (1/3)πr²h.",
                        "Slant Height of Cone: l = √(r² + h²).",
                        "Sphere: Surface Area = 4πr²; Volume = (4/3)πr³.",
                        "Hemisphere: CSA = 2πr²; TSA = 3πr²; Volume = (2/3)πr³.",
                        "Cylinder (Recall): CSA = 2πrh; TSA = 2πr(h+r); Volume = πr²h.",
                        "Cube: TSA = 6a²; Volume = a³.",
                        "Cuboid: TSA = 2(lb + bh + hl); Volume = lbh.",
                        "Capacity: The volume of the substance that a container can hold.",
                        "Unit Conversion: 1 m³ = 1000 liters; 1 liter = 1000 cm³.",
                        "Double check calculations for any sign errors.",
                        "Always write the final answer with appropriate units."
                    ))
                "Statistics" -> createFourPages("9", "Mathematics", 
                    "Grade 9 Mathematics - Statistics", "Statistics",
                    "Graphical representation of data: Histograms.", "Concept: Frequency polygons.", R.drawable.ic_book_icon,
                    "Bar graphs and histograms.", "Measures of central tendency.", R.drawable.ic_target,
                    "Mean, Median, and Mode.", "Data interpretation skills.", R.drawable.ic_sparkle,
                    "Measures of central tendency (Mean, Median, Mode).", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Data: Facts or figures collected with a definite purpose.",
                        "Mean: The average of all observations. Mean = (Sum of observations) / (Total number).",
                        "Mean (Grouped): x̄ = Σfᵢxᵢ / Σfᵢ.",
                        "Median: Middle value of data when arranged in ascending/descending order.",
                        "Median (n is odd): ((n+1)/2)th observation.",
                        "Median (n is even): Average of (n/2)th and ((n/2)+1)th observations.",
                        "Mode: The observation which occurs most frequently in the data.",
                        "Range: The difference between the maximum and minimum values of data.",
                        "Class Mark: (Upper limit + Lower limit) / 2.",
                        "Frequency Polygon: A visual way to represent frequency distributions.",
                        "Visualize the problem using a rough diagram or graph.",
                        "Check if your answer makes sense in the context of the problem."
                    ))
                "Probability" -> createFourPages("9", "Mathematics", 
                    "Grade 9 Mathematics - Probability", "Probability",
                    "Chance of an event happening.", "Concept: Favourable outcomes vs total outcomes.", R.drawable.ic_book_icon,
                    "Empirical probability experiments.", "Theoretical vs Experimental.", R.drawable.ic_target,
                    "Sum of all probabilities.", "Compound events basics.", R.drawable.ic_sparkle,
                    "Sum of all probabilities is 1.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Probability P(E): Number of favorable outcomes / Total number of trials.",
                        "Range of Probability: 0 ≤ P(E) ≤ 1.",
                        "Sure Event: Probability is 1; Impossible Event: Probability is 0.",
                        "Sum of Probabilities: The sum of probabilities of all elementary events is 1.",
                        "Elementary Event: An event having only one outcome of the experiment.",
                        "Complimentary Event: P(E) + P(not E) = 1.",
                        "Experimental Probability: Based on actual experiments/trials conducted.",
                        "Theoretical Probability: Predicted based on logical outcomes (e.g., coin toss).",
                        "Flipping 2 Coins: Total outcomes are 4 {HH, HT, TH, TT}.",
                        "Rolling a Die: Total outcomes are 6 {1, 2, 3, 4, 5, 6}.",
                        "Double check calculations for any sign errors.",
                        "Check if your answer makes sense in the context of the problem."
                    ))
                else -> getFallbackPages(grade, "Math", chapter)
            }
            "10" -> when (chapter) {
                "Real Numbers" -> createFourPages("10", "Mathematics", "Grade 10 Mathematics - Real Numbers", "Real Numbers", "Fundamental Theorem of Arithmetic.", "Concept: HCF and LCM relationships.", R.drawable.ic_book_icon, "Proof of irrationality.", "Decimal expansions of rationals.", R.drawable.ic_target, "Euclid's division lemma basics.", "Prime factorization method.", R.drawable.ic_sparkle, "Summary of real numbers.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Euclid's Division Lemma: a = bq + r, 0 ≤ r < b",
                        "Fundamental Theorem of Arithmetic: Every composite number can be expressed as a product of primes uniquely.",
                        "HCF(a, b) × LCM(a, b) = a × b",
                        "Rational Numbers: p/q form where q ≠ 0, p,q are integers.",
                        "Irrational Numbers: Cannot be expressed as p/q (e.g., √2, √3, π).",
                        "A rational number p/q has a terminating decimal expansion if q is of the form 2ⁿ5ᵐ.",
                        "Let p be a prime number. If p divides a², then p divides a, where a is a positive integer.",
                        "HCF is the product of the smallest power of each common prime factor.",
                        "LCM is the product of the greatest power of each prime factor involved.",
                        "Revisit irrationality proofs by contradiction (e.g., assume √5 is rational).",
                        "Double check calculations for any sign errors.",
                        "Always write the final answer with appropriate units.",
                        "Visualize the problem using a rough diagram or graph.",
                        "Simplify all fractions and expressions to their lowest terms."
                    ))
                "Polynomials" -> createFourPages("10", "Mathematics", "Grade 10 Mathematics - Polynomials", "Polynomials", "Geometric meaning of zeros.", "Concept: Relationship between coeffs.", R.drawable.ic_book_icon, "Division algorithm for polynomials.", "Zero counting from graphs.", R.drawable.ic_target, "Building quads from roots.", "Higher degree basics.", R.drawable.ic_sparkle, "Summary of polynomial algebra.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Linear Polynomial: ax + b has exactly one zero x = -b/a.",
                        "Quadratic Polynomial: ax² + bx + c (a ≠ 0).",
                        "Relationship (Quadratic): Sum of zeros (α + β) = -b/a.",
                        "Relationship (Quadratic): Product of zeros (αβ) = c/a.",
                        "Cubic Polynomial: ax³ + bx² + cx + d.",
                        "Relationship (Cubic): α + β + γ = -b/a, αβ + βγ + γα = c/a, αβγ = -d/a.",
                        "Division Algorithm: p(x) = g(x)q(x) + r(x), where deg r(x) < deg g(x).",
                        "The x-coordinates of the points where the graph of y = p(x) intersects the x-axis are the zeros of p(x).",
                        "Quadratic Equation from zeros: k[x² - (α+β)x + αβ].",
                        "A polynomial of degree n can have at most n zeros.",
                        "Double check calculations for any sign errors.",
                        "Always write the final answer with appropriate units.",
                        "Simplify all fractions and expressions to their lowest terms."
                    ))
                "Pair of Linear Equations in Two Variables" -> createFourPages("10", "Mathematics", "Grade 10 Mathematics - Linear Pairs", "Linear Pairs", "Graphical and algebraic solutions.", "Concept: Substitution and elimination.", R.drawable.ic_book_icon, "Cross-multiplication method.", "Consistency patterns.", R.drawable.ic_target, "Word problem modeling.", "Intersection of lines.", R.drawable.ic_sparkle, "Summary of equation systems.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "General Form: a₁x + b₁y + c₁ = 0 and a₂x + b₂y + c₂ = 0.",
                        "Unique Solution (Intersecting): a₁/a₂ ≠ b₁/b₂.",
                        "Infinite Solutions (Coincident): a₁/a₂ = b₁/b₂ = c₁/c₂.",
                        "No Solution (Parallel): a₁/a₂ = b₁/b₂ ≠ c₁/c₂.",
                        "Substitution Method: Express one variable in terms of the other and substitute.",
                        "Elimination Method: Multiply equations to make coefficients equal and add/subtract.",
                        "Cross-multiplication: x/(b₁c₂ - b₂c₁) = y/(c₁a₂ - c₂a₁) = 1/(a₁b₂ - a₂b₁).",
                        "Equations Reducible to Linear Form: Substitute 1/x = u and 1/y = v.",
                        "The graph of a linear equation in two variables is always a straight line.",
                        "Double check calculations for any sign errors.",
                        "Always write the final answer with appropriate units.",
                        "Visualize the problem using a rough diagram or graph."
                    ))
                "Quadratic Equations" -> createFourPages("10", "Mathematics", "Grade 10 Mathematics - Quadratic Eq", "Quadratic Eq", "Standard form ax² + bx + c = 0.", "Concept: Nature of roots (Discriminant).", R.drawable.ic_book_icon, "Quadratic formula usage.", "Factorization solving.", R.drawable.ic_target, "Completing the square basics.", "Projectile motion modeling.", R.drawable.ic_sparkle, "Summary of quadratic math.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Standard Form: ax² + bx + c = 0 (a ≠ 0).",
                        "Quadratic Formula: x = [-b ± √(b² - 4ac)] / 2a.",
                        "Discriminant (D): b² - 4ac.",
                        "Nature of Roots: If D > 0, roots are real and distinct.",
                        "Nature of Roots: If D = 0, roots are real and equal.",
                        "Nature of Roots: If D < 0, roots are not real (imaginary).",
                        "Solving by Factorisation: Split the middle term to find factors.",
                        "Solving by Completing the Square: Transforming to (x+k)² = d.",
                        "Relationship: Sum of roots = -b/a, Product of roots = c/a.",
                        "Applications: Area problems, Speed-distance problems, Projectile motion.",
                        "Double check calculations for any sign errors.",
                        "Always write the final answer with appropriate units.",
                        "Visualize the problem using a rough diagram or graph."
                    ))
                "Arithmetic Progressions" -> createFourPages("10", "Mathematics", "Grade 10 Mathematics - AP", "AP", "Sequences with common differences.", "Concept: n-th term formula.", R.drawable.ic_book_icon, "Sum of first n terms.", "Pattern recognition in series.", R.drawable.ic_target, "General term notation.", "Finance and physics apps.", R.drawable.ic_sparkle, "Summary of arithmetic series.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Arithmetic Progression (AP): a, a+d, a+2d, a+3d, ...",
                        "n-th Term (General Term): aₙ = a + (n - 1)d.",
                        "Common Difference (d): aₙ - aₙ₋₁.",
                        "Sum of first n terms: Sₙ = (n/2)[2a + (n - 1)d].",
                        "Sum of first n terms (with last term l): Sₙ = (n/2)(a + l).",
                        "Arithmetic Mean: If a, b, c are in AP, then b = (a + c) / 2.",
                        "The sum of first n positive integers: Sₙ = n(n + 1) / 2.",
                        "Applications: Installment payments, ladder steps, rows of seats.",
                        "Double check calculations for any sign errors.",
                        "Always write the final answer with appropriate units.",
                        "Visualize the problem using a rough diagram or graph."
                    ))
                "Triangles" -> createFourPages("10", "Mathematics", "Grade 10 Mathematics - Similarity", "Similarity", "Similar figures and BPT theorem.", "Concept: Ratio of areas theorem.", R.drawable.ic_book_icon, "Pythagoras theorem proof.", "Criteria for similarity (AAA, SSS).", R.drawable.ic_target, "Internal bisector theorem.", "Scale factors in maps.", R.drawable.ic_sparkle, "Summary of triangle similarity.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Similar Figures: Same shape but not necessarily same size.",
                        "Thales Theorem (BPT): If a line is parallel to one side of a triangle, it divides the other two sides proportionally.",
                        "Converse of BPT: If a line divides two sides proportionally, it is parallel to the third side.",
                        "AAA Similarity: If corresponding angles are equal, triangles are similar.",
                        "SSS Similarity: If corresponding sides are proportional, triangles are similar.",
                        "SAS Similarity: One angle equal and sides including it proportional.",
                        "Ratio of Areas: Area(ΔABC)/Area(ΔPQR) = (AB/PQ)² = (BC/QR)² = (AC/PR)².",
                        "Pythagoras Theorem: In a right triangle, a² + b² = c².",
                        "Converse of Pythagoras: If a² + b² = c², the angle opposite to c is 90°.",
                        "Double check calculations for any sign errors.",
                        "Always write the final answer with appropriate units.",
                        "Visualize the problem using a rough diagram or graph."
                    ))
                "Coordinate Geometry" -> createFourPages("10", "Mathematics", "Grade 10 Mathematics - Coordinate Geo", "Coordinate Geo", "Section formula and area of a triangle.", "Concept: Ratio division (m:n).", R.drawable.ic_book_icon, "Midpoint and centroid math.", "Distance formula review.", R.drawable.ic_target, "Collinearity of points.", "Navigation and GPS math.", R.drawable.ic_sparkle, "Summary of coordinate tools.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Distance Formula: d = √[(x₂ - x₁)² + (y₂ - y₁)²].",
                        "Section Formula (Internal): x = (mx₂ + nx₁)/(m + n), y = (my₂ + ny₁)/(m + n).",
                        "Mid-point Formula: [(x₁ + x₂)/2, (y₁ + y₂)/2].",
                        "Centroid of a Triangle: [(x₁ + x₂ + x₃)/3, (y₁ + y₂ + y₃)/3].",
                        "Area of a Triangle: ½ |x₁(y₂ - y₃) + x₂(y₃ - y₁) + x₃(y₁ - y₂)|.",
                        "Collinear Points: Three points are collinear if the area of the triangle formed by them is zero.",
                        "Abscissa: The x-coordinate of a point.",
                        "Ordinate: The y-coordinate of a point.",
                        "Applications: Navigation, Computer Graphics, Geographic Information Systems (GIS).",
                        "Double check calculations for any sign errors.",
                        "Always write the final answer with appropriate units.",
                        "Visualize the problem using a rough diagram or graph."
                    ))
                "Introduction to Trigonometry" -> createFourPages("10", "Mathematics", "Grade 10 Mathematics - Trig Intro", "Trig Intro", "Sine, Cosine, and Tangent.", "Concept: Trig identities (sin²θ + cos²θ).", R.drawable.ic_book_icon, "Trig ratios of specific angles.", "Complementary angle ratios.", R.drawable.ic_target, "Right triangle relationships.", "Unit circle basics.", R.drawable.ic_sparkle, "Summary of trigonometry.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Trigonometric Ratios: sinθ = P/H, cosθ = B/H, tanθ = P/B.",
                        "Reciprocal Ratios: cosecθ = 1/sinθ, secθ = 1/cosθ, cotθ = 1/tanθ.",
                        "Trigonometric Identities: sin²θ + cos²θ = 1.",
                        "Trigonometric Identities: 1 + tan²θ = sec²θ.",
                        "Trigonometric Identities: 1 + cot²θ = cosec²θ.",
                        "Specific Angles: sin30° = 1/2, cos30° = √3/2, tan30° = 1/√3.",
                        "Specific Angles: sin45° = 1/√2, cos45° = 1/√2, tan45° = 1.",
                        "Specific Angles: sin60° = √3/2, cos60° = 1/2, tan60° = √3.",
                        "Complementary Angles: sin(90°-θ) = cosθ, tan(90°-θ) = cotθ, sec(90°-θ) = cosecθ.",
                        "Double check calculations for any sign errors.",
                        "Visualize the problem using a rough diagram or graph."
                    ))
                "Some Applications of Trigonometry" -> createFourPages("10", "Mathematics", "Grade 10 Mathematics - Trig Apps", "Trig Apps", "Heights and Distances.", "Concept: Angle of elevation and depression.", R.drawable.ic_book_icon, "Using tanθ for height.", "Two-triangle problems.", R.drawable.ic_target, "Shadow and tower problems.", "Surveying and sextant use.", R.drawable.ic_sparkle, "Summary of trig applications.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Line of Sight: The line drawn from the eye of an observer to the point in the object viewed.",
                        "Angle of Elevation: Angle formed by the line of sight with the horizontal when object is above horizontal level.",
                        "Angle of Depression: Angle formed by the line of sight with the horizontal when object is below horizontal level.",
                        "Finding Height: height = distance × tan(elevation angle).",
                        "Finding Distance: distance = height / tan(elevation angle).",
                        "Alternate Angles: Angle of depression from top = angle of elevation from bottom.",
                        "For complex problems, split the figure into two right-angled triangles.",
                        "Common values used: √3 ≈ 1.732, √2 ≈ 1.414.",
                        "The height of the observer must be considered if specified in the problem.",
                        "Always draw a clear diagram before starting calculations.",
                        "Double check calculations for any sign errors.",
                        "Always write the final answer with appropriate units."
                    ))
                "Circles" -> createFourPages("10", "Mathematics", "Grade 10 Mathematics - Circles", "Circles", "Tangent to a circle.", "Concept: Segment properties.", R.drawable.ic_book_icon, "Length of tangents from point.", "Number of tangents to a circle.", R.drawable.ic_target, "Angle between tangents.", "Proof of radii-tangent perp.", R.drawable.ic_sparkle, "Summary of circle properties.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Tangent: A line that touches the circle at exactly one point.",
                        "Theorem 1: The tangent at any point of a circle is perpendicular to the radius through the point of contact.",
                        "Theorem 2: The lengths of tangents drawn from an external point to a circle are equal.",
                        "Secant: A line that intersects a circle in two points.",
                        "Point of Contact: The common point of the tangent and the circle.",
                        "Number of Tangents: 0 from inside, 1 at a point on circle, 2 from an external point.",
                        "The center of the circle lies on the angle bisector of the angle between two tangents from an external point.",
                        "Double check calculations for any sign errors.",
                        "Always write the final answer with appropriate units.",
                        "Visualize the problem using a rough diagram or graph."
                    ))
                "Areas Related to Circles" -> createFourPages("10", "Mathematics", "Grade 10 Mathematics - Circle Areas", "Circle Areas", "Perimeter and area of circles.", "Concept: Area of sector and segment.", R.drawable.ic_book_icon, "Combinations of plane figures.", "Arc length formulas.", R.drawable.ic_target, "Designing with circles.", "Inscribed and circumscribed.", R.drawable.ic_sparkle, "Summary of circular areas.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Circumference of a Circle: 2πr.",
                        "Area of a Circle: πr².",
                        "Length of an Arc of a sector with angle θ: (θ/360) × 2πr.",
                        "Area of a Sector of a circle with angle θ: (θ/360) × πr².",
                        "Area of a Segment of a circle: Area of the corresponding sector - Area of the corresponding triangle.",
                        "Perimeter of a Semicircle: πr + 2r.",
                        "Area of a Semicircle: ½πr².",
                        "Area of a Quadrant: ¼πr².",
                        "Applications: Circular tracks, Clock hands, Design patterns.",
                        "Double check calculations for any sign errors.",
                        "Always write the final answer with appropriate units.",
                        "Visualize the problem using a rough diagram or graph."
                    ))
                "Surface Areas and Volumes" -> createFourPages("10", "Mathematics", "Grade 10 Mathematics - Mensuration", "Mensuration", "Frustum of a cone.", "Concept: Combination of solids.", R.drawable.ic_book_icon, "Volume and surface area review.", "Conversion of one solid to another.", R.drawable.ic_target, "Internal/External capacity.", "Industrial manufacturing math.", R.drawable.ic_sparkle, "Summary of solid geometry.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Surface Area of a Combination of Solids: Sum of TSAs/CSAs of individual parts (exclude common faces).",
                        "Volume of a Combination of Solids: Sum of volumes of individual parts.",
                        "Conversion of Solids: Total volume remains constant when one solid is reshaped into another.",
                        "Frustum of a Cone (Volume): V = (1/3)πh(r₁² + r₂² + r₁r₂).",
                        "Frustum of a Cone (CSA): πl(r₁ + r₂), where l = √[h² + (r₁ - r₂)²].",
                        "Frustum of a Cone (TSA): πl(r₁ + r₂) + πr₁² + πr₂².",
                        "Standard Solids Recap: Cube (a³), Cuboid (lbh), Cylinder (πr²h), Cone (1/3πr²h), Sphere (4/3πr³).",
                        "Applications: Containers, Building structures, Industrial moulds.",
                        "Double check calculations for any sign errors.",
                        "Always write the final answer with appropriate units.",
                        "Visualize the problem using a rough diagram or graph."
                    ))
                "Statistics" -> createFourPages("10", "Mathematics", "Grade 10 Mathematics - Statistics", "Statistics", "Mean, Median, and Mode of grouped data.", "Concept: Ogive (cumulative freq).", R.drawable.ic_book_icon, "Empirical relationship.", "Assumed mean method.", R.drawable.ic_target, "Data smoothing techniques.", "Population and trend analysis.", R.drawable.ic_sparkle, "Summary of stats analysis.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Mean (Grouped Data): Σfᵢxᵢ / Σfᵢ.",
                        "Assumed Mean Method: a + (Σfᵢdᵢ / Σfᵢ), where dᵢ = xᵢ - a.",
                        "Step-deviation Method: a + [ (Σfᵢuᵢ / Σfᵢ) × h ], uᵢ = (xᵢ - a)/h.",
                        "Mode (Grouped Data): l + [ (f₁ - f₀) / (2f₁ - f₀ - f₂) ] × h.",
                        "Median (Grouped Data): l + [ (n/2 - cf) / f ] × h.",
                        "Empirical Relationship: 3 Median = Mode + 2 Mean.",
                        "Cumulative Frequency: Less than type and More than type ogives.",
                        "The x-coordinate of the intersection of the two ogives gives the Median.",
                        "Double check calculations for any sign errors.",
                        "Always write the final answer with appropriate units.",
                        "Visualize the problem using a rough diagram or graph."
                    ))
                "Probability" -> createFourPages("10", "Mathematics", "Grade 10 Mathematics - Probability", "Probability", "Theoretical probability of events.", "Concept: Sure and impossible events.", R.drawable.ic_book_icon, "Elementary events and sums.", "Complementary event probability.", R.drawable.ic_target, "Deck of cards and dice math.", "Prediction in science/finance.", R.drawable.ic_sparkle, "Summary of probability rules.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Theoretic Probability: P(E) = (Number of outcomes favourable to E) / (Number of all possible outcomes).",
                        "Elementary Event: An event having only one outcome.",
                        "Sum of Probabilities: The sum of probabilities of all elementary events of an experiment is 1.",
                        "Complementary Event: P(E) + P(not E) = 1.",
                        "Impossible Event: An event with probability 0.",
                        "Sure Event: An event with probability 1.",
                        "Range of Probability: 0 ≤ P(E) ≤ 1.",
                        "Deck of Cards: 52 cards (26 Red, 26 Black; 4 suits: Spades, Hearts, Diamonds, Clubs).",
                        "Face Cards: Kings, Queens, Jacks (12 total).",
                        "Double check calculations for any sign errors.",
                        "Determine if the outcomes are equally likely.",
                        "Visualize the problem using a tree diagram or sample space table."
                    ))
                else -> getFallbackPages(grade, "Math", chapter)
            }
            else -> getFallbackPages(grade, "Math", chapter)
        }
    }

    private fun getSciencePages(grade: String, chapter: String): List<LessonContent> {
        return when (grade) {
            "8" -> when (chapter) {
                "Crop Production & Management" -> createFourPages("8", "Science", 
                    "Grade 8 Science - Crop Production & Management", "Crop Production & Management",
                    "Agricultural practices for growing crops.", "Concept: Kharif and Rabi crops.", R.drawable.ic_book_icon,
                    "Soil preparation and sowing methods.", "Manure vs Fertilizer differences.", R.drawable.ic_target,
                    "Irrigation, weeding, and harvesting.", "Storage and food security.", R.drawable.ic_sparkle,
                    "Ensures food security for the nation.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Kharif Crops: Sown in rainy season (June-Sept). E.g., Paddy, Maize, Soybean.",
                        "Rabi Crops: Sown in winter season (Oct-March). E.g., Wheat, Gram, Mustard.",
                        "Agricultural Steps: Preparation → Sowing → Manure/Fertilizer → Irrigation → Weeding → Harvesting → Storage.",
                        "Ploughing (Tilling): Loosening and turning the soil for better aeration.",
                        "Manure: Organic substance from decomposition of plant/animal waste; improves soil texture.",
                        "Fertilizer: Chemical substance rich in N, P, or K; provides specific nutrients.",
                        "Irrigation Methods: Traditional (Moat, Rahat) and Modern (Sprinkler, Drip).",
                        "Drip Irrigation: Best for water-scarce regions; water drops near roots.",
                        "Weeding: Removal of unwanted plants (weeds) that compete for resources.",
                        "Harvesting: Cutting mature crop plants; done manually or by Combine.",
                        "Storage: Grains stored in silos and granaries; protected from pests.",
                        "Green Revolution: Introduction of high-yielding variety seeds."
                    ))
                "Microorganisms" -> createFourPages("8", "Science", 
                    "Grade 8 Science - Microorganisms", "Microorganisms",
                    "Tiny organisms invisible to naked eye.", "Concept: Types: Bacteria, Fungi, Protozoa, Algae, Viruses.", R.drawable.ic_book_icon,
                    "Friendly microbes in food industry.", "Disease-causing microbes (Pathogens).", R.drawable.ic_target,
                    "Antibiotics and vaccination.", "Nitrogen fixation in soil.", R.drawable.ic_sparkle,
                    "They help in baking, brewing, and medicine (antibiotics).", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Microorganisms: Organisms that cannot be seen with the naked eye.",
                        "Types: Bacteria (Rod, Spherical, Spiral), Fungi, Protozoa, Algae.",
                        "Viruses: Not truly living; reproduce only inside host cells.",
                        "Fermentation: Conversion of sugar to alcohol by yeast (Discovered by Pasteur).",
                        "Lactobacillus: Bacterium that converts milk into curd.",
                        "Antibiotics: Medicines that kill or stop growth of bacteria (e.g., Penicillin).",
                        "Vaccine: Dead or weakened microbes that stimulate immunity (Edward Jenner).",
                        "Pathogens: Disease-causing microorganisms.",
                        "Carriers/Vectors: Organisms that carry pathogens (e.g., Housefly, Mosquito).",
                        "Pasteurization: Heating milk to 70°C for 15-30s then chilling quickly.",
                        "Nitrogen Fixation: Bacteria like Rhizobium fix atmospheric nitrogen in soil.",
                        "Preservation Methods: Chemical (Salt, Sugar, Oil), Deep freezing, Pasteurization."
                    ))
                "Synthetic Fibres & Plastics" -> createFourPages("8", "Science", 
                    "Grade 8 Science - Synthetic Fibres & Plastics", "Synthetic Fibres & Plastics",
                    "Types of synthetic fibres.", "Concept: Polymers and monomers.", R.drawable.ic_book_icon,
                    "Nylon, Polyester, Acrylic properties.", "Plastics: Thermoplastics vs Thermosetting.", R.drawable.ic_target,
                    "Environmental impact of plastics.", "5R principle for waste management.", R.drawable.ic_sparkle,
                    "Reduce, Reuse, Recycle, Recover, and Refuse (5R principle).", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Polymer: Large molecule made of many small repeating units (monomers).",
                        "Synthetic Fibres: Man-made fibres—Rayon, Nylon, Polyester, Acrylic.",
                        "Rayon: Made from wood pulp (cellulose); called artificial silk.",
                        "Nylon: First fully synthetic fibre; strong as steel wire.",
                        "Polyester: Fabric that doesn't wrinkle easily; PET used for bottles.",
                        "Acrylic: Resembles wool; used in sweaters and shawls.",
                        "Thermoplastics: Soften on heating; can be remoulded (e.g., Polythene, PVC).",
                        "Thermosetting Plastics: Cannot be softened by heating (e.g., Bakelite, Melamine).",
                        "Biodegradable: Materials that decompose naturally in environment.",
                        "Non-biodegradable: Materials that do not decompose (e.g., Plastics).",
                        "5R Principle: Reduce, Reuse, Recycle, Recover, Refuse.",
                        "Plastic is non-reactive, lightweight, durable but causes pollution."
                    ))
                "Metals & Non-Metals" -> createFourPages("8", "Science", 
                    "Grade 8 Science - Metals & Non-Metals", "Metals & Non-Metals",
                    "Physical properties of metals.", "Concept: Chemical properties and reactions.", R.drawable.ic_book_icon,
                    "Metal and Non-metal oxides.", "Displacement reactions.", R.drawable.ic_target,
                    "Uses of metals and non-metals.", "Reactivity series basics.", R.drawable.ic_sparkle,
                    "Used in machinery, jewelry, and oxygen for life.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Metals: Lustrous, malleable, ductile, sonorous, good conductors.",
                        "Malleability: Can be beaten into thin sheets (Gold is most malleable).",
                        "Ductility: Can be drawn into wires (Gold is most ductile).",
                        "Non-Metals: Not lustrous, not malleable, brittle, poor conductors.",
                        "Metal + Oxygen → Metal Oxide (Basic oxide).",
                        "Non-Metal + Oxygen → Non-Metal Oxide (Acidic oxide).",
                        "Metal + Water → Metal Hydroxide + Hydrogen.",
                        "Displacement: More reactive metal replaces less reactive from its salt solution.",
                        "Mercury: Only metal that is liquid at room temperature.",
                        "Diamond (Carbon): Hardest natural substance known; a non-metal.",
                        "Sodium and Potassium: So reactive they must be stored in kerosene.",
                        "Sonorous: Metals produce a ringing sound when struck."
                    ))
                "Coal & Petroleum" -> createFourPages("8", "Science", 
                    "Grade 8 Science - Coal & Petroleum", "Coal & Petroleum",
                    "Fossil fuels from dead organisms.", "Concept: Formation of coal and petroleum.", R.drawable.ic_book_icon,
                    "Products of coal: Coke, Coal tar, Coal gas.", "Petroleum refining products.", R.drawable.ic_target,
                    "Exhaustible vs Inexhaustible resources.", "Need for conservation.", R.drawable.ic_sparkle,
                    "We must use them wisely and shift to renewable energy.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Natural Resources: Exhaustible (Coal, Petroleum) and Inexhaustible (Sunlight, Air).",
                        "Fossil Fuels: Formed from remains of dead organisms over millions of years.",
                        "Carbonisation: Slow conversion of dead vegetation into coal (under high pressure).",
                        "Coal Products: Coke (pure carbon), Coal Tar (thick black liquid), Coal Gas (for fuel).",
                        "Petroleum (Black Gold): Formed from organisms under sea millions of years ago.",
                        "Refining: Separation of petroleum into fractions (LPG, Petrol, Diesel, Kerosene).",
                        "Natural Gas: Clean fuel; stored under high pressure as CNG.",
                        "CNG: Compressed Natural Gas; used as fuel for transport.",
                        "PCRA: Petroleum Conservation Research Association advises conservation.",
                        "Coal Gas: Used for lighting (first in London in 1810).",
                        "Petrochemicals: Used to make detergents, fibres, plastics.",
                        "Tip: Save fuel by driving smoothly and using public transport."
                    ))
                "Combustion & Flame" -> createFourPages("8", "Science",
                    "Grade 8 Science - Combustion & Flame", "Combustion & Flame",
                    "Chemical process of burning.", "Concept: Ignition temperature and flammability.", R.drawable.ic_book_icon,
                    "Types: Rapid, Spontaneous, Explosion.", "Zones of a candle flame.", R.drawable.ic_target,
                    "Fuel efficiency and calorific value.", "Fire control methods.", R.drawable.ic_sparkle,
                    "Fire fighting involves removing oxygen or heat.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Combustion: A chemical process in which a substance burns in oxygen giving heat.",
                        "Ignition Temperature: Minimum temperature at which a substance catches fire.",
                        "Inflammable Substances: Very low ignition temperature (e.g., LPG, Petrol, Alcohol).",
                        "Rapid Combustion: Burns rapidly producing heat and light (e.g., LPG).",
                        "Spontaneous Combustion: Catches fire without external heat (e.g., Phosphorus).",
                        "Explosion: A large amount of gas is liberated suddenly (e.g., Crackers).",
                        "Candle Flame Zones: Dark (innermost, unburnt wax), Luminous (middle, partial), Non-luminous (outermost, hottest).",
                        "Calorific Value: Amount of heat produced by burning 1 kg of fuel.",
                        "LPG Calorific Value: ~55,000 kJ/kg; Wood: ~17,000-22,000 kJ/kg.",
                        "Fire Extinguisher: Works by cutting off air supply or lowering temperature.",
                        "Global Warming: Increased CO₂ from combustion traps heat in atmosphere.",
                        "Ideal Fuel: High calorific value, low smoke, easily available, cheap."
                    ))
                "Conservation of Plants & Animals" -> createFourPages("8", "Science",
                    "Grade 8 Science - Conservation of Plants & Animals", "Conservation of Plants & Animals",
                    "Deforestation and its consequences.", "Concept: Protected areas: Reserves and Parks.", R.drawable.ic_book_icon,
                    "Biodiversity and its importance.", "Endemic and Endangered species.", R.drawable.ic_target,
                    "Red Data Book and wildlife protection.", "Reforestation and recycling paper.", R.drawable.ic_sparkle,
                    "Project Tiger and Red Data Book track endangered species.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Deforestation: Clearing of forests for land use (Agriculture, Industry, Housing).",
                        "Consequences: Droughts, Floods, Global Warming, Soil Erosion, Loss of Biodiversity.",
                        "Desertification: Conversion of fertile land into barren desert.",
                        "Biodiversity: Variety of all living organisms in a given area.",
                        "Biosphere Reserve: Large protected area of habitat (Core, Buffer, Transition zones).",
                        "National Park: Area reserved for wildlife (e.g., Satpura National Park).",
                        "Wildlife Sanctuary: Area where animals are protected from hunting.",
                        "Endemic Species: Species found only in a particular area (e.g., Sal, Wild Mango).",
                        "Endangered Species: Species at risk of extinction.",
                        "Red Data Book: Book of record of all endangered plants and animals.",
                        "Migration: Movement of species from one habitat to another for survival.",
                        "Reforestation: Restocking of destroyed forests by planting new trees."
                    ))
                "Cell Structure & Functions" -> createFourPages("8", "Science",
                    "Grade 8 Science - Cell Structure & Functions", "Cell Structure & Functions",
                    "Cell: Basic unit of life.", "Concept: Discovery by Robert Hooke.", R.drawable.ic_book_icon,
                    "Parts: Membrane, Cytoplasm, Nucleus.", "Plant vs Animal cell differences.", R.drawable.ic_target,
                    "Prokaryotic vs Eukaryotic cells.", "Cell organelles and their functions.", R.drawable.ic_sparkle,
                    "Unicellular (amoeba) vs Multicellular (humans) organisms.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Cell: The basic structural and functional unit of life.",
                        "Discovery: Robert Hooke (1665) observed cells in a cork slice.",
                        "Unicellular: Organisms made of a single cell (e.g., Amoeba, Paramecium).",
                        "Multicellular: Organisms made of many cells (e.g., Humans, Plants).",
                        "Cell Membrane: Thin outer boundary controlling movement of substances.",
                        "Cytoplasm: Jelly-like substance inside the cell where organelles float.",
                        "Nucleus: Controls cell activities; contains chromosomes with genes.",
                        "Chromosomes: Thread-like structures carrying genes (DNA).",
                        "Prokaryotic Cells: No well-defined nucleus (e.g., Bacteria).",
                        "Eukaryotic Cells: Have a well-defined nucleus with nuclear membrane.",
                        "Plant Cell: Has cell wall, chloroplasts, and large central vacuole.",
                        "Animal Cell: No cell wall; has centrosomes; smaller vacuoles."
                    ))
                "Reproduction in Animals" -> createFourPages("8", "Science",
                    "Grade 8 Science - Reproduction in Animals", "Reproduction in Animals",
                    "Sexual vs Asexual reproduction.", "Concept: Male and Female reproductive organs.", R.drawable.ic_book_icon,
                    "Fertilization: Internal and External.", "Development of embryo and foetus.", R.drawable.ic_target,
                    "Asexual modes: Budding and Binary fission.", "Metamorphosis in frogs.", R.drawable.ic_sparkle,
                    "Essential for the continuation of a species.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Reproduction: The process by which organisms produce their offspring.",
                        "Sexual Reproduction: Involves fusion of male gamete (sperm) and female gamete (ovum).",
                        "Fertilization: Fusion of sperm and ovum to form a zygote.",
                        "Internal Fertilization: Occurs inside the female body (Humans, Dogs, Hens).",
                        "External Fertilization: Occurs outside the body in water (Frogs, Fish).",
                        "Zygote: First cell formed after fusion; develops into an embryo.",
                        "Embryo: Stage after repeated cell division of zygote.",
                        "Foetus: Stage when all body parts are identifiable.",
                        "Oviparous: Animals that lay eggs (e.g., Birds, Reptiles).",
                        "Viviparous: Animals that give birth to young ones (e.g., Humans, Dogs).",
                        "Budding: Asexual reproduction where a bud grows into an organism (Hydra).",
                        "Binary Fission: Parent cell divides into two identical daughter cells (Amoeba)."
                    ))
                "Reaching the Age of Adolescence" -> createFourPages("8", "Science",
                    "Grade 8 Science - Reaching the Age of Adolescence", "Reaching the Age of Adolescence",
                    "Adolescence and puberty changes.", "Concept: Hormones and endocrine glands.", R.drawable.ic_book_icon,
                    "Secondary sexual characters.", "Role of hormones in development.", R.drawable.ic_target,
                    "Reproductive health and nutrition.", "Determination of sex (XX/XY).", R.drawable.ic_sparkle,
                    "Nutritional needs and personal hygiene become critical.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Adolescence: Period of life from ages 11 to 18-19 years.",
                        "Puberty: Onset of adolescence; body becomes capable of reproduction.",
                        "Increase in Height: Long bones grow rapidly during adolescence.",
                        "Change in Body Shape: Boys develop broader shoulders; Girls develop wider hips.",
                        "Voice Changes: Boys develop deeper voice (Adam's Apple); Girls get higher pitch.",
                        "Hormones: Chemical substances secreted by endocrine (ductless) glands.",
                        "Testosterone: Male hormone produced by testes.",
                        "Estrogen: Female hormone produced by ovaries.",
                        "Pituitary Gland: Master gland that controls other glands.",
                        "Sex Determination: Humans—XX chromosomes = Female; XY chromosomes = Male.",
                        "Menarche: First menstrual flow in girls at puberty.",
                        "Balanced Diet: Essential during adolescence for proper growth."
                    ))
                "Force & Pressure" -> createFourPages("8", "Science",
                    "Grade 8 Science - Force & Pressure", "Force & Pressure",
                    "Force: A push or pull on an object.", "Concept: Contact and non-contact forces.", R.drawable.ic_book_icon,
                    "Pressure = Force / Area.", "Liquid and gas pressure.", R.drawable.ic_target,
                    "Atmospheric pressure on us.", "Applications of pressure.", R.drawable.ic_sparkle,
                    "Atmospheric pressure is the weight of air above us.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Force: A push or pull that changes or tends to change state of motion.",
                        "Contact Force: Applied when objects touch (Muscular, Friction).",
                        "Non-Contact Force: Acts from a distance (Gravitational, Magnetic, Electrostatic).",
                        "Pressure: Force acting per unit area. P = F/A.",
                        "SI Unit of Pressure: Pascal (Pa). 1 Pa = 1 N/m².",
                        "Atmospheric Pressure: Pressure exerted by air column above us.",
                        "Liquids Exert Pressure: Pressure increases with depth.",
                        "Gases Exert Pressure: Air inside a balloon pushes outward.",
                        "Sharp Edge: Less area = More pressure (Knife cuts easily).",
                        "Broader Base: More area = Less pressure (Wide tires, Heavy vehicles).",
                        "Net Force: Resultant of all forces acting on a body.",
                        "Gravity: Force with which earth attracts every object towards its center."
                    ))
                "Friction" -> createFourPages("8", "Science",
                    "Grade 8 Science - Friction", "Friction",
                    "Force opposing relative motion.", "Concept: Types: Static, Sliding, Rolling.", R.drawable.ic_book_icon,
                    "Factors affecting friction.", "Advantages and disadvantages.", R.drawable.ic_target,
                    "Increasing and reducing friction.", "Fluid friction (Drag).", R.drawable.ic_sparkle,
                    "Lubricants and ball bearings reduce friction.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Friction: Force that opposes relative motion between two surfaces in contact.",
                        "Static Friction: Acts on an object when it is not moving (Highest magnitude).",
                        "Sliding Friction: Acts on an object when it slides over a surface.",
                        "Rolling Friction: Acts on an object when it rolls (Smallest magnitude).",
                        "Order: Static Friction > Sliding Friction > Rolling Friction.",
                        "Factors: Nature of surfaces and weight (normal force) of the object.",
                        "Advantages: Helps us walk, write, grip objects, and stop vehicles.",
                        "Disadvantages: Causes wear and tear, produces heat, wastes energy.",
                        "Increasing Friction: Treaded tires, brake pads, sand on slippery roads.",
                        "Reducing Friction: Lubricants, ball bearings, polishing, streamlining.",
                        "Fluid Friction (Drag): Exerted by fluids (liquids and gases) on moving objects.",
                        "Streamlined Shapes: Pointed front reduces fluid friction (e.g., ships, airplanes)."
                    ))
                "Sound" -> createFourPages("8", "Science",
                    "Grade 8 Science - Sound",
                    "Sound",
                    "Sound is produced by vibrating objects.", "Concept: Sound needs a medium to travel.", R.drawable.ic_book_icon,
                    "Frequency, Amplitude, and Pitch.", "Musical instruments and noise.", R.drawable.ic_target,
                    "Audible range of hearing.", "Noise pollution and its effects.", R.drawable.ic_sparkle,
                    "Loudness depends on amplitude, pitch on frequency.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Sound: Produced by vibration of objects; travels as a wave.",
                        "Vibration: Rapid to-and-fro motion of an object.",
                        "Medium: Sound needs a medium (solid, liquid, or gas) to travel; cannot travel in vacuum.",
                        "Frequency: Number of vibrations per second. Unit: Hertz (Hz).",
                        "Amplitude: Maximum displacement of a vibrating object from its mean position.",
                        "Loudness: Depends on amplitude; Greater amplitude = Louder sound.",
                        "Pitch: Depends on frequency; Higher frequency = Higher pitch (Shriller).",
                        "Audible Range: Humans hear 20 Hz to 20,000 Hz.",
                        "Infrasonic: Below 20 Hz (Rhinoceros can hear). Ultrasonic: Above 20,000 Hz (Dogs, Bats).",
                        "Noise Pollution: Unpleasant sounds from vehicles, loudspeakers, construction.",
                        "Effects of Noise: Hearing loss, sleep disturbance, hypertension.",
                        "Voice Box (Larynx): Sound produced by vibration of vocal cords in humans."
                    ))
                "Chemical Effects of Electric Current" -> createFourPages("8", "Science",
                    "Grade 8 Science - Chemical Effects of Electric Current",
                    "Chemical Effects of Electric Current",
                    "Passage of current through liquids.", "Concept: Conductors and insulators in liquids.", R.drawable.ic_book_icon,
                    "Electroplating process and uses.", "LED and tester for conductivity.", R.drawable.ic_target,
                    "Chemical changes caused by electric current.", "Applications in industry.", R.drawable.ic_sparkle,
                    "Used to protect iron from rusting or make cheap jewelry look gold.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Conducting Liquids: Liquids that allow electric current to pass through (e.g., Salt water, Lemon juice).",
                        "Non-Conducting Liquids: Liquids that do not conduct (e.g., Distilled water, Oil).",
                        "Chemical Effect: Passage of current through a liquid causes chemical changes.",
                        "Observations: Gas bubbles, Metal deposits, Change in color of solution.",
                        "Electrode: Conductor through which electricity enters or leaves a liquid.",
                        "Electrolyte: A substance whose aqueous solution conducts electricity.",
                        "Electroplating: Coating a metal with another metal using electric current.",
                        "Chromium Plating: Done on car parts, taps, etc. for shiny, rust-proof surface.",
                        "Tin Plating: Used for food containers as tin is non-toxic.",
                        "Gold/Silver Plating: Makes jewelry look expensive at low cost.",
                        "LED: Light Emitting Diode; glows even with weak current (used as tester).",
                        "Pure water is a bad conductor; dissolving salt/acid makes it conduct."
                    ))
                "Some Natural Phenomena" -> createFourPages("8", "Science",
                    "Grade 8 Science - Some Natural Phenomena",
                    "Some Natural Phenomena",
                    "Lightning: Caused by electric discharge.", "Concept: Charging by rubbing.", R.drawable.ic_book_icon,
                    "Earthing and Lightning conductors.", "Earthquakes: Causes and effects.", R.drawable.ic_target,
                    "Richter scale and seismograph.", "Safety measures during disasters.", R.drawable.ic_sparkle,
                    "Earthquakes are sudden shaking of earth's crust—measured on Richter scale.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Static Charge: Electric charge generated by friction (rubbing).",
                        "Types of Charge: Positive and Negative; Like charges repel, Unlike attract.",
                        "Electroscope: Device to detect charge on an object.",
                        "Lightning: Electric discharge between clouds or between cloud and ground.",
                        "Lightning Conductor: Metal rod on buildings to safely transfer charge to earth.",
                        "Earthing: Connecting a charged body to the ground to discharge it safely.",
                        "Earthquake: Sudden shaking of the earth's crust due to disturbance deep inside.",
                        "Seismograph: Instrument that records seismic waves of an earthquake.",
                        "Richter Scale: Measures magnitude (power) of an earthquake.",
                        "Tectonic Plates: Huge slabs of earth's crust that move slowly.",
                        "Seismic Zone: Region prone to earthquakes.",
                        "Safety: During earthquake—drop under table, stay away from buildings."
                    ))
                "Light" -> createFourPages("8", "Science",
                    "Grade 8 Science - Light",
                    "Light",
                    "Reflection of light.", "Concept: Laws of reflection.", R.drawable.ic_book_icon,
                    "Regular and diffuse reflection.", "Multiple images in mirrors.", R.drawable.ic_target,
                    "Human eye structure.", "Visually impaired aids: Braille.", R.drawable.ic_sparkle,
                    "The human eye has a cornea, iris, pupil, lens, and retina. Care for your eyes!", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Reflection: Bouncing back of light when it strikes a surface.",
                        "Law 1: Angle of incidence (i) = Angle of reflection (r).",
                        "Law 2: Incident ray, reflected ray, and normal all lie in the same plane.",
                        "Regular Reflection: From smooth surfaces (mirror); gives clear image.",
                        "Diffuse Reflection: From rough surfaces; no clear image but makes objects visible.",
                        "Lateral Inversion: Left appears right and right appears left in a mirror image.",
                        "Kaleidoscope: Uses multiple reflections to create beautiful patterns.",
                        "Periscope: Uses two plane mirrors; used in submarines to see above water.",
                        "Human Eye: Light enters through Cornea → Pupil → Lens → focuses on Retina.",
                        "Iris: Controls size of pupil; regulates light entering the eye.",
                        "Persistence of Vision: Image stays on retina for 1/16th of a second.",
                        "Braille System: Reading/writing system for visually impaired; uses raised dots."
                    ))
                "Stars & the Solar System" -> createFourPages("8", "Science",
                    "Grade 8 Science - Stars & the Solar System",
                    "Stars & the Solar System",
                    "Moon phases and celestial objects.", "Concept: Stars, Constellations, and Planets.", R.drawable.ic_book_icon,
                    "The Solar System: Sun and 8 Planets.", "Asteroids, Comets, and Meteors.", R.drawable.ic_target,
                    "Artificial satellites.", "Space exploration milestones.", R.drawable.ic_sparkle,
                    "The Solar system: Sun and its 8 planets, asteroids, and comets.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Moon: Earth's natural satellite; takes ~27 days to revolve around Earth.",
                        "Moon Phases: New Moon, Crescent, Half, Gibbous, Full Moon cycle (~29.5 days).",
                        "Stars: Celestial bodies that emit their own light and heat.",
                        "Constellations: Recognizable patterns of stars (e.g., Ursa Major, Orion).",
                        "Pole Star: Appears stationary; lies above the North Pole.",
                        "Light Year: Distance light travels in one year (~9.46 × 10¹² km).",
                        "Planets (Inner): Mercury, Venus, Earth, Mars (Rocky/Terrestrial).",
                        "Planets (Outer): Jupiter, Saturn, Uranus, Neptune (Gas Giants).",
                        "Asteroids: Rocky bodies between Mars and Jupiter.",
                        "Comets: Icy bodies with glowing tail when near the Sun.",
                        "Meteors: Shooting stars; burn up in atmosphere. Meteorites: Reach Earth.",
                        "Artificial Satellites: Man-made objects orbiting Earth (e.g., INSAT, IRS)."
                    ))
                "Pollution of Air & Water" -> createFourPages("8", "Science",
                    "Grade 8 Science - Pollution of Air & Water",
                    "Pollution of Air & Water",
                    "Air pollution: Sources and effects.", "Concept: Greenhouse effect and global warming.", R.drawable.ic_book_icon,
                    "Water pollution: Causes and dangers.", "Purification: Filtration, Chlorination.", R.drawable.ic_target,
                    "Case study: Taj Mahal and acid rain.", "Steps to reduce pollution.", R.drawable.ic_sparkle,
                    "Purification methods and steps to protect our planet for the future.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Air Pollution: Contamination of air by harmful substances.",
                        "Air Pollutants: CO, CO₂, SO₂, NO₂, Particulate matter, Smoke.",
                        "Greenhouse Effect: Trapping of sun's heat by CO₂, Methane—causes Global Warming.",
                        "Acid Rain: Rain containing Nitric and Sulphuric acids; damages buildings like Taj Mahal.",
                        "Smog: Smoke + Fog; reduces visibility and causes breathing problems.",
                        "CFC (Chlorofluorocarbons): Damage the protective Ozone layer.",
                        "Water Pollution: Contamination of water bodies by harmful substances.",
                        "Water Pollutants: Sewage, Industrial waste, Pesticides, Fertilizer runoff.",
                        "Ganga Action Plan (GAP): Launched 1985 to reduce pollution of river Ganga.",
                        "Potable Water: Water fit for drinking; free from disease-causing organisms.",
                        "Water Purification: Filtration, Chlorination, Boiling.",
                        "Reduce Pollution: Use public transport, plant trees, reduce waste, recycle."
                    ))
                else -> getFallbackPages(grade, "Science", chapter)
            }
            "9" -> when (chapter) {
                "Matter in Our Surroundings" -> createFourPages("9", "Science",
                    "Grade 9 Science - Matter in Our Surroundings", "Matter in Our Surroundings",
                    "States of matter: Solid, Liquid, Gas.", "Concept: Evaporation and its cooling effect.", R.drawable.ic_book_icon,
                    "Characteristics of particles of matter.", "Change of state: Melting and Boiling.", R.drawable.ic_target,
                    "Latent heat of fusion and vaporization.", "Sublimation and pressure effects.", R.drawable.ic_sparkle,
                    "Change of state: Melting and Boiling.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Matter: Anything that has mass and occupies space.",
                        "Solid State: Definite shape, distinct boundaries, fixed volumes, negligible compressibility.",
                        "Liquid State: No fixed shape but fixed volume; take the shape of container.",
                        "Gaseous State: Highly compressible; no fixed shape or volume.",
                        "Melting Point: Temperature at which solid melts to become liquid at atmospheric pressure.",
                        "Boiling Point: Temperature at which liquid starts boiling at atmospheric pressure.",
                        "Latent Heat of Fusion: Energy needed to change 1kg solid to liquid at its melting point.",
                        "Latent Heat of Vaporisation: Energy needed to change 1kg liquid to gas at its boiling point.",
                        "Sublimation: Direct change from solid to gas without becoming liquid (e.g., Camphor).",
                        "Evaporation: Change of liquid into vapour at any temperature below its boiling point.",
                        "Factors affecting Evaporation: Surface area, Temperature, Humidity, Wind speed.",
                        "Melting (Solid to Liquid), Vaporisation (Liquid to Gas), Condensation (Gas to Liquid), Freezing (Liquid to Solid)."
                    ))
                "Is Matter Around Us Pure?" -> createFourPages("9", "Science",
                    "Grade 9 Science - Is Matter Around Us Pure?", "Is Matter Around Us Pure?",
                    "Mixtures: Homogeneous and Heterogeneous.", "Concept: Solutions, Suspensions and Colloids.", R.drawable.ic_book_icon,
                    "Concentration of solutions.", "Physical vs Chemical changes.", R.drawable.ic_target,
                    "Elements and Compounds classification.", "Separation of mixtures techniques.", R.drawable.ic_sparkle,
                    "Physical and Chemical changes.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Pure Substance: Consists of a single type of particles (Elements or Compounds).",
                        "Mixture: Contains more than one substance in any proportion.",
                        "Homogeneous Mixture: Uniform composition throughout (e.g., salt in water).",
                        "Heterogeneous Mixture: Non-uniform composition (e.g., sand and salt).",
                        "Solution: Homogeneous mixture of solute and solvent.",
                        "Suspension: Heterogeneous mixture where particles are visible and settle down.",
                        "Colloid: Heterogeneous mixture where particles are too small to be seen but scatter light.",
                        "Tyndall Effect: Scattering of a beam of light by colloidal particles.",
                        "Concentration (Mass %): (Mass of solute / Mass of solution) × 100.",
                        "Concentration (Vol %): (Mass of solute / Volume of solution) × 100.",
                        "Physical Change: No new substance is formed; Chemical Change: New substance is formed.",
                        "Element: Basic form of matter that cannot be broken down (Metal, Non-metal, Metalloid)."
                    ))
                "Atoms and Molecules" -> createFourPages("9", "Science", 
                    "Grade 9 Science - Atoms and Molecules", "Atoms and Molecules",
                    "Laws of chemical combination.", "Concept: Dalton's atomic theory.", R.drawable.ic_book_icon,
                    "Atomic symbols and mass.", "Molecules and ions formation.", R.drawable.ic_target,
                    "Mole concept and Avogadro number.", "Calculating molar mass.", R.drawable.ic_sparkle,
                    "Valency and writing chemical formulas.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Law of Conservation of Mass: Total mass of products = Total mass of reactants.",
                        "Law of Constant Proportions: Elements are present in definite proportions by mass.",
                        "Atom: Smallest particles of an element that may or may not exist independently.",
                        "Atomic Mass Unit (u): Mass equal to 1/12th the mass of one C-12 atom.",
                        "Molecule: Group of atoms chemically bonded together.",
                        "Ion: Charged species (Cation: +, Anion: -).",
                        "Valency: Combining capacity of an element.",
                        "Molar Mass: Mass of one mole of a substance (in grams).",
                        "Mole (n): n = m/M (Given Mass / Molar Mass).",
                        "Avogadro Constant (Nₐ): 6.022 × 10²³ particles per mole.",
                        "Number of particles (N): N = n × Nₐ.",
                        "Molecular Mass: Sum of atomic masses of all atoms in a molecule."
                    ))
                "Structure of the Atom" -> createFourPages("9", "Science", 
                    "Grade 9 Science - Structure of the Atom", "Structure of the Atom",
                    "Subatomic particles (e, p, n).", "Concept: Thomson and Rutherford models.", R.drawable.ic_book_icon,
                    "Bohr's model and energy shells.", "Valency and electron distribution.", R.drawable.ic_target,
                    "Atomic number and Mass number.", "Isotopes vs Isobars.", R.drawable.ic_sparkle,
                    "Isotopes and Isobars.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Proton: Positively charged; Neutron: Neutral; Electron: Negatively charged.",
                        "Valency: The number of electrons gained, lost or shared to complete octet.",
                        "Atomic Number (Z): Number of protons in an atom.",
                        "Mass Number (A): Sum of protons and neutrons (Nucleons).",
                        "Isotopes: Atoms of same element with same Z but different A (e.g., Protium, Deuterium).",
                        "Isobars: Atoms of different elements with same A but different Z.",
                        "Bohr-Bury Rule: Max electrons in nth shell is 2n².",
                        "Valence Shell: The outermost shell of an atom.",
                        "Octet Rule: Atoms are stable when they have 8 electrons in valence shell.",
                        "Thomson's Model: Christmas pudding/Watermelon model of atom.",
                        "Rutherford's Model: Discovery of nucleus by α-particle scattering.",
                        "Neutron Discovered by: J. Chadwick in 1932."
                    ))
                "The Fundamental Unit of Life" -> createFourPages("9", "Science", 
                    "Grade 9 Science - The Fundamental Unit of Life", "The Fundamental Unit of Life",
                    "Cell as basic unit of life.", "Concept: Plasma membrane and Cell wall.", R.drawable.ic_book_icon,
                    "Nucleus and Cytoplasm functions.", "Mitochondria and ATP production.", R.drawable.ic_target,
                    "Endoplasmic Reticulum and Golgi apparatus.", "Vacuoles and Plastids.", R.drawable.ic_sparkle,
                    "Prokaryotic vs Eukaryotic cells.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Cell Theory: All plants and animals are composed of cells (Schleiden & Schwann).",
                        "Prokaryotic Cells: No defined nuclear region; no membrane-bound organelles.",
                        "Eukaryotic Cells: Have nuclear membrane and membrane-bound organelles.",
                        "Plasma Membrane: Selectively permeable; controls entry/exit of substances.",
                        "Diffusion: Movement of CO₂ or O₂ across cell membrane.",
                        "Osmosis: Movement of water from high to low concentration (Hypo, Hyper, Isotonic).",
                        "Mitochondria: Powerhouse of cell; generates energy in form of ATP.",
                        "Plastids: Present only in plant cells (Chloroplasts, Chromoplasts, Leucoplasts).",
                        "Endoplasmic Reticulum (ER): RER (Rough, with Ribosomes) and SER (Smooth).",
                        "Golgi Apparatus: Involved in storage, modification, and packaging of products.",
                        "Lysosomes: Clean waste; known as 'suicide bags'.",
                        "Vacuoles: Small in animal cells, very large in plant cells (turgidity)."
                    ))
                "Tissues" -> createFourPages("9", "Science", 
                    "Grade 9 Science - Tissues", "Tissues",
                    "Plant tissues: Meristematic & Permanent.", "Concept: Animal tissues: Epithelial & Connective.", R.drawable.ic_book_icon,
                    "Muscular and Nervous tissues.", "Simple vs Complex permanent tissues.", R.drawable.ic_target,
                    "Xylem and Phloem structure.", "Neuron: The nervous unit.", R.drawable.ic_sparkle,
                    "Differentiation and specialized functions.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Tissue: A group of cells similar in structure that work together to perform a function.",
                        "Meristematic Tissue: Dividing tissues in growth regions (Apical, Lateral, Intercalary).",
                        "Parenchyma: Providing support and storage; Chlorenchyma (Photosynthesis); Aerenchyma (Buoyancy).",
                        "Collenchyma: Provides flexibility in plants (e.g., leaf stalks).",
                        "Sclerenchyma: Makes plants hard and stiff (e.g., husk of coconut).",
                        "Xylem: Transports water/minerals; Phloem: Transports food (Phloem fibers are dead).",
                        "Epithelial Tissue: Covering or protective tissue in animal bodies.",
                        "Connective Tissue: Loosely spaced cells in an intercellular matrix (Blood, Bone, Cartilage).",
                        "Muscular Tissue: Responsible for movement (Striated, Smooth, Cardiac).",
                        "Nervous Tissue: Responds to stimuli; Brain, spinal cord, and nerves.",
                        "Neuron: Consists of a cell body, axon, and dendrites.",
                        "Double check calculations for any sign errors."
                    ))
                "Diversity in Living Organisms" -> createFourPages("9", "Science", 
                    "Grade 9 Science - Diversity in Living Organisms", "Diversity in Living Organisms",
                    "Basis of classification.", "Concept: Five kingdom classification.", R.drawable.ic_book_icon,
                    "Monera, Protista, and Fungi.", "Plantae and Animalia hierarchy.", R.drawable.ic_target,
                    "Binomial nomenclature.", "Evolution and classification link.", R.drawable.ic_sparkle,
                    "Naming of organisms (Binomial nomenclature).", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Classification Hierarchy: Kingdom → Phylum → Class → Order → Family → Genus → Species.",
                        "Monera: Unicellular prokaryotes (e.g., Bacteria, Blue-green algae).",
                        "Protista: Unicellular eukaryotes (e.g., Algae, Protozoa).",
                        "Fungi: Saprophytic eukaryotes; Cell wall made of Chitin (e.g., Yeast, Mushroom).",
                        "Plantae: Thallophyta (Algae), Bryophyta (Amphibians), Pteridophyta, Gymnosperms, Angiosperms.",
                        "Animalia (Vertebrates): Pisces, Amphibia, Reptilia, Aves, Mammalia.",
                        "Animalia (Invertebrates): Porifera, Coelenterata, Platyhelminthes, Nematoda, Annelida, Arthropoda, Mollusca, Echinodermata.",
                        "Symbiotic Relation: Blue-green algae with fungi (Lichens).",
                        "Cold-blooded vs Warm-blooded animals.",
                        "Binomial Nomenclature: Genus name (Capitalized) and Species name (Small letter).",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions."
                    ))
                "Motion" -> createFourPages("9", "Science", 
                    "Grade 9 Science - Motion", "Motion",
                    "Distance vs Displacement.", "Concept: Uniform and non-uniform motion.", R.drawable.ic_book_icon,
                    "Velocity and acceleration.", "Equations of motion (Graphical).", R.drawable.ic_target,
                    "Distance-time and Velocity-time graphs.", "Uniform circular motion.", R.drawable.ic_sparkle,
                    "Equations of motion by graphical method.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Distance: Actual path length; Displacement: Shortest distance between endpoints.",
                        "Speed: Distance/Time; Velocity: Displacement/Time.",
                        "Acceleration (a): Rate of change of velocity. a = (v - u) / t.",
                        "Graphical Eq 1: v = u + at (Velocity-time relation).",
                        "Graphical Eq 2: s = ut + ½at² (Position-time relation).",
                        "Graphical Eq 3: 2as = v² - u² (Position-velocity relation).",
                        "Slope of Distance-Time Graph represents Speed.",
                        "Slope of Velocity-Time Graph represents Acceleration.",
                        "Area under Velocity-Time Graph represents Displacement.",
                        "Uniform Circular Motion: Speed is constant but velocity changes due to direction.",
                        "Angular Speed (v): v = 2πr / T.",
                        "Average Speed = Total Distance / Total Time."
                    ))
                "Force and Laws of Motion" -> createFourPages("9", "Science", 
                    "Grade 9 Science - Force and Laws of Motion", "Force and Laws of Motion",
                    "Balanced and unbalanced forces.", "Concept: Newton's first law (Inertia).", R.drawable.ic_book_icon,
                    "Newton's second law: Force and acceleration.", "Newton's third law: Action and reaction.", R.drawable.ic_target,
                    "Momentum and its conservation.", "Inertia and mass relationship.", R.drawable.ic_sparkle,
                    "Momentum, conservation of momentum.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Force: Push or pull that changes state of rest or motion of an object.",
                        "Newton's First Law: Object remains at rest or in uniform motion unless acted upon by force.",
                        "Inertia: Natural tendency of an object to resist change in its state.",
                        "Mass: Measurement of inertia; SI Unit: kg.",
                        "Momentum (p): Product of mass and velocity. p = mv (SI Unit: kg m/s).",
                        "Newton's Second Law: Rate of change of momentum is proportional to applied force.",
                        "Force Formula: F = ma (SI Unit: Newton (N)).",
                        "Newton's Third Law: To every action, there is an equal and opposite reaction.",
                        "Law of Conservation of Momentum: Total momentum stays constant in a closed system.",
                        "Conservation Formula: m₁u₁ + m₂u₂ = m₁v₁ + m₂v₂.",
                        "Impulse: Large force acting for a short time; Impulse = Change in Momentum.",
                        "Observe diagrams carefully to understand structural details."
                    ))
                "Gravitation" -> createFourPages("9", "Science", 
                    "Grade 9 Science - Gravitation", "Gravitation",
                    "Universal law of gravitation.", "Concept: Free fall and acceleration due to gravity (g).", R.drawable.ic_book_icon,
                    "Mass vs Weight differences.", "Thrust and pressure in fluids.", R.drawable.ic_target,
                    "Archimedes' principle and buoyancy.", "Relative density and floatation.", R.drawable.ic_sparkle,
                    "Mass and weight; Free fall.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Universal Law: F = G(M₁M₂)/R².",
                        "Gravitational Constant (G): 6.67 × 10⁻¹¹ N m²/kg².",
                        "Acceleration due to gravity (g): g = GM/R² ≈ 9.8 m/s² on Earth.",
                        "Weight (W): The force of attraction of Earth on an object. W = mg.",
                        "Mass: Constant everywhere; Weight: Varies with gravity (e.g., Moon's gravity = 1/6th of Earth).",
                        "Pressure: Thrust per unit area. P = F / A (Unit: Pascal (Pa)).",
                        "Buoyancy: Upward force exerted by a fluid on an immersed object.",
                        "Archimedes' Principle: Upward buoyant force = Weight of fluid displaced.",
                        "Relative Density: Density of substance / Density of water (No units).",
                        "Floatation: Object floats if its density is less than the fluid's density.",
                        "Free Fall: Motion of an object falling under gravity alone (u = 0).",
                        "Remember key scientific terms and their precise definitions."
                    ))
                "Work and Energy" -> createFourPages("9", "Science", 
                    "Grade 9 Science - Work and Energy", "Work and Energy",
                    "Work done by a constant force.", "Concept: Kinetic and Potential energy.", R.drawable.ic_book_icon,
                    "Law of conservation of energy.", "Power and commercial unit of energy.", R.drawable.ic_target,
                    "Calculating mechanical energy.", "Energy transformation examples.", R.drawable.ic_sparkle,
                    "Commercial unit of energy.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Work (W): Work is said to be done when a force causes displacement. W = F × s × cosθ.",
                        "Unit of Work: Joule (J). 1 J = 1 N × 1 m.",
                        "Kinetic Energy (Eₖ): Energy possessed by an object due to its motion. Eₖ = ½mv².",
                        "Potential Energy (Eₚ): Energy possessed by an object due to its position or shape. Eₚ = mgh.",
                        "Mechanical Energy: Sum of kinetic and potential energy (Eₖ + Eₚ).",
                        "Law of Conservation: Total mechanical energy remains constant if only conservative forces act.",
                        "Power (P): Rate of doing work. P = W / t (Unit: Watt (W)).",
                        "Average Power: Total work done / Total time taken.",
                        "Commercial Unit: kilowatt-hour (kWh). 1 kWh = 3.6 × 10⁶ Joules.",
                        "One Watt: Rate of working of 1 Joule per second.",
                        "Observe diagrams carefully to understand structural details.",
                        "Relate the concepts to everyday phenomena around you."
                    ))
                "Sound" -> createFourPages("9", "Science", 
                    "Grade 9 Science - Sound", "Sound",
                    "Production and propagation of sound.", "Concept: Sound needs a medium to travel.", R.drawable.ic_book_icon,
                    "Characteristics of sound waves.", "Speed of sound in different media.", R.drawable.ic_target,
                    "Reflection of sound: Echo and Reverberation.", "Structure of the human ear.", R.drawable.ic_sparkle,
                    "Structure of the human ear.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Sound Wave: Longitudinal wave consisting of compressions and rarefactions.",
                        "Wavelength (λ): Distance between two consecutive compressions or rarefactions.",
                        "Frequency (ν): Number of oscillations per unit time. Unit: Hertz (Hz).",
                        "Time Period (T): Time taken for one complete oscillation. T = 1/ν.",
                        "Speed of Sound (v): v = Wavelength × Frequency = λ × ν.",
                        "Speed Factors: Depends on nature of medium and temperature (increases with temp).",
                        "Echo: Reflection of sound. Min distance for distinct echo ≈ 17.2m.",
                        "Reverberation: Persistence of sound due to multiple reflections in a hall.",
                        "Range of Hearing: 20 Hz to 20,000 Hz for humans.",
                        "Infrasound: < 20 Hz; Ultrasound: > 20,000 Hz.",
                        "SONAR: Technique to measure distance/direction/speed of underwater objects.",
                        "Human Ear: Outer ear (pinna) → Middle ear (hammer, anvil, stirrup) → Inner ear (cochlea)."
                    ))
                "Why Do We Fall Ill" -> createFourPages("9", "Science", 
                    "Grade 9 Science - Why Do We Fall Ill", "Why Do We Fall Ill",
                    "Health and its failure.", "Concept: Acute and chronic diseases.", R.drawable.ic_book_icon,
                    "Infectious vs Non-infectious diseases.", "Means of spread: Air, Water, Vectors.", R.drawable.ic_target,
                    "Organ-specific and tissue-specific manifestations.", "Principles of prevention and immunization.", R.drawable.ic_sparkle,
                    "Summary of health and disease.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Health: State of physical, mental, and social well-being.",
                        "Disease: Malfunctioning of body parts accompanied by specific symptoms.",
                        "Acute Diseases: Occur over a short period (e.g., Influenza).",
                        "Chronic Diseases: Persist for long durations, often a lifetime (e.g., Elephantiasis, TB).",
                        "Infectious Diseases: Caused by microbes (Bacteria, Viruses, Fungi, Protozoa).",
                        "Antibiotics: Block life processes of bacteria; ineffective against viruses.",
                        "Means of Spread: Air-borne (Pneumonia), Water-borne (Cholera), Sexual (AIDS), Vectors (Malaria).",
                        "Immunity: The body's ability to resist and fight infections.",
                        "Immunization: Process of developing immunity using vaccines (e.g., BCG, Polio).",
                        "Inflammation: Immune system recruiting cells to kill microbes; causes swelling/pain.",
                        "Prevention: Public hygiene (prevent exposure) and Immunization (strengthen system).",
                        "HIV: Virus that attacks the immune system directly."
                    ))
                "Natural Resources" -> createFourPages("9", "Science", 
                    "Grade 9 Science - Natural Resources", "Natural Resources",
                    "Breath of life: Air and Water.", "Concept: Soil and its mineral richness.", R.drawable.ic_book_icon,
                    "Biogeochemical cycles: Water and Nitrogen.", "Carbon and Oxygen cycles.", R.drawable.ic_target,
                    "Ozone layer and its importance.", "Environmental pollution effects.", R.drawable.ic_sparkle,
                    "Summary of natural resources.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Atmosphere: Blanket of air around Earth (Nitrogen 78%, Oxygen 21%, CO2 0.03%).",
                        "Greenhouse Effect: Trapping of heat by gases like CO2 leading to Global Warming.",
                        "Ozone Layer (O₃): In stratosphere; absorbs harmful UV rays; depleted by CFCs.",
                        "Water Cycle: Evaporation → Condensation → Precipitation → Runoff.",
                        "Nitrogen Fixation: Conversion of atmospheric N₂ into usable nitrates by bacteria (Rhizobium).",
                        "Carbon Cycle: Photosynthesis (CO2 in) and Respiration/Combustion (CO2 out).",
                        "Oxygen Cycle: Photosynthesis (O2 out) and Respiration (O2 in).",
                        "Soil Erosion: Removal of top soil by wind or water; prevented by vegetation.",
                        "Air Pollution: Presence of harmful substances like SO₂, NO₂, Smoke.",
                        "Water Pollution: Addition of sewage, chemicals, or heat to water bodies.",
                        "Nitrate and Phosphate: High levels in water lead to algal blooms.",
                        "Remember key scientific terms and their precise definitions."
                    ))
                "Improvement in Food Resources" -> createFourPages("9", "Science", 
                    "Grade 9 Science - Improvement in Food Resources", "Improvement in Food Resources",
                    "Improvement in crop yields.", "Concept: Nutrient management: Manure & Fertilizers.", R.drawable.ic_book_icon,
                    "Irrigation and cropping patterns.", "Animal husbandry: Cattle & Poultry.", R.drawable.ic_target,
                    "Fish production and Bee-keeping.", "Sustainable agricultural practices.", R.drawable.ic_sparkle,
                    "Summary of food improvement.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Nutrients: Plants need 16 essential nutrients (Macronutrients: N, P, K, etc.).",
                        "Manure: Organic matter from animal waste; increases soil fertility.",
                        "Fertilizers: Commercially produced plant nutrients; provide N, P, K.",
                        "Irrigation: Artificial supply of water (Wells, Canals, Tanks, River lift systems).",
                        "Mixed Cropping: Growing two or more crops on same piece of land (e.g., Wheat + Gram).",
                        "Intercropping: Growing two or more crops in definite row patterns.",
                        "Crop Rotation: Growing different crops on same land in pre-planned succession.",
                        "Animal Husbandry: Management and care of domestic animals for milk, meat, eggs.",
                        "Cattle Farming: Milch animals (milk-producing) and Draught animals (labor).",
                        "Poultry Farming: Raising domestic fowl for egg and meat production.",
                        "Fish Production: Capture fishing and Culture fishery (Mariculture, Aquaculture).",
                        "Bee-keeping: Rearing honeybees for honey and wax (Apis cerana indica)."
                    ))
                else -> getFallbackPages(grade, "Science", chapter)
            }
            "10" -> when (chapter) {
                "Chemical Reactions and Equations" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Chemical Reactions", "Chemical Reactions",
                    "Chemical equations and balancing.", "Concept: Types of chemical reactions.", R.drawable.ic_book_icon,
                    "Exothermic and endothermic reactions.", "Oxidation-reduction in daily life.", R.drawable.ic_target,
                    "Corrosion and rancidity.", "Reaction Rate basics.", R.drawable.ic_sparkle,
                    "Summary of chemical reactions.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Chemical Equation: Representing a reaction using symbols and formulas.",
                        "Balanced Equation: Number of atoms of each element is same on both sides.",
                        "Combination Reaction: Two or more substances combine to form a single product (A + B → AB).",
                        "Decomposition Reaction: A single reactant breaks down into simpler products (AB → A + B).",
                        "Displacement Reaction: A more reactive element displaces a less reactive one (A + BC → AC + B).",
                        "Double Displacement: Exchange of ions between two compounds (AB + CD → AD + CB).",
                        "Exothermic Reaction: Heat is released along with products (e.g., Burning of natural gas).",
                        "Endothermic Reaction: Energy is absorbed during the reaction.",
                        "Redox Reaction: Both oxidation (gain of oxygen) and reduction (loss of oxygen) occur.",
                        "Corrosion: Gradual destruction of metals by air, moisture, or chemicals (e.g., Rusting of iron).",
                        "Rancidity: Oxidation of fats and oils in food, leading to bad smell and taste.",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions.",
                        "Relate the concepts to everyday phenomena around you."
                    ))
                "Acids, Bases and Salts" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Acids, Bases and Salts", "Acids, Bases and Salts",
                    "Indicators and properties of acids/bases.", "Concept: pH scale and its importance.", R.drawable.ic_book_icon,
                    "Reaction of acids with metals.", "Salts: Properties and uses of bleaching powder, baking soda.", R.drawable.ic_target,
                    "Water of crystallization.", "Neutralization reaction.", R.drawable.ic_sparkle,
                    "Summary of acids and bases.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Acids: Sour taste, turn blue litmus red, release H⁺ ions.",
                        "Bases: Bitter taste, soapy touch, turn red litmus blue, release OH⁻ ions.",
                        "Indicators: Substances that change color in acidic or basic media (Litmus, Turmeric, Phenolphthalein).",
                        "pH Scale: Measures H⁺ ion concentration (0-6 Acidic, 7 Neutral, 8-14 Basic).",
                        "Neutralization Reaction: Acid + Base → Salt + Water.",
                        "Baking Soda (NaHCO₃): Used in baking and as an antacid.",
                        "Washing Soda (Na₂CO₃·10H₂O): Used in glass, soap, and paper industries.",
                        "Bleaching Powder (CaOCl₂): Used for disinfecting drinking water and bleaching cotton.",
                        "Plaster of Paris (CaSO₄·½H₂O): Used for supporting fractured bones.",
                        "Water of Crystallisation: Fixed number of water molecules in one formula unit of a salt.",
                        "Plants require a specific pH range for healthy growth.",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions.",
                        "Relate the concepts to everyday phenomena around you."
                    ))
                "Metals and Non-metals" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Metals and Non-metals", "Metals and Non-metals",
                    "Physical and chemical properties of metals.", "Concept: Reactivity series.", R.drawable.ic_book_icon,
                    "Extraction of metals (Metallurgy).", "Corrosion and its prevention.", R.drawable.ic_target,
                    "Ionic compounds: Properties and bonding.", "Alloys and their uses.", R.drawable.ic_sparkle,
                    "Summary of metals/non-metals.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Metals: Lustrous, malleable, ductile, good conductors of heat/electricity.",
                        "Non-metals: Non-lustrous, brittle, poor conductors (except graphite).",
                        "Amphoteric Oxides: Metal oxides reacting with both acids and bases (e.g., Al₂O₃, ZnO).",
                        "Reactivity Series: Arrangement of metals in decreasing order of reactivity (K > Na > Ca > Mg > Al > Zn > Fe > Pb > [H] > Cu > Hg > Ag > Au).",
                        "Ionic Bond: Formed by complete transfer of electrons from a metal to a non-metal.",
                        "Metallurgy: The process of extracting metals from their ores.",
                        "Roasting: Heating sulphide ores strongly in the presence of excess air.",
                        "Calcination: Heating carbonate ores strongly in limited air.",
                        "Thermit Process: Reaction of iron(III) oxide with aluminium to join railway tracks.",
                        "Alloy: Homogeneous mixture of two or more metals or a metal and a non-metal (e.g., Brass, Bronze, Solder).",
                        "Galvanisation: Method of protecting steel and iron from rusting by coating with a thin layer of zinc.",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions."
                    ))
                "Carbon and its Compounds" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Carbon and its Compounds", "Carbon and its Compounds",
                    "Covalent bonding and versatile carbon.", "Concept: Homologous series and nomenclature.", R.drawable.ic_book_icon,
                    "Functional groups in carbon compounds.", "Saturated and unsaturated carbons.", R.drawable.ic_target,
                    "Ethanol and Ethanoic acid properties.", "Soaps and detergents.", R.drawable.ic_sparkle,
                    "Summary of carbon chemistry.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Covalent Bond: Formed by the sharing of an electron pair between two atoms.",
                        "Catenation: Carbon's unique ability to form bonds with other carbon atoms, giving rise to large molecules.",
                        "Saturated Hydrocarbons: Carbon atoms linked by only single bonds (Alkanes: CₙH₂ₙ₊₂).",
                        "Unsaturated Hydrocarbons: Carbon atoms linked by double or triple bonds (Alkenes: CₙH₂ₙ, Alkynes: CₙH₂ₙ₋₂).",
                        "Functional Groups: Atoms or groups of atoms that decide the chemical properties (e.g., -OH, -CHO, -COOH).",
                        "Homologous Series: A series of compounds in which the same functional group substitutes for hydrogen in a carbon chain.",
                        "Isomers: Compounds with the same molecular formula but different structures.",
                        "Esterification: Reaction between an acid and an alcohol to form an ester (sweet-smelling).",
                        "Saponification: Formation of soap by the reaction of esters with sodium hydroxide.",
                        "Micelle Formation: Soap molecules form structures where the hydrophobic end is towards the oil and hydrophilic end is outwards.",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions."
                    ))
                "Periodic Classification of Elements" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Periodic Table", "Periodic Table",
                    "Early attempts: Dobereiner, Newlands.", "Concept: Mendeleev's periodic table.", R.drawable.ic_book_icon,
                    "Modern periodic table trends.", "Valency, atomic size, metallic property.", R.drawable.ic_target,
                    "Significance of periodic law.", "Element grouping.", R.drawable.ic_sparkle,
                    "Summary of element classification.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Dobereiner's Triads: Groups of three elements with similar properties (e.g., Li, Na, K).",
                        "Newlands' Law of Octaves: Every eighth element has properties similar to the first.",
                        "Mendeleev's Periodic Law: Properties are periodic functions of their atomic masses.",
                        "Modern Periodic Law: Properties are periodic functions of their atomic numbers.",
                        "Groups and Periods: 18 Vertical columns called Groups and 7 Horizontal rows called Periods.",
                        "Atomic Size: Decreases across a period (left to right) and increases down a group.",
                        "Valency: Increases 1 to 4 and then decreases to 0 across a period; constant in a group.",
                        "Metallic Character: Decreases across a period and increases down a group.",
                        "Electronegativity: Increases across a period and decreases down a group.",
                        "Elements in the same group have the same number of valence electrons.",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions."
                    ))
                "Life Processes" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Life Processes", "Life Processes",
                    "Nutrition: Autotrophic and heterotrophic.", "Concept: Respiration in plants and animals.", R.drawable.ic_book_icon,
                    "Transportation: Human heart and plant transport.", "Excretion: Plant and animal systems.", R.drawable.ic_target,
                    "Metabolism and energy.", "Enzymatic actions.", R.drawable.ic_sparkle,
                    "Summary of life processes.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Autotrophic Nutrition: Organisms make their own food (e.g., Green plants using Photosynthesis).",
                        "Photosynthesis Equation: 6CO₂ + 12H₂O + Light → C₆H₁₂O₆ + 6O₂ + 6H₂O.",
                        "Heterotrophic Nutrition: Organisms depend on others for food (Holozoic, Saprophytic, Parasitic).",
                        "Aerobic Respiration: Breakdown of glucose in the presence of oxygen to release ATP.",
                        "Anaerobic Respiration: Breakdown of glucose in the absence of oxygen (e.g., Yeast, Muscle cells).",
                        "Human Heart: Four chambers (Upper Atria, Lower Ventricles) for separating oxygenated and deoxygenated blood.",
                        "Xylem: Transports water and minerals from roots to leaves.",
                        "Phloem: Transports food from leaves to all parts of the plant (Translocation).",
                        "Nephron: Structural and functional unit of the kidney for filtration of blood.",
                        "Enzymes: Biological catalysts like salivary amylase, pepsin, and trypsin for digestion.",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions."
                    ))
                "Control and Coordination" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Control and Coordination", "Control and Coordination",
                    "Nervous system: Reflex action and human brain.", "Concept: Coordination in plants.", R.drawable.ic_book_icon,
                    "Phytohormones: Auxins, Gibberellins, Cytokinins.", "Hormones in animals: Thyroxine, Adrenaline, Insulin.", R.drawable.ic_target,
                    "Synapse and impulse transmission.", "Neuromuscular junction.", R.drawable.ic_sparkle,
                    "Summary of coordination.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Neuron: The structural and functional unit of the nervous system.",
                        "Synapse: The functional gap between the axon of one neuron and dendrite of the next.",
                        "Reflex Action: Sudden, involuntary response to a stimulus via the reflex arc.",
                        "Human Brain Areas: Forebrain (Cerebrum), Midbrain, Hindbrain (Cerebellum, Medulla, Pons).",
                        "Phytohormones: Plant hormones like Auxins (growth), Gibberellins (stem elongation), Abscisic Acid (inhibitor).",
                        "Phototropism: Growth of plants towards light (mediated by Auxins).",
                        "Endocrine System: Glands that secrete hormones directly into the blood.",
                        "Insulin: Secreted by the pancreas, regulates blood sugar levels.",
                        "Adrenaline: Secreted by adrenal glands, prepares body for 'fight or flight' response.",
                        "Feedback Mechanism: Regulates the amount and timing of hormone release.",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions."
                    ))
                "How do Organisms Reproduce?" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Reproduction", "Reproduction",
                    "Asexual reproduction methods.", "Concept: Sexual reproduction in flowering plants.", R.drawable.ic_book_icon,
                    "Human male/female reproductive systems.", "Reproductive health and contraception.", R.drawable.ic_target,
                    "DNA copying and variation.", "Tissue culture.", R.drawable.ic_sparkle,
                    "Summary of reproduction.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Fission: Splitting of unicellular organisms (Binary in Amoeba, Multiple in Plasmodium).",
                        "Budding: Outgrowth from parent body (e.g., Hydra, Yeast).",
                        "Vegetative Propagation: New plants from leaves, stem, or roots (e.g., Bryophyllum, Rose).",
                        "Spore Formation: Reproduction via spores in Rhizopus (bread mould).",
                        "Sexual Reproduction: Fusion of male and female gametes creates zygote with variation.",
                        "Pollination: Transfer of pollen from anther to stigma (Self and Cross-pollination).",
                        "Double Fertilisation: Unique process in flowering plants forming embryo and endosperm.",
                        "Placentation: Connection between mother and foetus for nutrition and excretion.",
                        "Puberty: Period of physical changes for reproductive maturity (Secondary sexual characters).",
                        "Contraceptive Methods: Mechanical (Condoms), Chemical (Pills), Surgical (Vasectomy, Tubectomy).",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions."
                    ))
                "Heredity and Evolution" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Heredity", "Heredity",
                    "Accumulation of variation during reproduction.", "Concept: Mendel's contribution - Laws of inheritance.", R.drawable.ic_book_icon,
                    "Sex determination in humans.", "Acquired vs inherited traits.", R.drawable.ic_target,
                    "Speciation and evolution factors.", "Evolutionary relationships/fossils.", R.drawable.ic_sparkle,
                    "Summary of genetics.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Heredity: Transmission of characters from parents to offspring.",
                        "Variation: Differences in characters among individuals of a species.",
                        "Mendel's Laws: Law of Segregation and Law of Independent Assortment.",
                        "Genotype (Genetic makeup) vs Phenotype (Physical appearance).",
                        "Monohybrid Cross: Study of inheritance of one pair of contrasting characters (Ratio 3:1).",
                        "Dihybrid Cross: Study of inheritance of two pairs of contrasting characters (Ratio 9:3:3:1).",
                        "Sex Determination: In humans, XX is female and XY is male (determined by father's sperm).",
                        "Natural Selection: Evolution of species through survival of the fittest (Darwin's theory).",
                        "Speciation: Formation of new species from existing ones (Genetic drift, Mutation).",
                        "Homologous Organs (Same origin/different function) vs Analogous Organs.",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions."
                    ))
                "Light – Reflection and Refraction" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Light", "Light",
                    "Reflection by spherical mirrors.", "Concept: Refraction through glass slab/prism.", R.drawable.ic_book_icon,
                    "Lens formula and magnification.", "Power of a lens.", R.drawable.ic_target,
                    "Ray diagrams for mirrors/lenses.", "Refractive index calculations.", R.drawable.ic_sparkle,
                    "Summary of light optics.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Mirror Formula: 1/f = 1/v + 1/u.",
                        "Lens Formula: 1/f = 1/v - 1/u.",
                        "Magnification (Mirror): m = -v/u = h'/h.",
                        "Magnification (Lens): m = v/u = h'/h.",
                        "Refractive Index: n = sin(i) / sin(r) = c / v.",
                        "Power of Lens: P = 1/f (f in meters). Unit: Dioptre (D).",
                        "Concave Mirror: Converging mirror, produces real and virtual images.",
                        "Convex Mirror: Diverging mirror, always forms virtual and diminished images.",
                        "Snell's Law: Ratio of sine of incidence to sine of refraction is constant.",
                        "Critical Angle: Angle of incidence for which angle of refraction is 90°.",
                        "Total Internal Reflection: Occurs when i > critical angle in denser medium.",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions."
                    ))
                "Human Eye and Colorful World" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Human Eye", "Human Eye",
                    "Human eye: Structure and defects.", "Concept: Dispersion of light through prism.", R.drawable.ic_book_icon,
                    "Atmospheric refraction and scattering.", "Tyndall effect; why stars twinkle.", R.drawable.ic_target,
                    "Sky color; rainbow formation.", "Correction with spectacles.", R.drawable.ic_sparkle,
                    "Summary of visual optics.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Power of Accommodation: Ability of eye lens to adjust focal length.",
                        "Far Point: Infinity for normal eye; Near Point: 25 cm.",
                        "Myopia (Near-sightedness): Image forms in front of retina; Corrected by Concave lens.",
                        "Hypermetropia (Far-sightedness): Image forms behind retina; Corrected by Convex lens.",
                        "Presbyopia: Weakening of ciliary muscles in old age; Corrected by Bifocal lenses.",
                        "Dispersion: Splitting of white light into VIBGYOR (Red bends least, Violet most).",
                        "Rainbow: Caused by dispersion, refraction, and internal reflection in water droplets.",
                        "Atmospheric Refraction: Causes twinkling of stars and advanced sunrise.",
                        "Scattering (Tyndall Effect): Scattering of light by colloidal particles.",
                        "Sky Color: Blue due to scattering of shorter wavelengths by air molecules.",
                        "Red Sunset: Scattering of most blue light; only red reaches observer.",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions."
                    ))
                "Electricity" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Electricity", "Electricity",
                    "Electric current and potential difference.", "Concept: Ohm's law and resistance.", R.drawable.ic_book_icon,
                    "Heating effect of electric current.", "Electric power and its units.", R.drawable.ic_target,
                    "Resistors in series and parallel.", "Circuit diagrams and components.", R.drawable.ic_sparkle,
                    "Summary of electricity basics.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Electric Current: I = Q / t (Unit: Ampere). One Coulomb is 6.25 × 10¹⁸ electrons.",
                        "Potential Difference: V = W / Q (Unit: Volt). Measured by Voltmeter.",
                        "Ohm's Law: V = IR (At constant temperature).",
                        "Resistance: R = ρ(l/A). Depends on length, area, material, and temperature.",
                        "Resistivity (ρ): Property of material; independent of dimensions.",
                        "Series Combination: Rₛ = R₁ + R₂ + R₃.",
                        "Parallel Combination: 1/Rₚ = 1/R₁ + 1/R₂ + 1/R₃.",
                        "Joule's Law of Heating: H = I²Rt.",
                        "Electric Power: P = VI = I²R = V²/R (Unit: Watt).",
                        "Commercial Unit of Energy: 1 kWh = 3.6 × 10⁶ Joules.",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions."
                    ))
                "Magnetic Effects of Electric Current" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Magnetic Effects", "Magnetic Effects",
                    "Magnetic field and field lines.", "Concept: Current-carrying conductor in field.", R.drawable.ic_book_icon,
                    "Electromagnetic induction basics.", "Electric motor and generator.", R.drawable.ic_target,
                    "Domestic electric circuits.", "Right hand thumb rule.", R.drawable.ic_sparkle,
                    "Summary of electromagnetism.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Right-Hand Thumb Rule: Direction of magnetic field around current-carrying wire.", "Fleming's Left-Hand Rule: Direction of force in a magnetic field (Motor).", "Fleming's Right-Hand Rule: Direction of induced current (Generator).", "Solenoid: Coil behaves like a bar magnet when current flows.", "Domestic: 220V, 50Hz; Live wire (Red), Neutral (Black), Earth (Green).", "Observe diagrams carefully to understand structural details.", "Focus on the cause-and-effect relationships in the experiment.", "Remember key scientific terms and their precise definitions.", "Relate the concepts to everyday phenomena around you.", "Review the summary at the end of the chapter for quick recall.")
                )
                "Sources of Energy" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Sources of Energy", "Sources of Energy",
                    "Renewable and non-renewable energy.", "Concept: Conventional vs non-conventional.", R.drawable.ic_book_icon,
                    "Solar, wind, and tidal energy.", "Nuclear energy and safety.", R.drawable.ic_target,
                    "Environmental consequences.", "Energy crisis and conservation.", R.drawable.ic_sparkle,
                    "Summary of energy sources.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Ideal Source of Energy: High calorific value, easily accessible, easy to store/transport.",
                        "Fossil Fuels: Coal, petroleum, natural gas; Non-renewable and cause pollution.",
                        "Thermal Power Plant: Uses heat from burning fuels to produce electricity.",
                        "Hydro Power Plant: Uses kinetic energy of flowing water to generate power.",
                        "Solar Cell: Converts solar energy directly into electricity (Silicon-based).",
                        "Wind Energy: Harnesses kinetic energy of wind; needs wind speed > 15 km/h.",
                        "Biomass: Plant and animal products like wood and cow-dung (Biogas).",
                        "Nuclear Energy: Energy released during nuclear fission or fusion.",
                        "Geothermal Energy: Heat from inside the Earth.",
                        "Ocean Energy: Tidal energy, Wave energy, and Ocean Thermal Energy (OTEC).",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions."
                    ))
                "Our Environment" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Our Environment", "Our Environment",
                    "Ecosystem and its components.", "Concept: Food chains and webs.", R.drawable.ic_book_icon,
                    "Trophic levels and energy flow.", "Ozone layer depletion.", R.drawable.ic_target,
                    "Waste management: Biodegradable vs Non-biodegradable.", "Biological magnification.", R.drawable.ic_sparkle,
                    "Summary of environment.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "Ecosystem: Interaction between biotic (living) and abiotic (non-living) components.",
                        "Food Chain: Sequence of organisms through which energy transfer takes place.",
                        "Trophic Level: Each step or level of the food chain.",
                        "10% Law: Only 10% of energy is transferred to the next trophic level.",
                        "Biological Magnification: Accumulation of chemicals at each higher trophic level.",
                        "Ozone Layer (O₃): Protects Earth from UV radiation; depleted by CFCs.",
                        "Producers (Autotrophs): Plants that capture 1% of solar energy in leaves.",
                        "Consumers: Herbivores (primary), Carnivores (secondary), Top Carnivores (tertiary).",
                        "Biodegradable: Substances broken down by biological processes (e.g., Paper, Vegetable peels).",
                        "Non-biodegradable: Not broken down by biology (e.g., Plastics, DDT).",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions."
                    ))
                "Management of Natural Resources" -> createFourPages("10", "Science", 
                    "Grade 10 Science - Natural Resources", "Natural Resources",
                    "Sustainable management: Ganga Action Plan.", "Concept: The 5 R's to save environment.", R.drawable.ic_book_icon,
                    "Forests and wildlife conservation.", "Water harvesting and dam management.", R.drawable.ic_target,
                    "Coal and petroleum conservation.", "Stakeholders in conservation.", R.drawable.ic_sparkle,
                    "Summary of resource management.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf(
                        "The 5 R's: Refuse, Reduce, Reuse, Repurpose, Recycle.",
                        "Waste Management: Segregation into biodegradable and non-biodegradable waste.",
                        "Sustainable Development: Development that meets current needs without compromising future ones.",
                        "Stakeholders: People living near forests, Forest Dept, Industrialists, Wildlife enthusiasts.",
                        "Chipko Andolan: Hugged trees to prevent them from being cut (Garhwal, 1970s).",
                        "Watershed Management: Developing primary resources of land and water to produce secondary ones.",
                        "Khadins and Taankas: Traditional water harvesting systems in Rajasthan.",
                        "Dams: Advantages (Irrigation, Electricity) vs Disadvantages (Social, Economic, Environmental).",
                        "Amrita Devi Bishnoi: Sacrificed life to protect Khejri trees in Rajasthan.",
                        "Greenhouse Effect: Trapping of solar heat by gases like CO₂ causing global warming.",
                        "Observe diagrams carefully to understand structural details.",
                        "Remember key scientific terms and their precise definitions."
                    ))
                else -> getFallbackPages(grade, "Science", chapter)
            }
            else -> getFallbackPages(grade, "Science", chapter)
        }
    }

    private fun getEnglishPages(grade: String, chapter: String): List<LessonContent> {
        return when (grade) {
            "8" -> when (chapter) {
                "The Best Christmas Present" -> createFourPages("8", "English", 
                    "Grade 8 English - The Best Christmas Present", "The Best Christmas Present",
                    "A story by Michael Morpurgo set during WW1.", "Key Concept: A letter found in an old desk tells of a Christmas truce in 1914.", R.drawable.ic_book_icon,
                    "A letter found in an old desk tells of a Christmas truce in 1914.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Soldiers from opposite sides shared a game of football and peace.", "Note: A poignant reminder of shared humanity in times of war.", R.drawable.ic_sparkle,
                    "A poignant reminder of shared humanity in times of war.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Summary: Jim Macpherson, a British soldier, writes a letter to his wife Connie about a miraculous Christmas truce with German soldiers in the trenches of WW1.", "The Christmas Truce: Soldiers from both sides shared sausages, schnapps, and a game of football, realizing they all wanted peace and to return to their families.", "The Best Present: The narrator finds the letter years later and returns it to 101-year-old Connie, who thinks the narrator is Jim returning home. For her, having 'Jim' back is the best Christmas present.", "Themes: The shared humanity of enemies, the futility and pain of war, and the enduring power of love and hope.", "Symbolism: The 'Best Christmas Present' represents peace and the presence of loved ones, far outweighing any material gift.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Tsunami" -> createFourPages("8", "English", 
                    "Grade 8 English - The Tsunami", "The Tsunami",
                    "Stories of courage and survival from the 2004 Indian Ocean Tsunami.", "Key Concept: True accounts from the Andaman and Nicobar Islands and Thailand.", R.drawable.ic_book_icon,
                    "True accounts from the Andaman and Nicobar Islands and Thailand.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Characters like Ignesious, Sanjeev, and Tilly Smith show bravery.", "Note: A lesson on recognizing nature's warning signs and staying calm.", R.drawable.ic_sparkle,
                    "A lesson on recognizing nature's warning signs and staying calm.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("The Tsunami 2004: A massive natural disaster triggered by an earthquake in Indonesia that affected various parts of the Indian Ocean.", "Heroism: Ignesious tries to save his family but loses his wife and children. Sanjeev, a policeman, dies while trying to save his guest-house cook's wife.", "Tilly Smith: A 10-year-old British schoolgirl who saved many lives in Thailand by recognizing the signs of a tsunami she had learned about in her geography class.", "Animal Instincts: In Yala National Park, Sri Lanka, many animals sensed the danger and fled to higher ground, resulting in very few animal deaths compared to humans.", "Life Lessons: The story teaches us that presence of mind, geographical awareness, and respecting nature's warnings can save lives during catastrophes.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Glimpses of the Past" -> createFourPages("8", "English", 
                    "Grade 8 English - Glimpses of the Past", "Glimpses of the Past",
                    "A visual journey through India's history from 1757 to 1857.", "Key Concept: Explores the rise of the British East India Company and the spark of the 1857 revolt.", R.drawable.ic_book_icon,
                    "Explores the rise of the British East India Company and the spark of the 1857 revolt.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Highlights figures like Ram Mohan Roy and Tipu Sultan.", "Note: Told through pictures and speech bubbles like a comic strip.", R.drawable.ic_sparkle,
                    "Told through pictures and speech bubbles like a comic strip.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Historical Figures: Raja Ram Mohan Roy (Social Reformer), Tipu Sultan (Tiger of Mysore).", "British Policy: Divide and Rule; heavy taxes on farmers to cripple Indian economy.", "Doctrine of Lapse: Lord Dalhousie's policy to annex Indian states.", "Revolt of 1857: Sparked by the use of greased cartridges; Mangal Pandey as a hero.", "Format: Graphic narrative using pictorial representations for easy understanding.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Bepin Choudhury" -> createFourPages("8", "English", 
                    "Grade 8 English - Bepin Choudhury", "Bepin Choudhury",
                    "Bepin Choudhury's Lapse of Memory by Satyajit Ray.", "Key Concept: Bepin is convinced he has forgotten a trip to Ranchi in 1958.", R.drawable.ic_book_icon,
                    "Bepin is convinced he has forgotten a trip to Ranchi in 1958.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "The mystery deepens as strangers claim to know intimate details.", "Note: A brilliant psychological thriller exploring memory and guilt.", R.drawable.ic_sparkle,
                    "A brilliant psychological thriller exploring memory and guilt.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Chunilal: Bepin's old friend who plays a practical joke for revenge.", "Internal Conflict: Bepin's struggle with his own sanity and fear of memory loss.", "Irony: Bepin, a man of routine and sharp intellect, is fooled by a simple story.", "Genre: Psychological mystery with a twist ending.", "Theme: Practical jokes and their impact; the importance of friendship and help.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Summit Within" -> createFourPages("8", "English", 
                    "Grade 8 English - The Summit Within", "The Summit Within",
                    "Major H.P.S. Ahluwalia recounts climbing Mount Everest in 1965.", "Key Concept: Physical exhaustion is matched by supreme spiritual fulfillment.", R.drawable.ic_book_icon,
                    "Physical exhaustion is matched by supreme spiritual fulfillment.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "He speaks of scaling another summit—the summit of the mind.", "Note: A story of endurance, teamwork, and inner peace.", R.drawable.ic_sparkle,
                    "A story of endurance, teamwork, and inner peace.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Metaphor: 'The Summit Within' represents conquering one's own fears and limitations.", "Qualities for Success: Endurance, Persistence, and Will-power.", "Spiritual Aspect: Reaching the peak makes one conscious of his smallness in the universe.", "Teamwork: Climbing is a shared effort; partners help each other with ropes and courage.", "Author: Major H.P.S. Ahluwalia, a member of the first successful Indian expedition.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "This is Jody's Fawn" -> createFourPages("8", "English", 
                    "Grade 8 English - This is Jody's Fawn", "This is Jody's Fawn",
                    "A touching story by Marjorie Kinnan Rawlings.", "Key Concept: Jody's father is bitten by a rattlesnake and saved by a doe's liver.", R.drawable.ic_book_icon,
                    "Jody's father is bitten by a rattlesnake and saved by a doe's liver.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Jody sets out into the wild to find and rescue the orphaned fawn.", "Note: Themes of responsibility, compassion, and the bond with nature.", R.drawable.ic_sparkle,
                    "Themes of responsibility, compassion, and the bond with nature.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Character: Jody – a young boy who values life and feels responsible for the fawn.", "Guilt and Duty: Jody feels 'it would be ungrateful to leave it to starve'.", "Penny (Jody's Father): Allows Jody to bring the fawn home despite financial hardship.", "Nature: Setting in the Florida scrub-lands; illustrates the harshness and beauty of wildlife.", "Theme: Compassion for animals and the emotional maturity of a child.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "A Visit to Cambridge" -> createFourPages("8", "English", 
                    "Grade 8 English - A Visit to Cambridge", "A Visit to Cambridge",
                    "An inspiring encounter between Firdaus Kanga and Stephen Hawking.", "Key Concept: Two differently-abled individuals discuss life, travel, and courage.", R.drawable.ic_book_icon,
                    "Two differently-abled individuals discuss life, travel, and courage.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Hawking shares that the 'disabled Olympics' are a waste of time.", "Note: A lesson that the body may be confined, but the mind roams free.", R.drawable.ic_sparkle,
                    "A lesson that the body may be confined, but the mind roams free.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Stephen Hawking: Famous theoretical physicist who suffered from ALS (motor neuron disease).", "Shared Experience: Both Kanga and Hawking use wheelchairs; they understand the struggle of being 'different'.", "Metaphor: The body is a 'lantern' whose walls are worn thin, but the 'light' (soul) shines bright.", "Advice: Hawking tells the disabled to concentrate on what they are good at.", "Impact: The meeting leaves Kanga stronger and more inspired by Hawking's 'incandescent' personality.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "A Short Monsoon Diary" -> createFourPages("8", "English", 
                    "Grade 8 English - A Short Monsoon Diary", "A Short Monsoon Diary",
                    "Excerpts from Ruskin Bond's diary about the Mussoorie monsoon.", "Key Concept: Vivid descriptions of the silent mist, leeches, and blooming flowers.", R.drawable.ic_book_icon,
                    "Vivid descriptions of the silent mist, leeches, and blooming flowers.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "The rain brings both melancholy and vibrant life to the hills.", "Note: A beautiful portrait of nature's changing moods through the seasons.", R.drawable.ic_sparkle,
                    "A beautiful portrait of nature's changing moods through the seasons.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Nature Imagery: Silent mist (melancholy), scarlet minivets, drongos, and paradise flycatchers.", "Season: Beginning in late June, ending in late March with hailstones.", "Mood: The monsoon mist is described as a 'blanket of silence' that conceals the hills.", "Wildlife: The rain brings out leeches, leopards, and several species of birds.", "Style: Personal diary entries that capture the beauty of the Garhwal Himalayas.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Great Stone Face I" -> createFourPages("8", "English", 
                    "Grade 8 English - The Great Stone Face I", "The Great Stone Face I",
                    "Part 1 of Nathaniel Hawthorne's classic tale.", "Key Concept: A boy named Ernest grows up admiring a mountain face.", R.drawable.ic_book_icon,
                    "A boy named Ernest grows up admiring a mountain face.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Prophecy says a great man resembling the face will return to the valley.", "Note: Ernest waits, realizing that true greatness is often quiet and humble.", R.drawable.ic_sparkle,
                    "Ernest waits, realizing that true greatness is often quiet and humble.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Prophecy: Someone would be born in the valley who would resemble the Great Stone Face.", "Ernest: A simple, diligent, and thoughtful boy who lives in the valley.", "Gathergold: A rich merchant thought to be the one, but he lacks the 'kindness' of the Face.", "Old Blood-and-Thunder: A famous general, also rejected by Ernest as he lacks the 'gentleness'.", "Allegory: The mountain face represents ideal human virtues like wisdom and benevolence.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Great Stone Face II" -> createFourPages("8", "English", 
                    "Grade 8 English - The Great Stone Face II", "The Great Stone Face II",
                    "Part 2 concludes Ernest's lifelong wait.", "Key Concept: Years pass, and Ernest becomes an old, wise, and respected man.", R.drawable.ic_book_icon,
                    "Years pass, and Ernest becomes an old, wise, and respected man.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "A poet visits and recognizes that Ernest himself is the Great Stone Face.", "Note: A testament to living a life of truth, simplicity, and goodness.", R.drawable.ic_sparkle,
                    "A testament to living a life of truth, simplicity, and goodness.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("The Poet: A famous writer who returns to the valley and recognizes Ernest's greatness.", "Wisdom: Ernest's simple life has made him wiser than the most educated men.", "The Reveal: While Ernest is speaking to the people, the Poet exclaims that Ernest resembles the Face.", "Humility: Even after being recognized, Ernest still hopes for someone greater to come.", "Theme: True greatness is not found in fame or wealth, but in a life of service and character.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                else -> getFallbackPages(grade, "English", chapter)
            }
            "9" -> when (chapter) {
                "The Fun They Had" -> createFourPages("9", "English", 
                    "Grade 9 English - The Fun They Had", "The Fun They Had",
                    "Life in the future with mechanical teachers.", "Key Concept: Margie and Tommy find an old real book about schools of the past.", R.drawable.ic_book_icon,
                    "Margie and Tommy find an old real book about schools of the past.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "The joy of learning together in a physical building.", "Note: A comparison between future and past educational systems.", R.drawable.ic_sparkle,
                    "A comparison between future and past educational systems.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Setting: The year 2157, where schooling consists of students learning alone at home with a mechanical teacher (robot) on a screen.", "Story: Tommy finds a 'real' old-fashioned book in his attic. Margie is amazed by the concept of human teachers and kids learning together in a shared building.", "Margie's Struggles: Margie hates the mechanical teacher, especially the slot where she has to put homework. Her performance in geography was declining until the County Inspector fixed the robot's hardware.", "The Fun They Had: Margie imagines that kids in the past must have loved school because they could help each other with homework and play together.", "Core Message: Social interaction and the human touch are vital for education; technological advancement shouldn't replace the joy of collaborative learning.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Sound of Music" -> createFourPages("9", "English", 
                    "Grade 9 English - The Sound of Music", "The Sound of Music",
                    "Evelyn Glennie's journey to becoming a world-class percussionist.", "Key Concept: Bismillah Khan and the history of Shehnai.", R.drawable.ic_book_icon,
                    "Bismillah Khan and the history of Shehnai.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Overcoming disabilities with passion and hard work.", "Note: The transformative power of music.", R.drawable.ic_sparkle,
                    "The transformative power of music.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Evelyn Glennie: Profoundly deaf but 'hears' music through her body.", "Ron Forbes: Percussionist who recognized Evelyn's talent and encouraged her.", "Ustad Bismillah Khan: Brought the Shehnai to the classical stage; Bharat Ratna winner.", "Shehnai Origin: Improved version of 'Pungi'; played in royal courts and temples.", "Message: Determination and hard work can overcome any physical barrier.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Little Girl" -> createFourPages("9", "English", 
                    "Grade 9 English - The Little Girl", "The Little Girl",
                    "Kezia's relationship with her strict father.", "Key Concept: A misunderstanding leads to her being punished.", R.drawable.ic_book_icon,
                    "A misunderstanding leads to her being punished.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Discovering her father's soft heart when she is scared at night.", "Note: A story about overcoming fear and building family bonds.", R.drawable.ic_sparkle,
                    "A story about overcoming fear and building family bonds.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Kezia: A small girl who is terrified of her 'giant-like' father.", "The Incident: Kezia unknowingly tears up her father's important speech to make a pin-cushion.", "Change of Heart: When left alone during her mother's illness, her father comforts her.", "The Macdonalds: The neighbors who represent the playful, affectionate side of fatherhood.", "Theme: Understanding parents and the hidden love behind strict discipline.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "A Truly Beautiful Mind" -> createFourPages("9", "English", 
                    "Grade 9 English - A Truly Beautiful Mind", "A Truly Beautiful Mind",
                    "A short biography of Albert Einstein.", "Key Concept: His childhood, marriage, and scientific discoveries.", R.drawable.ic_book_icon,
                    "His childhood, marriage, and scientific discoveries.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "His advocacy for world peace and nuclear disarmament.", "Note: A look at the humanitarian side of a genius scientist.", R.drawable.ic_sparkle,
                    "A look at the humanitarian side of a genius scientist.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Einstein: Born in 1879; didn't speak until 2.5 years old; called 'Brother Boring'.", "Scientific Achievements: General Theory of Relativity (E = mc²); Nobel Prize in 1921.", "Humanitarian Aspect: Wrote to President Roosevelt about the dangers of the atom bomb.", "World Citizen: Einstein campaigned for peace and democracy after the war.", "Title Meaning: Refers to his beautiful soul that cared for the whole of humanity.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Snake and the Mirror" -> createFourPages("9", "English", 
                    "Grade 9 English - The Snake and the Mirror", "The Snake and the Mirror",
                    "A humorous story about a doctor and a cobra.", "Key Concept: The doctor's vanity is checked by a life-threatening encounter.", R.drawable.ic_book_icon,
                    "The doctor's vanity is checked by a life-threatening encounter.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Beauty vs reality in a crisis.", "Note: Reflections on self-importance and survival.", R.drawable.ic_sparkle,
                    "Reflections on self-importance and survival.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("The Doctor: A homeopathic doctor who is vain about his looks and bachelor status.", "The Cobra: Represents a sudden, deadly danger that humbles the doctor.", "The Mirror: A symbol of vanity; funny moment when the snake seems to admire itself.", "Irony: The doctor was planning his grand wedding but had to run for his life with nothing.", "Tone: Humorous, light-hearted, and reflective.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "My Childhood" -> createFourPages("9", "English", 
                    "Grade 9 English - My Childhood", "My Childhood",
                    "Excerpts from A.P.J. Abdul Kalam's autobiography.", "Key Concept: Growing up in a secular environment in Rameswaram.", R.drawable.ic_book_icon,
                    "Growing up in a secular environment in Rameswaram.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "The influence of his parents and friends.", "Note: Themes of communal harmony and overcoming prejudice.", R.drawable.ic_sparkle,
                    "Themes of communal harmony and overcoming prejudice.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Dr. Kalam: Born into a middle-class Tamil family; father Jainulabdeen was wise and austere.", "Secularism: Kalam's best friends were from orthodox Hindu families; they shared everything.", "Sivasubramania Iyer: A science teacher who challenged social barriers and prejudice.", "The New Teacher: Tried to separate Kalam and Ramanadha Sastry based on religion; was rebuked.", "Values: Honesty, self-discipline, and faith in goodness inherited from his parents.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Reach for the Top" -> createFourPages("9", "English", 
                    "Grade 9 English - Reach for the Top", "Reach for the Top",
                    "Two-part story on Santosh Yadav and Maria Sharapova.", "Key Concept: Santosh's record-breaking Everest climbs.", R.drawable.ic_book_icon,
                    "Santosh's record-breaking Everest climbs.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Maria's sacrifices to reach world number one in tennis.", "Note: Determination, grit, and breaking stereotypes.", R.drawable.ic_sparkle,
                    "Determination, grit, and breaking stereotypes.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Santosh Yadav: Only woman to climb Everest twice; fought traditions to study and climb.", "Environmentalist: Santosh brought down 500kg of garbage from the Himalayas.", "Maria Sharapova: Siberian girl who moved to Florida at age 9 to train; reached No. 1 in 2005.", "Sacrifice: Maria lived away from her mother (Yelena) for 2 years due to visa issues.", "Theme: Unwavering desire to succeed and the mental toughness required for greatness.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Kathmandu" -> createFourPages("9", "English", 
                    "Grade 9 English - Kathmandu", "Kathmandu",
                    "Vikram Seth's visit to Pashupatinath and Baudhnath temples.", "Key Concept: Contrasting atmosphere of the two holy sites.", R.drawable.ic_book_icon,
                    "Contrasting atmosphere of the two holy sites.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "The flute seller and the universality of music.", "Note: A vivid travelogue detailing the sights and sounds of Kathmandu.", R.drawable.ic_sparkle,
                    "A vivid travelogue detailing the sights and sounds of Kathmandu.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Pashupatinath: Atmosphere of 'febrile confusion' – Hindus only, crowded, chaotic, holy.", "Baudhnath Stupa: Sense of 'stillness' and peace – Buddhist shrine with a large white dome.", "The Flute Seller: Represents the universal appeal of music that crosses all borders.", "Imagery: Vivid descriptions of narrow streets, small shrines, and busy marketplaces.", "Tone: Observant, philosophical, and evocative.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "If I Were You" -> createFourPages("9", "English", 
                    "Grade 9 English - If I Were You", "If I Were You",
                    "A suspenseful play between an intruder and Gerard.", "Key Concept: Gerard outwits a criminal who tries to steal his identity.", R.drawable.ic_book_icon,
                    "Gerard outwits a criminal who tries to steal his identity.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Presence of mind in dangerous situations.", "Note: A lesson on staying calm and resourceful under pressure.", R.drawable.ic_sparkle,
                    "A lesson on staying calm and resourceful under pressure.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Gerard: A playwright who uses his wit and storytelling skill to trap the intruder.", "The Intruder: A criminal who wants to kill Gerard and live as him to escape the police.", "The Trick: Gerard convinces the intruder that he too is a criminal being hunted.", "The Trap: Gerard pushes the intruder into a cupboard while pretending it's an exit.", "Theme: Intellectual superiority and quick thinking can defeat physical threats.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Beggar" -> createFourPages("9", "English", 
                    "Grade 9 English - The Beggar", "The Beggar",
                    "A story by Anton Chekhov about a beggar's transformation.", "Key Concept: Lushkoff, the beggar, is reformed by Olga's compassion.", R.drawable.ic_book_icon,
                    "Lushkoff, the beggar, is reformed by Olga's compassion.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Sergei believes his strictness worked, but it was Olga's kindness.", "Note: True change comes from selfless sacrifice and empathy.", R.drawable.ic_sparkle,
                    "True change comes from selfless sacrifice and empathy.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Lushkoff: A beggar who tells lies to get money; once a member of a Russian choir.", "Sergei: An advocate who tries to reform Lushkoff by making him chop wood.", "Olga: Sergei's cook who actually chops the wood for Lushkoff while weeping for his misery.", "Transformation: Lushkoff becomes a notary and stops drinking, crediting Olga's kindness for his change.", "Theme: Kindness and compassion are more powerful than strictness or logic.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                else -> getFallbackPages(grade, "English", chapter)
            }
            "10" -> when (chapter) {
                "A Letter to God" -> createFourPages("10", "English", 
                    "Grade 10 English - A Letter to God", "A Letter to God",
                    "Lencho's faith in God and the letter he writes.", "Concept: Faith can move mountains but should be balanced with reality.", R.drawable.ic_book_icon,
                    "The postmaster's kindness and the irony of the situation.", "Conflict between humans and nature.", R.drawable.ic_target,
                    "Irony and character depth.", "Lencho's letter.", R.drawable.ic_sparkle,
                    "Summary of Lencho's story.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Lencho: A hardworking farmer whose crops are destroyed by a hailstorm.", "Irony: Lencho calls the post-office employees 'a bunch of crooks', yet they were the ones who helped him.", "Metaphor: The raindrops are called 'new coins' (5 and 10 cents).", "Theme: Unquestioning faith in God and the complexity of human nature.", "Symbolism: The hailstones represent frozen pearls or a white salt-covered field.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Nelson Mandela: Long Walk to Freedom" -> createFourPages("10", "English", 
                    "Grade 10 English - Mandela", "Mandela",
                    "Excerpts from Mandela's autobiography.", "Concept: The struggle against apartheid in South Africa.", R.drawable.ic_book_icon,
                    "Inauguration ceremony and the dawn of democracy.", "Twin obligations of a man.", R.drawable.ic_target,
                    "The meaning of courage and freedom.", "Nelson's speech.", R.drawable.ic_sparkle,
                    "Summary of Mandela's journey.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Apartheid: A political system that separates people according to their race.", "Inauguration: May 10, 1994, at Union Buildings amphitheatre in Pretoria.", "Twin Obligations: To his family (personal) and to his people, community, and country (social).", "Courage: Not the absence of fear, but the triumph over it.", "Imagery: The 'rainbow gathering' of different races and the 'black-and-gold' jets.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Two Stories about Flying" -> createFourPages("10", "English", 
                    "Grade 10 English - Flying", "Flying",
                    "His First Flight and Black Aeroplane.", "Concept: Overcoming fear and mysterious guidance.", R.drawable.ic_book_icon,
                    "The seagull's first flight.", "The pilot in the storm and the black plane.", R.drawable.ic_target,
                    "Courage vs fear in flight.", "Mystery of the black plane.", R.drawable.ic_sparkle,
                    "Summary of flying stories.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("His First Flight: The young seagull conquers his fear through hunger and desperation.", "Black Aeroplane: The pilot (DS 088) is saved during a storm by a mysterious pilot without light.", "Personification: The sea is described as a 'vast green floor'.", "Symbolism: The 'Black Aeroplane' represents hope or a supernatural guardian in a crisis.", "Theme: Self-confidence (Seagull) and the existence of mystery in life (Pilot).", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "From the Diary of Anne Frank" -> createFourPages("10", "English", 
                    "Grade 10 English - Anne Frank", "Anne Frank",
                    "Life in hiding during the Holocaust.", "Concept: The importance of a true friend (her diary, Kitty).", R.drawable.ic_book_icon,
                    "School life and talkative nature.", "Relationship with family and teachers.", R.drawable.ic_target,
                    "Optimism in face of adversity.", "Anne's secret diary.", R.drawable.ic_sparkle,
                    "Summary of Anne's diary.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Kitty: The name Anne gave to her diary, treated as a true friend.", "Mr. Keesing: Anne's math teacher who punished her talkativeness with essays (e.g., 'Quack, Quack, Quack').", "Irony: Anne thought 'paper has more patience than people', which proved true as she could express everything to Kitty.", "Humor: Anne used wit to win over her strict teacher through her creative essays.", "Historical Background: WWII, Nazi occupation of the Netherlands, and the Jewish hiding experience.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Hundred Dresses – I" -> createFourPages("10", "English", 
                    "Grade 10 English - Dresses I", "Dresses I",
                    "Wanda Petronski and her 100 drawings.", "Concept: Bullying and social exclusion in school.", R.drawable.ic_book_icon,
                    "Peggy and Maddie's 'game' of teasing.", "Wanda's claim of having 100 dresses.", R.drawable.ic_target,
                    "Impact of mocking others.", "The drawing contest.", R.drawable.ic_sparkle,
                    "Summary of Part 1.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Wanda: A poor Polish girl from Boggins Heights who is constantly teased for her strange name.", "Peggy: The most popular girl who is not 'mean' but doesn't realize she is hurting Wanda.", "Maddie: Peggy's friend who feels guilty but is too afraid to stop the teasing.", "The Hundred Dresses: In reality, 100 beautiful drawings Wanda made for a contest.", "Settings: Boggins Heights (poor area) vs the regular school environment.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Hundred Dresses – II" -> createFourPages("10", "English", 
                    "Grade 10 English - Dresses II", "Dresses II",
                    "Wanda leaves school; her letter to the class.", "Concept: Regret and the power of forgiveness.", R.drawable.ic_book_icon,
                    "Maddie's guilt and search for Wanda.", "Wanda's gift of drawings to Peggy/Maddie.", R.drawable.ic_target,
                    "True friendship and empathy.", "Wanda's new life.", R.drawable.ic_sparkle,
                    "Summary of Part 2.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Jan Petronski: Wanda's father whose letter informs the school of the bullying and their departure.", "Maddie's Resolution: She vows never to stand by and watch others be teased again.", "The Gift: Wanda writes a letter gifting two specific drawings to Peggy and Maddie.", "Symbolism: The drawings are found to have the faces of the girls, showing Wanda liked them.", "Theme: Forgiveness and the realization that appearances can be deceiving.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Glimpses of India" -> createFourPages("10", "English", 
                    "Grade 10 English - India", "India",
                    "A Baker from Goa, Coorg, and Tea from Assam.", "Concept: India's rich cultural and regional diversity.", R.drawable.ic_book_icon,
                    "Portuguese influence on Goan baking.", "The martial spirit and landscape of Coorg.", R.drawable.ic_target,
                    "Legend of tea from Assam.", "Travel and discovery.", R.drawable.ic_sparkle,
                    "Summary of regional glimpses.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Pader: The traditional Goan village baker who is still a prosperous figure.", "Kodavu/Coorg: Known as the 'Land of Rolling Hills'; brave people, coffee, and spices.", "General Cariappa: The first Chief of the Indian Army, who was a Coorgi.", "Tea Legends: Chinese Emperor (leaves falling in water) and Bodhidharma (eyelids becoming tea plants).", "Vocabulary: Kabai (Baker's frock), Kuppia (Coorgi dress), Pranjol & Rajvir (characters).", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Mijbil the Otter" -> createFourPages("10", "English", 
                    "Grade 10 English - Mijbil", "Mijbil",
                    "Gavin Maxwell's experience with an otter pet.", "Concept: Human-animal bond and pet care.", R.drawable.ic_book_icon,
                    "Journey with Mijbil to London.", "Mijbil's playful and intelligent nature.", R.drawable.ic_target,
                    "Otters in the wild vs domestic.", "The pet's antics.", R.drawable.ic_sparkle,
                    "Summary of Mijbil's story.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Setting: Camusfearna (Scotland) and the Tigris marshes (Iraq).", "Lutrogale perspicillata maxwelli: The scientific name given to Mijbil's species.", "The Journey: Transporting the otter in a box on a flight, causing chaos and a near escape.", "Mij's Playfulness: Spending time in the bathroom playing with water (tap) and marbles.", "Theme: Responsibility towards pets and the unpredictable joy of having a wild animal as a companion.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Madam Rides the Bus" -> createFourPages("10", "English", 
                    "Grade 10 English - Valli", "Valli",
                    "An eight-year-old's first bus journey alone.", "Concept: Curiosity and the reality of life and death.", R.drawable.ic_book_icon,
                    "Valli's planning and saving money.", "The joy of the ride and the dead cow sight.", R.drawable.ic_target,
                    "Independence and growing up.", "The bus conductor's humor.", R.drawable.ic_sparkle,
                    "Summary of Valli's ride.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Valliammai (Valli): An 8-year-old with a strong desire to ride the bus to town.", "Planning: Saving 60 paise by resisting candy and toys; planning the timing while her mom slept.", "Contrast: The joy of seeing a running cow vs the sadness of seeing the same cow dead later.", "Epiphany: Understanding the cycle of life and death at a very young age.", "Setting: A small village to a nearby town bus route.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Sermon at Benares" -> createFourPages("10", "English", 
                    "Grade 10 English - Buddha", "Buddha",
                    "Gautama Buddha's first sermon and Kisa Gotami.", "Concept: Death is inevitable and grief is useless.", R.drawable.ic_book_icon,
                    "Gautama's enlightenment journey.", "The mustard seed lesson for Kisa Gotami.", R.drawable.ic_target,
                    "Suffering and the path to peace.", "Buddha's wisdom.", R.drawable.ic_sparkle,
                    "Summary of the sermon.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Siddhartha Gautama: Left royal life to seek enlightenment after seeing old age, sickness, and death.", "Kisa Gotami: A woman grieving for her dead son who visits the Buddha for medicine.", "The Task: Buddha asks her to bring mustard seeds from a house where no one has ever died.", "The Lesson: Kisa realizes that death is common to all; those who have been born must die.", "Philosophy: Peace of mind comes by surrendering all selfish desires and accepting the inevitable.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Proposal" -> createFourPages("10", "English", 
                    "Grade 10 English - Proposal", "Proposal",
                    "Anton Chekhov's play on Russian landowners.", "Concept: Marriage as an economic deal vs romance.", R.drawable.ic_book_icon,
                    "Lomov's hypochondria and Stepan's greed.", "Quarrels over Oxen Meadows and the dog.", R.drawable.ic_target,
                    "Satire on high-society marriages.", "The row between neighbors.", R.drawable.ic_sparkle,
                    "Summary of the play.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Characters: Stepan Chubukov, Natalya (his daughter), and Ivan Lomov (neighbor).", "Humor: Lomov comes to propose but ends up arguing over land (Oxen Meadows) and dogs (Guess vs Squeezer).", "Irony: Even after they 'accidentally' agree to the marriage, they continue their quarrels immediately.", "Satire: Mocks the social tendency to treat marriage as a property negotiation rather than love.", "Tone: Farce, noisy, and fast-paced comic drama.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "A Triumph of Surgery" -> createFourPages("10", "English", 
                    "Grade 10 English - Tricki", "Tricki",
                    "The story of an overfed dog and a vet's wisdom.", "Concept: Excess kindness can be harmful.", R.drawable.ic_book_icon,
                    "Mrs. Pumphrey's pampering of Tricki.", "Dr. Herriot's strict diet and exercise regime.", R.drawable.ic_target,
                    "Recovery without medicine.", "The pampered pet life.", R.drawable.ic_sparkle,
                    "Summary of Tricki's surgery.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Tricki: A small dog made dangerously obese by his rich owner's overfeeding.", "Mrs. Pumphrey: A wealthy, emotional lady who treats her pet with chocolates and wine.", "Dr. Herriot: A sensible veterinary surgeon who realizes Tricki needs no 'surgery', just a strict diet.", "Transformation: Tricki changes from a 'bloated sausage' to a 'lithe, hard-muscled animal'.", "Theme: Common sense is often more powerful than expensive medicine.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Thief's Story" -> createFourPages("10", "English", 
                    "Grade 10 English - Anil", "Anil",
                    "Hari Singh's transformation through trust.", "Concept: Trust and education can reform a criminal.", R.drawable.ic_book_icon,
                    "Hari's attempt to rob the trusting Anil.", "The impact of Anil's kindness and teaching.", R.drawable.ic_target,
                    "Character change and redemption.", "The rainy night decision.", R.drawable.ic_sparkle,
                    "Summary of the thief's story.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Hari Singh: A 15-year-old seasoned thief who uses a false name to gain trust.", "Anil: A kind, struggling writer who takes Hari in and promises to teach him to read and write.", "The Turning Point: Hari steals Anil's money but cannot board the train due to his conscience.", "Redemption: Hari returns the money and stays with Anil, choosing education over crime.", "Message: Education and kindness have the power to change a human heart.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                else -> getFallbackPages(grade, "English", chapter)
            }
            else -> getFallbackPages(grade, "English", chapter)
        }
    }

    private fun getSocialStudiesPages(grade: String, chapter: String): List<LessonContent> {
        return when (grade) {
            "8" -> when (chapter) {
                "How, When and Where" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Social Studies - How, When and Where", "How, When and Where",
                    "Introduction to modern Indian history.", "Key Concept: History is about changes that occur over time.", R.drawable.ic_book_icon,
                    "History is about changes that occur over time.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "James Mill divided history into Hindu, Muslim, and British periods.", "Note: We look at official records and other sources to understand the past.", R.drawable.ic_sparkle,
                    "We look at official records and other sources to understand the past.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("History and Dates: History is about changes that occur over time. It's not just about dates but about processes and transformations.", "James Mill's Periodization: In 1817, James Mill divided Indian history into three periods: Hindu, Muslim, and British, based on the religion of the rulers.", "Colonial Records: The British believed that the act of writing was important. Every instruction, plan, policy decision, and investigation had to be clearly written up.", "Official Records' Limitations: National Archives and museums preserve official records, but they don't always tell us what other people in the country felt.", "Surveys: The British carried out detailed surveys (botanical, zoological, archaeological) to know the country properly before administrative control.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "From Trade to Territory" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Social Studies - From Trade to Territory", "From Trade to Territory",
                    "How the British East India Company established power.", "Key Concept: Started with trade charters and the Battle of Plassey (1757).", R.drawable.ic_book_icon,
                    "Started with trade charters and the Battle of Plassey (1757).", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Policies like Subsidiary Alliance and Doctrine of Lapse expanded their rule.", "Note: The transition from traders to rulers of the Indian subcontinent.", R.drawable.ic_sparkle,
                    "The transition from traders to rulers of the Indian subcontinent.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Battle of Plassey (1757): The first major victory of the Company in India. It happened after Siraj-ud-Daulah was betrayed by Mir Jafar.", "Battle of Buxar (1764): After this battle, the British got the Diwani rights (revenue collection) for Bengal, Bihar, and Odisha.", "Subsidiary Alliance: A system by Lord Wellesley where Indian rulers had to keep British forces and pay for them, losing their independence.", "Doctrine of Lapse: A policy by Lord Dalhousie where if a ruler died without a male heir, the kingdom would pass to the British.", "Tipu Sultan: Known as the 'Tiger of Mysore', he used modern technology and powerful armies to fight the British until his death in 1799.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Ruling the Countryside" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Social Studies - Ruling the Countryside", "Ruling the Countryside",
                    "Impact of British rule on Indian agriculture and peasants.", "Key Concept: The Permanent Settlement, Munro System, and Ryotwari System.", R.drawable.ic_book_icon,
                    "The Permanent Settlement, Munro System, and Ryotwari System.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Cash crops like indigo became profitable for the British.", "Note: The Blue Rebellion (Indigo Revolt) by angry ryots in Bengal.", R.drawable.ic_sparkle,
                    "The Blue Rebellion (Indigo Revolt) by angry ryots in Bengal.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Colonial Agrarian Policies: The British introduced different land revenue systems to extract maximum profit from Indian agriculture.", "Permanent Settlement (1793): Introduced by Lord Cornwallis. Revenue was fixed permanently, and Rajas/Taluqdars were made Zamindars.", "Ryotwari System: Introduced in South India by Thomas Munro. Revenue settlement was made directly with the 'Ryots' (cultivators).", "Mahalwari System: Developed by Holt Mackenzie in North India. Revenue was collected from the 'Mahal' (village group).", "Indigo Rebellion (1859): Peasants in Bengal refused to grow indigo because it was exploitative and ruined the soil's fertility.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Tribal Diku" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Social Studies - Tribal Diku", "Tribal Diku",
                    "Tribal societies, Dikus (outsiders), and the vision of a Golden Age.", "Key Concept: Tribals relied on shifting cultivation, hunting, and gathering.", R.drawable.ic_book_icon,
                    "Tribals relied on shifting cultivation, hunting, and gathering.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "British forest laws disrupted their traditional way of life.", "Note: Birsa Munda led a rebellion against moneylenders and British officials.", R.drawable.ic_sparkle,
                    "Birsa Munda led a rebellion against moneylenders and British officials.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Tribal Societies: Many tribes lived in forests and relied on hunting, gathering, and shifting cultivation (Jhum).", "Dikus (Outsiders): The term used by tribals for moneylenders, traders, and British officials who exploited them.", "Birsa Munda: A visionary leader who led the 'Ulgulan' (Great Tumult) to restore the Munda 'Golden Age' and drive out Dikus.", "Forest Laws: The British declared forests as state property and restricted tribal entry, which threatened their traditional way of life.", "Colonial Impact: Tribes were forced into settled agriculture and low-wage labor, leading to widespread resistance across India.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "When People Rebel" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Social Studies - When People Rebel", "When People Rebel",
                    "The widespread Rebellion of 1857.", "Key Concept: Mutiny of sepoys sparked by the greased cartridges.", R.drawable.ic_book_icon,
                    "Mutiny of sepoys sparked by the greased cartridges.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Rulers, peasants, and tribals joined across North India.", "Note: Though suppressed, it led to the end of Company rule and direct Crown control.", R.drawable.ic_sparkle,
                    "Though suppressed, it led to the end of Company rule and direct Crown control.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Causes of 1857 Revolt: Economic exploitation, annexation policies (Doctrine of Lapse), and religious interference (greased cartridges).", "The Outbreak: Mangal Pandey was executed in Barrackpore. Sepoys in Meerut rebelled and marched to Delhi to declare Bahadur Shah Zafar as leader.", "Popular Participation: Not just soldiers, but Rajas, Nawabs, Peasants, and Zamindars joined the struggle across North and Central India.", "Key Leaders: Rani Lakshmibai of Jhansi, Nana Saheb of Kanpur, Begum Hazrat Mahal of Lucknow, and Bakht Khan.", "Consequences: The East India Company's rule ended, and the British Crown took direct control through the Government of India Act 1858.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Colonialism and the City" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Social Studies - Colonialism and the City", "Colonialism and the City",
                    "The story of an imperial capital - Delhi.", "Key Concept: How cities like Machlipatnam declined while Calcutta and Bombay grew.", R.drawable.ic_book_icon,
                    "How cities like Machlipatnam declined while Calcutta and Bombay grew.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "The demolition of Old Delhi (Shahjahanabad) after 1857.", "Note: The planning and building of New Delhi by Lutyens and Baker.", R.drawable.ic_sparkle,
                    "The planning and building of New Delhi by Lutyens and Baker.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Imperial Capital: De-urbanisation saw ports like Surat decline, while Presidency cities like Bombay and Calcutta grew.", "Old Delhi (Shahjahanabad): A city of canals, mansions (havelis), and beautiful gardens built by Shah Jahan in 1639.", "Post-1857 Changes: The British cleared gardens and built baracks in the Red Fort; half the city's population was cleared for safety.", "New Delhi Planning: Designed by Edward Lutyens and Herbert Baker; focused on hierarchy, lawns, and wide roads (unlike overcrowded Old Delhi).", "Modernity vs Tradition: New Delhi was built as a symbol of British power, whereas Old Delhi represented the Mughal past.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Weavers Iron and Factory" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Social Studies - Weavers Iron and Factory", "Weavers Iron and Factory",
                    "The story of Indian textiles and iron smelters under British rule.", "Key Concept: Indian cottons like chintz and calico were world-famous.", R.drawable.ic_book_icon,
                    "Indian cottons like chintz and calico were world-famous.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "The Industrial Revolution in Britain destroyed Indian crafts.", "Note: The rise of early Indian factories like TISCO in the early 20th century.", R.drawable.ic_sparkle,
                    "The rise of early Indian factories like TISCO in the early 20th century.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Indian Textiles: Before the Industrial Revolution, India was the world's largest producer of cotton textiles (Chintz, Calico, Muslin).", "Decline of Weavers: British machine-made cloth was cheaper, leading to the unemployment of millions of Indian handloom weavers.", "Tipu Sultan's Sword: Made of Wootz steel, which had high carbon content and could cut through armor, representing Indian metallurgical skill.", "Iron Smelters: Traditional Agaria communities in Central India lost their livelihood due to British forest laws and imported iron.", "Birth of TISCO: Jamsetji Tata and Dorabji Tata established the first major Indian steel plant in Jamshedpur (1912) during WWI.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Civilising the Native" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Social Studies - Civilising the Native", "Civilising the Native",
                    "British education policies in India.", "Key Concept: Orientalists like William Jones vs Anglicists like Macaulay.", R.drawable.ic_book_icon,
                    "Orientalists like William Jones vs Anglicists like Macaulay.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "English education was introduced to create a class of clerks.", "Note: Nationalist responses by Tagore (Shantiniketan) and Mahatma Gandhi.", R.drawable.ic_sparkle,
                    "Nationalist responses by Tagore (Shantiniketan) and Mahatma Gandhi.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Orientalists: Scholars like William Jones who admired Indian culture and believed education should be firmly rooted in it.", "Anglicists: Led by Thomas Macaulay, they mocked Indian knowledge and wanted English-medium education to create 'useful' subjects.", "Woods' Despatch (1854): Outlined the practical benefits of European learning (moral character, business skills) for Indians.", "Mahatma Gandhi's View: He believed Western education 'enslaved' Indians and created a sense of inferiority toward their own culture.", "Rabindranath Tagore: Founded Shantiniketan, believing education should be creative and take place in natural surroundings.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Women Caste and Reform" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Social Studies - Women Caste and Reform", "Women Caste and Reform",
                    "Social reform movements in the 19th and 20th centuries.", "Key Concept: Raja Rammohun Roy against Sati, Ishwarchandra Vidyasagar for widow remarriage.", R.drawable.ic_book_icon,
                    "Raja Rammohun Roy against Sati, Ishwarchandra Vidyasagar for widow remarriage.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Anti-caste movements led by Jyotirao Phule (Satyashodhak Samaj) and B.R. Ambedkar.", "Note: The struggle for equality profoundly shaped modern India.", R.drawable.ic_sparkle,
                    "The struggle for equality profoundly shaped modern India.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Women's Reformers: Raja Rammohun Roy (Sati abolition), Ishwarchandra Vidyasagar (Widow remarriage), and Rokeya Sakhawat Hossain.", "Caste Reformers: Jyotirao Phule (Gulamgiri book), Periyar (Self-Respect Movement), and Dr. B.R. Ambedkar (Temple Entry).", "Social Progress: Reformers used religious texts to argue for equality and challenged established social hierarchies.", "Nationalism and Reform: Early nationalists realized that social evils like untouchability and child marriage hindered national unity.", "Lower Caste Movements: Ghasidas (Satnami movement) and Narayana Guru (Sree Narayana Dharma Paripalana Yogam) fought for dignity.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Changing World of Visual Arts" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Social Studies - The Changing World of Visual Arts", "The Changing World of Visual Arts",
                    "New forms of art during the colonial period.", "Key Concept: British artists brought realism, portraits, and picturesque landscape paintings.", R.drawable.ic_book_icon,
                    "British artists brought realism, portraits, and picturesque landscape paintings.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Indian artists like Raja Ravi Varma adapted western styles to Indian mythology.", "Note: The rise of nationalist art in Bengal focusing on indigenous techniques.", R.drawable.ic_sparkle,
                    "The rise of nationalist art in Bengal focusing on indigenous techniques.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Visual Arts in Colonial India: Art became a way to record and represent India under British rule, often reflecting European styles.", "Oil Painting and Realism: European artists brought techniques like oil on canvas to create 'realistic' portraits and scenic landscapes.", "Raja Ravi Varma: A pioneer who blended Western oil painting techniques with Indian mythological themes, making art accessible through prints.", "The Bengal School (Nationalist Art): Abanindranath Tagore rejected Western realism and looked to Japanese and Ajanta art for a new 'nationalist' style.", "Visual Records of Struggle: Art, photography, and caricatures were used during the freedom struggle to express resistance and nationalist fervor.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Resources" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Geography - Resources", "Resources",
                    "Types and conservation of resources.", "Key Concept: Natural, Human-made, and Human resources.", R.drawable.ic_book_icon,
                    "Natural, Human-made, and Human resources.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Sustainable use protects resources for future generations.", "Note: Value of a resource depends on utility and usability.", R.drawable.ic_sparkle,
                    "Value of a resource depends on utility and usability.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Concept of Resources: Anything that has utility and value is a resource. Some resources have economic value, while others have aesthetic value.", "Classification: Natural (from nature), Human-made (technology, buildings), and Human (people's skills and knowledge).", "Natural Resources: Renewables (solar, wind) can be replenished quickly; Non-renewables (coal, petroleum) take millions of years.", "Resource Conservation: Using resources carefully and giving them time to get renewed is essential for the future.", "Sustainable Development: Balancing the need to use resources and also conserving them for future generations (Sustainable Use).", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Land, Soil, Water" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Geography - Land & Soil", "Land & Soil",
                    "Major abiotic resources and their conservation.", "Key Concept: Land use, soil formation, and water cycle.", R.drawable.ic_book_icon,
                    "Land use, soil formation, and water cycle.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Multipurpose river projects management.", "Note: Forest belts and rainwater harvesting prevent degradation.", R.drawable.ic_sparkle,
                    "Forest belts and rainwater harvesting prevent degradation.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Land Resources: Only 30% of Earth's surface is land, and not all of it is habitable. Land use depends on topography, soil, and climate.", "Soil Formation: Soil is the thin layer of grainy substance covering the Earth. It takes hundreds of years to make just one centimeter of soil.", "Soil Degradation: Factors like deforestation, overgrazing, and overuse of chemical fertilizers lead to soil erosion and exhaustion.", "Water Crisis: Though Earth is 3/4 water, only 1% is fresh water available for human use. Pollution and overuse are major threats.", "Conservation Methods: Mulching, terrace farming, contour ploughing, and afforestation are key to preserving our land and soil resources.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Mineral and Power Resources" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Geography - Minerals", "Minerals",
                    "Types of minerals and energy sources.", "Key Concept: Extraction methods (mining, drilling) and distribution.", R.drawable.ic_book_icon,
                    "Extraction methods (mining, drilling) and distribution.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Conventional (Coal, Petroleum) vs Non-conventional (Solar, Wind).", "Note: Minerals are non-renewable; we must save them.", R.drawable.ic_sparkle,
                    "Minerals are non-renewable; we must save them.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Minerals: Naturally occurring substances with a definite chemical composition. They are distributed unevenly across the Earth's crust.", "Extraction: Mining (taking out minerals), Drilling (for oil/gas), and Quarrying (near the surface).", "Energy Resources: Conventional sources (Firewood, Coal, Petroleum, Natural Gas, Hydel Power) are in common use for a long time.", "Non-Conventional Sources: Renewables like Solar, Wind, Tidal, Geothermal, and Nuclear energy are eco-friendly alternatives.", "Mineral Conservation: Minerals are non-renewable. We must reduce wastage and recycle metals to ensure their availability in the future.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Agriculture" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Geography - Agriculture", "Agriculture",
                    "Types of farming and major crops.", "Key Concept: Subsistence and Commercial farming.", R.drawable.ic_book_icon,
                    "Subsistence and Commercial farming.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Green Revolution transformed Indian agriculture.", "Note: Organic farming uses natural manures and pesticides.", R.drawable.ic_sparkle,
                    "Organic farming uses natural manures and pesticides.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Types of Farming: Subsistence (for family needs) and Commercial (for profit). Shifting cultivation and nomadic herding are types of primitive subsistence.", "Major Crops: Rice (staple for many), Wheat (needs moderate temp), Millets (hardy crops), and Fibres (Cotton, Jute).", "Plantations: Large-scale commercial farming of tea, coffee, rubber, and spices (e.g., Tea in Assam, Coffee in Brazil).", "Agricultural Development: Efforts like the Green Revolution aimed to increase food security through high-yielding varieties (HYV).", "Organic Farming: Uses organic manure and natural pesticides; focuses on being chemicals-free and environmentally sustainable.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Industries" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Geography - Industries", "Industries",
                    "Secondary activities: Raw materials to products.", "Key Concept: Classification by size, ownership, and raw materials.", R.drawable.ic_book_icon,
                    "Classification by size, ownership, and raw materials.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Information Technology (IT) is a sunrise industry.", "Note: Industrial systems include inputs, processes, and outputs.", R.drawable.ic_sparkle,
                    "Industrial systems include inputs, processes, and outputs.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Industrial System: It consists of Inputs (raw materials, labor), Processes (conversion), and Outputs (finished goods).", "Classification: Based on raw materials (Agro, Mineral, Marine, Forest), size (Small, Large), and ownership (Public, Private, Joint).", "Iron and Steel: Known as the 'backbone' of modern industry as almost everything is made of or by steel.", "Cotton Textiles: One of the oldest industries. It flourished in Mumbai (1854) due to humid climate and port facilities.", "Information Technology (IT Hubs): Silicon Valley (California) and Bengaluru (Silicon Plateau of India) are global leaders.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Human Resources" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Geography - Human Resources", "Human Resources",
                    "People as the ultimate resource.", "Key Concept: Distribution, density, and growth of population.", R.drawable.ic_book_icon,
                    "Distribution, density, and growth of population.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Education and health decide the quality of people.", "Note: Patterns of population change across different countries.", R.drawable.ic_sparkle,
                    "Patterns of population change across different countries.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("People as Resources: A nation's greatest resource is its healthy, educated, and motivated people who develop resources.", "Population Distribution: Over 90% of the world's population lives on about 30% of the land surface (crowded vs sparse areas).", "Population Change: Birth rate, Death rate, and Migration (Emigration and Immigration) determine the growth of population.", "Population Pyramid: A graphical representation showing the age and sex composition of a country's population.", "Quality of Population: Education and health (life expectancy) are key factors that determine the economic productivity of a nation.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Indian Constitution" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Civics - Constitution", "Constitution",
                    "Why do we need a constitution?", "Key Concept: Key features like Federalism and Separation of Powers.", R.drawable.ic_book_icon,
                    "Key features like Federalism and Separation of Powers.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Fundamental Rights protect citizens against state power.", "Note: Sovereignty means people have the supreme right to make decisions.", R.drawable.ic_sparkle,
                    "Sovereignty means people have the supreme right to make decisions.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Why a Constitution?: It lays down the ideals that form the basis of the sort of country that we as citizens aspire to live in.", "Federalism: Existence of more than one level of government in the country (Center, State, and Panchayati Raj).", "Parliamentary System: The people of India have a direct role in electing their representatives; the executive is accountable to the legislature.", "Separation of Powers: Three organs of government—Legislature (law-making), Executive (implementing), and Judiciary (legal systems).", "Fundamental Rights: Called the 'Conscience' of the Constitution; they protect citizens against the arbitrary exercise of state power.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Understanding Secularism" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Civics - Secularism", "Secularism",
                    "Separation of religion from the State.", "Key Concept: Why it is important for democracy.", R.drawable.ic_book_icon,
                    "Why it is important for democracy.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Indian secularism: Principled distance from all religions.", "Note: Freedom to interpret religious teachings differently.", R.drawable.ic_sparkle,
                    "Freedom to interpret religious teachings differently.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Understanding Secularism: It is the separation of religion from the State. This ensures that the State does not favor any one religion.", "Protection of Minority: Secularism prevents the 'tyranny of the majority' and protects the religious freedom of individuals.", "Freedom to Exit: Individuals have the freedom to leave one religion and embrace another (freedom of conscience).", "Indian vs. US Secularism: In India, the State can intervene in religious matters for the sake of equality (e.g., banning untouchability).", "Preamble and Secularism: The word 'Secular' was added to the Preamble to reinforce this core constitutional value.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Why do we need a Parliament?" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Civics - Parliament", "Parliament",
                    "People's participation in decision-making.", "Key Concept: Roles of Rajya Sabha (upper) and Lok Sabha (lower).", R.drawable.ic_book_icon,
                    "Roles of Rajya Sabha (upper) and Lok Sabha (lower).", "Example: Look up your textbook.", R.drawable.ic_target,
                    "The role of the opposition in a healthy democracy.", "Note: Elections allow people to choose their representatives.", R.drawable.ic_sparkle,
                    "Elections allow people to choose their representatives.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("People and Representatives: The people choose their representatives through elections, and these representatives form the Parliament.", "Role of Parliament: To select the national government, to control and inform the government, and to make laws for the country.", "Two Houses: Rajya Sabha (Council of States, represents states) and Lok Sabha (House of the People, directly elected).", "Question Hour: A mechanism through which MPs can elicit information about the working of the government and highlight shortcomings.", "Coalition Government: When no single party gets a majority, different parties join together to form a government, reflecting varied interests.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Understanding Laws" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Civics - Laws", "Laws",
                    "Rule of law: Everyone is equal before the law.", "Key Concept: How new laws come into being (e.g., Domestic Violence Act).", R.drawable.ic_book_icon,
                    "How new laws come into being (e.g., Domestic Violence Act).", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Controversial and unpopular laws can be challenged by citizens.", "Note: The Constitution is the supreme law of the land.", R.drawable.ic_sparkle,
                    "The Constitution is the supreme law of the land.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Rule of Law: The principle that all laws apply equally to all citizens and no one is above the law, regardless of power or position.", "Colonial Law: British law was often arbitrary and oppressive (e.g., Sedition Act of 1870), which Indian nationalists fought to change.", "Law Making: The Parliament introduces bills which, after discussion and approval by both houses and the President, become Acts.", "Unpopular Laws: Citizens can express their opposition to laws that they feel are unfair or unconstitutional through protests and public debate.", "Civil vs Criminal Law: Criminal law deals with offenses against society (theft, murder); Civil law deals with disputes between individuals (property, marriage).", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Judiciary" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Civics - Judiciary", "Judiciary",
                    "Roles and independence of the judiciary.", "Key Concept: Supreme Court, High Courts, and Subordinate Courts.", R.drawable.ic_book_icon,
                    "Supreme Court, High Courts, and Subordinate Courts.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Judicial review allows courts to strike down unconstitutional laws.", "Note: PIL (Public Interest Litigation) ensures access to justice for all.", R.drawable.ic_sparkle,
                    "PIL (Public Interest Litigation) ensures access to justice for all.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Independent Judiciary: Courts are not under the control of the government; this ensures that they can act fairly and protect citizens' rights.", "Structure of Courts: Supreme Court (at the top in Delhi), High Courts (in states), and Subordinate/District Courts.", "Judicial Review: The power of the court to strike down a law passed by Parliament if it believes the law violates the Constitution.", "Enforcing Fundamental Rights: Any citizen can approach the court if they believe their fundamental rights are being violated (e.g., Article 21 - Right to Life).", "Public Interest Litigation (PIL): A mechanism where any person or organization can file a case for those whose rights are being violated but cannot afford legal aid.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Criminal Justice System" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Civics - Justice System", "Justice System",
                    "Players: Police, Public Prosecutor, Defense, and Judge.", "Key Concept: Fair trial and Article 21 (Right to Life).", R.drawable.ic_book_icon,
                    "Fair trial and Article 21 (Right to Life).", "Example: Look up your textbook.", R.drawable.ic_target,
                    "The role of the police is to investigate, not to punish.", "Note: Everyone is presumed innocent until proven guilty.", R.drawable.ic_sparkle,
                    "Everyone is presumed innocent until proven guilty.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("FIR (First Information Report): Document prepared by police when they receive info about a crime.", "Arrest: Police must inform the person of the reason and show an Arrest Memo.", "D.K. Basu Guidelines: Rules police must follow during arrest and interrogation.", "Charge Sheet: Document filed by police in court after completing an investigation.", "Cross-examination: Questioning of a witness by the opposing side to test their testimony.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Understanding Marginalisation" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Civics - Marginalisation", "Marginalisation",
                    "Groups excluded from the mainstream (Adivasis, Muslims).", "Key Concept: Economic, social, and political factors of exclusion.", R.drawable.ic_book_icon,
                    "Economic, social, and political factors of exclusion.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Stereotypes can lead to discrimination and loss of opportunity.", "Note: Access to education and land is crucial for empowerment.", R.drawable.ic_sparkle,
                    "Access to education and land is crucial for empowerment.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Marginalisation: Being forced to the 'margins' of society, excluded from social, economic, and political benefits based on identity.", "Adivasis: Meaning 'original inhabitants'; tribes who have lived in close association with forests and have their own distinct cultures.", "Stereotyping: The practice of labeling a group based on narrow ideas (e.g., Adivasis are 'exotic' or 'primitive'), which leads to discrimination.", "Minorities and Secularism: The Constitution provides safeguards for religious and linguistic minorities to protect their culture and prevent majority tyranny.", "Ghettoisation: A process where social marginalisation leads to physical separation, with people of a community living in isolated areas.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Confronting Marginalisation" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Civics - Empowerment", "Empowerment",
                    "Legal protections for marginalised groups.", "Key Concept: SC/ST Prevention of Atrocities Act (1989).", R.drawable.ic_book_icon,
                    "SC/ST Prevention of Atrocities Act (1989).", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Social reform movements and the role of the government.", "Note: Fighting for dignity and equality is a continuous struggle.", R.drawable.ic_sparkle,
                    "Fighting for dignity and equality is a continuous struggle.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Constitutional Protections: Fundamental Rights, especially Article 17 (Abolition of Untouchability), are tools for marginalized groups to fight discrimination.", "Reservation Policy: A system of providing seats in educational institutions and government jobs to SCs, STs, and OBCs to ensure representation.", "Atrocities Act (1989): This law was enacted to protect SCs and STs from humiliating and violent crimes and to ensure their dignity.", "Adivasi Struggles: Tribes fight for their land rights guaranteed under the Constitution, resisting eviction by industries and the State.", "Manual Scavenging: A dehumanizing practice officially banned by law; activists and courts continue to push for the total eradication of such labor.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Public Facilities" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Civics - Public Facilities", "Public Facilities",
                    "Essential services like water, health, and transport.", "Key Concept: The government's role in providing these services.", R.drawable.ic_book_icon,
                    "The government's role in providing these services.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Water is a fundamental right. Privatization challenges.", "Note: Access should be affordable and of good quality for all.", R.drawable.ic_sparkle,
                    "Access should be affordable and of good quality for all.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Public Facility: Shared service provided for the benefit of the community (e.g., schools, hospitals).", "Article 21: Supreme Court has ruled that right to water is part of the Right to Life.", "Sanitation: Safe disposal of human waste to prevent disease (e.g., Sulabh International).", "Universal Access: Goal that everyone has access to a facility regardless of their location or income.", "Subsidy: Financial aid provided by the government to make a facility affordable to the poor.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Law and Social Justice" -> createFourPages("8", "Social Studies", 
                    "Grade 8 Civics - Social Justice", "Social Justice",
                    "Protecting workers and consumers from exploitation.", "Key Concept: Minimum Wages Act and environmental laws.", R.drawable.ic_book_icon,
                    "Minimum Wages Act and environmental laws.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "Bhopal Gas Tragedy (1984): A case of corporate negligence.", "Note: The right to a clean environment is a fundamental right.", R.drawable.ic_sparkle,
                    "The right to a clean environment is a clean environment.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("Minimum Wage: The lowest pay that can be legally paid to a worker.", "Enforcement: Laws are useless if the government does not ensure they are followed.", "Bhopal Gas Tragedy: Leak of Methyl Isocyanate (MIC) from Union Carbide plant killed thousands.", "Corporate Liability: Responsibility of companies for damage caused by their negligence.", "Sustainable Development: Balancing economic growth with environmental protection and social equity.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                else -> getFallbackPages(grade, "Social Studies", chapter)
            }
            "9" -> when (chapter) {
                "The French Revolution" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - French Rev", "French Rev",
                    "The fall of the Bastille and the end of social estates.", "Concept: Liberty, Equality, and Fraternity.", R.drawable.ic_book_icon,
                    "The Reign of Terror and Napoleon's rise.", "The Declaration of the Rights of Man.", R.drawable.ic_target,
                    "Impact on global democratic ideals.", "Women in the revolution.", R.drawable.ic_sparkle,
                    "Summary of French Revolution.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Storming of Bastille: On 14 July 1789, a mob stormed the Bastille prison, symbolizing the beginning of the French Revolution and the end of royal tyranny.", "Social Structure: French society was divided into three estates: Clergy (1st), Nobility (2nd), and Third Estate (peasants, workers, merchants) who paid all taxes.", "Subsistence Crisis: An extreme situation where the basic means of livelihood are endangered, caused by bad harvests and rising bread prices.", "Reign of Terror: The period (1793-1794) under Robespierre where 'enemies' of the republic were guillotined; it ended with his own execution.", "Legacy: The ideas of liberty and democratic rights were the most important legacy of the French Revolution, spreading from France to the rest of Europe.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Socialism in Europe" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Russian Rev", "Russian Rev",
                    "The rise of socialist ideas in Europe.", "Concept: The October Revolution and the birth of USSR.", R.drawable.ic_book_icon,
                    "Stalin's collectivization programme.", "The Civil War and transformation of society.", R.drawable.ic_target,
                    "Impact on the world labor movement.", "The Feb Revolution.", R.drawable.ic_sparkle,
                    "Summary of Russian Revolution.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Liberals vs Radicals vs Conservatives: Different political groups with varying views on social change.", "Karl Marx: Author of 'Das Kapital' and 'Communist Manifesto'; father of modern socialism.", "Bloody Sunday (1905): Procession of workers led by Father Gapon was attacked, sparking the revolution.", "October Revolution (1917): Bolsheviks led by Lenin overthrew the provisional government.", "Stalin: Imposed collectivization of farms and planned economy (Five Year Plans) after Lenin.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Nazism and the Rise of Hitler" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Nazism", "Nazism",
                    "The aftermath of WWI and the Weimar Republic.", "Concept: Hitler's rise to power and ideology.", R.drawable.ic_book_icon,
                    "The Holocaust and crimes against humanity.", "Youth and women in Nazi Germany.", R.drawable.ic_target,
                    "Propaganda and control techniques.", "The racial state.", R.drawable.ic_sparkle,
                    "Summary of Nazism.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Treaty of Versailles (1919): Harsh and humiliating peace treaty imposed on Germany after WWI.", "Enabling Act (1933): Established Hitler as a dictator, giving him power to sideline Parliament.", "Ghettoization/Extermination: Stages of the Holocaust where Jews were isolated then sent to gas chambers.", "propaganda: Use of films, posters, and speeches by Goebbels to spread Nazi ideology.", "Lebensraum: Hitler's ideology of 'Living Space' – acquiring new territories for the Nordic Aryans.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Forest Society and Colonialism" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Forests", "Forests",
                    "Why deforestation happens and how colonialism played a role.", "Concept: Rebellions in the forest (Bastar, Java).", R.drawable.ic_book_icon,
                    "Rebellions in the forest (Bastar, Java).", "Impact on tribal lives and the environment.", R.drawable.ic_target,
                    "Commercial forestry vs local needs.", "Forest laws impact.", R.drawable.ic_sparkle,
                    "Summary of forests story.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Scientific Forestry: Practice of cutting natural forests and replacing them with one type of tree (monoculture).", "Brandis: German expert who set up the Indian Forest Service in 1864 and drafted the Forest Act.", "Bastar Rebellion (1910): Led by Dhurwas (e.g., Gunda Dhur) against the British forest reservation policy.", "Samin's Challenge (Java): Movement against the Dutch colonial forest laws in Indonesia.", "Scorched Earth Policy: Strategy used by the Dutch to destroy resources during WWII to prevent Japanese use.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Pastoralists in the Modern World" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Pastoralists", "Pastoralists",
                    "Pastoralism in India and Africa.", "Concept: How colonial rule affected pastoral movements.", R.drawable.ic_book_icon,
                    "How colonial rule affected pastoral movements.", "Environmental changes and the future.", R.drawable.ic_target,
                    "Guijar Bakarwals, Raikas, and Maasai.", "Mobility and adaptation.", R.drawable.ic_sparkle,
                    "Summary of pastoral life.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Bhabar: Dry forested area at the foothills of Garhwal and Kumaun used by pastoralists.", "Bugyal: High-altitude mountain meadows where Gujjar Bakarwals graze their sheep during summer.", "Grazing Tax: Imposed by the British on pastoralists for every animal they took to pastures.", "Maasailand: Traditional territory in East Africa divided between Kenya and Tanganyika by colonial powers.", "Mobility: Seasonal movement (Transhumance) is crucial for the survival of both pastoralists and their herds.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Size and Location of India" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - India Size", "India Size",
                    "India's location in the world and its geographical size.", "Concept: Standard Meridian and its significance.", R.drawable.ic_book_icon,
                    "India and its neighbors.", "Latitudinal and Longitudinal extent.", R.drawable.ic_target,
                    "Time zones in India.", "Strategic location.", R.drawable.ic_sparkle,
                    "Summary of India size.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Location: Completely in Northern Hemisphere (8°4'N to 37°6'N) and Eastern Hemisphere (68°7'E to 97°25'E).", "Size: Total area 3.28 million sq. km (2.4% of world's area). 7th largest country.", "Standard Meridian (82°30'E): Passing through Mirzapur (UP); used to determine Indian Standard Time (IST).", "Land Boundary: Approx 15,200 km; Coastline: Approx 7,516.6 km (including islands).", "Neighbors: Pakistan, Afghanistan (NW), China, Nepal, Bhutan (N), Myanmar, Bangladesh (E), Sri Lanka, Maldives (S).", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Physical Features of India" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Physical India", "Physical India",
                    "Major physiographic divisions of India.", "Concept: The Himalayas, Northern Plains, and the Plateau.", R.drawable.ic_book_icon,
                    "Islands and the Coastal Plains.", "Plate tectonics and formation.", R.drawable.ic_target,
                    "Indian deserts and peninsulas.", "Formation of landforms.", R.drawable.ic_sparkle,
                    "Summary of physical India.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("The Himalayas: Young fold mountains; 3 ranges: Himadri (Great), Himachal (Lesser), Shiwaliks (Outer).", "Northern Plains: Formed by Indus, Ganga, and Brahmaputra; regions: Bhabar, Terai, Bhangar, Khadar.", "Peninsular Plateau: Oldest landmass; divisions: Central Highlands and Deccan Plateau.", "Indian Desert: Arid region with low rainfall (<150mm/yr) and sand dunes (Barchans).", "Lakshadweep/Andaman: Coral origin islands (Lakshadweep) vs volcanic origin (Andaman and Nicobar).", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Drainage" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Rivers", "Rivers",
                    "The Himalayan and Peninsular river systems.", "Concept: Importance of rivers in the economy.", R.drawable.ic_book_icon,
                    "Lakes and their types.", "River pollution and conservation.", R.drawable.ic_target,
                    "Major drainage basins.", "River life cycles.", R.drawable.ic_sparkle,
                    "Summary of drainage.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Himalayan Rivers: Perennial (Indus, Ganga, Brahmaputra); source: mountain Glaciers.", "Peninsular Rivers: Seasonal (Narmada, Tapi, Mahanadi, Godavari, Krishna, Kaveri); source: Western Ghats/Plateau.", "Drainage Basin: Area drained by a single river system; Water Divide: High area separating two basins.", "Wular Lake (J&K): Largest freshwater lake in India, formed by tectonic activity.", "Namami Gange: Massive project for Ganga rejuvenation and cleaning.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Climate" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Climate", "Climate",
                    "Climate vs Weather; India's monsoon type climate.", "Concept: Factors affecting India's climate.", R.drawable.ic_book_icon,
                    "Factors affecting India's climate.", "The onset and withdrawal of the monsoon.", R.drawable.ic_target,
                    "Different seasons in India.", "Jet streams and pressure.", R.drawable.ic_sparkle,
                    "Summary of climate.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Monsoon: Seasonal reversal in wind direction; derived from Arabic 'Mausim'.", "ITCZ (Inter Tropical Convergence Zone): Low-pressure belt at the equator that shifts with the sun.", "Jet Streams: High-speed winds in the upper atmosphere affecting weather patterns.", "El Nino: Warm ocean current off Peru that weakens the Indian monsoon.", "Coriolis Force: Apparent force caused by Earth's rotation, deflecting winds right in N. Hemisphere.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Natural Vegetation and Wildlife" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Wildlife", "Wildlife",
                    "Types of forests in India.", "Concept: Factors affecting vegetation.", R.drawable.ic_book_icon,
                    "Conservation of plants and animals.", "UNESCO biosphere reserves.", R.drawable.ic_target,
                    "Flora and fauna diversity.", "Biodiversity hotspots.", R.drawable.ic_sparkle,
                    "Summary of wildlife.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Tropical Evergreen: High rainfall (>200cm); ebony, mahogany, rosewood.", "Tropical Deciduous (Monsoon): Rain (70-200cm); teak, sal, peepal, neem.", "Montane: Found in mountains; silver fir, pines, deodar.", "Wildlife Protection Act (1972): Legal framework for conservation of animal species.", "Biosphere Reserves: 18 in India (e.g., Nilgiri, Sunderbans) to protect entire ecosystems.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Population" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Population", "Population",
                    "Size, distribution, and growth of India's population.", "Concept: Characteristics: age, sex ratio, literacy.", R.drawable.ic_book_icon,
                    "National Population Policy.", "Migration and its causes.", R.drawable.ic_target,
                    "Population as an asset.", "Demographic trends.", R.drawable.ic_sparkle,
                    "Summary of population.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Census: Official counting of population, every 10 years (latest 2011).", "Density: India's avg density is 382 persons/sq km (2011). Bihar is highest, Arunachal lowest.", "Sex Ratio: Number of females per 1000 males (India: 943 in 2011).", "Literacy Rate: Pct of population (7+ yrs) who can read and write with understanding.", "Demographic Dividend: Economic growth potential due to a larger working-age population.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "What is Democracy? Why Democracy?" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Democracy", "Democracy",
                    "Defining democracy: Of, by, and for the people.", "Concept: Features and challenges of democracy.", R.drawable.ic_book_icon,
                    "Comparing democratic and non-democratic stats.", "Arguments for and against democracy.", R.drawable.ic_target,
                    "Broader meaning of democracy.", "Democratic decision making.", R.drawable.ic_sparkle,
                    "Summary of democracy.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Key Feature: Final decision-making power rests with those elected by the people.", "Rule of Law: Everyone, including leaders, must follow the laws; rights must be protected.", "One Person, One Vote: Every adult citizen must have one vote and each vote must have one value.", "Accountability: Democratic governments are accountable to the people and can be changed.", "Limitations: Potential for delay, corruption, and the possibility of poor decisions by the majority.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Constitutional Design" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Constitution", "Constitution",
                    "The making of the Indian Constitution.", "Concept: Preamble and key constitutional values.", R.drawable.ic_book_icon,
                    "The role of the Constituent Assembly.", "Lessons from South Africa's struggle.", R.drawable.ic_target,
                    "Amending the constitution.", "Fundamental rights overview.", R.drawable.ic_sparkle,
                    "Summary of constitutional design.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Preamble: The introductory statement expressing the core values (Sovereign, Socialist, Secular, Democratic, Republic).", "Drafting Committee: Led by Dr. B.R. Ambedkar; took nearly 3 years to complete (adopted Nov 26, 1949).", "Values: Justice, Liberty, Equality, and Fraternity.", "South Africa: Inspiration from Nelson Mandela's fight against Apartheid.", "Rigidity vs Flexibility: Can be amended to keep up with changing times (Constitutional Amendments).", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Electoral Politics" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Elections", "Elections",
                    "Why do we need elections?", "Concept: The process of voting and counting.", R.drawable.ic_book_icon,
                    "Voter's list and election campaign.", "Code of Conduct and EC's role.", R.drawable.ic_target,
                    "Challenges to free and fair elections.", "Reservation of seats.", R.drawable.ic_sparkle,
                    "Summary of electoral politics.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Voter's List: List of all individuals eligible to vote in an election.", "Constituency: Area from which a representative is elected (543 for Lok Sabha).", "Election Commission (EC): Independent body that conducts free and fair elections in India.", "Code of Conduct: Set of rules for candidates and parties during elections.", "Universal Adult Franchise: Right of all adults (18+) to vote without discrimination.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Story of Village Palampur" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Palampur", "Palampur",
                    "Factors of production: Land, Labor, Capital.", "Concept: Farming and non-farming activities.", R.drawable.ic_book_icon,
                    "Green Revolution and its impact.", "Sustainability of land.", R.drawable.ic_target,
                    "Labor distribution in villages.", "Small scale manufacturing.", R.drawable.ic_sparkle,
                    "Summary of Palampur.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Factors of Production: Land, Labor, Physical Capital (Fixed & Working), and Human Capital.", "Multiple Cropping: Growing more than one crop on the same piece of land during the year.", "Green Revolution: Use of HYV seeds, chemical fertilizers, and irrigation to increase yield (esp. wheat & rice).", "Non-Farming Activities: Dairy, small-scale manufacturing, shopkeeping, and transport.", "Yield: Measure of crop produced on a given piece of land during a single season.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "People as Resource" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Human Capital", "Human Capital",
                    "Human resource as capital: Education and Health.", "Concept: Role of health in productivity.", R.drawable.ic_book_icon,
                    "Unemployment types and impact.", "Case studies of Sakal and Vilas.", R.drawable.ic_target,
                    "Quality of population.", "Investment in human resources.", R.drawable.ic_sparkle,
                    "Summary of human capital.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Human Capital: Stock of skill and productive knowledge embodied in people.", "Investment: Spending on education, health, and training yields a higher rate of return in future.", "Unemployment Types: Seasonal (mostly rural), Disguised (more people than needed), and Educated (mostly urban).", "Asset vs Liability: Educated/Healthy people are assets; uneducated/unhealthy can be liabilities.", "Economic Activities: Primary (Agriculture), Secondary (Manufacturing), and Tertiary (Services).", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Poverty as a Challenge" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Poverty", "Poverty",
                    "Dimensions of poverty: Hunger, lack of shelter.", "Concept: Poverty line and estimation.", R.drawable.ic_book_icon,
                    "Vulnerability and social exclusion.", "Global poverty trends.", R.drawable.ic_target,
                    "Anti-poverty measures and challenges.", "Dimensions of vulnerability.", R.drawable.ic_sparkle,
                    "Summary of poverty.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Poverty Line: Minimum level of income or consumption needed to satisfy basic needs (approx Rs. 816/1000 in 2011).", "Social Exclusion: Process through which individuals/groups are excluded from facilities and benefits.", "Vulnerability: Measure of the probability of becoming or remaining poor in the future.", "Anti-poverty Schemes: MGNREGA (Employment), PMGY (Health/Edu), SGSY (Self-employment).", "Human Poverty: Broadening the concept beyond income to include education, health, and dignity.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Working of Institutions" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Institutions", "Institutions",
                    "How major policy decisions are taken.", "Concept: Parliament, Executive, and Judiciary.", R.drawable.ic_book_icon,
                    "Role of PM, Cabinet, and President.", "Supreme Court's power of judicial review.", R.drawable.ic_target,
                    "Political vs Permanent Executive.", "Significance of institutions in democracy.", R.drawable.ic_sparkle,
                    "Summary of institutions.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Parliament: Supreme legislative body consisting of President, Lok Sabha, and Rajya Sabha.", "Executive: Organ that implements the laws and policies (PM, Ministers, Civil Servants).", "Judiciary: Independent organ that interprets laws and protects fundamental rights.", "Office Memorandum: Communication issued by an appropriate authority stating the policy/decision of govt.", "Mandal Commission: Recommended 27% reservation for SEBC (OBC), leading to major political shifts.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Democratic Rights" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Rights", "Rights",
                    "Life without rights: Case studies.", "Concept: Rights in a democracy and Indian Constitution.", R.drawable.ic_book_icon,
                    "Fundamental Rights and their importance.", "Expanding scope of rights (RTI, RTE).", R.drawable.ic_target,
                    "How can we secure these rights?", "NHRC and international covenants.", R.drawable.ic_sparkle,
                    "Summary of democratic rights.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Fundamental Rights: Basic rights like Equality, Freedom, Protection against Exploitation, Culture/Edu, Constitutional Remedies.", "Article 32: Right to Constitutional Remedies; 'Heart and Soul' of the Constitution per Ambedkar.", "Rule of Law: Every citizen is equal before the law; no one is above the law.", "PIL (Public Interest Litigation): Allows any citizen to approach court for public cause.", "NHRC: National Human Rights Commission; independent body to protect human rights in India.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Food Security in India" -> createFourPages("9", "Social Studies", 
                    "Grade 9 Social Studies - Food Security", "Food Security",
                    "Availability, accessibility, and affordability of food.", "Concept: Buffer stock and Public Distribution System (PDS).", R.drawable.ic_book_icon,
                    "Role of cooperatives in food security.", "Challenges of hunger and malnutrition.", R.drawable.ic_target,
                    "Famine and seasonal hunger.", "Government schemes for food security.", R.drawable.ic_sparkle,
                    "Summary of food security.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Food Security: Ensuring that all people, at all times, have physical and economic access to basic food.", "Buffer Stock: Stock of foodgrains (wheat/rice) procured by the government through FCI.", "PDS (Ration Shops): System of distributing essential food items to the poor at subsidized rates.", "MSP (Minimum Support Price): Pre-announced price at which govt buys crops from farmers.", "Antyodaya Anna Yojana (AAY): Scheme targeting the 'poorest of the poor' with highly subsidized foodgrains.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                else -> getFallbackPages(grade, "Social Studies", chapter)
            }
            "10" -> when (chapter) {
                "The Rise of Nationalism in Europe" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Europe", "Europe",
                    "The French Revolution and the Idea of the Nation.", "Concept: Unification of Italy and Germany.", R.drawable.ic_book_icon,
                    "Visualizing the Nation: Allegories.", "Nationalism and Imperialism.", R.drawable.ic_target,
                    "The Greek War of Independence.", "Romanticism in nationalism.", R.drawable.ic_sparkle,
                    "Summary of European nationalism.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Napoleonic Code (1804): Also known as the Civil Code, it abolished privileges based on birth, established equality before the law, and secured the right to property.", "Unification of Germany: A process led by Otto von Bismarck using 'Blood and Iron' policy, culminating in the proclamation of Prussian King William I as German Emperor in 1871.", "Unification of Italy: Led by figures like Giuseppe Mazzini (Young Italy), Count Cavour (diplomacy), and Giuseppe Garibaldi (Red Shirts), completing with the capture of Rome.", "Visualizing the Nation: Artists used female allegories like Marianne (France) and Germania (Germany) to represent the abstract idea of the nation and instill a sense of pride.", "Liberal Nationalism: Stood for freedom for the individual and equality of all before the law; in the economic sphere, it meant the freedom of markets and abolition of state-imposed restrictions.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Nationalism in India" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - India", "India",
                    "The First World War and Non-Cooperation.", "Concept: Civil Disobedience and Salt March.", R.drawable.ic_book_icon,
                    "The sense of collective belonging.", "Impact of Jallianwala Bagh incident.", R.drawable.ic_target,
                    "Rowlatt Act and Khilafat movement.", "Quit India movement basics.", R.drawable.ic_sparkle,
                    "Summary of Indian nationalism.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Satyagraha: Mahatma Gandhi's unique method of non-violent resistance based on the 'Soul-force'. He believed that 'non-violence' could unite all Indians.", "The Non-Cooperation Movement (1920-22): Launched to support Khilafat and Swaraj. Thousands of students left schools, lawyers gave up practice, and foreign clothes were burnt.", "Simon Commission: A British commission with no Indian members, which arrived in 1928 and was met with 'Go Back Simon' slogans across the country.", "Civil Disobedience Movement (1930): Started with the historic Dandi March; it was the first national movement where a large number of women participated and broke laws.", "Cultural Inclusion: The feeling of nationalism was sparked by reimagining history, folklore, and symbols like 'Bharat Mata' to bridge religious and linguistic divides.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "The Making of a Global World" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Global World", "Global World",
                    "Pre-modern world: Silk Routes.", "Concept: The 19th Century (1815-1914).", R.drawable.ic_book_icon,
                    "The Inter-war Economy: Great Depression.", "Rebuilding the World Economy: IMF/WB.", R.drawable.ic_target,
                    "Labor migration and trade.", "Technological impacts on globalism.", R.drawable.ic_sparkle,
                    "Summary of world history.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Silk Routes: Ancient Land and Sea routes that not only allowed trade in silk, spices, and pottery but also the exchange of culture and religion (Buddhism, Islam).", "The Irish Potato Famine: Shows how a disease (Late Blight) in a single crop can lead to the death of nearly a million people in an interconnected world.", "The Great Depression: Triggered by the 1929 stock market crash in the US; it led to massive unemployment, bank failures, and a collapse in global trade prices.", "Bretton Woods System: Aimed at post-WWI economic stability; it created the IMF and World Bank, which are still the pillars of the global financial order.", "Globalization of Production: Starting with Henry Ford's assembly line, mass production made consumer goods like cars affordable to millions of workers.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Print Culture and the Modern World" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Print", "Print",
                    "The First Printed Books: China, Japan.", "Concept: Print Comes to Europe: Gutenberg.", R.drawable.ic_book_icon,
                    "The Reading Mania and Public Opinion.", "India and the World of Print.", R.drawable.ic_target,
                    "Censorship and control.", "Religious debates and printing.", R.drawable.ic_sparkle,
                    "Summary of print culture.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("The Print Revolution: Gutenberg's press (1448) transformed society by making books cheaper and sparking the 'Reading Mania' across Europe.", "Impact on Religion: Print allowed Martin Luther to spread his 95 Theses, which led to the Protestant Reformation and challenges to the Catholic Church.", "Print and Modernity: Magazines, cartoons, and newspapers popularized the ideas of enlightened thinkers like Voltaire, fueling the sparks of revolution.", "Indian Print Culture: Raja Rammohun Roy used print to debate social reforms, while the Vernacular Press Act showed the British fear of Indian public opinion.", "Reading for All: By the late 19th century, libraries in factories and penny chapbooks brought the world of reading to the working class and children.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Resources and Development" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Resources", "Resources",
                    "Classification of resources and planning.", "Concept: Land resources and soil types.", R.drawable.ic_book_icon,
                    "Agenda 21 and sustainable development.", "Land degradation and conservation.", R.drawable.ic_target,
                    "International Resource Union basics.", "Mapping India's resources.", R.drawable.ic_sparkle,
                    "Summary of development.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Sustainable Planning: Resource planning is a complex process which involves identification and inventory of resources, evolving a planning structure, and matching it with national development plans.", "Land Degradation: India's land is stressed by over-irrigation in Punjab, overgrazing in Gujarat, and mining in Jharkhand, leading to soil salinity and barrenness.", "Soil Diversity: From the salt-rich Arid soils of Rajasthan to the iron-rich Red soils of the Deccan and the humus-rich Forest soils of the Himalayas.", "Resource Conservation: Mahatma Gandhi said, 'There is enough for everybody’s need and not for any body’s greed,' emphasizing the irrational consumption of resources.", "Agenda 21: A declaration signed at the UN Conference on Environment and Development (UNCED) in 1992, aiming to achieve global sustainable development.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Forest and Wildlife Resources" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Wildlife", "Wildlife",
                    "Flora and Fauna in India.", "Concept: Conservation of forest and wildlife.", R.drawable.ic_book_icon,
                    "Types of forests: Reserved, Protected.", "Community and Conservation.", R.drawable.ic_target,
                    "Project Tiger.", "Biodiversity hotspots.", R.drawable.ic_sparkle,
                    "Summary of forest math.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Biodiversity Crisis: Human activities have led to the extinction of species like the Asiatic Cheetah and the Pink-headed duck from India's wild.", "Project Tiger (1973): Launched to protect the dwindling tiger population; key tiger reserves include Corbett (Uttarakhand), Sariska (Rajasthan), and Sundarbans (WB).", "Community Stewardship: In Sariska, villagers fought mining by citing the Wildlife Protection Act, showing how local communities can be formal conservationists.", "Sacred Groves: Tribal communities in Odisha and Bihar preserve 'Mahua' and 'Kadamba' trees as sacred, protecting patches of virgin forest.", "Forest Policies: Reserved Forests are considered the most valuable for conservation, while unclassed forests are managed by both government and private individuals.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Agriculture" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Agriculture", "Agriculture",
                    "Types of farming and cropping patterns.", "Concept: Major crops: Grains, pulses, beverages.", R.drawable.ic_book_icon,
                    "Technological and institutional reforms.", "Contribution of agriculture to economy.", R.drawable.ic_target,
                    "Food security and globalization.", "Horticulture in India.", R.drawable.ic_sparkle,
                    "Summary of agriculture.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Cropping Patterns: India has three main seasons: Rabi (winter crops like Wheat), Kharif (monsoon crops like Rice), and Zaid (summer crops like Watermelon).", "Food Security: To ensure food for all, the government uses Buffer Stock and the Public Distribution System (PDS), protecting the poor from price fluctuations.", "Bhoodan-Gramdan: Known as the 'Bloodless Revolution', Vinoba Bhave encouraged rich landowners to voluntarily give land to the landless peasants.", "Impact of Globalization: Indian farmers face challenges from highly subsidized agriculture in developed countries, leading to a need for 'Gene Revolution'.", "Organic Movement: Growing popular as it uses no chemical fertilizers or pesticides, maintaining the long-term fertility of the soil and environment.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Mineral and Energy Resources" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Minerals", "Minerals",
                    "Classification of minerals and their occurrence.", "Concept: Conventional and non-conventional energy.", R.drawable.ic_book_icon,
                    "Metallic and non-metallic minerals.", "Conservation of minerals and energy.", R.drawable.ic_target,
                    "Mining and its environmental impact.", "Distribution of minerals in India.", R.drawable.ic_sparkle,
                    "Summary of mineral resources.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Mineral Occurrence: Minerals are found in 'veins' and 'lodes' of igneous rocks, in 'beds' of sedimentary rocks, or as 'placer deposits' in valley sands.", "Energy Scenarios: Anthracite is the highest quality hard coal, while lignite is a low-grade brown coal used primarily for electricity generation.", "Off-shore Drilling: Mumbai High is India's leading petroleum producing area, located deep in the Arabian Sea, followed by Gujarat and Assam.", "Non-Conventional Energy: The Gulf of Kuchchh and the Gulf of Khambhat in Gujarat are ideal for harnessing massive Tidal Energy from the oceans.", "Sustainable Mining: To prevent environmental disasters and 'Rat-hole' mining ( Meghalaya), mining must be regulated with strict safety and ecological norms.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Manufacturing Industries" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Industries", "Industries",
                    "Importance of manufacturing and its location.", "Concept: Agro-based and Mineral-based industries.", R.drawable.ic_book_icon,
                    "Industrial pollution and environmental degradation.", "Control of environmental degradation.", R.drawable.ic_target,
                    "Contribution to national economy.", "Key industrial regions in India.", R.drawable.ic_sparkle,
                    "Summary of industries.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Backbone of Economy: Manufacturing industries not only modernize agriculture but also reduce the heavy dependence of people on agricultural income.", "Location Factors: Industrial locations are complex and influenced by the availability of raw materials, labor, capital, power, and market connectivity.", "Pollution & Treatment: To control pollution, industries must use 'hot water' treatment, primary/secondary/tertiary waste treatment, and rainwater harvesting.", "Textile Industry: Unique in India as it is self-reliant and complete in the value chain – from raw materials to the highest value-added products.", "Information Technology: Bengaluru has emerged as the 'Electronic Capital of India', driving a massive growth in the services sector and employment.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Lifelines of National Economy" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Lifelines", "Lifelines",
                    "Transport: Roadways, Railways, Pipelines.", "Concept: Waterways, Airways, and Communication.", R.drawable.ic_book_icon,
                    "International Trade and Tourism.", "Digital and mass communication systems.", R.drawable.ic_target,
                    "Logistics and infrastructure development.", "Significance of transport systems.", R.drawable.ic_sparkle,
                    "Summary of economic lifelines.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Golden Quadrilateral: A massive super-highway project connecting Delhi, Mumbai, Chennai, and Kolkata, reducing time and distance between mega-cities.", "Railway Significance: The Indian Railways is the largest public sector undertaking, acting as a great integrating force for the nation’s economy.", "Cheapest Transport: Inland Waterways are the most fuel-efficient and environment-friendly mode of transport for heavy and bulky goods.", "Air Connectivity: Pawanhans Helicopters provides services to oil exploration sites and inaccessibility areas of North-Eastern states and islands.", "Trade Balance: A favorable balance of trade occurs when the value of exports exceeds imports, serving as an index of a country's economic prosperity.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Gender Religion and Caste" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Social Issues", "Social Issues",
                    "Gender and politics: Public/Private division.", "Concept: Religion, communalism, and secularism.", R.drawable.ic_book_icon,
                    "Caste and politics: Inequality and reform.", "Women's representation in various bodies.", R.drawable.ic_target,
                    "Social diversity and democracy.", "Combating communalism and casteism.", R.drawable.ic_sparkle,
                    "Summary of social issues.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Gendered Division: The sexual division of labor is not based on biology but on social expectations and stereotypes about women’s roles.", "Communal Politics: When religion is used to divide society, it becomes communalism, often leading to riots and the subversion of democratic values.", "Constitutional Secularism: The Indian Constitution does not favor any religion, ensuring that the state remains neutral and treats all faiths equally.", "Caste and Democracy: While caste persists in politics, democracy has also empowered disadvantaged castes through reservation and representation.", "Women's Empowerment: India ranks low in women's political representation; movements like the 'Women's Reservation Bill' aim to change this imbalance.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Political Parties" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Parties", "Parties",
                    "Why do we need political parties?", "Concept: National and State (Regional) parties.", R.drawable.ic_book_icon,
                    "Challenges to political parties.", "How can parties be reformed?", R.drawable.ic_target,
                    "Role of opposition and government formation.", "Ideology and party systems (1-party, 2-party, multi).", R.drawable.ic_sparkle,
                    "Summary of parties.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Essential Functions: Political parties contest elections, shape public opinion, make laws, and form/run the government as per their ideologies.", "Party Systems: Some countries have a one-party (China) or two-party (USA) system, while India thrives on a vibrant Multi-party system.", "National vs. State: National parties operate across the country (INC, BJP), while State parties represent regional interests (DMK, TDP, Shiv Sena).", "Internal Challenges: Parties often face a lack of internal democracy, dynastic succession, and the growing influence of money and muscle power.", "Path to Reform: Mandatory organizational elections, income tax filing, and public funding of elections are proposed to make parties more transparent.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Outcomes of Democracy" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Outcomes", "Outcomes",
                    "Accountable, responsive, and legitimate govt.", "Concept: Economic growth and development.", R.drawable.ic_book_icon,
                    "Reduction of inequality and poverty.", "Accommodation of social diversity.", R.drawable.ic_target,
                    "Dignity and freedom of citizens.", "Challenges and expectations from democracy.", R.drawable.ic_sparkle,
                    "Summary of democratic outcomes.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Democratic Legitimacy: Even if slow, democracy is 'people's own government', which is why there is overwhelming support for it worldwide.", "Economic Justice: While growth varies, democracies are better at reducing extreme poverty and providing social security to the marginalized.", "Accommodation of Diversity: Democracy is not just rule by the majority; it must involve the minority to ensure peaceful co-existence.", "Dignity of Citizens: The passion for respect and freedom is the basis of democracy; it has helped women and Dalits gain social status.", "Transparency: Unlike other forms of govt, democracy provides a 'Right to Information', allowing citizens to examine decision-making processes.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Globalisation and the Indian Economy" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Globalisation", "Globalisation",
                    "Production across countries: MNCs.", "Concept: Interlinking production across countries.", R.drawable.ic_book_icon,
                    "Foreign trade and integration of markets.", "World Trade Organisation (WTO).", R.drawable.ic_target,
                    "Impact of globalisation in India.", "The struggle for a fair globalisation.", R.drawable.ic_sparkle,
                    "Summary of globalisation.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("MNC Impact: Multinational Corporations spread production across the globe to find cheaper labor and raw materials, interlinking world economies.", "Logistics Revolution: Containerization has revolutionized global trade by reducing port handling time and lowering the cost of transporting goods.", "IT and Services: The 'call center' and 'IT outsourcing' boom in India was a direct result of globalization and high-speed internet connectivity.", "WTO Influence: The World Trade Organization forces developing countries to remove trade barriers, often favoring powerful developed nations.", "Local Struggles: While globalization benefits many, small producers and workers in informal sectors often face job insecurity and competition.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Consumer Rights" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Consumer Rights", "Consumer Rights",
                    "Consumer in the marketplace.", "Concept: Consumer movement and COPRA.", R.drawable.ic_book_icon,
                    "Consumer rights: Safety, infoHub, choice.", "Consumer courts and redressal mechanism.", R.drawable.ic_target,
                    "ISI, Agmark, and Hallmark logos.", "Responsibilities of a consumer.", R.drawable.ic_sparkle,
                    "Summary of consumer rights.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Awareness is Key: 'Jago Grahak Jago' is not just a slogan; it's a movement to empower consumers against unfair trade practices and adulteration.", "COPRA (1986): The Consumer Protection Act created a three-tier quasi-judicial machinery at District, State, and National levels for simple and fast redressal.", "Right to be Heard: Every consumer has the right to file a complaint and be represented in consumer courts regardless of the value of the product.", "Quality Logos: Always look for ISI (industrial), Agmark (agricultural), and Hallmark (jewelry) to ensure you are getting standard and safe products.", "Consumer Responsibility: Beyond rights, consumers have the responsibility to ask for a cash memo (bill), which is the primary evidence for any future dispute.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Power Sharing" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Power", "Power",
                    "Case studies: Belgium and Sri Lanka.", "Concept: Why power sharing is desirable?", R.drawable.ic_book_icon,
                    "Forms of power sharing.", "Majoritarianism and accommodation.", R.drawable.ic_target,
                    "Federal, social, and political sharing.", "Horizontal and vertical power.", R.drawable.ic_sparkle,
                    "Summary of power sharing.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Belgium Model: An innovative power-sharing arrangement where the constitution prescribes that the number of Dutch and French-speaking ministers shall be equal.", "Sri Lanka Crisis: The policy of 'Majoritarianism' (favoring Sinhala speakers) led to a civil war, showing the dangers of not sharing power with minorities.", "Horizontal Sharing: Distribution of power among Legislature, Executive, and Judiciary ensures a system of 'Checks and Balances' where no organ has unlimited power.", "Vertical Sharing: Sharing power between the Union and the States (Federalism) is crucial for managing the diversity of a large country like India.", "Moral Reason: Power sharing is the very 'spirit' of democracy; it ensures that people have a stake in the system and a voice in how they are governed.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Federalism" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Federalism", "Federalism",
                    "What is federalism? Key features.", "Concept: What makes India a federal country?", R.drawable.ic_book_icon,
                    "How is federalism practiced?", "Decentralization in India.", R.drawable.ic_target,
                    "Center-State relations.", "Local government bodies.", R.drawable.ic_sparkle,
                    "Summary of federalism.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Three-tier System: India’s federal structure includes the Union, the States, and Local governments (Panchayats and Municipalities) for deeper democracy.", "Division of Powers: The Constitution provides a three-fold distribution of legislative powers: Union List, State List, and Concurrent List.", "Decentralization (1992): The 73rd and 74th Amendments made local government more powerful and effective by mandating regular elections and reservation for women.", "Lingustic States: The creation of states based on language (like Andhra Pradesh, Tamil Nadu) actually strengthened national unity rather than dividing it.", "Coalition Era: The rise of regional parties and coalition governments since 1990 has led to a new culture of power-sharing and respect for state autonomy.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Development" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Dev", "Dev",
                    "What Development Promises: Different People.", "Concept: Income and other goals.", R.drawable.ic_book_icon,
                    "National Development.", "Sustainability of Development.", R.drawable.ic_target,
                    "Human Development Index (HDI).", "Measuring development beyond GDP.", R.drawable.ic_sparkle,
                    "Summary of development goals.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Beyond Income: Development is not just about GDP; it includes health (IMR, Life Expectancy), education (Literacy), and a sense of dignity and freedom.", "Conflicting Goals: What is developmental for one group (e.g., a dam for urban electricity) can be destructive for another (e.g., displaced tribals).", "Human Development Index (HDI): A composite statistic used by the UNDP to rank countries based on health, education, and per capita income.", "Sustainability: We have not inherited the earth from our ancestors; we have borrowed it from our children. Resources must be used judiciously.", "India's Context: While India has shown high economic growth, it still faces challenges in improving nutritional levels and reducing regional disparities.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Sectors of the Indian Economy" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Sectors", "Sectors",
                    "Primary, Secondary, and Tertiary sectors.", "Concept: Comparing the three sectors (GDP).", R.drawable.ic_book_icon,
                    "Organized and unorganized sectors.", "Public and Private sectors.", R.drawable.ic_target,
                    "Employment patterns in India.", "Rising importance of T-sector.", R.drawable.ic_sparkle,
                    "Summary of economic sectors.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Intermediate Goods: Goods used in production; not included in GDP to avoid double counting.", "Disguised Unemployment: Situation where more people are working than needed; common in agriculture.", "MGNREGA (2005): Guaranteed 100 days of employment to every rural household in a year.", "Tertiary Sector: Provides services (banks, IT) and is the fastest growing sector in India.", "Public Sector: Owned and managed by the government for social welfare (e.g., Railways, Post).", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "Money and Credit" -> createFourPages("10", "Social Studies", 
                    "Grade 10 Social Studies - Money", "Money",
                    "Money as a medium of exchange.", "Concept: Modern forms of money: Currency, Deposits.", R.drawable.ic_book_icon,
                    "Loan activities of banks.", "Terms of credit and Formal/Informal sectors.", R.drawable.ic_target,
                    "Self Help Groups (SHGs) for poor.", "Credit as a double-edged sword.", R.drawable.ic_sparkle,
                    "Summary of money and credit.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("Barter System: Direct exchange of goods without money; requires double coincidence of wants.", "Collateral: Asset (land, gold) pledged by borrower as a guarantee to the lender.", "Formal Credit: Banks and Cooperatives; regulated by RBI with lower interest rates.", "Informal Credit: Moneylenders, traders; high interest and often exploitative.", "SHGs: Groups of 15-20 people who pool savings to provide small loans to members at low interest.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                else -> getFallbackPages(grade, "Social Studies", chapter)
            }
            else -> getFallbackPages(grade, "Social Studies", chapter)
        }
    }

    private fun getHindiPages(grade: String, chapter: String): List<LessonContent> {
        return when (grade) {
            "8" -> when (chapter) {
                "ध्वनि" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - ध्वनि", "ध्वनि",
                    "सूर्यकांत त्रिपाठी 'निराला' जी की एक प्रेरणादायक कविता।", "Key Concept: कवि युवाओं को उनके अज्ञान की नींद से जगाने और कुछ नया करने की प्रेरणा देते हैं।", R.drawable.ic_book_icon,
                    "कवि युवाओं को उनके अज्ञान की नींद से जगाने और कुछ नया करने की प्रेरणा देते हैं।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "प्रकृति को नई शुरुआत, वसंत और ऊर्जा के प्रतीक के रूप में उपयोग किया गया है।", "Note: दुनिया में आशावाद और खुशियाँ फैलाने का संदेश।", R.drawable.ic_sparkle,
                    "दुनिया में आशावाद और खुशियाँ फैलाने का संदेश।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("मुख्य भाव: कवि अपने जीवन के उत्कर्ष काल में है और समाज के लिए बहुत कुछ करना चाहता है।", "प्रतीकवाद: 'कलियों' का प्रयोग उन युवाओं के लिए किया गया है जो आलस्य में डूबे हैं।", "संदेश: निराशा को त्याग कर उत्साह के साथ जीवन जीने की प्रेरणा देना।", "भाषा: तत्सम शब्दों प्रधान खड़ी बोली का प्रयोग हुआ है।", "वसंत: कवि ने अपने जीवन की तुलना वसंत ऋतु से की है जिसमें अभी बहुत कुछ खिलना बाकी है।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "लाख की चूड़ियां" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - लाख की चूड़ियां", "लाख की चूड़ियां",
                    "कामतानाथ जी द्वारा रचित एक भावपूर्ण कहानी।", "Key Concept: यह बदलू नाम के एक कारीगर की कहानी है जो लाख की चूड़ियां बनाता है और पारंपरिक कारीगरों का प्रतिनिधित्व करता है।", R.drawable.ic_book_icon,
                    "यह बदलू नाम के एक कारीगर की कहानी है जो लाख की चूड़ियां बनाता है और पारंपरिक कारीगरों का प्रतिनिधित्व करता है।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "कांच की चूड़ियों ने लाख की चूड़ियों की जगह ले ली है, जो गांव के हस्तशिल्प के नुकसान को दर्शाता है।", "Note: औद्योगीकरण के खिलाफ ग्रामीण कलाकारों के संघर्ष को उजागर करता है।", R.drawable.ic_sparkle,
                    "औद्योगीकरण के खिलाफ ग्रामीण कलाकारों के संघर्ष को उजागर करता है।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("बदलू: एक विनम्र और स्वाभिमानी मनिहार जो मशीनी युग के आने से बेरोजगार हो गया है।", "लाख बनाम कांच: लाख पारंपरिक कला का प्रतीक है, जबकि कांच मशीनीकरण और आधुनिकता का।", "मुख्य घटना: बदलू का हाथ से काम बंद होना, जिसे लेखक ने 'मशीनी युग के प्रहार' के रूप में देखा है।", "बदलू का व्यक्तित्व: वह बीमार होने पर भी अपना आत्मसम्मान नहीं खोता है।", "समाज का चित्रण: पुरानी परंपराओं का लुप्त होना और हस्तशिल्पियों की दयनीय स्थिति।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "बस की यात्रा" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - बस की यात्रा", "बस की यात्रा",
                    "हरिशंकर परसाई जी का एक हास्यपूर्ण व्यंग्य।", "Key Concept: लेखक की जर्जर और खतरनाक निजी बस में की गई यात्रा का वर्णन।", R.drawable.ic_book_icon,
                    "लेखक की जर्जर और खतरनाक निजी बस में की गई यात्रा का वर्णन।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "सार्वजनिक परिवहन की खराब स्थिति और लालची बस मालिकों का मजाक उड़ाता है।", "Note: कॉमेडी और तीखे व्यंग्य में लिपटा एक कड़वा सच।", R.drawable.ic_sparkle,
                    "कॉमेडी और तीखे व्यंग्य में लिपटा एक कड़वा सच।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("व्यंग्य का उद्देश्य: प्राइवेट बस मालिकों की लापरवाही और भ्रष्टाचार पर करारा प्रहार करना।", "बस की स्थिति: बस इतनी पुरानी थी कि उसे 'वृद्धा' कहा गया है और उसके हिलने को 'सिट' का हिलना बताया गया है।", "लेखक का डर: यात्रा के दौरान हर पल बस के टूट जाने या दुर्घटनाग्रस्त होने का भय बना रहना।", "हिस्सेदार: बस मालिक का एक हिस्सेदार भी साथ था जो बस की तारीफें कर रहा था, जो कि विडंबना है।", "निष्कर्ष: समाज में फैले भ्रष्टाचार और आम आदमी की मजबूरी का हास्यास्पद चित्रण।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "दीवानों की हस्ती" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - दीवानों की हस्ती", "दीवानों की हस्ती",
                    "भगवतीचरण वर्मा जी की एक देशभक्तिपूर्ण कविता।", "Key Concept: स्वतंत्रता सेनानियों के लापरवाह और निस्वार्थ स्वभाव को दर्शाती है।", R.drawable.ic_book_icon,
                    "स्वतंत्रता सेनानियों के लापरवाह और निस्वार्थ स्वभाव को दर्शाती है।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "वे खुशियाँ फैलाते हैं और दूसरों का दुख हरते हुए घूमते रहते हैं।", "Note: उनकी अंतिम मंजिल मातृभूमि के लिए अपने प्राणों की आहुति देना है।", R.drawable.ic_sparkle,
                    "उनकी अंतिम मंजिल मातृभूमि के लिए अपने प्राणों की आहुति देना है।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("दीवाने: वे लोग जो देश की आज़ादी के लिए अपना सबकुछ न्योछावर करने को तैयार हैं।", "स्वभाव: वे मस्तमौला हैं, उनकी कोई एक निश्चित जगह नहीं है, वे जहाँ जाते हैं जोश और उत्साह ले जाते हैं।", "समानता: वे सुख और दुःख को एक समान भाव से ग्रहण करते हैं।", "भीखमंगों की दुनिया: कवि ने दुनिया को स्वार्थी कहा है जो केवल लेना जानती है, देना नहीं।", "संदेश: अपनी आज़ादी के लिए मर-मिटने का ज़ज्बा और प्रेम का विस्तार करना।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "चिट्ठियों की अनूठी दुनिया" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - चिट्ठियों की अनूठी दुनिया", "चिट्ठियों की अनूठी दुनिया",
                    "अरविंद कुमार सिंह जी द्वारा रचित एक निबंध।", "Key Concept: डिजिटल युग से पहले पत्रों के महत्व और इतिहास की पड़ताल करता है।", R.drawable.ic_book_icon,
                    "डिजिटल युग से पहले पत्रों के महत्व और इतिहास की पड़ताल करता है।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "पत्रों में वे भावनाएं होती हैं जो एसएमएस या ईमेल व्यक्त नहीं कर सकते।", "Note: डाक व्यवस्था और मानवीय जुड़ाव पर एक पुरानी यादों का नजरिया।", R.drawable.ic_sparkle,
                    "डाक व्यवस्था और मानवीय जुड़ाव पर एक पुरानी यादों का नजरिया।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("पत्रों का महत्व: पत्र संदेश का संवाहक ही नहीं, बल्कि यादों का दस्तावेज़ भी होते हैं।", "भाषाओं में नाम: खत (उर्दू), पत्र (संस्कृत), कागद (कन्नड़), जाबू/लेख (तेलुगु), पाती (हिंदी)।", "इतिहास: पत्र संस्कृति को विकसित करने के लिए विश्व डाक संघ ने 1972 से पत्र लेखन प्रतियोगिताएं शुरू कीं।", "धैर्य: पत्र का इंतज़ार करना और उसे सहेज कर रखना मानवीय भावनाओं की गहराई को दर्शाता है।", "परिवर्तन: टेलीफोन और इंटरनेट ने पत्रों का चलन कम कर दिया है, पर उनका महत्व आज भी है।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "भगवान के डाकिए" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - भगवान के डाकिए", "भगवान के डाकिए",
                    "रामधारी सिंह 'दिनकर' जी की एक सुंदर कविता।", "Key Concept: पक्षियों और बादलों को भगवान के दूत (डाकिये) के रूप में वर्णित किया गया है।", R.drawable.ic_book_icon,
                    "पक्षियों और बादलों को भगवान के दूत (डाकिये) के रूप में वर्णित किया गया है।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "वे मानव निर्मित सीमाओं और देशों को नहीं पहचानते हैं।", "Note: वे प्यार, शांति और सार्वभौमिक भाईचारे का संदेश लाते हैं।", R.drawable.ic_sparkle,
                    "वे प्यार, शांति और सार्वभौमिक भाईचारे का संदेश लाते हैं।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("मुख्य पात्र: पक्षी और बादल जो एक महादेश से दूसरे महादेश तक बिना रोक-टोक जाते हैं।", "संदेश: उनकी 'चिट्ठियाँ' (हवा, पानी, धूप) को इंसान नहीं, बल्कि पेड़-पौधे, पहाड़ और नदियाँ पढ़ते हैं।", "एकता: प्रकृति किसी देश या सीमा में भेदभाव नहीं करती, वह सभी को समान रूप से अपना उपहार देती है।", "भाईचारा: एक देश की खुशबू दूसरे देश तक बादलों के माध्यम से पहुँचती है।", "शिक्षा: इंसान को भी प्रकृति की तरह प्रेम और सौहार्द के साथ रहना चाहिए।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "क्या निराश हुआ जाए" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - क्या निराश हुआ जाए", "क्या निराश हुआ जाए",
                    "हजारी प्रसाद द्विवेदी जी का एक निबंध।", "Key Concept: समाज में भ्रष्टाचार और छल को देखकर क्या हमें उम्मीद खो देनी चाहिए? इस पर सवाल उठाता है।", R.drawable.ic_book_icon,
                    "समाज में भ्रष्टाचार और छल को देखकर क्या हमें उम्मीद खो देनी चाहिए? इस पर सवाल उठाता है।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "लेखक बताते हैं कि मानवता, करुणा और अच्छाई अभी भी मौजूद है।", "Note: आशावादी बने रहने और अच्छे काम करने का एक मजबूत संदेश।", R.drawable.ic_sparkle,
                    "आशावादी बने रहने और अच्छे काम करने का एक मजबूत संदेश।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("निबंध का स्वर: लेखक समाज की बुराइयों को स्वीकार करते हैं, पर वे अंततः आशावादी हैं।", "आदर्श: भारत महान सभ्यताओं का देश है और यहाँ के महापुरुषों के सपने कभी व्यर्थ नहीं जायेंगे।", "ईमानदारी: ईमानदारी को मूर्खता का पर्याय समझा जाने लगा है, जो चिंता का विषय है।", "उदाहरण: लेखक ने अपने जीवन की दो घटनाओं (टिकट बाबू और बस कंडक्टर) के माध्यम से बताया कि इंसानियत ज़िंदा है।", "प्रेरणा: अपनी अंतरात्मा की आवाज़ सुनें और निराश न हों।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "यह सबसे कठिन समय नहीं" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - यह सबसे कठिन समय नहीं", "यह सबसे कठिन समय नहीं",
                    "जया जादवानी जी की एक आशावादी कविता।", "Key Concept: वह बताती हैं कि जब तक दुनिया में छोटी-छोटी मानवीय गतिविधियाँ जारी हैं, तब तक कठिन समय नहीं आया है।", R.drawable.ic_book_icon,
                    "वह बताती हैं कि जब तक दुनिया में छोटी-छोटी मानवीय गतिविधियाँ जारी हैं, तब तक कठिन समय नहीं आया है।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "तििनका ले जाती चिड़िया और ट्रेन का इंतज़ार करते लोग उम्मीद के प्रतीक हैं।", "Note: निराशा के अंधेरे में एक किरण दिखाने वाली कविता।", R.drawable.ic_sparkle,
                    "निराशा के अंधेरे में एक किरण दिखाने वाली कविता।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("मुख्य प्रतीक: चिड़िया की चोंच में तिनका, गिरती हुई पत्ती को थामने वाला हाथ, और स्टेशन पर रेलगाड़ी।", "सकारात्मकता: कवि का मानना है कि जब तक नानी की कहानियाँ जारी हैं, दुनिया ख़त्म नहीं हुई है।", "गतिशीलता: जीवन रुकता नहीं है, वह निरंतर आगे बढ़ता रहता है।", "चुनौतियां: कठिन समय शब्द का प्रयोग केवल मानसिक स्थिति के लिए किया गया है।", "शिक्षा: वर्तमान क्षण में विश्वास रखें और कर्म करते रहें।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "कबीर की साखियां" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - कबीर की साखियां", "कबीर की साखियां",
                    "कबीरदास जी के प्रसिद्ध दोहे।", "Key Concept: जीवन, नैतिकता और आडंबरों के खिलाफ कबीर की शिक्षाएं।", R.drawable.ic_book_icon,
                    "जीवन, नैतिकता और आडंबरों के खिलाफ कबीर की शिक्षाएं।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "जाति-पाति और अहंकार को त्यागने का संदेश।", "Note: सरल शब्दों में गूढ़ जीवन दर्शन।", R.drawable.ic_sparkle,
                    "सरल शब्दों में गूढ़ जीवन दर्शन।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("साखी 1: साधु की जाति नहीं, उसका ज्ञान पूछना चाहिए (तलवार का मोल होता है, म्यान का नहीं)।", "साखी 2: अपशब्द का उत्तर अपशब्द से न दें, अन्यथा वह बढ़ता ही जायेगा।", "साखी 3: मन को स्थिर रखना ही सच्ची भक्ति है, हाथ में माला फेरना नहीं।", "साखी 4: घास (गरीब/कमज़ोर) को छोटा समझकर उसे पैर तले न कुचलें, वह आँख में पड़कर बहुत कष्ट देती है।", "साखी 5: यदि मन शीतल है, तो संसार में कोई भी आपका बैरी नहीं होगा।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "कामचोर" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - कामचोर", "कामचोर",
                    "इस्मत चुग़ताई जी की एक व्यंग्यात्मक कहानी।", "Key Concept: अमीर घर के आलसी बच्चों के बारे में जो काम करने की कोशिश करते हैं और तबाही मचा देते हैं।", R.drawable.ic_book_icon,
                    "अमीर घर के आलसी बच्चों के बारे में जो काम करने की कोशिश करते हैं और तबाही मचा देते हैं।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "बच्चों को काम सिखाने का गलत तरीका हास्य पैदा करता है।", "Note: बच्चों में सही समय पर सही आदतें डालने का संदेश।", R.drawable.ic_sparkle,
                    "बच्चों में सही समय पर सही आदतें डालने का संदेश।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("कहानी का जुड़ाव: बच्चों को काम करने की आदत न होने से घर में जो कोहराम मचता है, उसका सजीव चित्रण।", "मुख्य घटनाएँ: दरी साफ करना, पेड़ों को पानी देना, और मुर्गियों/भेड़ों को खिलाने की कोशिश में तबाही।", "पात्र: अम्मा और अब्बा जो बच्चों को सुधारना चाहते हैं।", "हास्य: झाड़ू के पुर्जे-पुर्जे उड़ना और भेड़ों का मेज़ पर चढ़ जाना।", "शिक्षा: काम करने के लिए संयम और सही मार्गदर्शन की आवश्यकता होती है।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "जब सिनेमा ने बोलना सीखा" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - जब सिनेमा ने बोलना सीखा", "जब सिनेमा ने बोलना सीखा",
                    "प्रदीप तिवारी जी द्वारा भारतीय सिनेमा के इतिहास पर एक लेख।", "Key Concept: पहली सवाक (बोलती) फिल्म 'आलम आरा' और उसके प्रभाव की चर्चा।", R.drawable.ic_book_icon,
                    "पहली सवाक (बोलती) फिल्म 'आलम आरा' और उसके प्रभाव की चर्चा।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "मूक फिल्मों से बोलती फिल्मों तक का सफर।", "Note: मनोरंजन उद्योग में एक बड़ा तकनीकी बदलाव।", R.drawable.ic_sparkle,
                    "मनोरंजन उद्योग में एक बड़ा तकनीकी बदलाव।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("आलम आरा (14 मार्च 1931): भारतीय सिनेमा की पहली बोलती फिल्म, जिसके निर्देशक आर्देशिर एम. इरानी थे।", "बदलाव: अब फिल्मों में संगीत, गायन और संवादों का महत्व बढ़ गया था।", "चुनौतियां: उस समय साउंड रिकॉर्डिंग के लिए कोई साधन नहीं थे, इसलिए शूटिंग रात में करनी पड़ती थी।", "लोकप्रियता: यह फिल्म इतनी सुपरहिट थी कि पुलिस को भीड़ को काबू करने के लिए लाठी चार्ज करना पड़ता था।", "सामाजिक प्रभाव: अभिनेताओं के पहनावे और बोलचाल का जनता पर गहरा प्रभाव पड़ा।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "सुदामा चरित" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - सुदामा चरित", "सुदामा चरित",
                    "नरोत्तमदास जी द्वारा लिखित कृष्ण और सुदामा की दोस्ती पर आधारित काव्य।", "Key Concept: सुदामा की गरीबी और कृष्ण की उदारता का मार्मिक वर्णन।", R.drawable.ic_book_icon,
                    "सुदामा की गरीबी और कृष्ण की उदारता का मार्मिक वर्णन।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "सच्ची मित्रता और निस्वार्थ प्रेम का उदाहरण।", "Note: भक्ति और सखा भाव का संगम।", R.drawable.ic_sparkle,
                    "भक्ति और सखा भाव का संगम।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("सुदामा की स्थिति: फटे कपड़े, नंगे पैर और अत्यधिक दरिद्रता, पत्नी के कहने पर कृष्ण से मिलने द्वारका जाते हैं।", "कृष्ण का स्वागत: कृष्ण ने सुदामा को देखते ही गले लगा लिया और सिंहासन पर बिठाया।", "कृष्ण की संवेदनशीलता: सुदामा के पैरों के कांटे निकालने और पानी के परात को बिना छुए आँसुओं से पैर धोने का वर्णन।", "चावल की पोटली: सुदामा द्वारा लाये गये भेंट च्यूड़ा (चावल) को कृष्ण चाव से खाते हैं।", "चमत्कार: सुदामा जब वापस घर लौटते हैं, तो उनकी टूटी झोपड़ी महल में बदल चुकी थी।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "अकबरी लोटा" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - अकबरी लोटा", "अकबरी लोटा",
                    "अन्नपूर्णानंद वर्मा द्वारा रचित एक हास्य कथा।", "Key Concept: लाला झाऊलाल गलती से एक अंग्रेज के पैर पर लोटा गिरा देते हैं।", R.drawable.ic_book_icon,
                    "लाला झाऊलाल गलती से एक अंग्रेज के पैर पर लोटा गिरा देते हैं।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "उनके मित्र पंडित बिलवासी 'अकबरी लोटा' के बारे में एक झूठी ऐतिहासिक कहानी गढ़ते हैं।", "Note: भोला-भाला अंग्रेज उस साधारण पीतल के बर्तन को भारी रकम देकर खरीद लेता है!", R.drawable.ic_sparkle,
                    "भोला-भाला अंग्रेज उस साधारण पीतल के बर्तन को भारी रकम देकर खरीद लेता है!", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("मुख्य पात्र: लाला झाऊलाल, उनकी पत्नी, और उनके चतुर मित्र पंडित बिलवासी मिश्र।", "हास्य का आधार: एक साधारण बिलवाए (पीतल का लोटा) को 'अकबरी लोटा' बताकर अंग्रेज को बेवकूफ बनाना।", "ऐतिहासिक झुठ: बिलवासी जी कहानी बुनते हैं कि यह वही लोटा है जिससे हुमायूं ने अपनी प्यास बुझाई थी।", "अंग्रेज की मूर्खता: पुरानी चीज़ों के प्रति उसके जुनून का फायदा उठाया गया।", "अंत: झाऊलाल को अपनी पत्नी को देने के लिए 250 रुपये मिल जाते हैं और लोटा 500 रुपये में बिकता है।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "सूरदास के पद" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - सूरदास के पद", "सूरदास के पद",
                    "अंधे कवि सूरदास द्वारा रचित भक्ति कविता।", "Key Concept: बाल कृष्ण की शरारतों और माता यशोदा से उनकी शिकायतों का सुंदर वर्णन।", R.drawable.ic_book_icon,
                    "बाल कृष्ण की शरारतों और माता यशोदा से उनकी शिकायतों का सुंदर वर्णन।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "कृष्ण शिकायत करते हैं कि दूध पीने के बावजूद उनके बाल नहीं बढ़ रहे हैं।", "Note: परम वात्सल्य रस (माता-पिता का प्यार) को दर्शाता है।", R.drawable.ic_sparkle,
                    "परम वात्सल्य रस (माता-पिता का प्यार) को दर्शाता है।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("बाल हठ: कृष्ण अपनी माँ यशोदा से पूछते हैं कि उनकी 'चोटी' (बालों की गुच्छी) कब बढ़ेगी।", "यशोदा की चतुराई: वे कृष्ण को कच्चा दूध पिलाने के लिए कहती हैं कि इससे उनके बाल बलराम जैसे लंबे हो जायेंगे।", "संवाद: कृष्ण की भोली-भाली बातें और उनकी माखन चोरी की शिकायतें।", "महिमा: सूरदास ने कृष्ण के बचपन के सुखद क्षणों को बहुत ही बारीकी से उकेरा है।", "वात्सल्य रस: माँ और बच्चे के निस्वार्थ प्रेम का सर्वोत्तम चित्रण।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "पानी की कहानी" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - पानी की कहानी", "पानी की कहानी",
                    "रामचंद्र तिवारी द्वारा जल की एक बूंद की आत्मकथा।", "Key Concept: बूंद हाइड्रोजन/ऑक्सीजन की प्रतिक्रिया से लेकर महासागर, बादलों और बारिश तक की अपनी यात्रा को बताती है।", R.drawable.ic_book_icon,
                    "बूंद हाइड्रोजन/ऑक्सीजन की प्रतिक्रिया से लेकर महासागर, बादलों और बारिश तक की अपनी यात्रा को बताती है।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "जल चक्र (वाष्पीकरण, संघनन) को समझाने का एक शानदार तरीका।", "Note: साहित्य के चश्मे से बताया गया विज्ञान।", R.drawable.ic_sparkle,
                    "साहित्य के चश्मे से बताया गया विज्ञान।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("बूंद का जन्म: हाइड्रोजन और ऑक्सीजन के बीच हुई रासायनिक क्रिया और ऊर्जा के विस्फोट से।", "अवस्था परिवर्तन: बूंद ठोस (बर्फ), द्रव (पानी) और गैस (भाप) के रूप में यात्रा करती है।", "समुद्र: समुद्र की गहराई में मौजूद जीवों और वहां के अंधकारमयी जीवन का रोमांचक वर्णन।", "ज्वालामुखी: पृथ्वी के अंदर की गर्मी और ज्वालामुखी फूटने की डरावनी कहानी।", "जल चक्र: धूप से भाप बनना, बादल बनना और फिर से बारिश के रूप में धरती पर गिरना।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "जहां पहिया है" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - जहां पहिया है", "जहां पहिया है",
                    "पी. साईनाथ की एक रिपोर्ताज (रिपोर्ट)।", "Key Concept: पुडुक्कोट्टई (तमिलनाडु) की महिलाओं का साइकिल आंदोलन।", R.drawable.ic_book_icon,
                    "तमिलनाडु के पुदुक्कोट्टई जिले की महिलाओं के साइकिल आंदोलन का विवरण।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "साइकिल चलना महिलाओं की आजादी और सशक्तिकरण का प्रतीक बन गया।", "Note: यह रूढ़िवाद के खिलाफ एक ग्रामीण क्रांति है।", R.drawable.ic_sparkle,
                    "यह रूढ़िवाद के खिलाफ एक ग्रामीण क्रांति है।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("आंदोलन: पुडुक्कोट्टई की 70,000 से अधिक महिलाओं ने साइकिल चलाना सीखकर सामाजिक बेड़ियाँ तोड़ दीं।", "प्रतीक: साइकिल अब केवल एक साधन नहीं, बल्कि उनकी 'आज़ादी' का प्रतीक है।", "आर्थिक लाभ: अब वे अपना सामान (सब्जियां, दूध) दूर के गाँवों में खुद ले जा सकती हैं और समय बचा सकती हैं।", "आत्मविश्वास: साइकिल चलाने से उनके भीतर एक नया स्वाभिमान जागा।", "चुनौतियां: उन्हें पुरुषों के ताने और मज़ाक सहने पड़े, पर उन्होंने हार नहीं मानी।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "बाज और साँप" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - बाज और साँप", "बाज और साँप",
                    "निर्मल वर्मा जी की एक प्रतीकात्मक कहानी।", "Key Concept: जीवन जीने के दो अलग दृष्टिकोण - साहस और कायरता।", R.drawable.ic_book_icon,
                    "बाज की असीमित आकाश को छूने की इच्छा।", "साँप का अपनी अंधेरी खोह में ही संतुष्ट रहना।", R.drawable.ic_target,
                    "साहस और संघर्ष के महत्व का प्रतिपादन।", "Note: स्वतंत्रता और वीरता ही जीवन के असली आनंद हैं।", R.drawable.ic_sparkle,
                    "आकाश की ऊँचाइयों को नापने का जज्बा।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("बाज: साहस, संघर्ष और आज़ादी का प्रतीक जो मरने के बाद भी अमर हो गया।", "साँप: संकीर्ण सोच, डर और गुलामी में ही खुश रहने वाले व्यक्ति का प्रतीक।", "संवाद: बाज और साँप के बीच जीवन के मूल्यों को लेकर हुई बहस।", "लहरों का गान: सागर की लहरें भी बाज़ जैसे वीरों के लिए ही गीत गाती हैं।", "शिक्षा: जीवन वही है जो चुनौतियों का सामना करे और आज़ादी के लिए संघर्ष करे।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "टोपी" -> createFourPages("8", "Hindi", 
                    "Grade 8 Hindi - टोपी", "टोपी",
                    "सृंजय द्वारा रचित एक लोककथा आधारित कहानी।", "Key Concept: एक छोटी सी गौरैया की जिद्द और आत्मविश्वास की जीत।", R.drawable.ic_book_icon,
                    "गवरइया का रूई के फाहे से टोपी बनवाने तक का सफर।", "राजा और उसके तंत्र की पोल खोलना।", R.drawable.ic_target,
                    "काम की कीमत और ईमानदारी का महत्व।", "Note: मेहनत और लगन से बड़े से बड़ा काम संभव है।", R.drawable.ic_sparkle,
                    "राजा बनाम गवरइया के बहाने सत्ता पर व्यंग्य।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("गवरइया: एक छोटी चिड़िया जो आत्मसम्मान और लगन की मिसाल है।", "टोपी: प्रतिष्ठा और शासन का प्रतीक, जिसे गवरइया ने अपनी मेहनत से हासिल किया।", "कारीगर: धुनिया, कोरी, बुनकर और दर्जी - गवरइया ने सबको उनकी सही मज़दूरी दी।", "व्यंग्य: राजा द्वारा जनता का शोषण और बिना मज़दूरी के काम कराने पर करारा प्रहार।", "निष्कर्ष: जो मज़दूरी देता है, वही असली काम करा सकता है, राजा तो केवल 'गपोड़ी' था।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                else -> getFallbackPages(grade, "Hindi", chapter)
            }
            "9" -> when (chapter) {
                "दो बैलों की कथा" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - दो बैलों की कथा", "दो बैलों की कथा",
                    "दो बैलों (हीरा और मोती) की मित्रता और उनके संघर्ष की कहानी।", "Key Concept: सच्ची मित्रता और स्वतंत्रता के महत्व का वर्णन।", R.drawable.ic_book_icon,
                    "सच्ची मित्रता और स्वतंत्रता के महत्व का वर्णन।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "एक सशक्त सामाजिक संदेश।", "Note: कवि प्रेमचंद्र की कालजयी रचना।", R.drawable.ic_sparkle,
                    "कवि प्रेमचंद्र की कालजयी रचना।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("मुख्य पात्र: झूरी के दो बैल - हीरा (गंभीर/सहनशील) और मोती (क्रोधी/साहसी)।", "सम्बन्ध: जानवरों और मनुष्यों के बीच गहरा भावनात्मक जुड़ाव।", "स्वतंत्रता: आज़ादी सहज नहीं मिलती, उसके लिए निरंतर संघर्ष करना पड़ता है।", "नीति: परोपकार और एकता में ही बल है।", "प्रेमचंद की शैली: सरल भाषा और व्यंग्य का प्रयोग।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "ल्हासा की ओर" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - ल्हासा की ओर", "ल्हासा की ओर",
                    "लेखक की तिब्बत यात्रा का विवरण।", "Key Concept: तिब्बत के समाज, संस्कृति और भूगोल का चित्रण।", R.drawable.ic_book_icon,
                    "तिब्बत के समाज, संस्कृति और भूगोल का चित्रण।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "यात्रा के चुनौतीपूर्ण अनुभवों का संस्मरण।", "Note: राहुल सांकृत्यायन की प्रसिद्ध रचना।", R.drawable.ic_sparkle,
                    "राहुल सांकृत्यायन की प्रसिद्ध रचना।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("यात्रा वृत्तांत: राहुल सांकृत्यायन को 'घुमक्कड़ शास्त्र' का जनक माना जाता है।", "तिब्बती समाज: जाति-पाति और छुआछूत का अभाव, औरतों का पर्दा न करना।", "कठिनाइयां: थोंगला के खतरनाक मोड़, डाकुओं का भय और ऊँची पहाड़ियों चढ़ना।", "भिखमंगे का वेश: लेखक ने डाकुओं से बचने के लिए भिखमंगे का वेश धारण किया था।", "महत्व: शेकर विहार की कंजुर (बुद्ध वचन अनुवाद) की हस्तलिखित पोथियों का अध्ययन।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "उपभोक्तावाद की संस्कृति" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - उपभोक्तावाद की संस्कृति", "उपभोक्तावाद की संस्कृति",
                    "आधुनिक समाज में उपभोक्तावाद के प्रभाव पर निबंध।", "Key Concept: विज्ञापन और दिखावे की दुनिया का विश्लेषण।", R.drawable.ic_book_icon,
                    "विज्ञापन और दिखावे की दुनिया का विश्लेषण।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "हमारी जीवनशैली और मूल्यों पर विचार।", "Note: श्यामाचरण दुबे का विचारात्मक निबंध।", R.drawable.ic_sparkle,
                    "श्यामाचरण दुबे का विचारात्मक निबंध।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("मुख्य विचार: आज हम सुख की व्याख्या केवल 'भोग' में खोज रहे हैं।", "विज्ञापन का प्रभाव: विज्ञापन हमें उन चीज़ों को खरीदने के लिए मजबूर करते हैं जिनकी हमें ज़रूरत नहीं है।", "दिखावा: समाज के उच्च वर्ग द्वारा अपनाई गई जीवनशैली का अनुकरण करना 'प्रतिष्ठा' का मुद्दा बन गया है।", "दुष्प्रभाव: मानवीय संबंधों में गिरावट और संसाधनों का अपव्यय।", "चेतावनी: यदि यह संस्कृति बढ़ती रही, तो सामाजिक विषमता और अशांति फैलेगी।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "साँवले सपनों की याद" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - साँवले सपनों की याद", "साँवले सपनों की याद",
                    "प्रसिद्ध पक्षी विज्ञानी सालिम अली का संस्मरण।", "Key Concept: पक्षियों के प्रति उनके प्रेम और समर्पण का वर्णन।", R.drawable.ic_book_icon,
                    "पक्षियों के प्रति उनके प्रेम और समर्पण का वर्णन।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "प्रकृति और पर्यावरण के प्रति संवेदनशीलता।", "Note: जाबिर हुसैन की भावपूर्ण रचना।", R.drawable.ic_sparkle,
                    "जाबिर हुसैन की भावपूर्ण रचना।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("सालिम अली: 'बर्ड वॉचर' के रूप में प्रसिद्ध, जिन्होंने अपना पूरा जीवन पक्षियों के संरक्षण में लगा दिया।", "बदलाव का क्षण: बचपन में एक गौरैया के घायल होने की घटना ने उन्हें पक्षी प्रेमी बना दिया।", "पर्यावरण प्रेम: उन्होंने चौधरी चरण सिंह से साइलेंट वैली को बचाने का आग्रह किया था।", "दर्शन: प्रकृति को उसकी अपनी आँखों से देखना, न कि मनुष्य की स्वार्थी आँखों से।", "लेखन शैली: डायरीनुमा संस्मरण जो सालिम अली की अनुपस्थिति में उनकी यादों को ताज़ा करता है।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "प्रेमचंद के फटे जूते" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - प्रेमचंद के फटे जूते", "प्रेमचंद के फटे जूते",
                    "प्रेमचंद की सादगी और उनके संघर्ष का चित्रण।", "Key Concept: दिखावे की प्रवृत्ति पर तीखा प्रहार।", R.drawable.ic_book_icon,
                    "दिखावे की प्रवृत्ति पर तीखा प्रहार।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "एक महान साहित्यकार के व्यक्तित्व का विश्लेषण।", "Note: हरिशंकर परसाई की व्यंग्यात्मक रचना।", R.drawable.ic_sparkle,
                    "हरिशंकर परसाई की व्यंग्यात्मक रचना।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("व्यंग्य: एक तस्वीर जिसमें प्रेमचंद फटे जूते पहनकर मुस्कुरा रहे हैं, उसी पर आधारित प्रहार।", "प्रेमचंद का व्यक्तित्व: सादगी, ईमानदारी और जैसा अंदर वैसा बाहर होने का गुण।", "समाज पर कटाक्ष: जो लोग अपनी गरिमा बचाने के लिए पर्दे (दिखावे) का सहारा लेते हैं।", "टीला: समाज की कुरीतियों और बाधाओं को 'टीला' कहा गया है जिससे टकराकर जूता फट गया।", "मुस्कान: एक दर्दनाक और तीखी मुस्कान जो उन लोगों पर हंस रही है जो हकीकत छुपाते हैं।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "मेरे बचपन के दिन" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - मेरे बचपन के दिन", "मेरे बचपन के दिन",
                    "महादेवी वर्मा के बचपन के संस्मरण।", "Key Concept: उस समय के सामाजिक वातावरण और शिक्षा का चित्रण।", R.drawable.ic_book_icon,
                    "उस समय के सामाजिक वातावरण और शिक्षा का चित्रण।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "परिवार और सहपाठियों के साथ संबंधों का वर्णन।", "Note: एक सरल और हृदयस्पर्शी संस्मरण।", R.drawable.ic_sparkle,
                    "एक सरल और हृदयस्पर्शी संस्मरण।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("पारिवारिक पृष्ठभूमि: महादेवी के परिवार में कई पीढ़ियों बाद लड़की का जन्म हुआ था, जिसे बहुत लाड़ मिला।", "विदुषी महिलाएँ: उनकी माता को हिंदी और संस्कृत का ज्ञान था, जिन्होंने उन्हें साहित्य की ओर मोड़ा।", "साम्प्रदायिक एकता: ज़ेबुन्निसा और महादेवी के बीच जो संबंध था, वह हिंदू-मुस्लिम भाईचारे की मिसाल है।", "शिक्षा: प्रयाग महिला विद्यापीठ में उनकी शिक्षा और कविता लेखन की शुरुआत।", "संदेश: बचपन की निर्दोष यादें और उस समय का सद्भाव।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "एक कुत्ता और एक मैना" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - एक कुत्ता और एक मैना", "एक कुत्ता और एक मैना",
                    "रवींद्रनाथ टैगोर और उनके पशु-पक्षियों के प्रति प्रेम का वर्णन।", "Key Concept: पशु-पक्षियों के प्रति मानवीय संवेदना का चित्रण।", R.drawable.ic_book_icon,
                    "पशु-पक्षियों के प्रति मानवीय संवेदना का चित्रण।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "शांतिनिकेतन के वातावरण का सजीव वर्णन।", "Note: हजारी प्रसाद द्विवेदी की ललित निबंध शैली।", R.drawable.ic_sparkle,
                    "हजारी प्रसाद द्विवेदी की ललित निबंध शैली।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("गुरुदेव का प्रेम: रवींद्रनाथ टैगोर पशुओं की मूक भाषा को भी समझते थे।", "कुत्ते की वफादारी: गुरुदेव के मरने के बाद कुत्ते का शांत रहना और उनकी अस्थियों के पास मौन बैठना।", "मैना का करुण भाव: एक लंगड़ी मैना की आँखों में छिपे दुख को केवल गुरुदेव ही पहचान सके।", "मानवीय संवेदना: जीव-जंतुओं में भी वही संवेदनाएं होती हैं जो मनुष्यों में, बस वे व्यक्त नहीं कर पाते।", "लेखन: यह निबंध प्रकृति के साथ हमारे गहरे संबंध को उजागर करता है।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "बच्चे काम पर जा रहे हैं" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - बच्चे काम पर जा रहे हैं", "बच्चे काम पर जा रहे हैं",
                    "बाल श्रम की समस्या पर एक मर्मस्पर्शी कविता।", "Key Concept: समाज की संवेदनशीलता पर प्रश्न।", R.drawable.ic_book_icon,
                    "समाज की संवेदनशीलता पर प्रश्न।", "Example: Look up your textbook.", R.drawable.ic_target,
                    "बच्चों के बचपन के छिन जाने का दर्द।", "Note: राजेश जोशी की प्रभावशाली कविता।", R.drawable.ic_sparkle,
                    "राजेश जोशी की प्रभावशाली कविता।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("कोहरे भरी सुबह: कड़कड़ाती ठंड में बच्चों का काम पर जाना समाज के लिए एक बड़ा सवाल है।", "विवशता: क्या खेलने के लिए गेंदें ख़त्म हो गई हैं? क्या रंगीन किताबें दीमक खा गई हैं?", "सामाजिक उदासीनता: लोग इस समस्या को एक सामान्य खबर की तरह लेते हैं, जबकि यह एक 'सवाल' होना चाहिए।", "बचपन का महत्व: खेल, शिक्षा और स्वतंत्रता के बिना बचपन अधूरा है।", "संदेश: बाल श्रम को जड़ से खत्म करने की आवश्यकता।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "नाना साहब की पुत्री देवी मैना को भस्म कर दिया गया" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - नाना साहब की पुत्री", "नाना साहब की पुत्री",
                    "चपला देवी द्वारा रचित एक ऐतिहासिक रिपोर्ताज।", "Key Concept: 1857 के स्वतंत्रता संग्राम की एक साहसी बालिका की कहानी।", R.drawable.ic_book_icon,
                    "मैना का अपने महल के प्रति लगाव और उसका साहस।", "अंग्रेज जनरल ओटम और सेनापति हे की क्रूरता।", R.drawable.ic_target,
                    "देशभक्ति और बलिदान की अमर गाथा।", "Note: स्वाभिमान के लिए प्राणों की आहुति देने का संदेश।", R.drawable.ic_sparkle,
                    "मैना का निडर होकर अंग्रेजों का सामना करना।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("मैना: नाना साहब की बेटी, जो निडर और तर्कशील थी।", "महल: जड़ पदार्थ (मकान) के प्रति अंग्रेजों का गुस्सा, जिसे वे ध्वस्त करना चाहते थे।", "तर्क: मैना ने कहा कि जड़ मकान ने अंग्रेजों का क्या बिगाड़ा है? दोषी तो व्यक्ति होते हैं।", "बलिदान: मैना को धधकती आग में जला दिया गया, पर उसने आज़ादी का दामन नहीं छोड़ा।", "भाषा: तत्सम शब्दों का प्रयोग और सजीव चित्रण।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "साखियाँ एवं सबद" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - कबीर", "Kabir",
                    "कबीरदास जी के भक्ति और ज्ञान पद।", "Key Concept: बाहरी आडंबरों का विरोध और अंतरात्मा की शुद्धि।", R.drawable.ic_book_icon,
                    "मानसरोवर (हृदय) में भक्ति के मोती चुनना।", "सच्चे प्रेमी (ईश्वर) के मिलन से विष का अमृत होना।", R.drawable.ic_target,
                    "जाति-पाति और संप्रदायों से ऊपर उठने का संदेश।", "Note: ईश्वर कण-कण 'सब स्वाँसों की स्वाँस में' मौजूद है।", R.drawable.ic_sparkle,
                    "निर्गुण भक्ति के माध्यम से सामाजिक एकता।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("साखी: ज्ञान की आँखें खोलने वाली बातें (जैसे: हस्ती चढ़िये ज्ञान को सहज दुलीचा डारि)।", "समानता: 'काबा फिरि कासी भया' - राम और रहीम एक ही हैं।", "सबद: मोको कहाँ ढूँढे रे बंदे, मैं तो तेरे पास में (मूर्ति या मंदिर में नहीं)।", "चेतावनी: कबीर ऊँचे कुल में जन्म लेने से नहीं, कर्मों से महान बनने की बात करते हैं।", "सधुक्कड़ी भाषा: कबीर की अनूठी और प्रभावशाली काव्य शैली।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "वाख" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - वाख", "Lalleshwari",
                    "कश्मीरी कवयित्री ललद्यद (Lalleshwari) की रचनाएँ।", "Key Concept: ईश्वर प्राप्ति के लिए सहज भक्ति और मोह का त्याग।", R.drawable.ic_book_icon,
                    "कच्चे धागे की रस्सी से जीवन की नाव खींचना।", "सच्चे ज्ञान के माध्यम से भवसागर पार करना।", R.drawable.ic_target,
                    "आत्मज्ञान ही सच्चा ज्ञान है।", "Note: भेदभाव को त्यागकर स्वयं को पहचानना ही ईश्वर को पहचानना है।", R.drawable.ic_sparkle,
                    "भक्ति की सरलता और आडंबरहीनता।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("वाख: कश्मीरी शैली की चार पंक्तियों वाली कविता।", "प्रतीक: 'कच्चे धागे की रस्सी' (नश्वर शरीर/साँसें) और 'पानी टपकना' (बीतता समय)।", "अहंकार: अधिक खाने से कुछ नहीं होगा, पर न खाने से (व्रत) अहंकार पैदा होगा।", "निष्कर्ष: खुलेगी सांकल बंद द्वार की (जब मन के द्वार खुलेंगे)।", "संदेश: हिंदू-मुसलमान में भेद न करना और ज्ञानी होना (स्वयं को जानना)।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "सवैये" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - सवैये", "Raskhan",
                    "कृष्ण भक्त रसखान के प्रसिद्ध सवैये।", "Key Concept: कृष्ण और उनके ब्रज के प्रति असीम प्रेम और समर्पण।", R.drawable.ic_book_icon,
                    "मानुस हौं तो वही रसखानि... (मनुष्य रूप में ब्रज में ही जन्म लेने की इच्छा)।", "कृष्ण की लाठ और कमरिया पर तीनों लोकों का सुख न्यौछावर करना।", R.drawable.ic_target,
                    "कृष्ण रूप माधुरी और भक्ति रस।", "Note: प्रकृति के हर कण में कृष्ण का दर्शन करना।", R.drawable.ic_sparkle,
                    "ब्रज की कुंजों और गोवर्धन पर्वत के प्रति श्रद्धा।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("पुनर्जन्म: रसखान चाहते हैं कि वे पत्थर बनें तो गोवर्धन का, पक्षी बनें तो यमुना किनारे कदम्ब का।", "त्याग: कृष्ण की 'लकुटी और कामरिया' के लिए राजपद को भी छोड़ने को तैयार।", "गोपी भाव: कृष्ण का रूप धारण करने की इच्छा, पर मुरली को अपने होठों पर न रखना (सौत मानकर)।", "भक्ति: कृष्ण के गाँव-गाँव की मिट्टी और पशुओं के प्रति लगाव।", "भाषा: ब्रजभाषा की मधुरता और सवैया छंद का उत्कृष्ट प्रयोग।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "कैदी और कोकिला" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - कैदी और कोकिला", "कैदी और कोकिला",
                    "माखनलाल चतुर्वेदी की एक प्रसिद्ध देशभक्ति कविता।", "Key Concept: जेल की काल-कोठरी में कैदी और कोयल का संवाद।", R.drawable.ic_book_icon,
                    "अंग्रेज शासन की क्रूरता और जेल के यातनाओं का वर्णन।", "कोयल की कूक को आजादी का संदेश मानना।", R.drawable.ic_target,
                    "हथकड़ियों को अंग्रेजों का 'गहना' बताना।", "Note: देश की आजादी के लिए मर-मिटने की प्रेरणा।", R.drawable.ic_sparkle,
                    "स्वतंत्रता सेनानियों के अटूट साहस की कहानी।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("स्वतंत्रता सेनानी: कवि स्वयं जेल में हैं और कोयल से अपनी व्यथा साझा करते हैं।", "अंधकार: शासन की तुलना 'तम' (अंधेरे) से की गई है जो अन्याय का प्रतीक है।", "गहना: हथकड़ियाँ कवि के लिए बंधन नहीं, बल्कि 'ब्रिटिश राज का गहना' हैं।", "कोयल का स्वर: कोयल आधी रात को कूक रही है, जिसे कवि ने 'विद्रोह के बीज' बोना कहा है।", "संकल्प: गांधी जी के आह्वान पर अपना सबकुछ आहुत करने का दृढ़ निश्चय।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "ग्राम श्री" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - ग्राम श्री", "Sumitranandan Pant",
                    "सुमित्रानंदन पंत द्वारा रचित प्रकृति चित्रण।", "Key Concept: ग्रामीण प्रकृति की सुंदरता और संपन्नता का वर्णन।", R.drawable.ic_book_icon,
                    "खेतों में लहलहाती फसलें और पेड़ों पर लदे फल।", "रंग-बिरंगे फूलों और तितलियों का सजीव चित्रण।", R.drawable.ic_target,
                    "प्रकृति का मानवीयकरण और सौंदर्य।", "Note: धरती को हीरा, पन्ना और नीलम जैसे रत्नों की तरह चमकता बताना।", R.drawable.ic_sparkle,
                    "गाँव की सादगी और प्राकृतिक वैभव।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("फसलें: गेहूँ, जौ, अरहर और सनई के सोने के समान लहलहाते खेत।", "फल: पेड़ों पर पकते हुए पीले अमरुद और जामुन।", "गंगा की रेती: गंगा किनारे की बालू पर पड़ती धूप और पक्षियों का कलरव।", "प्रतीक: 'मरकत डिब्बे-सा खुला ग्राम' - गाँव एक सुंदर रत्न जड़ित डिब्बे की तरह है।", "कवि की दृष्टि: पंत जी ने गाँव को 'अमिय-सा' शीतल और सुंदर बताया है।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "चंद्र गहना से लौटती बेर" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - चंद्र गहना", "Kedarnath Agarwal",
                    "केदारनाथ अग्रवाल की प्रकृति पर आधारित कविता।", "Key Concept: प्रकृति के छोटे-छोटे दृश्यों में सौंदर्य की खोज।", R.drawable.ic_book_icon,
                    "खेत की मेड़ पर बैठकर प्रकृति का अवलोकन।", "एक 'बीते' (छोटे) के बराबर चने का पौधा और उसके सिर पर गुलाबी फूल।", R.drawable.ic_target,
                    "बगुले की धूर्तता और प्रकृति की सहजता।", "Note: शहर की भीड़ से दूर शांति का अनुभव।", R.drawable.ic_sparkle,
                    "प्रकृति का एक सुंदर और शांत कोना।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("चना: एक ठिगना पौधा, सिर पर गुलाबी मुरैठा बाँधे (दूल्हे की तरह प्रतीत होना)।", "अलसी: हठीली नायिका जो 'छू लो तो हृदय का दान दूँ' कहती है।", "बगुला: ध्यानमग्न होकर मछली पकड़ने वाला, जो ढोंग का प्रतीक है।", "सारस: प्रेम की सुरीली कूक सुनाने वाला पक्षी।", "शिक्षा: प्रकृति का हर अंश अपनी जगह सुंदर और महत्वपूर्ण है।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "मेघ आए" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - मेघ आए", "Sarveshwar Dayal Saxena",
                    "बादलों के आगमन का मानवीयकरण चित्रण।", "Key Concept: बादलों की तुलना शहर से आए मेहमान (दामाद) से करना।", R.drawable.ic_book_icon,
                    "गाँव में बादलों के आने पर मचने वाली हलचल।", "हवा में उड़ती धूल, पेड़ों का झुकना और तालाबों का खुश होना।", R.drawable.ic_target,
                    "प्रकृति और ग्रामीण परिवेश का अनूठा मिलन।", "Note: वर्षा ऋतु की प्रतीक्षा और आनंद का उत्सव।", R.drawable.ic_sparkle,
                    "स्वागत की तैयारी और प्रकृति का उल्लास।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("प्रतीक: बादलों को 'बन-ठन के' सँवर कर आए दामाद के रूप में दिखाया गया है।", "ग्रामीण दृश्य: लड़कियों की तरह भागती हवा, बुज़ुर्ग की तरह झुकते पेड़।", "तालाब: मेहमान के पाँव धोने के लिए परात में पानी लाने का सुंदर चित्रण।", "बिजली: बाँध का टूट जाना और मिलन के आँसू (बारिश)।", "अलंकार: मानवीयकरण अलंकार का श्रेष्ठ उदाहरण।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "यमराज की दिशा" -> createFourPages("9", "Hindi", 
                    "Grade 9 Hindi - यमराज की दिशा", "Chandrakant Devtale",
                    "चंद्रकांत देवताले की एक विचारोत्तेजक कविता।", "Key Concept: आधुनिक युग में बढ़ती हुई हिंसा और डर का चित्रण।", R.drawable.ic_book_icon,
                    "माँ की सीख कि 'दक्षिण दिशा में पैर करके मत सोना'।", "यमराज का घर दक्षिण में माना जाता है।", R.drawable.ic_target,
                    "आज हर दिशा दक्षिण (खतरनाक) बन गई है।", "Note: केवल एक भौगोलिक दिशा नहीं, बल्कि शोषण की व्यवस्था।", R.drawable.ic_sparkle,
                    "चारों ओर बढ़ती हुई क्रूरता और विनाश।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("माँ की सीख: माँ यमराज के क्रोध से बचने के लिए दक्षिण दिशा में पैर न करने को कहती थी।", "बदलाव: अब केवल दक्षिण नहीं, बल्कि हर दिशा में 'यमराज के महल' (शक्ति केंद्र) खड़े हैं।", "प्रतीक: यमराज की दहकती आँखें - अर्थात् आज के समय में हर तरफ खतरा और हिंसा है।", "संदेश: हमें सचेत रहने की ज़रूरत है क्योंकि विनाशकारी शक्तियां अब सर्वव्यापी हो गई हैं।", "निष्कर्ष: वर्तमान समय का डरावना चेहरा और सामाजिक संवेदनहीनता।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                else -> getFallbackPages(grade, "Hindi", chapter)
            }
            "10" -> when (chapter) {
                "पद" -> createFourPages("10", "Hindi", 
                    "Grade 10 Hindi - पद", "पद",
                    "सूरदास के भ्रमरगीत से उद्धृत पद।", "Concept: गोपियों की विरह वेदना और ऊधो को उलाहना।", R.drawable.ic_book_icon,
                    "कृष्ण के प्रति अनन्य प्रेम का वर्णन।", "निर्गुण भक्ति पर सगुण भक्ति की विजय।", R.drawable.ic_target,
                    "काव्य सौंदर्य और मुहावरेदार भाषा।", "भक्ति काल की महत्ता।", R.drawable.ic_sparkle,
                    "कृष्ण के प्रति समर्पण और योग मार्ग का विरोध।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("भ्रमरगीत: सूरदास के इस अंश में गोपियों ने 'भ्रमर' (भौंरे) के माध्यम से उद्धव पर तीखा व्यंग्य किया है, क्योंकि वे कृष्ण के प्रेम को नहीं समझ सके।", "प्रीति-नदी: गोपियों के अनुसार, उद्धव कृष्ण के पास रहकर भी उनके प्रेम से अछूते रहे, जैसे कमल का पत्ता पानी में रहकर भी गीला नहीं होता।", "हारिल की लकड़ी: गोपियों के लिए कृष्ण 'हारिल पक्षी की लकड़ी' के समान हैं, जिसे वे सोते-जागते और स्वप्न में भी अपने मन से अलग नहीं कर सकतीं।", "सगुण बनाम निर्गुण: यह संवाद सिद्ध करता है कि गोपियों का सगुण प्रेम उद्धव के शुष्क 'निर्गुण ज्ञान' और 'योग मार्ग' से कहीं अधिक गहरा और सार्थक है।", "राजा का धर्म: अंत में गोपियाँ उद्धव को याद दिलाती हैं कि एक सच्चे राजा का धर्म अपनी प्रजा को सताना नहीं, बल्कि उनके दुखों को दूर करना होता है।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "राम-लक्ष्मण-परशुराम संवाद" -> createFourPages("10", "Hindi", 
                    "Grade 10 Hindi - राम-लक्ष्मण-परशुराम संवाद", "राम-लक्ष्मण-परशुराम संवाद",
                    "तुलसीदास के रामचरितमानस से संकलित अंश।", "Concept: धनुष टूटने पर परशुराम का क्रोध।", R.drawable.ic_book_icon,
                    "लक्ष्मण की व्यंग्योक्तियाँ और परशुराम का अहंकार।", "राम की शालीनता और विनय।", R.drawable.ic_target,
                    "चौपाई और दोहा छंद का प्रयोग।", "वीर रस और रौद्र रस का संगम।", R.drawable.ic_sparkle,
                    "शक्ति, अहंकार और मर्यादा के बीच का अद्भुत संवाद।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("शिव-धनुष का टूटना: सीता स्वयंवर में राम द्वारा शिव का पुराना धनुष टूटने पर परशुराम अत्यधिक क्रोधित होकर सभा में आए और इसे अपना अपमान माना।", "लक्ष्मण का तर्क: लक्ष्मण ने निडर होकर कहा कि बचपन में हमने ऐसी कई 'धनुहियाँ' तोड़ी थीं, तब तो आप कभी इतने क्रोधित नहीं हुए, तो फिर इसी पर क्यों?", "परशुराम का फरसा: परशुराम बार-बार अपने 'फरसे' का भय दिखाकर लक्ष्मण को डराने की कोशिश करते हैं और अपनी वीरता एवं शत्रुओं के विनाश का बखान करते हैं।", "वीर बनाम क्रोधी: लक्ष्मण ने समझाया कि 'शूरवीर' युद्ध में अपनी वीरता दिखाते हैं, जबकि 'कायर' केवल अपनी डींगें हांकते और दूसरों को डराने की कोशिश करते हैं।", "राम की मर्यादा: जब परशुराम का क्रोध चरम पर पहुँचा, तब मर्यादा पुरुषोत्तम राम ने अपने शीतल वचनों से उनके क्रोध की अग्नि को शांत किया और स्थिति संभाली।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "सवैय्या और कवित्त" -> createFourPages("10", "Hindi", 
                    "Grade 10 Hindi - सवैय्या और कवित्त", "सवैय्या और कवित्त",
                    "देव के सवैय्य और कवित्त में कृष्ण रूप माधुरी।", "Concept: सामंती परिवेश और श्रृंगारिक चित्रण।", R.drawable.ic_book_icon,
                    "वसंत को बालक के रूप में चित्रित करना।", "पूर्णिमा की रात की चाँदनी का वर्णन।", R.drawable.ic_target,
                    "ब्रजभाषा की कोमलता और मधुरता।", "रीतिकाल की काव्यगत विशेषताएँ।", R.drawable.ic_sparkle,
                    "प्रकृति का मानवीयकरण और सौंदर्य का अनूठा वर्णन।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("कृष्ण रूप माधुरी: सवैये में कवि देव ने कृष्ण के राजसी वैभव और उनके नूपुर, किंकिणी एवं पीतांबर की सुंदरता का बहुत ही बारीक और सजीव चित्रण किया है।", "वसंत का पालना: 'कवित्त' में वसंत ऋतु को एक नवजात शिशु के रूप में दिखाया गया है, जहाँ पेड़-पौधों की डालियाँ उसका पालना और नए पत्ते उसके खिलौने हैं।", "प्रकृती की सजीवता: कोयल, तोता और मोर वसंत रूपी बालक को बहलाते हैं, जो प्रकृति और मानव जीवन के गहरे संबंध को दर्शाता है।", "चाँदनी रात का सौंदर्य: पूर्णिमा की रात में आकाश स्फटिक शिलाओं से बना एक पारदर्शी मंदिर प्रतीत होता है, जहाँ चारों ओर सफेद दूधिया रोशनी फैली है।", "राधा का प्रतिबिंब: कवि ने आकाश में चमकతే चाँद को 'राधा' के मुख के प्रतिबिंब के समान बताया है, जो उनकी श्रृंगारिक कल्पना की पराकाष्ठा है।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "आत्मकथ्य" -> createFourPages("10", "Hindi", 
                    "Grade 10 Hindi - आत्मकथ्य", "आत्मकथ्य",
                    "जयशंकर प्रसाद की कविता 'आत्मकथ्य' का सारांश।", "Concept: अपनी असफलताओं और दुखों का चित्रण।", R.drawable.ic_book_icon,
                    "जीवन की सादगी और आडंबरहीनता।", "मौन रहकर दूसरों की कथा सुनने की इच्छा।", R.drawable.ic_target,
                    "छायावादी काव्य शैली का उदात्त उदाहरण।", "निजी जीवन के यथार्थ की अभिव्यक्ति।", R.drawable.ic_sparkle,
                    "कवि की विनम्रता और जीवन की सच्चाई की अभिव्यक्ति।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("मधुप (मन): कवि जयशंकर प्रसाद अपने 'मन' को एक भौंरे के रूप में चित्रित करते हैं, जो अपनी बीती हुई कहानी को सुनाना तो चाहता है, पर वह दुखों से भरी है।", "उपहास से बचाव: कवि कहते हैं कि यदि वे अपनी सादगी और असफलताओं की कहानी सुनाएंगे, तो लोग उनकी मदद करने के बजाय उनका उपहास (मज़ाक) करेंगे।", "सुखद स्मृतियाँ: उनके पास कुछ सुखद पल भी थे, जिन्हें वे अपनी 'पाथेय' (रास्ते का संबल) मानते हैं, और उन्हें सबके सामने उजागर नहीं करना चाहते।", "मौन की इच्छा: अपनी कम सफलता मिलने पर कवि दूसरों की महान उपलब्धियाँ सुनना और मौन रहना अधिक बेहतर समझते हैं।", "छायावादी शैली: यह कविता प्रतीकों और तत्सम शब्दों के माध्यम से एक संवेदनशील कवि के अंतर्मन और उसकी प्रखर विनम्रता को दर्शाती है।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "उत्साह और अट नहीं रही है" -> createFourPages("10", "Hindi", 
                    "Grade 10 Hindi - निराला की कविताएँ", "निराला की कविताएँ",
                    "बादल का आह्वान और वसंत की सुंदरता।", "Concept: उत्साह में क्रांति का स्वर और फागुन की मादकता।", R.drawable.ic_book_icon,
                    "प्रकृति के माध्यम से नवजागरण का संदेश।", "बादलों को 'नवजीवन वाले' कहना।", R.drawable.ic_target,
                    "मुक्त छंद और तत्सम प्रधान भाषा।", "मानवीयकरण अलंकार का प्रयोग।", R.drawable.ic_sparkle,
                    "क्रांति का स्वर और प्रकृति की असीम सुंदरता।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("उत्साह: बादल को 'क्रांति दूत' माना गया है जो समाज में नया बदलाव ला सकता है।", "गरजो: कवि बादलों से बरसने के बजाय 'गरजने' के लिए कहते हैं ताकि सोए हुए लोग जागें।", "अट नहीं रही है: फागुन की सुंदरता इतनी अधिक है कि वह न तो आँखों में समा रही है और न ही प्रकृति में।", "मादकता: फागुन की हवा चारों ओर सुगंध फैला रही है और पेड़ों पर नई पत्तियाँ आ गई हैं।", "संदेश: प्रकृति और समाज दोनों में स्फूर्ति और नयापन लाने का आह्वान।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "यह दंतुरित मुस्कान और फसल" -> createFourPages("10", "Hindi", 
                    "Grade 10 Hindi - नागार्जुन", "Nagार्जुन",
                    "बच्चे की मुस्कान और फसल के पीछे श्रम का महत्व।", "Concept: जीवंतता का अनुभव और माटी का गुणधर्म।", R.drawable.ic_book_icon,
                    "फसल में नदियों के पानी और सूरज की किरणों का जादू।", "छोटा बच्चा और प्रवासी पिता का मिलन।", R.drawable.ic_target,
                    "सरल और ग्रामीण परिवेश की भाषा।", "प्रकृति और मनुष्य के अंतर्संबंध।", R.drawable.ic_sparkle,
                    "जीवन का उल्लास और मनुष्य के परिश्रम का महत्व।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("दंतुरित मुस्कान: बच्चे के नए निकलते दांतों वाली मुस्कान मृतक में भी जान डाल सकती है।", "पिता की स्थिति: कवि (पिता) खुद को 'प्रवासी' और 'इतर' (दूसरा) मानते हैं क्योंकि वे लंबे समय बाद घर लौटे हैं।", "फसल: यह नदियों के पानी का जादू, मनुष्य के हाथों का स्पर्श और सूरज की किरणों का रूपांतरण है।", "सहयोग: फसल किसी एक का परिणाम नहीं, बल्कि प्रकृति और मनुष्य के सामूहिक परिश्रम का फल है।", "सांस्कृतिक जुड़ाव: माटी के गुणधर्म और मानवीय मूल्यों का सुंदर चित्रण।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "छाया मत छूना" -> createFourPages("10", "Hindi", 
                    "Grade 10 Hindi - छाया मत छूना", "छाया मत छूना",
                    "गिरिजा कुमार माथुर की कविता का संदेश।", "Concept: अतीत की यादों में न खोने की चेतावनी।", R.drawable.ic_book_icon,
                    "यथार्थ का सामना करने की प्रेरणा।", "दुख का दूना होना यदि अतीत को याद किया जाए।", R.drawable.ic_target,
                    "जीवन की कड़वी सच्चाइयों का स्वीकार।", "भविष्य के प्रति आशावादी रुख।", R.drawable.ic_sparkle,
                    "अतीत से मुक्त होकर वर्तमान को जीने की प्रेरणा।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("छाया (अतीत): सुखद यादों के पीछे भागना केवल दुख को बढ़ाता है (मृगतृष्णा)।", "प्रभुता का शरण-बिंब: यश, वैभव और सत्ता की खोज केवल मानसिक भ्रम है।", "यथार्थ का पूजन: जो बीत गया उसे भूलकर वर्तमान का सामना करना ही बुद्धिमानी है।", "दुविधा: जब इंसान अतीत और वर्तमान के बीच उलझता है, तो उसका साहस कमज़ोर पड़ जाता है।", "शिक्षा: जीवन की कठिन सच्चाइयों को स्वीकार करें और आगे बढ़ें।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "कन्यादान" -> createFourPages("10", "Hindi", 
                    "Grade 10 Hindi - कन्यादान", "कन्यादान",
                    "ऋतुराज की कविता में माँ की सीख।", "Concept: पारंपरिक कन्यादान से भिन्न दृष्टिकोण।", R.drawable.ic_book_icon,
                    "लड़की को अपनी कोमलता को कमजोरी न बनाने की सलाह।", "वस्त्र और आभूषणों के प्रति सतर्कता।", R.drawable.ic_target,
                    "नारी सशक्तिकरण का संदेश।", "समाज में स्त्री की बदलती स्थिति।", R.drawable.ic_sparkle,
                    "बेटियों के लिए माँ की व्यावहारिक और सशक्त सीख।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("माँ का दुख: बेटी को विदा करना माँ के लिए अपनी 'अंतिम पूँजी' खोने जैसा है।", "सीख 1: चेहरे की सुंदरता पर मत रीझना (यह अस्थायी है)।", "सीख 2: आग रोटियाँ सेंकने के लिए है, जलने के लिए नहीं (घरेलू हिंसा के प्रति सचेत करना)।", "सीख 3: वस्त्र और आभूषण बंधन के समान हैं, इनके लालच में मत पड़ना।", "सशक्तिकरण: लड़की होना पर लड़की जैसी कमज़ोर मत दिखाई देना (अपनी गरिमा और ताकत को बनाए रखना)।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "संगतकार" -> createFourPages("10", "Hindi", 
                    "Grade 10 Hindi - संगतकार", "संगतकार",
                    "मंगलेश डबराल की कविता 'संगतकार' का विश्लेषण।", "Concept: मुख्य कलाकार के सहायक की भूमिका।", R.drawable.ic_book_icon,
                    "त्याग और मनुष्यता का परिचय।", "संगतकार की विफलता नहीं, उसकी महानता।", R.drawable.ic_target,
                    "मददगार लोगों के प्रति सम्मान का भाव।", "कला के पीछे के अदृश्य नायकों की कथा।", R.drawable.ic_sparkle,
                    "अदृश्य सहयोग और मानवीय संवेदना का सम्मान।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("मुख्य स्वर: संगतकार मुख्य गायक की आवाज़ को बिखरने से बचाता है और उसका साथ देता है।", "अंतरा का साथ: जब मुख्य गायक ऊँचे सुरों (सप्तक) में थक जाता है, तब संगतकार उसे सहारा देता है।", "त्याग: वह जानबूझकर अपनी आवाज़ को मुख्य गायक से ऊँची नहीं होने देता।", "मनुष्यता: उसकी इस हिचकिचाहट को उसकी विफलता नहीं, बल्कि उसकी 'मनुष्यता' समझना चाहिए।", "समाज में भूमिका: हर बड़े काम के पीछे कई छोटे सहायकों का हाथ होता है जिन्हें सम्मान मिलना चाहिए।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "नेताजी का चश्मा" -> createFourPages("10", "Hindi", 
                    "Grade 10 Hindi - नेताजी का चश्मा", "नेताजी का चश्मा",
                    "स्वयं प्रकाश की कहानी 'नेताजी का चश्मा'।", "Concept: देशभक्ति की भावना का प्रसार।", R.drawable.ic_book_icon,
                    "हालदार साहब और चश्मे वाले 'कैप्टन' का चरित्र।", "नई पीढ़ी में देश के प्रति सम्मान की उम्मीद।", R.drawable.ic_target,
                    "सामान्य व्यक्ति के योगदान की कहानी।", "कस्बे के वातावरण का सजीव वर्णन।", R.drawable.ic_sparkle,
                    "देशभक्ति केवल सीमाओं पर नहीं, बल्कि मन में होती है।", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("मूर्ति: कस्बे के मुख्य चौराहे पर नेताजी सुभाष चंद्र बोस की संगमरमर की मूर्ति, जिस पर चश्मा नहीं था।", "कैप्टन: एक बूढ़ा, लंगड़ा फेरीवाला जो अपनी दुकान से नेताजी की मूर्ति पर चश्मा लगाता था।", "हालदार साहब: वे कौतुकवश हर बार मूर्ति को देखते थे और कैप्टन की देशभक्ति के कायल थे।", "सरकंडे का चश्मा: कैप्टन की मृत्यु के बाद बच्चों द्वारा बनाया गया सरकंडे का चश्मा नई पीढ़ी की उम्मीद का प्रतीक है।", "देशभक्ति: देशभक्ति दिखाने के लिए सेना में होना ज़रूरी नहीं, छोटे-छोटे कार्यों से भी इसे जताया जा सकता है।", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                else -> getFallbackPages(grade, "Hindi", chapter)
            }
            else -> getFallbackPages(grade, "Hindi", chapter)
        }
    }

    private fun getTeluguPages(grade: String, chapter: String): List<LessonContent> {
        return when (grade) {
            "8" -> when (chapter) {
                "అమ్మకోసం" -> createFourPages("8", "Telugu", 
                    "Grade 8 Telugu - అమ్మకోసం", "అమ్మకోసం",
                    "తల్లి ప్రేమ మరియు త్యాగం యొక్క గొప్పదనం.", "Key Concept: మాతృప్రేమ మరియు గౌరవం.", R.drawable.ic_book_icon,
                    "నన్నయ భట్టు రాసిన మహాభారతం నుండి గ్రహించబడిన కథ.", "Key Concept: నన్నయ కవితా శైలి.", R.drawable.ic_target,
                    "గరుత్మంతుడు తన తల్లి దాస్యాన్ని పోగొట్టడానికి చేసిన ప్రయత్నం.", "Note: ధైర్యం మరియు పట్టుదల.", R.drawable.ic_sparkle,
                    "మాతృభక్తికి నిదర్శనమైన పౌరాణిక గాథ.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("మాతృప్రేమ: ఈ పాఠం ద్వారా నన్నయ భట్టు తల్లి ప్రేమ ఎంతటి గొప్పదో, బిడ్డల కోసం తల్లి పడే తపనను అద్భుతంగా వర్ణించారు.", "వినత దాస్యం: తన తల్లి వినత అనుభవించిన దాస్యాన్ని చూసి భరించలేక, దానిని తొలగించడానికి గరుత్మంతుడు చేసిన సాహసోపేతమైన పోరాటం.", "అమృతం కోసం: తల్లి విముక్తికై దేవలోకం నుండి ఇంద్రుడిని ఎదిరించి అమృతాన్ని తెచ్చిన గరుత్మంతుని పట్టుదల మనకు స్ఫూర్తిదాయకం.", "నన్నయ కవిత్వం: ఆదికవి నన్నయ రాసిన ఆంధ్ర మహాభారతంలోని 'ఆదిపర్వం' నుండి ఈ పాఠం గ్రహించబడింది, ఇది తెలుగు కవిత్వంలోని మాధుర్యాన్ని చాటుతుంది.", "ధర్మం మరియు గౌరవం: తల్లిదండ్రులను సేవించడం మరియు వారి మాటను గౌరవించడమే మన నిజమైన ధర్మమని ఈ కథ ద్వారా నేర్చుకోవచ్చు.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "ఇల్లు - ఆనందం" -> createFourPages("8", "Telugu", 
                    "Grade 8 Telugu - ఇల్లు - ఆనందం", "ఇల్లు - ఆనందం",
                    "కుటుంబ బంధాలు మరియు ఉమ్మడి కుటుంబాల ప్రాముఖ్యత.", "Key Concept: ఆత్మీయత మరియు అనుబంధాలు.", R.drawable.ic_book_icon,
                    "నేటి సమాజంలో మారుతున్న కుటుంబ వ్యవస్థ.", "Key Concept: సామాజిక మార్పులు.", R.drawable.ic_target,
                    "పెద్దల పట్ల గౌరవం మరియు పిల్లల పెంపకం.", "Note: బంధాల విలువను గుర్తించడం.", R.drawable.ic_sparkle,
                    "ఇల్లే ఒక స్వర్గం అని చాటిచెప్పే పాఠం.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("కుటుంబం మరియు అనుబంధం: ప్రస్తుత కాలంలో కుటుంబాల మధ్య పెరగాల్సిన ఆత్మీయత మరియు ఉమ్మడి కుటుంబాల గొప్పతనాన్ని ఈ పాఠం వివరిస్తుంది.", "నేటి సమాజం: పట్టణీకరణ వల్ల కుటుంబాలు విడిపోయి, మనుషుల మధ్య దూరం పెరుగుతున్న తీరుపై ఈ పాఠం దృష్టి సారిస్తుంది.", "పెద్దల గౌరవం: ఇంట్లోని పెద్దల అనుభవం మరియు వారి నీడలో పిల్లలు పెరగడం వల్ల కలిగే సురక్షితమైన వాతావరణం గురించి చర్చించబడింది.", "ఇల్లే దేవాలయం: మన ప్రాచీన సంస్కృతిలో ఇంటిని కేవలం ఒక కట్టడంగా కాకుండా, ఒక పవిత్రమైన బంధంగా ఎలా భావిస్తారో వివరిస్తుంది.", "జీవన విలువలు: ఒకరినొకరు గౌరవించుకుంటూ, ప్రేమగా కలిసి మెలిసి ఉండటమే నిజమైన ఆనందమని ఈ పాఠం మనకు బోధిస్తుంది.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "శతక సుధ" -> createFourPages("8", "Telugu", 
                    "Grade 8 Telugu - శతక సుధ", "శతక సుధ",
                    "శతక పద్యాలలోని నైతిక మరియు సామాజిక విలువలు.", "Key Concept: లోకజ్ఞానం మరియు విలువల బోధన.", R.drawable.ic_book_icon,
                    "వేమన, సుమతీ మరియు ఇతర శతక పద్యాల విశ్లేషణ.", "Key Concept: కవిత్వ శైలి.", R.drawable.ic_target,
                    "నిత్య జీవితంలో అనుసరించవలసిన ధర్మ సూత్రాలు.", "Note: పద్యాల ద్వారా జ్ఞానాన్ని పొందడం.", R.drawable.ic_sparkle,
                    "మంచితనం మరియు క్రమశిక్షణను పెంచే పద్యాలు.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("నైతిక విలువలు: వేమన మరియు బద్దెన వంటి శతక కవులు అందించిన పద్యాల ద్వారా సమాజంలోని అన్యాయాలను ఎదిరించే విజ్ఞానం లభిస్తుంది.", "లోకజ్ఞానం: పద్యాల ద్వారా లోకరీతులు తెలుసుకోవడమే కాకుండా, మనిషి ఎలా జీవించాలో తెలిపే విలువైన సూత్రాలు ఇక్కడ ఉన్నాయి.", "శాశ్వత విలువలు: సత్యం, అహింస, పరోపకారం వంటి లక్షణాల వల్ల మనిషి జీవితం ఎలా ధన్యమవుతుందో ఈ పద్యాలు వివరిస్తాయి.", "శతక మాధుర్యం: పద్యం చివర ఉండే 'మకుటం' వల్ల ఆ పద్యానికి వచ్చే అందం మరియు సందేశం మన మనస్సులో గాఢంగా ముద్రించబడతాయి.", "సామాజిక దృక్పథం: సమాజంలోని హెచ్చుతగ్గులను తొలగించి, అందరూ సమానంగా, గౌరవంగా బతకాలని ఈ పద్యాలు చాటిచెబుతాయి.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "చైతన్యము" -> createFourPages("8", "Telugu", 
                    "Grade 8 Telugu - చైతన్యము", "చైతన్యము",
                    "సమాజంలో సామాజిక చైతన్యం నింపే అంశాలు.", "Key Concept: అన్యాయాన్ని ఎదిరించే ధైర్యం.", R.drawable.ic_book_icon,
                    "మహనీయుల జీవితాల ద్వారా స్ఫూర్తి పొందడం.", "Key Concept: జీవిత పాఠాలు.", R.drawable.ic_target,
                    "అక్షరాస్యత మరియు సామాజిక సమానత్వం.", "Note: మార్పు మన నుండే మొదలుకావాలి.", R.drawable.ic_sparkle,
                    "యువతలో చైతన్యాన్ని రగిలించే గేయాలు.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("సామాజిక చైతన్యం: సమాజంలో జరుగుతున్న అన్యాయాలను ఎదిరించడానికి మరియు ప్రజలను మేల్కొల్పడానికి అవసరమైన స్ఫూర్తిని ఈ పాఠం అందిస్తుంది.", "మహనీయుల బాట: బాపూజీ, అంబేడ్కర్ వంటి గొప్ప వ్యక్తుల ఆశయాలను అర్థం చేసుకుని, వాటిని మన జీవితాల్లో ఎలా పాటించాలో వివరిస్తుంది.", "అక్షర వెలుగు: చదువు ద్వారానే అజ్ఞానం తొలగిపోతుందని, ప్రతి ఒక్కరూ విద్యావంతులు కావాలనే సందేశాన్ని ఈ పాఠం గట్టిగా వినిపిస్తుంది.", "యువత పాత్ర: దేశ భవిష్యత్తు యువత చేతుల్లోనే ఉందని, సామాజిక మార్పు కోసం నిరంతరం శ్రమించాల్సి ఉంటుందని గుర్తు చేస్తుంది.", "ఐక్యత మరియు సమానత్వం: కుల, మత విభేదాలు లేకుండా అందరూ కలిసిమెలిసి ఉన్నప్పుడే దేశం అభివృద్ధి చెందుతుందని ఈ పాఠం సారాంశం.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "మాతృభూమి" -> createFourPages("8", "Telugu", 
                    "Grade 8 Telugu - మాతృభూమి", "మాతృభూమి",
                    "మాతృభూమి పట్ల భక్తి మరియు జాతీయ భావం.", "Key Concept: దేశభక్తి మరియు సేవ.", R.drawable.ic_book_icon,
                    "దేశం కోసం ప్రాణత్యాగం చేసిన వీరుల గాథలు.", "Key Concept: త్యాగం మరియు వీరత్వం.", R.drawable.ic_target,
                    "భారతీయ సంస్కృతి మరియు సంప్రదాయాల గొప్పదనం.", "Note: మన దేశాన్ని మనం ప్రేమించాలి.", R.drawable.ic_sparkle,
                    "మాతృభూమి రుణం తీర్చుకోవడం ప్రతి పౌరుడి బాధ్యత.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("దేశభక్తి మరియు గౌరవం: మనం పుట్టిన గడ్డ పట్ల భక్తి భావాన్ని కలిగి ఉండటం మరియు దానిని రక్షించుకోవడం మన ప్రథమ కర్తవ్యమని వివరిస్తుంది.", "వీరుల త్యాగం: భారతదేశ స్వాతంత్ర్యం కోసం మరియు దేశ రక్షణ కోసం ప్రాణాలర్పించిన ఎంతో మంది వీరుల గాథలను మనకు గుర్తు చేస్తుంది.", "సాంస్కృతిక వైభవం: మన దేశం యొక్క భాషలు, పండుగలు మరియు సంప్రదాయాలు ప్రపంచానికే ఆదర్శమని ఈ పాఠం ద్వారా తెలుస్తుంది.", "జాతీయ సమైక్యత: భిన్నత్వంలో ఏకత్వం మన భారత దేశ ప్రత్యేకత అని, అందరూ అన్నదమ్ముల్లా కలిసి ఉండాలని సందేశాన్నిస్తుంది.", "దేశాభివృద్ధిలో మన పాత్ర: విద్యార్థులు క్రమశిక్షణతో చదువుకుని, భవిష్యత్తులో దేశాభివృద్ధికి తోడ్పడాలని ఈ పాఠం స్ఫూర్తినిస్తుంది.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "పల్లెటూరి పిల్లగాడు" -> createFourPages("8", "Telugu", 
                    "Grade 8 Telugu - పల్లెటూరి పిల్లగాడు", "పల్లెటూరి పిల్లగాడు",
                    "బాల కార్మిక వ్యవస్థపై ఆవేదనతో కూడిన గేయం.", "Key Concept: పిల్లల హక్కులు మరియు విద్యావకాశాలు.", R.drawable.ic_book_icon,
                    "పల్లెటూరి పిల్లల కష్టాలు మరియు నిస్సహాయత.", "Key Concept: సామాజిక వాస్తవికత.", R.drawable.ic_target,
                    "చదువుకోవాల్సిన వయసులో గొర్రెలు కాస్తున్న పిల్లల బాధ.", "Note: బాల్యానికి భద్రత కల్పించాలి.", R.drawable.ic_sparkle,
                    "సుద్ధాల హనుమంతు రాసిన స్ఫూర్తిదాయక గేయం.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("బాల్యం మరియు విద్య: చదువుకోవాల్సిన వయసులో పశువుల కాపరిగా మారుతున్న ఒక అబ్బాయి దీనస్థితిని ఈ గేయం కళ్ళకు కట్టినట్లు చూపిస్తుంది.", "పేదరికం మరియు కష్టం: పేదరికం వల్ల చదువుకు దూరమై, ఎంతో కష్టపడుతున్న పల్లెటూరి పిల్లల బాధలను ఈ పాఠం వివరిస్తుంది.", " సామాజిక వివక్ష: సమాజంలో పిల్లల హక్కులు ఎలా కాలరాయబడుతున్నాయో మరియు వారిని పనిలోకి పంపడం వల్ల కలిగే అనర్థాలను చర్చిస్తుంది.", " సుద్ధాల హనుమంతు: ఈ గేయం ద్వారా సమాజంలో చైతన్యం నింపిన కవి సుద్ధాల హనుమంతు గారి సామాజిక స్పృహ మనకు అర్థమవుతుంది.", "పిల్లల భవిష్యత్తు: ప్రతి బిడ్డకు బడికి వెళ్లే హక్కు ఉందని, వారి బాల్యాన్ని కాపాడటం మనందరి బాధ్యత అని ఈ పాఠం చాటి చెబుతుంది.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "లోభి" -> createFourPages("8", "Telugu", 
                    "Grade 8 Telugu - లోభి", "లోభి",
                    "పిసినిగొట్టుతనం వల్ల కలిగే అనర్థాల గురించి హాస్య కథనం.", "Key Concept: లోభత్వం మరియు దాని ఫలితాలు.", R.drawable.ic_book_icon,
                    "ధనం మీద మితిమీరిన వ్యామోహం మనిషిని ఎలా మారుస్తుంది.", "Key Concept: మనస్తత్వ పరిచయం.", R.drawable.ic_target,
                    "దానగుణాన్ని అలవర్చుకోవాలనే సందేశం.", "Note: అతిగా ఆశపడటం అనర్థాలకు దారితీస్తుంది.", R.drawable.ic_sparkle,
                    "గురజాడ అప్పారావు గారి కథా వైశిష్ట్యం.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("లోభత్వం మరియు దురాశ: అతిగా ఆశపడటం మరియు ఉన్నదానితో తృప్తి చెందకపోవడం వల్ల ఎలాంటి ఇబ్బందులు ఎదురవుతాయో ఈ కథ వివరిస్తుంది.", "హాస్యం మరియు నీతి: గురజాడ అప్పారావు గారు ఈ కథను హాస్యభరితంగా రాస్తూనే, సమాజంలోని పిసినిగొట్టుతనాన్ని వ్యంగ్యంగా విమర్శించారు.", "దానగుణం గొప్పతనం: మన దగ్గర ఉన్నదానిలో కొంత ఇతరులకు సహాయపడటం వల్ల కలిగే మానసిక ఆనందం దేనికీ సాటి రాదని తెలుస్తుంది.", "ధనం మరియు మనిషి: డబ్బు కంటే మనిషి మరియు వారి మధ్య ఉండే మానవత్వం ముఖ్యం అని ఈ పాఠం మనకు నేర్పిస్తుంది.", "జీవిత సత్యం: సంపాదించిన ధనం మన వెంట రాదని, మనం చేసే మంచి పనులు మాత్రమే శాశ్వతంగా గుర్తుంటాయని ఈ పాఠం సారాంశం.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "నాగభైరవ" -> createFourPages("8", "Telugu", 
                    "Grade 8 Telugu - నాగభైరవ", "నాగభైరవ",
                    "తెలంగాణ వీరుల సాహస గాథలు.", "Key Concept: వీరత్వం మరియు శౌర్యం.", R.drawable.ic_book_icon,
                    "శత్రువుల నుండి గ్రామాన్ని రక్షించిన వీరుడు.", "Key Concept: సామాజిక రక్షణ.", R.drawable.ic_target,
                    "పౌరుషం మరియు ఆత్మాభిమానం.", "Note: వీరుల చరిత్రను స్మరించుకోవాలి.", R.drawable.ic_sparkle,
                    "జానపద శైలిలో సాగే సాహస కథనం.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("వీరత్వం మరియు పరాక్రమం: తెలంగాణ నేల మీద జరిగిన పోరాటాలను మరియు ఇక్కడి వీరుల సాహస గాథలను ఈ పాఠం అద్భుతంగా వివరిస్తుంది.", "గ్రామ రక్షణ: గ్రామాలను శత్రువుల నుండి మరియు దౌర్జన్యాల నుండి కాపాడటానికి ప్రాణాలకు తెగించిన వీరుల దీక్ష మనకు స్ఫూర్తినిస్తుంది.", "మాతృభూమి మమకారం: మనం పుట్టిన ఊరు మరియు బాధ్యత పట్ల ఉండాల్సిన నిబద్ధతను ఈ కథ ద్వారా నేర్చుకోవచ్చు.", "పౌరుషం మరియు గౌరవం: ఆత్మాభిమానం కోసం ప్రాణాలను కూడా లెక్క చేయని పౌరుషాన్ని ఈ జానపద కథనం మనకు చూపిస్తుంది.", "చారిత్రక వారసత్వం: మన పూర్వీకుల వీరత్వ చరిత్రను స్మరించుకోవడం వల్ల నేటి తరంలో ధైర్యం మరియు దేశభక్తి పెరుగుతాయని ఈ పాఠం చాటుతుంది.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                else -> getFallbackPages(grade, "Telugu", chapter)
            }
            "9" -> when (chapter) {
                "శివతాండవం" -> createFourPages("9", "Telugu", 
                    "Grade 9 Telugu - శివతాండవం",
                    "శివతాండవం",
                    "పరమశివుడి తాండవ నృత్యాన్ని వర్ణించే అద్భుతమైన కవిత.", "Key Concept: ప్రకృతి మరియు దైవానికి మధ్య ఉన్న సంబంధం.", R.drawable.ic_book_icon,
                    "ప్రకృతి మరియు దైవానికి మధ్య ఉన్న సంబంధం.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "లయబద్ధమైన పదజాలం మరియు వర్ణన.", "Note: పుట్టపర్తి నారాయణాచార్యుల ప్రసిద్ధ రచన.", R.drawable.ic_sparkle,
                    "పుట్టపర్తి నారాయణాచార్యుల ప్రసిద్ధ రచన.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("శివ తాండవం: పరమశివుని నృత్యం కేవలం కదలిక మాత్రమే కాదు, అది సృష్టి, స్థితి, లయల కలయిక అని ఈ కవిత వర్ణిస్తుంది.", "ప్రకృతి పరపర: శివుడు నృత్యం చేస్తున్నప్పుడు పర్వతాలు, నదులు, మేఘాలు ఎలా స్పందిస్తాయో పుట్టపర్తి నారాయణాచార్యులు అద్భుతంగా చిత్రించారు.", "లయబద్ధ కవిత్వం: ఈ పాఠంలోని పదాలు చదువుతుంటే, శివుని పాదాల మువ్వల సప్పుడు వింటున్న అనుభూతి కలుగుతుంది.", "దైవత్వం మరియు ప్రకృతి: దైవిక శక్తి అనేది మన చుట్టూ ఉన్న ప్రకృతిలోనే ఉందని, దానిని గౌరవించాలని ఈ పాఠం బోధిస్తుంది.", "కవి పరిచయం: ఆధునిక తెలుగు సాహిత్యంలో సరస్వతీ పుత్రునిగా పేరు పొందిన పుట్టపర్తి వారి రచన ఇది.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "చైతన్యదీప్తి" -> createFourPages("9", "Telugu", 
                    "Grade 9 Telugu - చైతన్యదీప్తి",
                    "చైతన్యదీప్తి",
                    "సమాజంలో చైతన్యాన్ని నింపే స్ఫూర్తిదాయకమైన కథలు.", "Key Concept: మహనీయుల జీవితాల నుండి నేర్చుకోవలసిన పాఠాలు.", R.drawable.ic_book_icon,
                    "మహనీయుల జీవితాల నుండి నేర్చుకోవలసిన పాఠాలు.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "సామాజిక స్పృహ మరియు నైతిక విలువలు.", "Note: విద్యార్థులలో ఆత్మవిశ్వాసాన్ని పెంచే పాఠం.", R.drawable.ic_sparkle,
                    "విద్యార్థులలో ఆత్మవిశ్వాసాన్ని పెంచే పాఠం.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("మహనీయుల స్ఫూర్తి: వివేకానంద, గాంధీజీ వంటి మహాత్ముల జీవితాలు కేవలం చరిత్ర మాత్రమే కాదు, అవి నేటి విద్యార్థులకు ఆదర్శ ప్రాయమైన పాఠాలు.", "ఆత్మవిశ్వాసం: అపజయాలకు కుంగిపోకుండా, పట్టుదలతో ప్రయత్నిస్తే సాధ్యం కానిది ఏదీ లేదని ఈ కథలు మనకు నేర్పిస్తాయి.", "చైతన్యం: సమాజంలో ఎదురయ్యే సవాళ్లను ధైర్యంగా ఎలా ఎదుర్కోవాలో, సమస్యలను ఎలా పరిష్కరించాలో ఈ పాఠం వివరిస్తుంది.", "నైతికత: అధికారం మరియు సంపద కంటే మంచితనం మరియు క్రమశిక్షణే మనిషికి నిజమైన ఆభరణాలని గుర్తు చేస్తుంది.", "సేవా గుణం: ఇతరుల కోసం బతకడం నేర్చుకున్నప్పుడే అది నిజమైన చైతన్యంగా మారుతుందని ఈ పాఠం సారాంశం.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "ఉద్యమస్ఫూర్తి" -> createFourPages("9", "Telugu", 
                    "Grade 9 Telugu - ఉద్యమస్ఫూర్తి",
                    "ఉద్యమస్ఫూర్తి",
                    "తెలుగు గడ్డపై జరిగిన వివిధ సామాజిక మరియు రాజకీయ ఉద్యమల చరిత్ర.", "Key Concept: స్వాతంత్ర సమరయోధుల త్యాగాలు.", R.drawable.ic_book_icon,
                    "స్వాతంత్ర సమరయోధుల త్యాగాలు.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "మాతృభూమి పట్ల భక్తి మరియు గౌరవం.", "Note: భావితరాలకు స్ఫూర్తినిచ్చే పోరాట పటిమ.", R.drawable.ic_sparkle,
                    "భావితరాలకు స్ఫూర్తినిచ్చే పోరాట పటిమ.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("స్వాతంత్య్ర కాంక్ష: బ్రిటిష్ పాలన నుండి విముక్తి పొందడానికి తెలుగు వారు చేసిన వీరోచిత పోరాటాల నేపథ్యాన్ని ఈ పాఠం వివరిస్తుంది.", "అల్లూరి వీరత్వం: మన్యం వీరుడు అల్లూరి సీతారామరాజు వంటి సమరయోధుల ప్రాణత్యాగం మరియు వారి పోరాట పటిమను స్మరిస్తుంది.", "ప్రజా ఉద్యమాలు: సామాన్య ప్రజలను ఏకం చేసి, వారిలో దేశభక్తిని మరియు హక్కుల పట్ల అవగాహనను కల్పించిన వివిధ ఉద్యమల ప్రాముఖ్యత.", "సమర స్ఫూర్తి: అన్యాయం ఎక్కడ జరిగినా ఎదిరించే ధైర్యం మరియు ధర్మం కోసం పోరాడే గుణాన్ని ఈ పాఠం బోధిస్తుంది.", "భారతీయత: కుల, మతాలకు అతీతంగా అందరూ భారతీయులమనే భావనతో దేశం కోసం పని చేయాలనే సందేశం.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "కవిత్వ పరిమళం" -> createFourPages("9", "Telugu", 
                    "Grade 9 Telugu - కవిత్వ పరిమళం",
                    "కవిత్వ పరిమళం",
                    "ఆధునిక మరియు ప్రాచీన తెలుగు కవిత్వం యొక్క గొప్పదనం.", "Key Concept: ప్రముఖ కవుల శైలి మరియు వారి సందేశాలు.", R.drawable.ic_book_icon,
                    "ప్రముఖ కవుల శైలి మరియు వారి సందేశాలు.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "సాహిత్యం యొక్క సామాజిక ప్రాముఖ్యత.", "Note: భాషాభిమానాన్ని పెంపొందించే పద్యాలు.", R.drawable.ic_sparkle,
                    "భాషాభిమానాన్ని పెంపొందించే పద్యాలు.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("భాషా మాధుర్యం: నన్నయ నుండి నేటి ఆధునిక కవుల వరకు తెలుగు భాష సాధించిన పురోగతిని మరియు కవిత్వంలోని తీయదనాన్ని వివరిస్తుంది.", "కవితా రీతులు: పద్యం, గేయం, వచన కవిత్వం వంటి వివిధ సాహిత్య ప్రక్రియల పరిచయం మరియు వాటి ప్రత్యేకతలు.", "సామాజిక దర్పణం: కవిత్వం అనేది కేవలం వర్ణన కాదు, అది సమాజంలోని లోపాలను వేలెత్తి చూపే ఒక శక్తివంతమైన ఆయుధమని తెలుస్తుంది.", "రసస్ఫూర్తి: కవిత్వంలోని నవరసాలు పాఠకుల మనస్సులో ఎలా భావోద్వేగాలను కలిగిస్తాయో ఈ పాఠం ద్వారా అర్థం చేసుకోవచ్చు.", "భాషాభిమానం: మాతృభాష పట్ల గౌరవం కలిగి ఉండటం మరియు సాహిత్యాన్ని చదవడం ద్వారా సంస్కృతిని కాపాడుకోవాలని సందేశం.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "జానపద కళలు" -> createFourPages("9", "Telugu", 
                    "Grade 9 Telugu - జానపద కళలు",
                    "జానపద కళలు",
                    "తెలుగు రాష్ట్రాల్లోని జానపద సంస్కృతి మరియు కళల పరిచయం.", "Key Concept: ఒగ్గు కథ, బుర్ర కథ మరియు ఇతర కళారూపాలు.", R.drawable.ic_book_icon,
                    "ఒగ్గు కథ, బుర్ర కథ మరియు ఇతర కళారూపాలు.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "గ్రామీణ ప్రజల జీవనశైలి మరియు వారి ప్రతిభ.", "Note: విస్మరించబడుతున్న జానపద కళల పరిరక్షణ.", R.drawable.ic_sparkle,
                    "విస్మరించబడుతున్న జానపద కళల పరిరక్షణ.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("జానపద వారసత్వం: తరతరాలుగా వస్తున్న బుర్రకథ, ఒగ్గుకథ, తోలుబొమ్మలాట వంటి ప్రాచీన కళారూపాల విశిష్టతను ఈ పాఠం వివరిస్తుంది.", "గ్రామీణ విజ్ఞానం: పల్లె ప్రజల జీవనశైలి, వారి ఆచార వ్యవహారాలు మరియు కళల ద్వారా వారు పంచుకునే లోకజ్ఞానం గురించి చర్చిస్తుంది.", "కళాకారుల జీవితం: జానపద కళలను నమ్ముకుని జీవించే కళాకారుల కష్టాలు మరియు వారి పట్ల సమాజం చూపాల్సిన గౌరవం.", "సాంస్కృతిక పరిరక్షణ: ఆధునికత పేరుతో మరుగున పడిపోతున్న మన మూలాలను, కళలను కాపాడుకోవాల్సిన అవసరాన్ని గుర్తిస్తుంది.", "వినోదం మరియు విలువలు: జానపద కళలు కేవలం వినోదం మాత్రమే కాకుండా, సామాజిక స్పృహను మరియు విలువలను ఎలా పెంపొందిస్తాయో తెలుస్తుంది.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "జీవన సమరం" -> createFourPages("9", "Telugu", 
                    "Grade 9 Telugu - జీవన సమరం",
                    "జీవన సమరం",
                    "సామాన్య ప్రజల దైనందిన జీవితంలోని పోరాటాలు మరియు కష్టాలు.", "Key Concept: ఆర్థిక మరియు సామాజిక సవాళ్లను ఎదుర్కోవడం.", R.drawable.ic_book_icon,
                    "ఆర్థిక మరియు సామాజిక సవాళ్లను ఎదుర్కోవడం.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "మానవ సంబంధాలు మరియు విలువలకు ప్రాధాన్యత.", "Note: జీవితంలో పట్టుదలతో ముందుకు సాగడం.", R.drawable.ic_sparkle,
                    "జీవితంలో పట్టుదలతో ముందుకు సాగడం.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("జీవిత పోరాటం: సామాన్య మనిషి తన దైనందిన జీవితంలో ఎదుర్కొనే ఆర్థిక మరియు సామాజిక సవాళ్లను ఈ పాఠం అద్దం పడుతుంది.", "ఆశావాదం: ఎన్ని కష్టాలు ఎదురైనా కుంగిపోకుండా, రేపటి మీద నమ్మకంతో ముందడుగు వేయడమే నిజమైన గెలుపు అని బోధిస్తుంది.", "కుటుంబ బంధాలు: పేదరికంలో కూడా ఒకరికొకరు తోడుగా ఉంటూ, మానవ సంబంధాలను ఎలా కాపాడుకోవాలో ఈ పాఠం వివరిస్తుంది.", "శ్రమ గౌరవం: కష్టపడి పని చేయడం మరియు ఆ పనిలో తృప్తిని వెతుక్కోవడమే మనిషికి నిజమైన సంపద అని చాటి చెబుతుంది.", "పట్టుదల: లక్ష్యం సాధించే క్రమంలో ఎదురయ్యే అడ్డంకులను పట్టుదల మరియు నిరంతర కృషితో ఎలా అధిగమించవచ్చో సందేశం.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "మన పర్యావరణం" -> createFourPages("9", "Telugu", 
                    "Grade 9 Telugu - మన పర్యావరణం",
                    "మన పర్యావరణం",
                    "ప్రకృతి ప్రాముఖ్యత మరియు పర్యావరణ పరిరక్షణ అవశ్యకత.", "Key Concept: కాలుష్య నివారణ చర్యలు.", R.drawable.ic_book_icon,
                    "కాలుష్య నివారణ చర్యలు.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "భావి తరాలకు స్వచ్ఛమైన ప్రకృతిని అందించడం.", "Note: ప్రతి వ్యక్తి సామాజిక బాధ్యత.", R.drawable.ic_sparkle,
                    "ప్రతి వ్యక్తి సామాజిక బాధ్యత.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("పర్యావరణ స్పృహ: మన చుట్టూ ఉన్న గాలి, నీరు, చెట్లు మన ప్రాణవాయువు అని, వాటిని కాపాడుకోవడం మన కనీస బాధ్యత అని తెలుపుతుంది.", "కాలుష్య నివారణ: పెరిగిపోతున్న కాలుష్యం మూలంగా ప్రకృతికి మరియు మానవ మనుగడకు కలుగుతున్న హాని గురించి అవగాహన కల్పిస్తుంది.", "వృక్షోరక్షిత రక్షితః: ఒక్కొక్కరు ఒక్కో మొక్కను నాటి, వాటిని సంరక్షించడం ద్వారా భూమిని పచ్చగా ఎలా మార్చవచ్చో వివరిస్తుంది.", "జీవవైవిధ్యం: ప్రకృతిలో ప్రతి ప్రాణికి జీవించే హక్కు ఉందని, సమతుల్యత దెబ్బతినకుండా పర్యావరణాన్ని రక్షించాలని బోధిస్తుంది.", "సుస్థిర అభివృద్ధి: సహజ వనరులను వృధా చేయకుండా, పొదుపుగా వాడుతూ భావి తరాలకు స్వచ్ఛమైన ప్రకృతిని అందించాలనే సందేశం.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "గ్రామీణ వికాసం" -> createFourPages("9", "Telugu", 
                    "Grade 9 Telugu - గ్రామీణ వికాసం", "గ్రామీణ వికాసం",
                    "గ్రామాల్లో జరుగుతున్న మార్పులు మరియు అభివృద్ధి కార్యక్రమాలు.", "Key Concept: వ్యవసాయం మరియు కుటీర పరిశ్రమల ప్రాధాన్యత.", R.drawable.ic_book_icon,
                    "గ్రామీణ ఆర్థిక వృద్ధి మరియు విద్యా సౌకర్యాలు.", "Example: Look up your textbook.", R.drawable.ic_target,
                    "ఆదర్శ గ్రామాల నిర్మాణంలో యువత పాత్ర.", "Note: ఆదర్శ గ్రామాల నిర్మాణంలో యువత పాత్ర.", R.drawable.ic_sparkle,
                    "ఆదర్శ గ్రామాల నిర్మాణంలో యువత పాత్ర.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("గ్రామ స్వరాజ్యం: దేశాభివృద్ధికి గ్రామలే పట్టుకొమ్మలు అని, ఆదర్శ గ్రామాల నిర్మాణంలో ప్రతి పౌరుడి పాత్ర కీలకమని పేర్కొంటుంది.", "వ్యవసాయ ఆధునికీకరణ: రైతులు ఆధునిక పద్ధతులను పాటిస్తూ, ఉత్పాదకతను పెంచడం ద్వారా ఆర్థికంగా ఎలా ఎదగవచ్చో వివరిస్తుంది.", "సహకార రంగం: అందరూ కలిసికట్టుగా అడుగులు వేయడం ద్వారా గ్రామీణ పరిశ్రమలు మరియు ఉపాధి అవకాశాలు ఎలా పెరుగుతాయో చర్చిస్తుంది.", "యువత బాధ్యత: చదువుకున్న యువత పట్టణాలకు వలస వెళ్లకుండా, తమ గ్రామాల అభివృద్ధి కోసం పని చేయాలని ఈ పాఠం పిలుపునిస్తుంది.", "ప్రజా సౌకర్యాలు: విద్య, వైద్యం మరియు రవాణా వంటి కనీస వసతులు గ్రామాల్లో మెరుగుపడటం వల్ల ప్రజల జీవన ప్రమాణాలు ఎలా పెరుగుతాయో తెలుస్తుంది.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "ప్రేరణ" -> createFourPages("9", "Telugu", 
                    "Grade 9 Telugu - ప్రేరణ", "ప్రేరణ",
                    "ప్రేరణ మరియు ఆత్మవిశ్వాసం ప్రాముఖ్యత.", "Key Concept: లక్ష్య సాధనలో పట్టుదల.", R.drawable.ic_book_icon,
                    "కలలు కనడం మరియు వాటిని నిజం చేసుకోవడం.", "సానుకూల దృక్పథం పెంపొందించడం.", R.drawable.ic_target,
                    "మహనీయుల జీవితాల నుండి స్ఫూర్తి.", "అంతర్గత శక్తిని మేల్కొల్పడం.", R.drawable.ic_sparkle,
                    "సాధనతో అసాధ్యాన్ని సుసాధ్యం చేయడం.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("లక్ష్య నిర్దేశం: జీవితంలో స్పష్టమైన గమ్యాన్ని ఏర్పరచుకుని, దాని వైపుగా ఎలా అడుగులు వేయాలో ఈ పాఠం వివరిస్తుంది.", "సానుకూల దృక్పథం: అపజయాలను చూసి భయపడకుండా, వాటిని విజయరహస్యాలుగా మార్చుకోవడం నేర్పిస్తుంది.", "కలలు కనండి: అబ్దుల్ కలాం గారు చెప్పినట్లు 'నిద్రపోనిచ్చేది కాదు కల' అనే స్ఫూర్తితో ఎలా పని చేయాలో తెలుపుతుంది.", "సమయపాలన: లక్ష్యాన్ని సాధించడానికి సమయాన్ని ఎలా సద్వినియోగం చేసుకోవాలో ఈ పాఠం సారాంశం.", "ఆత్మవిశ్వాసం: మన మీద మనకు నమ్మకం ఉన్నప్పుడు ఏ లక్ష్యాన్నైనా సులభంగా చేరుకోవచ్చని బోధిస్తుంది.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "ప్రజ్ఞా ప్రభావం" -> createFourPages("9", "Telugu", 
                    "Grade 9 Telugu - ప్రజ్ఞా ప్రభావం", "ప్రజ్ఞా ప్రభావం",
                    "తెలివితేటలు మరియు వివేకం యొక్క శక్తి.", "Key Concept: సమస్య పరిష్కార నైపుణ్యాలు.", R.drawable.ic_book_icon,
                    "కష్ట సమయాల్లో సమయస్ఫూర్తితో వ్యవహరించడం.", "జ్ఞానం చేత అజ్ఞానాన్ని పారద్రోలడం.", R.drawable.ic_target,
                    "కళలు మరియు శాస్త్రాల పట్ల అవగాహన.", "విచక్షణా జ్ఞానం పెంచుకోవడం.", R.drawable.ic_sparkle,
                    "బుద్ధిబలంతో విజయాలు సాధించడం.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("వివేకం: శారీరక బలం కంటే బుద్ధిబలమే ఎప్పుడూ గొప్పదని మరియు శాశ్వతమని ఈ పాఠం వర్ణిస్తుంది.", "సమయస్ఫూర్తి: అనుకోని ఆపదలు వచ్చినప్పుడు కంగారు పడకుండా తెలివితో ఎలా వ్యవహరించాలో నీతి కథల ద్వారా వివరిస్తుంది.", "జ్ఞానార్జన: వయసుతో నిమిత్తం లేకుండా ప్రతిరోజూ కొత్త విషయాలు నేర్చుకుంటూ బుద్ధిని ఎలా చురుగ్గా ఉంచుకోవాలో తెలుపుతుంది.", "విచక్షణ: ఏది మంచో, ఏది చెడో ఆలోచించి నిర్ణయాలు తీసుకున్నప్పుడే నిజమైన ప్రజ్ఞ బయటపడుతుందని చాటుతుంది.", "చతురత: విజ్ఞానంతో పాటు సంభాషణలో చతురత వల్ల సమాజంలో గౌరవం ఎలా పెరుగుతుందో ఈ పాఠం సందేశం.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "మయసభ" -> createFourPages("9", "Telugu", 
                    "Grade 9 Telugu - మయసభ", "మయసభ",
                    "శిల్పకళా నైపుణ్యం మరియు మయసభ అద్భుతాలు.", "Key Concept: మహాభారతంలోని ఇంజనీరింగ్ అద్భుతాలు.", R.drawable.ic_book_icon,
                    "నీరు ఉన్నచోట లేనట్లు, లేనిచోట ఉన్నట్లు భ్రమ కలిగించడం.", "దుర్యోధనుడికి ఎదురైన అనుభవాలు.", R.drawable.ic_target,
                    "ప్రాచీన శాస్త్ర సాంకేతిక పరిజ్ఞానం.", "గర్వం పతనావస్థకు దారితీస్తుందనే పాఠం.", R.drawable.ic_sparkle,
                    "మయసభ గొప్పదనం మరియు దాని పర్యవసానాలు.", "Summary: Review these points.", R.drawable.ic_game_learning,
                    formulas = listOf("మయాసురుని శిల్పకళ: పాండవుల కోరిక మేరకు మయాసురుడు నిర్మించిన ఇంద్రప్రస్థ నగర భవన నిర్మాణ కౌశలాన్ని అద్భుతంగా వర్ణిస్తుంది.", "విస్మయ పరిచే భ్రమలు: నీరు స్థలము లాగా, స్థలము నీటి లాగా భ్రమపెట్టే మయసభలోని ఆనాటి కట్టడాల సాంకేతికత గురించి తెలుస్తుంది.", "దుర్యోధనుని అసూయ: మయసభలో పాండవుల వైభవాన్ని చూసి దుర్యోధనుడు ఓర్వలేక అసూయకు ఎలా గురయ్యాడో ఈ ఘట్టం వివరిస్తుంది.", "గౌరవం మరియు అవమానం: మయసభలో దుర్యోధనుడు పడిన భ్రమల వల్ల ద్రౌపది నవ్విన సంఘటన రాబోయే కురుక్షేత్రానికి ఎలా అంకురమైందో చూపిస్తుంది.", "ప్రాచీన వైభవ దర్పణం: మన భారతీయ ఇతిహాసాల్లో దాగి ఉన్న గొప్ప వాస్తు మరియు శిల్ప విజ్ఞానాన్ని ఈ పాఠం ద్వారా అర్థం చేసుకోవచ్చు.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                else -> getFallbackPages(grade, "Telugu", chapter)
            }
            "10" -> when (chapter) {
                "మాతృభావన" -> createFourPages("10", "Telugu", 
                    "Grade 10 Telugu - మాతృభావన", "మాతృభావన",
                    "స్త్రీల పట్ల గౌరవం మరియు మాతృభావన ప్రాముఖ్యత.", "Concept: చారిత్రక నేపథ్యం మరియు నైతిక విలువలు.", R.drawable.ic_book_icon,
                    "శివాజీ మహారాజ్ యొక్క ఉదాత్తమైన వ్యక్తిత్వం.", "స్త్రీలను గౌరవించే సంస్కృతి.", R.drawable.ic_target,
                    "పద్యాల ద్వారా మానవతా విలువల బోధన.", "భాషా సౌందర్యం.", R.drawable.ic_sparkle,
                    "Summary of Mathrubhavana.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("మాతృత్వ గౌరవం: పరస్త్రీని కూడా తన తల్లిలా భావించి గౌరవించే ఉన్నతమైన భారతీయ సంస్కృతిని ఈ పాఠం వివరిస్తుంది.", "శివాజీ వ్యక్తిత్వం: శత్రువుల మహిళలను కూడా గౌరవంగా పంపించిన ఛత్రపతి శివాజీ మహారాజ్ యొక్క ఉదాత్తమైన గుణాన్ని కథగా చిత్రించారు.", "నైతిక విలువలు: అధికారం మరియు విజయం వచ్చినప్పుడు కూడా అణకువను, మర్యాదను విస్మరించకూడదని ఈ ఘట్టం నేర్పిస్తుంది.", "మానవతా దృక్పథం: ప్రతి మనిషిని గౌరవించడం మరియు స్త్రీ శక్తిని ఆరాధించడం ద్వారా సమాజం ఎలా అభివృద్ధి చెందుతుందో తెలుస్తుంది.", "గడియారం కవిత్వం: గడియారం రామకృష్ణ శర్మ గారు తమ పద్యాల ద్వారా తెలుగు వారి పౌరుషాన్ని మరియు మర్యాదను అద్భుతంగా చాటారు.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "అమరావతి" -> createFourPages("10", "Telugu", 
                    "Grade 10 Telugu - అమరావతి", "అమరావతి",
                    "అమరావతి నగరం యొక్క చారిత్రక వైభవం.", "Concept: బౌద్ధ సంస్కృతి మరియు శилపకళ.", R.drawable.ic_book_icon,
                    "రాజధాని నగరం యొక్క ప్రాముఖ్యత.", "తెలుగు వారి వారసత్వ సంపద.", R.drawable.ic_target,
                    "చరిత్ర మరియు పురావస్తు ఆధారాలు.", "విజ్ఞాన సమాచారం.", R.drawable.ic_sparkle,
                    "Summary of Amaravathi.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("చారిత్రక వైభవం: ప్రాచీన కాలం నుండి అమరావతి నగరం బౌద్ధ మతానికి మరియు శిల్పకళకు ఎలా నిలయంగా ఉందో ఈ పాఠం వివరిస్తుంది.", "శిల్పకళా సౌందర్యం: ఇక్కడి స్థూపాలు మరియు శిల్పాలు ప్రపంచవ్యాప్తంగా తెలుగు వారి కీర్తిని ఎలా చాటుతున్నాయో వర్ణిస్తుంది.", "రాజధాని నేపథ్యం: శాతవాహనుల కాలం నాటి ధాన్యకటకం (నేటి అమరావతి) యొక్క రాజకీయ మరియు సాంస్కృతిక ప్రాముఖ్యత.", "వారసత్వ సంపద: మన పూర్వీకులు అందించిన గొప్ప సంస్కృతిని కాపాడుకోవడం ప్రతి ఒక్కరి బాధ్యత అని బోధిస్తుంది.", "విజ్ఞాన కేంద్రం: చైనా యాత్రికుడు హుయాన్ సాంగ్ సందర్శించిన విద్యా కేంద్రంగా అమరావతి విశేషాలను తెలియజేస్తుంది.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "జానపదుని జాబు" -> createFourPages("10", "Telugu", 
                    "Grade 10 Telugu - జానపదుని జాబు", "జానపదుని జాబు",
                    "గ్రామీణ జీవితం మరియు రైతుల కష్టాల ప్రతిబింబం.", "Concept: సామాజిక స్పృహ కలిగించే లేఖా సాహిత్యం.", R.drawable.ic_book_icon,
                    "పట్నం మరియు పల్లెటూరి మధ్య వ్యత్యాసం.", "శ్రమజీవుల పట్ల సానుభూతి.", R.drawable.ic_target,
                    "గ్రామీణ ఆర్థిక పరిస్థితిపై అవగాహన.", "భాషలో సహజత్వం.", R.drawable.ic_sparkle,
                    "Summary of Janapaduni Jabu.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("పల్లెటూరి మమకారం: పచ్చని ప్రకృతి, అమాయకమైన మనసు కలిగిన పల్లె ప్రజల ఆత్మీయతను ఈ లేఖ ద్వారా చదువుకోవచ్చు.", "రైతు కష్టం: ఎండనక, వాననక పొలాల్లో కష్టపడి దేశానికి అన్నం పెట్టే రైతుల యొక్క దయనీయ స్థితిని వివరిస్తుంది.", "నగర జీవితం - పల్లె జీవితం: పట్టణాల్లో ఉండే విలాసాలకు మరియు పల్లెల్లో ఉండే కష్టాలకు మధ్య ఉన్న వ్యత్యాసాన్ని ఎత్తి చూపుతుంది.", "శ్రమ గౌరవం: నాగలి పట్టే చేయి ఎంత గొప్పదో, రైతు లేకపోతే ప్రపంచానికి గతి లేదని ఈ పాఠం చాటి చెబుతుంది.", "సామాజిక స్పృహ: పల్లెటూరి సమస్యలను పరిష్కరించడంలో పట్టణాల్లో ఉన్న విద్యావంతులు చవవ చూపాలని సందేశం.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "ధన్యజీవి" -> createFourPages("10", "Telugu", 
                    "Grade 10 Telugu - ధన్యజీవి", "ధన్యజీవి",
                    "నిస్వార్థ సేవ మరియు త్యాగనిరతి యొక్క గొప్పదనం.", "Concept: పరోపకారం మరియు మానవత్వం.", R.drawable.ic_book_icon,
                    "ప్రముఖ వ్యక్తుల స్ఫూర్తిదాయక జీవిత కథలు.", "జీవితలక్ష్యం మరియు కృషి.", R.drawable.ic_target,
                    "నైతిక విలువల సాధన.", "ఆదర్శప్రాయమైన జీవనం.", R.drawable.ic_sparkle,
                    "Summary of Dhanyajeevi.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("నిస్వార్థ సేవ: ఇతరుల కోసం బతకడం మరియు సమాజ శ్రేయస్సు కోసం పాటుపడటమే నిజమైన ధన్యమని ఈ పాఠం బోధిస్తుంది.", "ఆదర్శ జీవనం: మదర్ థెరిస్సా, అబ్దుల్ కలాం వంటి గొప్ప వ్యక్తుల సేవా దృక్పథాన్ని మన జీవితాల్లో ఎలా అలవర్చుకోవాలో వివరిస్తుంది.", "మానవత్వం: కుల మతాల కంటే మానవత్వమే గొప్పదని, ఆపదలో ఉన్నవారికి సహాయం చేయడమే పరమార్థం అని తెలుపుతుంది.", "త్యాగ నిరతి: తన కోసం కాకుండా లోక కల్యాణం కోసం పని చేసే వ్యక్తుల జీవితాలు మనకు స్ఫూర్తినిస్తాయి.", "యువతకు సందేశం: విద్యార్థులు సేవా గుణాన్ని అలవర్చుకుని, భవిష్యత్తులో దేశానికి మంచి పౌరులుగా ఎదగాలని పిలుపునిస్తుంది.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "శతక మధురిమ" -> createFourPages("10", "Telugu", 
                    "Grade 10 Telugu - శతక మధురిమ", "శతక మధురిమ",
                    "శతక పద్యాలలోని నైతిక మరియు సామాజిక విలువలు.", "Concept: లోకజ్ఞానం మరియు భక్తి మార్గం.", R.drawable.ic_book_icon,
                    "వ్యాకరణ అంశాలు మరియు పద్యాల శైలి.", "జీవన గమనానికి దిశానిర్దేశం.", R.drawable.ic_target,
                    "వివిధ కవుల సందేశాలు.", "భాషాభిమానం.", R.drawable.ic_sparkle,
                    "Summary of Shataka Madhurima.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("నైతిక విలువల విందు: శతక పద్యాల ద్వారా చిన్నతనంలోనే మంచీ, చెడుల విచక్షణను మరియు క్రమశిక్షణను ఎలా అలవర్చుకోవాలో తెలుస్తుంది.", "లోకజ్ఞానం: సమాజంలో రకరకాల మనుషులు ఉంటారని, ఎవరితో ఎలా ఉండాలో వేమన, బద్దెన వంటి కవులు అద్భుతంగా వివరించారు.", "భక్తి మార్గం: దైవం పట్ల నమ్మకం కలిగి ఉంటూ, సాటి మనుషులను ప్రేమించడం ద్వారా మనస్సు ప్రశాంతంగా ఉంటుందని బోధిస్తుంది.", "సాహిత్య సౌందర్యం: తెలుగు పద్యాలలోని ఛందస్సు, మకుటం మరియు భాషా సొగసును ఈ పాఠం ద్వారా ఆస్వాదించవచ్చు.", "సార్వజనీన సూత్రాలు: ఏ కాలానికైనా పనికి వచ్చే సత్యం, ధర్మం వంటి విలువలను ఈ పద్యాలు ఎలుగెత్తి చాటుతాయి.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "సముద్ర లంఘనం" -> createFourPages("10", "Telugu", 
                    "Grade 10 Telugu - సముద్ర లంఘనం", "సముద్ర లంఘనం",
                    "రామాయణం లోని హనుమంతుడి సముద్ర లంఘన ఘట్టం.", "Concept: సాహసం మరియు పట్టుదల.", R.drawable.ic_book_icon,
                    "వర్ణనాత్మక కావ్య శైలి.", "ప్రాచీన సాహిత్య పరిచయం.", R.drawable.ic_target,
                    "భక్తి మరియు కర్తవ్య నిర్వహణ.", "పద్యాల విశ్లేషణ.", R.drawable.ic_sparkle,
                    "Summary of Samudra Langhanam.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("ధైర్యం మరియు సాహసం: రామాయణం లోని హనుమంతుడి సముద్ర లంఘనం ద్వారా అసాధ్యమైన దానిని ధైర్యంతో ఎలా సుసాధ్యం చేయవచ్చో తెలుస్తుంది.", "కర్తవ్య దీక్ష: రాముడి కార్యాన్ని నెరవేర్చడానికి హనుమంతుడు చూపిన నిబద్ధత మరియు పట్టుదల మనకు స్ఫూర్తిదాయకం.", "ఆత్మవిశ్వాసం: మనలోని శక్తిని మనం గుర్తించినప్పుడు ఎలాంటి ఆటంకాలనైనా అధిగమించవచ్చు అని ఈ ఘట్టం నిరూపిస్తుంది.", "కావ్య వర్ణన: హనుమంతుడు ఆకశ మార్గంలో ఎగురుతున్నప్పుడు సముద్రం మరియు ఆకాశం ఎలా ఉన్నాయో వర్ణించిన తీరు అద్భుతం.", "విజయం: ఏక లక్ష్యంతో ముందుకు సాగితే విజయం తప్పకుండా లభిస్తుందని ఈ పాఠం సందేశం.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "మాణిక్య వీణ" -> createFourPages("10", "Telugu", 
                    "Grade 10 Telugu - మాణిక్య వీణ", "మాణిక్య వీణ",
                    "కళలు మరియు సాహిత్యం యొక్క ప్రాముఖ్యత.", "Concept: సాంస్కృతిక చైతన్యం.", R.drawable.ic_book_icon,
                    "అభ్యుదయ భావాలు మరియు సామాజిక మార్పు.", "భావి తరాలకు అందించే సందేశం.", R.drawable.ic_target,
                    "ఆధునిక కవిత్వ పోకడలు.", "కళాత్మక విలువలు.", R.drawable.ic_sparkle,
                    "Summary of Manikya Veena.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("కళల ప్రాధాన్యత: సంగీతం, సాహిత్యం మానవ జీవితానికి అందాన్నిస్తాయి.", "సాంస్కృతిక జాగృతి: ప్రాచీన కళలను గౌరవిస్తూనే ఆధునికతను ఆహ్వానించడం.", "మానవీయ విలువలు: కవిత్వం మనసును సున్నితంగా మారుస్తుంది.", "కవితా వైభవం: భాషా సౌందర్యం మరియు భావ గాంభీర్యం.", "చలనశీలత: నిరంతరం సాగిపోయే సమాజంలో సాహిత్యం ఇచ్చే ధైర్యం.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "గోరంత దీపాలు" -> createFourPages("10", "Telugu", 
                    "Grade 10 Telugu - గోరంత దీపాలు", "గోరంత దీపాలు",
                    "మానవ సంబంధాలు మరియు ఆత్మీయత.", "Concept: కథా సాహిత్యం ద్వారా విలువల బోధన.", R.drawable.ic_book_icon,
                    "కుటుంబ బంధాలు మరియు గౌరవం.", "జీవితంలోని చిన్ని సంతోషాలు.", R.drawable.ic_target,
                    "సామాజిక బాధ్యత.", "నేటి సమాజ పరిస్థితులు.", R.drawable.ic_sparkle,
                    "Summary of Goranta Deepalu.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("చీకటిలో వెలుగు: చిన్న చిన్న మంచి పనులే సమాజంలో పెద్ద మార్పులు తీసుకువస్తాయని ఈ కథ మనకు నేర్పిస్తుంది.", "మానవ సంబంధాలు: నేటి యాంత్రిక ప్రపంచంలో దూరమవుతున్న బంధాలను ఆత్మీయతతో ఎలా తిరిగి పొందవచ్చో వివరిస్తుంది.", "చిన్న సహాయం - గొప్ప ఫలితం: ఆపదలో ఉన్నవారికి మనం చేసే చిన్న సాయం వారి జీవితాల్లో ఎంతటి వెలుగును నింపుతుందో తెలుస్తుంది.", "ఆదర్శవంతులు: తన కోసం కాకుండా ఇతరుల కోసం ఆలోచించే వ్యక్తులే నిజమైన గోరంత దీపాలు.", "జీవిత సత్యం: ఆడంబరాల కంటే స్వచ్ఛమైన మనస్సు మరియు క్రమశిక్షణే మనిషికి నిజమైన అందం.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "భిక్ష" -> createFourPages("10", "Telugu", 
                    "Grade 10 Telugu - భిక్ష", "భిక్ష",
                    "కాశీ ఖండం లోని వ్యాసుడి భిక్షా ఘట్టం.", "Concept: సంయమనం మరియు వివేకం.", R.drawable.ic_book_icon,
                    "శ్రీనాథుడి కవితా వైభవం.", "పురాణ గాథల వైశిష్ట్యం.", R.drawable.ic_target,
                    "ఆవేశాన్ని తగ్గించుకోవడం.", "సాహిత్య విశ్లేషణ.", R.drawable.ic_sparkle,
                    "Summary of Bhiksha.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("కోపం - అనర్థం: అత్యంత విజ్ఞానవంతుడైన వ్యాస మహర్షి కూడా కోపానికి లోనై ఎలా శాపాలు ఇవ్వాలనుకున్నాడో ఈ పాఠం వివరిస్తుంది.", "కాశీ వైభవం: పరమ పవిత్రమైన కాశీ నగర ప్రాముఖ్యతను మరియు శివ పార్వతుల లీలను శ్రీనాథుడు అద్భుతంగా చిత్రించాడు.", "మన్నింపు: చేసిన తప్పును తెలుసుకుని పశ్చాత్తాపం చెందడం వల్ల కలిగే హృదయ పరివర్తనను ఈ కథ బోధిస్తుంది.", "శ్రీనాథుడి కవిత్వం: ప్రౌఢ కవితా శైలి మరియు భాషా పాండిత్యానికి ఈ పాఠం ఒక గొప్ప ఉదాహరణ.", "సహనం: ప్రతికూల పరిస్థితుల్లో కూడా ఓర్పును కోల్పోకూడదని, కోపం మనిషి విచక్షణను నాశనం చేస్తుందని సందేశం.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                "చిత్రగ్రీవం" -> createFourPages("10", "Telugu", 
                    "Grade 10 Telugu - చిత్రగ్రీవం", "చిత్రగ్రీవం",
                    "ఒక పావురం కథ ద్వారా సహకారం ప్రాముఖ్యత.", "Concept: ఐకమత్యమే మహా బలం.", R.drawable.ic_book_icon,
                    "నీతి కథల ద్వారా జ్ఞానబోధ.", "జంతువుల ద్వారా నేర్చుకోవలసిన పాఠాలు.", R.drawable.ic_target,
                    "ప్రకృతి మరియు జీవవైవిధ్యం.", "సరళమైన భాషా శైలి.", R.drawable.ic_sparkle,
                    "Summary of Chitrageevam.", "Quiz prep.", R.drawable.ic_game_learning,
                    formulas = listOf("ఐకమత్యమే మహాబలం: ఆపదలో ఉన్నప్పుడు పావురాలన్నీ కలిసి ఒక్కసారిగా ఎగిరి ఎలా ప్రాణాలను కాపాడుకున్నాయో ఈ కథ వివరిస్తుంది.", "తెలివైన నాయకత్వం: అనుభవజ్ఞుడైన నాయకుడు చెప్పే మాటలను వినడం వల్ల కలిగే ప్రయోజనాలను చిత్రగ్రీవం కథ ద్వారా నేర్చుకోవచ్చు.", "స్నేహానుబంధం: కష్టకాలంలో మనకు తోడుగా నిలిచే మిత్రులే నిజమైన సంపద అని ఈ పాఠం చాటి చెబుతుంది.", "సమయస్ఫూర్తి: ఆపద వచ్చినప్పుడు భయం చెందకుండా, ఉపాయంతో దానిని ఎలా అధిగమించవచ్చో నీతి కథల ద్వారా తెలుస్తుంది.", "ప్రకృతి పాఠం: పక్షులు, జంతువుల ద్వారా మనకు లభించే గొప్ప జీవన సూత్రాలను ఈ పాఠం అద్భుతంగా వివరిస్తుంది.", "Identify the main theme and supporting arguments of the text.", "Pay attention to the context and historical background mentioned.", "Note down new vocabulary and try using them in sentences.", "Think about the author's or character's perspective in the story.", "Summarize the main events or points in your own words.")
                )
                else -> getFallbackPages(grade, "Telugu", chapter)
            }
            else -> getFallbackPages(grade, "Telugu", chapter)
        }
    }

    private fun getFallbackPages(grade: String, subject: String, chapter: String): List<LessonContent> {
        return createFourPages(grade, subject, 
            "Grade $grade $subject - $chapter", chapter,
            "This is a newly added chapter for the Grade $grade curriculum.", "We are updating the content.", R.drawable.ic_book_icon,
            "Please check back soon for detailed lessons.", "Content in progress.", R.drawable.ic_target,
            "In the meantime, you can review the summary section.", "Practice questions are available.", R.drawable.ic_sparkle,
            "Keep exploring the other subjects in your Grade $grade dashboard!", "Happy Learning!", R.drawable.ic_game_learning
        )
    }


    private fun createFourPages(
        grade: String, subject: String,
        subjectLabel: String, chapterTitle: String,
        p1Desc: String, p1Ex: String, p1Icon: Int,
        p2Desc: String, p2Ex: String, p2Icon: Int,
        p3Desc: String, p3Ex: String, p3Icon: Int,
        p4Desc: String, p4Ex: String, p4Icon: Int,
        formulas: List<String> = emptyList(),
        pdfUrl: String? = null
    ): List<LessonContent> {
        return listOf(
            LessonContent(
                lessonTitle = subjectLabel,
                topicTitle = chapterTitle,
                currentStep = 1,
                totalSteps = 1,
                illustration = LessonIllustration.IconIllustration(p1Icon),
                description = buildAnnotatedString { append(p1Desc) },
                exampleText = buildAnnotatedString { append(p1Ex) },
                formulas = formulas
            )
        )
    }
}
