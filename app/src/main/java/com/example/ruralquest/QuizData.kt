package com.example.ruralquest

import kotlin.random.Random

object QuizProvider {

    fun getQuestions(grade: String, subject: String, chapter: String, formulas: List<String> = emptyList()): List<Question> {
        return if (subject == "Mathematics") {
            generateMathematicsProblems(grade, chapter)
        } else {
            generateDynamicHardQuestions(grade, subject, chapter, formulas)
        }
    }

    private fun getSeededRandom(grade: String, chapter: String): Random {
        val seed = (grade.hashCode().toLong() shl 32) xor chapter.hashCode().toLong()
        return Random(seed)
    }

    private fun generateMathematicsProblems(grade: String, chapter: String): List<Question> {
        val chapterName = chapter.trim().lowercase()
        val g = grade.toIntOrNull() ?: 8
        val random = getSeededRandom(grade, chapter)
        
        // Define some specific problem sets by category and grade
        val problems = when {
            chapterName.contains("rational") || chapterName.contains("real number") || chapterName.contains("number system") -> {
                if (g <= 8) {
                    val a = random.nextInt(1, 10)
                    val b = random.nextInt(11, 20)
                    listOf(
                        "If a rational number is multiplied by its reciprocal, the result is always:" to listOf("1", "0", "-1", "The number itself"),
                        "Find the sum of the additive inverse of $a/3$ and the multiplicative inverse of $1/$b:" to listOf("${b - a}/3", "${a + b}/3", "$b/$a", "0"),
                        "Which property ensures that $a/5 + (2/3 + 1/4) = ($a/5 + 2/3) + 1/4$?" to listOf("Associative", "Commutative", "Distributive", "Closure"),
                        "Solve for x: ($a/5) * x = -2/$b" to listOf("-${10}/${a * b}", "${10}/${a * b}", "-$b/$a", "1"),
                        "A rational number $a/b$ is called a terminating decimal if $b$ has prime factors of only:" to listOf("2 and 5", "3 and 7", "2 and 3", "Any prime"),
                        "Which of the following is NOT a rational number between 1/$a and 1/${a+1}?" to listOf("1/${a*2}", "2/${2*a+1}", "3/${3*a+1}", "None"),
                        "If x = $a/10 and y = 1/$b, evaluate (x + y) / (x - y)." to listOf("${a*b + 10}/${a*b - 10}", "1", "-1", "0"),
                        "The product of a non-zero rational number and its reciprocal is always:" to listOf("Positive Identity", "Zero", "Negative Identity", "The number"),
                        "The sum of two rational numbers is $a. If one is -$b/3, find the other." to listOf("${3*a + b}/3", "${3*a - b}/3", "$b/3", "0"),
                        "Represent $a/9 as a repeating decimal." to listOf("0.${a}${a}${a}...", "0.${a}9", "0.0${a}", "0.9$a")
                    )
                } else {
                    val p = random.nextInt(2, 20)
                    listOf(
                        "Which of the following is an irrational number?" to listOf("sqrt($p)", "sqrt(${p * p})", "2/3", "0.5"),
                        "The decimal expansion of an irrational number is:" to listOf("Non-terminating non-repeating", "Terminating", "Repeating", "None"),
                        "If p and q are co-prime, then HCF(p,q) is:" to listOf("1", "p*q", "0", "None"),
                        "Find HCF of ${p * 4} and ${p * 9}." to listOf("$p", "2", "6", "12"),
                        "Explain Euclid's division lemma: a = bq + r. What is the condition for r?" to listOf("0 <= r < b", "r < b", "0 < r < b", "r = b"),
                        "Simplify: (sqrt($p) + sqrt(1))(sqrt($p) - sqrt(1))" to listOf("${p - 1}", "$p", "sqrt($p)", "0"),
                        "Represent 0.${p}${p}${p}... in p/q form." to listOf("$p/99" , "3/10", "33/100", "3/1"),
                        "Every composite number can be expressed as a product of:" to listOf("Primes", "Odd numbers", "Even numbers", "Whole numbers"),
                        "What is the LCM of $p, ${p * 2} and ${p * 3}?" to listOf("${p * 6}", "${p * 2}", "105", "840"),
                        "State the fundamental theorem of Arithmetic." to listOf("Unique prime factorization", "Euclidean division", "Pythagoras theorem", "None")
                    )
                }
            }
            chapterName.contains("equation") || chapterName.contains("variable") -> {
                val a = random.nextInt(2, 6)
                val b = random.nextInt(5, 15)
                val c = random.nextInt(20, 40)
                if (g <= 8) listOf(
                    "Solve for x: ${a}x + $b = $c" to listOf("${(c - b) / a}", "10", "15", "20"),
                    "Solve: x - $a = $b" to listOf("${a + b}", "4", "-4", "21"),
                    "If ${a}y = ${a * b}, then y is:" to listOf("$b", "9", "15", "36"),
                    "$a times a number is ${a * b}. What is the number?" to listOf("$b", "5", "25", "45"),
                    "Solve: ${a}x/3 = $b" to listOf("${(b * 3) / a}", "30", "20", "5"),
                    "Find x if x + $a.5 = $b." to listOf("${b - a}.5", "7.5", "2", "3"),
                    "The sum of x and $b is $c. Equation is:" to listOf("x + $b = $c", "${b}x = $c", "x/$b = $c", "x - $b = $c"),
                    "Solve: $a(x + 1) = ${a * b}" to listOf("${b - 1}", "4", "5", "6"),
                    "If ${a}x - $b = 1, find x." to listOf("${(1 + b).toDouble() / a}", "1.5", "3", "0"),
                    "Solve: x/$a + x/$b = 10" to listOf("${(10 * a * b).toDouble() / (a + b)}", "10", "6", "5")
                ) else {
                    val k = random.nextInt(2, 6)
                    listOf(
                        "For what value of k will the system of equations ${a}x + y = 10, (${a*2})x + ky = 20$ have infinite solutions?" to listOf("${2}", "${1}", "$a", "0"),
                        "The graph of $a*x + $b*y = $c$ intersects the x-axis at:" to listOf("(${(c.toDouble()/a)}, 0)", "(0, ${(c.toDouble()/b)})", "(1, 1)", "None"),
                        "If the point ($k, $k) lies on the line $a*x + $b*y = $c$, then solve for $k$:" to listOf("${c.toDouble()/(a+b)}", "5", "0", "1"),
                        "Solve for x and y: x + y = $b, x - y = $a. Then find the value of x/y." to listOf("${(b.toDouble() + a) / (b - a)}", "1", "$b", "$a"),
                        "Find the discriminant of $k*x^2 - ($a + $b)x + 1 = 0$." to listOf("${(a+b)*(a+b) - 4*k}", "0", "16", "-1"),
                        "Roots of $a*x^2 - (${a+b})x + $b = 0$ are:" to listOf("1, $b/$a", "-1, -$b/$a", "0, $b", "None"),
                        "If one root of x^2 + kx + 12 = 0 is 3, what is the other root?" to listOf("4", "-4", "1", "12"),
                        "The product of the roots of a standard quadratic equation ax^2 + bx + c = 0 is:" to listOf("c/a", "-b/a", "b/a", "sqrt(c/a)"),
                        "A quadratic equation has no real roots if its discriminant (D) is:" to listOf("D < 0", "D = 0", "D > 0", "D = 1"),
                        "Solve by elimination: 2x+y=$c, x+y=$b. Find x." to listOf("${c-b}", "${b-c}", "10", "0")
                    )
                }
            }
            chapterName.contains("geometry") || chapterName.contains("triangle") || chapterName.contains("circle") || chapterName.contains("quadrilateral") -> {
                val s = random.nextInt(3, 10)
                if (g <= 8) listOf(
                    "Sum of interior angles of a quadrilateral is:" to listOf("360 deg", "180 deg", "540 deg", "90 deg"),
                    "A parallelogram with all sides equal is a:" to listOf("Rhombus", "Rectangle", "Trapezium", "Kite"),
                    "Each angle of a rectangle is:" to listOf("90 deg", "60 deg", "45 deg", "120 deg"),
                    "A polygon with $s sides is called a:" to listOf(if(s==5) "Pentagon" else if(s==6) "Hexagon" else "Polygon($s)", "Hexagon", "Octagon", "Heptagon"),
                    "The diagonals of a square are:" to listOf("Equal and bisect at 90 deg", "Unequal", "Parallel", "Only bisect"),
                    "If three angles of a quadrilateral are 100, 80, 70, find the fourth." to listOf("110 deg", "90 deg", "100 deg", "80 deg"),
                    "Minimum number of measurements required to construct a unique triangle:" to listOf("3", "2", "4", "1"),
                    "A regular polygon has all sides and angles:" to listOf("Equal", "Different", "Zero", "None"),
                    "What is the sum of exterior angles of any polygon?" to listOf("360 deg", "180 deg", "720 deg", "540 deg"),
                    "Number of diagonals in a hexagon:" to listOf("9", "6", "5", "12")
                ) else listOf(
                    "In triangle ABC, if AB=AC and angle A=40, what is angle B?" to listOf("70 deg", "40 deg", "100 deg", "140 deg"),
                    "The angle subtended by a diameter at any point on the circle is:" to listOf("90 deg", "180 deg", "Depends on radius", "360 deg"),
                    "A cyclic quadrilateral has opposite angles that sum up to:" to listOf("180 deg", "360 deg", "90 deg", "270 deg"),
                    "If the length of a tangent from a point P to a circle is 24cm and distance from center is 25cm, radius is:" to listOf("7 cm", "10 cm", "1 cm", "49 cm"),
                    "The area of a circle inscribed in a square of side 14cm is:" to listOf("154 sq cm", "196 sq cm", "44 sq cm", "None"),
                    "The ratio of the volume of a sphere to a cylinder with the same radius and height (=2r) is:" to listOf("2 : 3", "3 : 4", "1 : 1", "1 : 2"),
                    "Find the distance between P(1, 2) and Q($s, $s+1)." to listOf("sqrt(${(s-1)*(s-1) + (s-1)*(s-1)})", "${s+1}", "${s-1}", "None"),
                    "The midpoint of a line segment joining ($s, 0) and (0, $s) is:" to listOf("($s/2, $s/2)", "($s, $s)", "(0, 0)", "None"),
                    "How many circles can pass through three non-collinear points?" to listOf("Exactly one", "Infinite", "Two", "None"),
                    "Angle made by minute hand in 5 minutes is:" to listOf("30 deg", "6 deg", "60 deg", "5 deg")
                )
            }
            chapterName.contains("mensuration") || chapterName.contains("area") || chapterName.contains("volume") || chapterName.contains("surface") -> {
                val r = random.nextInt(7, 21)
                if (g <= 8) listOf(
                    "Area of a rectangle with length '$r' and width '5' is:" to listOf("${r * 5}", "${2 * (r + 5)}", "${r + 5}", "${r / 5}"),
                    "Perimeter of a square with side '$r' is:" to listOf("${4 * r}", "${r * r}", "${2 * r}", "${r / 4}"),
                    "Area of a circle with radius '$r' is:" to listOf("pi * $r^2", "2 * pi * $r", "pi * d", "$r^2"),
                    "Volume of a cube with side '$r' is:" to listOf("${r * r * r}", "${6 * r * r}", "${4 * r}", "${r * r}"),
                    "Area of a trapezium = 1/2 * (sum of parallel sides) * ...?" to listOf("Height", "Base", "Diagonal", "Side"),
                    "Surface area of a cuboid = 2(lb + bh + ...?)" to listOf("hl", "lh", "hb", "bl"),
                    "Volume of a cylinder is:" to listOf("pi * r^2 * h", "2 * pi * r * h", "1/3 * pi * r^2 * h", "pi * r * h"),
                    "Base area of a cone is:" to listOf("pi * r^2", "pi * r * l", "2 * pi * r", "1/2 * r"),
                    "Calculate area of square with side ${r}cm." to listOf("${r * r} sq cm", "${4 * r} sq cm", "${2 * r} sq cm", "120 sq cm"),
                    "If radius is 7cm, find circumference (pi=22/7)." to listOf("44 cm", "154 cm", "14 cm", "77 cm")
                ) else listOf(
                    "Total Surface Area of a right circular cone is:" to listOf("pi*r(l+r)", "pi*r*l", "2*pi*r*h", "4*pi*r^2"),
                    "Volume of a sphere with radius '$r' is:" to listOf("4/3 * pi * $r^3", "4 * pi * $r^2", "2/3 * pi * $r^3", "pi * $r^3"),
                    "Volume of a frustum of a cone depends on:" to listOf("Two radii and height", "Only one radius", "Slant height only", "None"),
                    "Area of triangle with sides a, b, c using Heron's formula involves 's' where s is:" to listOf("Semi-perimeter", "Sum", "Square", "Side"),
                    "Surface Area of a hemisphere is:" to listOf("3 * pi * r^2", "2 * pi * r^2", "4 * pi * r^2", "pi * r^2"),
                    "Ratio of volumes of cone and cylinder with same base and height:" to listOf("1 : 3", "3 : 1", "1 : 1", "1 : 2"),
                    "Number of faces in a tetrahedron:" to listOf("4", "6", "8", "12"),
                    "Find volume of cube if its total surface area is ${6 * r * r} sq cm." to listOf("${r * r * r} cubic cm", "25 cubic cm", "100 cubic cm", "216 cubic cm"),
                    "Find the ratio of area of circle to its circumference if r = $r." to listOf("$r : 2", "1 : 1", "2 : 1", "pi : 2"),
                    "Diagonal of a cuboid is given by sqrt(l^2 + b^2 + ...?)" to listOf("h^2", "2h", "h", "hb")
                )
            }
            chapterName.contains("data") || chapterName.contains("statistics") || chapterName.contains("probability") || chapterName.contains("graph") -> {
                val n = random.nextInt(2, 11)
                if (g <= 8) listOf(
                    "The number of times a particular observation occurs is its:" to listOf("Frequency", "Range", "Class mark", "Mean"),
                    "A graph that uses bars to represent frequency is a:" to listOf("Histogram/Bar Graph", "Pie Chart", "Line Graph", "Pictograph"),
                    "In a pie chart, the total angle at the center is:" to listOf("360 deg", "180 deg", "90 deg", "100 deg"),
                    "Finding the average value is called finding the:" to listOf("Mean", "Median", "Mode", "Range"),
                    "The middle-most value of a sorted data set is the:" to listOf("Median", "Mean", "Mode", "Frequency"),
                    "Probability of a sure event is:" to listOf("1", "0", "0.5", "Infinite"),
                    "A coin is tossed. Probability of getting Heads is:" to listOf("1/2", "1", "0", "1/4"),
                    "Range of data = Highest value - ...?" to listOf("Lowest value", "Average", "Mean", "Mode"),
                    "Data point that occurs most frequently is the:" to listOf("Mode", "Median", "Mean", "Frequency"),
                    "Probability of an impossible event is:" to listOf("0", "1", "-1", "0.5")
                ) else listOf(
                    "Class mark of a class interval is:" to listOf("(Upper + Lower limit)/2", "Upper - Lower limit", "Upper limit", "Lower limit"),
                    "Relationship between Mean, Median and Mode (Empirical formula):" to listOf("3 Median = Mode + 2 Mean", "Median = Mean + Mode", "Mode = 3 Median + 2 Mean", "None"),
                    "Cumulative frequency is used to determine the:" to listOf("Median", "Mean", "Mode", "Range"),
                    "Total probability of all elementary events of an experiment is:" to listOf("1", "0", "Standard", "None"),
                    "P(E) + P(not E) = ...?" to listOf("1", "0", "-1", "0.5"),
                    "Probability of getting a prime number when a die is thrown:" to listOf("1/2", "1/3", "1/6", "2/3"),
                    "The median of first $n prime numbers depends on n=" + n to listOf("Calculation required", "3", "7", "2"),
                    "A card is drawn from a deck of 52. Probability of getting an Ace is:" to listOf("1/13", "1/52", "4/13", "1/4"),
                    "Mean of first '$n' natural numbers is:" to listOf("${((n+1).toDouble()/2)}", "n/2", "n+1", "n(n+1)/2"),
                    "Mode of data $n, $n, ${n+1}, ${n+2} is:" to listOf("$n", "${n+1}", "${n+2}", "None")
                )
            }
            chapterName.contains("square") || chapterName.contains("cube") -> {
                val n = random.nextInt(2, 15)
                if (g <= 8) listOf(
                    "The square of $n is:" to listOf("${n * n}", "${n + n}", "${n * 2}", "${n * n + 1}"),
                    "Which of these is a perfect square?" to listOf("${(n+1)*(n+1)}", "${n * 3 + 1}", "${n * 7}", "${n * 11 + 2}"),
                    "The square root of ${n * n} is:" to listOf("$n", "${n + 1}", "${n - 1}", "${n * 2}"),
                    "A number ending in 2, 3, 7, or 8 is:" to listOf("Never a perfect square", "Always a perfect square", "Sometimes a perfect square", "Always odd"),
                    "How many non-square numbers lie between ${n * n} and ${(n+1) * (n+1)}?" to listOf("${2 * n}", "${2*n+1}", "${n}", "${n+1}"),
                    "The cube of $n is:" to listOf("${n * n * n}", "${n * n}", "${3 * n}", "${n * n + n}"),
                    "The cube root of ${n * n * n} is:" to listOf("$n", "${n * n}", "${n + 1}", "${n * 3}"),
                    "If a perfect square ends in 6, its square root ends in:" to listOf("4 or 6", "2 or 8", "1 or 9", "5"),
                    "The smallest number by which ${n * n * 2} must be multiplied to get a perfect square is:" to listOf("2", "3", "4", "$n"),
                    "A number is a perfect cube if its prime factors each appear in groups of:" to listOf("3", "2", "4", "1")
                ) else listOf(
                    "The square root of ${n * n} is:" to listOf("$n", "${n + 1}", "${n * 2}", "None"),
                    "Which of the following is a perfect cube?" to listOf("${n*n*n}", "${n*n+1}", "${n*3}", "${n*n}"),
                    "Cube root of 27000 is:" to listOf("30", "300", "27", "3"),
                    "sqrt(${n*n} + ${(n+1)*(n+1)}) is simplified to:" to listOf("sqrt(${n*n + (n+1)*(n+1)})", "$n", "${n+1}", "None"),
                    "If x² = ${n*n}, then x is:" to listOf("±$n", "$n", "-$n", "0"),
                    "Square root of 0.0081 is:" to listOf("0.09", "0.9", "0.009", "0.81"),
                    "Cube root of -${n*n*n} is:" to listOf("-$n", "$n", "Error", "0"),
                    "Number of digits in the square root of a 6-digit perfect square is:" to listOf("3", "6", "2", "4"),
                    "If ³√x = $n, then x is:" to listOf("${n*n*n}", "${n*n}", "${3*n}", "$n"),
                    "The unit digit of ${n*n} is:" to listOf("${(n*n) % 10}", "${n % 10}", "0", "5")
                )
            }
            chapterName.contains("comparing") || chapterName.contains("percent") || chapterName.contains("ratio") -> {
                val p = random.nextInt(5, 30)
                val cost = random.nextInt(100, 500) * 10
                listOf(
                    "Find $p% of $cost:" to listOf("${p * cost / 100}", "${p + cost}", "${cost / p}", "0"),
                    "If CP = $cost and SP = ${cost + cost * p / 100}, profit % is:" to listOf("$p%", "${p + 5}%", "${p - 5}%", "0%"),
                    "Simple Interest on ₹$cost at $p% for 2 years is:" to listOf("₹${cost * p * 2 / 100}", "₹${cost * p / 100}", "₹${cost / p}", "₹0"),
                    "Compound Interest formula is:" to listOf("A = P(1 + R/100)ⁿ", "A = P + PRT", "A = PRT/100", "A = P × R × T"),
                    "Increase of $p% followed by a decrease of $p% gives a net:" to listOf("Decrease", "Increase", "No change", "Double"),
                    "Discount % when MP = $cost and SP = ${cost - cost * p / 100} is:" to listOf("$p%", "${p + 10}%", "${p - 10}%", "50%"),
                    "If population grows at $p% per year and current population is $cost, after 1 year it is:" to listOf("${cost + cost * p / 100}", "$cost", "${cost * p}", "0"),
                    "GST is an example of:" to listOf("Tax on goods and services", "Discount", "Simple Interest", "None"),
                    "A shopkeeper buys at ₹$cost and sells at 10% loss. SP is:" to listOf("₹${cost * 90 / 100}", "₹${cost + 100}", "₹${cost}", "₹0"),
                    "Successive discounts of 10% and 20% on ₹$cost equal a single discount of:" to listOf("28%", "30%", "25%", "32%")
                )
            }
            chapterName.contains("algebraic") || chapterName.contains("expression") || chapterName.contains("identit") || chapterName.contains("polynomial") -> {
                val a = random.nextInt(2, 8)
                val b = random.nextInt(1, 6)
                if (g <= 8) listOf(
                    "The product of $a x and (x + $b) is:" to listOf("${a}x² + ${a*b}x", "${a}x + $b", "${a*b}x", "x²"),
                    "(a + b)² is equal to:" to listOf("a² + 2ab + b²", "a² + b²", "a² - 2ab + b²", "2a + 2b"),
                    "(a - b)² is equal to:" to listOf("a² - 2ab + b²", "a² + 2ab + b²", "a² - b²", "a² + b²"),
                    "(a + b)(a - b) is equal to:" to listOf("a² - b²", "a² + b²", "(a - b)²", "(a + b)²"),
                    "Evaluate ($a + $b)² using identity:" to listOf("${(a+b)*(a+b)}", "${a*a + b*b}", "${2*a*b}", "${a + b}"),
                    "The coefficient of x² in ${a}x² + ${b}x + 1 is:" to listOf("$a", "$b", "1", "x²"),
                    "A monomial has how many terms?" to listOf("1", "2", "3", "0"),
                    "Like terms have the same:" to listOf("Variables with same powers", "Coefficients", "Constants", "Signs"),
                    "Evaluate ($a)² - ($b)² using identity:" to listOf("${a*a - b*b}", "${a*a + b*b}", "${(a-b)*(a-b)}", "0"),
                    "Degree of the polynomial ${a}x³ + ${b}x + 7 is:" to listOf("3", "2", "1", "7")
                ) else listOf(
                    "The zeroes of p(x) = x² - ${a+b}x + ${a*b} are:" to listOf("$a, $b", "-$a, -$b", "$a, -$b", "0, ${a+b}"),
                    "If p(x) = ${a}x - $b, then the zero of p(x) is:" to listOf("$b/$a", "$a/$b", "-$b/$a", "0"),
                    "Degree of a cubic polynomial is:" to listOf("3", "4", "2", "1"),
                    "Remainder when x² + 1 is divided by x - 1 is:" to listOf("2", "0", "1", "-1"),
                    "Factor theorem: (x - a) is a factor of p(x) if:" to listOf("p(a) = 0", "p(a) = 1", "p(0) = a", "None"),
                    "Sum of zeroes of ax² + bx + c is:" to listOf("-b/a", "c/a", "b/a", "-c/a"),
                    "Product of zeroes of ax² + bx + c is:" to listOf("c/a", "-b/a", "b/a", "-c/a"),
                    "Number of zeroes of a quadratic polynomial is at most:" to listOf("2", "3", "1", "0"),
                    "Expand: (x + $a)(x + $b) =" to listOf("x² + ${a+b}x + ${a*b}", "x² + ${a*b}x + ${a+b}", "${a*b}x²", "x² - ${a+b}x"),
                    "A polynomial of degree 0 is called:" to listOf("Constant polynomial", "Linear", "Quadratic", "Cubic")
                )
            }
            chapterName.contains("exponent") || chapterName.contains("power") -> {
                val a = random.nextInt(2, 6)
                val m = random.nextInt(2, 5)
                val n = random.nextInt(1, 4)
                listOf(
                    "Simplify: $a^$m × $a^$n =" to listOf("$a^${m+n}", "$a^${m*n}", "${a*a}^$m", "$a^${m-n}"),
                    "Value of $a⁰ is:" to listOf("1", "0", "$a", "Undefined"),
                    "Simplify: $a^$m ÷ $a^$n =" to listOf("$a^${m-n}", "$a^${m+n}", "$a^${m*n}", "1"),
                    "$a⁻² is equal to:" to listOf("1/${a*a}", "${a*a}", "-${a*a}", "0"),
                    "Standard form of ${a * 10000} is:" to listOf("${a}.0 × 10⁴", "${a}0 × 10³", "${a * 10} × 10²", "None"),
                    "(${a}²)³ is equal to:" to listOf("$a⁶", "$a⁵", "$a⁸", "$a⁹"),
                    "Which is larger: 2³ or 3²?" to listOf("3² = 9", "2³ = 8", "Both equal", "Cannot compare"),
                    "Express 0.00$a in standard form:" to listOf("$a × 10⁻³", "$a × 10³", "$a × 10⁻²", "$a × 10²"),
                    "The value of (−1)^${2*m} is:" to listOf("1", "-1", "0", "Undefined"),
                    "If 2ⁿ = ${1 shl n}, then n is:" to listOf("$n", "${n+1}", "${n-1}", "0")
                )
            }
            chapterName.contains("proportion") -> {
                val x1 = random.nextInt(2, 10)
                val y1 = random.nextInt(3, 12)
                listOf(
                    "If x/y = constant, x and y are:" to listOf("Directly proportional", "Inversely proportional", "Unrelated", "Equal"),
                    "If x × y = constant, x and y are:" to listOf("Inversely proportional", "Directly proportional", "Equal", "Unrelated"),
                    "If $x1 workers take $y1 days, ${x1*2} workers will take:" to listOf("${y1/2} days", "$y1 days", "${y1*2} days", "1 day"),
                    "Cost of $x1 pens is ₹${x1*y1}. Cost of 1 pen is:" to listOf("₹$y1", "₹$x1", "₹${x1 + y1}", "₹${x1 * y1}"),
                    "If a car travels ${x1 * 60} km in $x1 hours, speed is:" to listOf("60 km/h", "${x1 * 60} km/h", "$x1 km/h", "None"),
                    "Speed and time (for same distance) are:" to listOf("Inversely proportional", "Directly proportional", "Equal", "Unrelated"),
                    "More pipes filling a tank → time taken is:" to listOf("Less", "More", "Same", "Doubled"),
                    "In direct proportion, the ratio x₁/y₁ = x₂/y₂. If x₁=$x1, y₁=$y1, x₂=${x1*2}, then y₂=:" to listOf("${y1*2}", "$y1", "${y1/2}", "0"),
                    "Unitary method means finding the value of:" to listOf("One unit first", "All units at once", "The largest unit", "The ratio"),
                    "Scale of map 1:${x1*1000} means 1 cm on map = :" to listOf("${x1*1000} cm actual", "${x1} cm actual", "1 cm actual", "${x1*100} cm actual")
                )
            }
            chapterName.contains("factor") -> {
                val a = random.nextInt(2, 8)
                val b = random.nextInt(1, 6)
                listOf(
                    "Factorise: ${a}x + ${a*b} =" to listOf("$a(x + $b)", "x($a + $b)", "${a*b}x", "$a + $b"),
                    "Factorise: x² + ${a+b}x + ${a*b} =" to listOf("(x+$a)(x+$b)", "(x-$a)(x-$b)", "(x+${a*b})(x+1)", "None"),
                    "Factorise using identity: x² - ${a*a} =" to listOf("(x+$a)(x-$a)", "(x-$a)²", "(x+$a)²", "x(x-$a)"),
                    "Common factor of ${a*b}x² and ${a}x is:" to listOf("${a}x", "$a", "x²", "${a*b}"),
                    "Factorise: x² - ${2*a}x + ${a*a} =" to listOf("(x-$a)²", "(x+$a)²", "(x-$a)(x+$a)", "None"),
                    "Division: ${a*b}x² ÷ ${a}x =" to listOf("${b}x", "${a}x", "${a*b}", "x²"),
                    "Verify factorisation by:" to listOf("Multiplying the factors", "Adding the factors", "Subtracting", "Dividing"),
                    "Factorise by regrouping: ax + bx + ay + by =" to listOf("(a+b)(x+y)", "(a-b)(x-y)", "abxy", "None"),
                    "Factorise: ${a*a}x² + ${2*a*b}x + ${b*b} =" to listOf("(${a}x+$b)²", "(${a}x-$b)²", "${a*b}x²", "None"),
                    "HCF of ${a*b} and ${a*a} is:" to listOf("$a", "${a*b}", "${a*a}", "1")
                )
            }
            chapterName.contains("trigonometr") -> {
                listOf(
                    "sin 30° is equal to:" to listOf("1/2", "√3/2", "1", "0"),
                    "cos 60° is equal to:" to listOf("1/2", "√3/2", "0", "1"),
                    "tan 45° is equal to:" to listOf("1", "0", "√3", "1/√3"),
                    "sin²θ + cos²θ is always equal to:" to listOf("1", "0", "sin θ", "cos θ"),
                    "If sin A = 3/5, then cos A is:" to listOf("4/5", "3/4", "5/3", "5/4"),
                    "tan θ can be written as:" to listOf("sin θ / cos θ", "cos θ / sin θ", "1 / sin θ", "1 / cos θ"),
                    "The value of sin 0° is:" to listOf("0", "1", "1/2", "∞"),
                    "The value of cos 90° is:" to listOf("0", "1", "-1", "1/2"),
                    "sec θ is the reciprocal of:" to listOf("cos θ", "sin θ", "tan θ", "cot θ"),
                    "sin(90° - θ) is equal to:" to listOf("cos θ", "sin θ", "tan θ", "-cos θ")
                )
            }
            chapterName.contains("arithmetic") || chapterName.contains("progression") -> {
                val a1 = random.nextInt(2, 10)
                val d = random.nextInt(2, 6)
                listOf(
                    "The nth term of an AP is given by:" to listOf("a + (n-1)d", "a + nd", "a × d", "n × d"),
                    "Find the 10th term of AP: $a1, ${a1+d}, ${a1+2*d}, ..." to listOf("${a1 + 9*d}", "${10*d}", "${a1 + 10*d}", "${a1*10}"),
                    "Sum of first n terms of an AP = :" to listOf("n/2 [2a + (n-1)d]", "n × a × d", "n(n+1)/2", "a + (n-1)d"),
                    "Common difference of the AP: $a1, ${a1+d}, ${a1+2*d} is:" to listOf("$d", "$a1", "${a1+d}", "${2*d}"),
                    "If a = $a1, d = $d, find S₅ (sum of first 5 terms):" to listOf("${5 * (2*a1 + 4*d) / 2}", "${5*a1}", "${5*d}", "0"),
                    "Which of the following is an AP?" to listOf("$a1, ${a1+d}, ${a1+2*d}, ${a1+3*d}", "1, 3, 6, 10", "1, 4, 9, 16", "2, 4, 8, 16"),
                    "The common difference can be:" to listOf("Positive, negative, or zero", "Only positive", "Only negative", "Only zero"),
                    "If the last term is l, Sₙ = :" to listOf("n/2 (a + l)", "n(a + l)", "n × l", "a × l"),
                    "Sum of first 10 natural numbers is:" to listOf("55", "50", "100", "10"),
                    "In an AP, if a₃ = ${a1+2*d} and a₇ = ${a1+6*d}, then d = :" to listOf("$d", "${2*d}", "${a1}", "0")
                )
            }
            else -> {
                val v1 = random.nextInt(5, 15)
                val v2 = random.nextInt(20, 50)
                listOf(
                    "Evaluate the $chapterName module for Grade $grade level application." to listOf("Execute standard validation", "Ignore edge cases", "Reset constants", "Abort"),
                    "Calculate: ${v1}% of ${v2 * 10}" to listOf("${(v1 * v2 * 10) / 100}", "50", "100", "120"),
                    "Solve for x: x + $v1 = $v2" to listOf("${v2 - v1}", "10", "35", "5"),
                    "The area of a square with side $v1 cm is:" to listOf("${v1 * v1} sq cm", "${4 * v1} sq cm", "${2 * v1} sq cm", "None"),
                    "If x = $v1, what is 2x + $v2?" to listOf("${2 * v1 + v2}", "15", "10", "20"),
                    "Calculate: ${v2 * 2} / $v1" to listOf("${(v2 * 2).toDouble() / v1}", "5", "1", "10"),
                    "Simplify: (10 * $v1) - (2 * $v2)" to listOf("${10 * v1 - 2 * v2}", "12", "5", "10"),
                    "What is the square root of ${v1 * v1}?" to listOf("$v1", "2", "1", "0"),
                    "Find the perimeter of equilateral triangle with side $v1 cm." to listOf("${3 * v1} cm", "cm", "cm", "cm"),
                    "If y = ${v1 + v2}, then 2y is:" to listOf("${2 * (v1 + v2)}", "10", "5", "5")
                )
            }
        }.map { (text, options) ->
            Question(text, options, 0) // correct answer is the first one in the list
        }

        // Shuffle options and fix correct index
        return problems.map { template ->
            val correctSpokenStr = template.options[template.correctAnswerIndex]
            val shuffledOptions = template.options.shuffled(random)
            val newCorrectIndex = shuffledOptions.indexOf(correctSpokenStr)
            Question(template.text, shuffledOptions, newCorrectIndex, "Review chapter concepts to understand why $correctSpokenStr is the correct answer.")
        }
    }

    private fun generateDynamicHardQuestions(grade: String, subject: String, chapter: String, formulas: List<String>): List<Question> {
        val chapterName = chapter.trim()
        val random = getSeededRandom(grade, chapter)
        
        // prioritized questions from formulas with inter-formula decoys
        val allFormulaExplanations = formulas.filter { it.contains(":") }.map { it.split(":")[1].trim() }
        
        val formulaQuestions = formulas.filter { it.contains(":") }.map { f ->
            val parts = f.split(":")
            val concept = parts[0].trim()
            val explanation = parts[1].trim()
            val text = when(subject) {
                "Hindi" -> "'$concept' के संबंध में कौन सा कथन सही है?"
                "Telugu" -> "'$concept' కి సంబంధించి ఏది సరైనది?"
                else -> "Regarding '$concept', which statement is correct?"
            }
            
            // Use other explanations from the same chapter as decoys to make it "Medium/Tough"
            val otherExplanations = allFormulaExplanations.filter { it != explanation }.shuffled(random).take(2)
            val decoys = if (otherExplanations.size >= 2) {
                otherExplanations + "None of the above"
            } else {
                listOf("It is not related to $chapterName.", "It is an invalid concept.", "None of the above")
            }
            
            val options = (listOf(explanation) + decoys).distinct().take(4)
            Question(text, options, 0)
        }

        // Base templates for conceptual, high-difficulty questions
        val templates = if (subject == "Hindi") {
            listOf(
                "'$chapterName' पाठ के संदर्भ में लेखक का मुख्य उद्देश्य क्या है?" to listOf("सामाजिक विसंगतियों पर प्रहार करना", "प्रकृति का चित्रण", "व्यक्तिगत स्वार्थ", "ऐतिहासिक तथ्यों का वर्णन"),
                "इस अध्याय ('$chapterName') में निहित मुख्य संघर्ष कौन सा है?" to listOf("नैतिकता और अनैतिकता के बीच", "अमीर और गरीब के बीच", "भाषा और व्याकरण के बीच", "उपरोक्त सभी"),
                "'$chapterName' की भाषा शैली के बारे में क्या कहा जा सकता है?" to listOf("विषयानुकूल और प्रभावी", "अत्यधिक कठिन", "स्थानीय बोलियों का अभाव", "अस्पष्ट"),
                "लेखक ने '$chapterName' के माध्यम से समाज को क्या संदेश दिया है?" to listOf("मानवीय मूल्यों का संरक्षण", "आर्थिक प्रगति", "सिर्फ मनोरंजन", "अंधविश्वास को बढ़ावा"),
                "अध्याय '$chapterName' में लेखक ने किन पात्रों के माध्यम से कहानी को आगे बढ़ाया है?" to listOf("यथार्थवादी पात्रों द्वारा", "काल्पनिक पात्रों द्वारा", "विदेशी पात्रों द्वारा", "इनमें से कोई नहीं"),
                "'$chapterName' की विषय-वस्तु आधुनिक युग में कितनी प्रासंगिक है?" to listOf("अत्यंत प्रासंगिक", "अप्रासंगिक", "सिर्फ ऐतिहासिक दृष्टि से महत्वपूर्ण", "कह नहीं सकते"),
                "रचनात्मक दृष्टि से '$chapterName' का क्या महत्व है?" to listOf("शिल्प और कला का संगम", "सिर्फ शब्दों का समूह", "साधारण लेख", "एक अनुवाद मात्र"),
                "लेखक की लेखनी में '$chapterName' किस प्रकार का परिवर्तन दर्शाती है?" to listOf("वैचारिक परिपक्वता", "पुराने विचारों का दोहराव", "शब्दावली की कमी", "उदास भाव"),
                "'$chapterName' को पढ़ने के बाद पाठक के मन में कौन सा मुख्य भाव उत्पन्न होता है?" to listOf("जिज्ञासा और प्रेरणा", "भय", "क्रोध", "आलस्य"),
                "ग्रेेड $grade के स्तर पर '$chapterName' का अध्ययन क्यों आवश्यक है?" to listOf("नैतिक और बौद्धिक विकास के लिए", "सिर्फ परीक्षा के लिए", "समय बिताने के लिए", "अनिवार्य होने के कारण")
            ).map { Question(it.first, it.second, 0) }
        } else if (subject == "Telugu") {
            listOf(
                "'$chapterName' పాఠం ద్వారా కవి పాఠకులకు ఇచ్చే ప్రాథమిక సందేశం ఏమిటి?" to listOf("నైతిక విలువలు మరియు సామాజిక స్పృహ", "కేవలం ప్రకృతి వర్ణన", "ధన సంపాదన", "కాలక్షేపం"),
                "ఈ పాఠ్యాంశం ('$chapterName') లో ప్రస్తావించిన ప్రధాన సమస్య ఏది?" to listOf("మానవ సంబంధాలలో మార్పులు", "ఆర్థిక అసమానతలు", "భాషా సమస్యలు", "పైవన్నీ"),
                "'$chapterName' లోని పాత్రల చిత్రణ ఏ విధంగా ఉంది?" to listOf("సహజం మరియు ప్రేరణాత్మకం", "అవాస్తవికం", "కేవలం కల్పితం", "గందరగోళం"),
                "ఈ పాఠం ('$chapterName') చదివినప్పుడు కలిగే ప్రధాన రసం ఏది?" to listOf("కరుణ లేదా వీర రసం", "హాస్యం", "భయం", "బీభత్సం"),
                "'$chapterName' లోని భాషా ప్రయోగం దేనిని ప్రతిబింబిస్తుంది?" to listOf("తెలుగు భాషా మాధుర్యం మరియు సంస్కృతి", "విదేశీ సంస్కృతి", "ప్రాంతీయ విభేదాలు", "అవగాహన లేమి"),
                "సందర్భోచితంగా '$chapterName' లోని ప్రధాన అంశం ఏమిటి?" to listOf("అంతర్లీన తాత్వికత", "కేవలం కథనం", "చారిత్రక ఆధారాలు లేవు", "వ్యాకరణం మాత్రమే"),
                "'$chapterName' పాఠ్యభాగ రచయిత/కవి యొక్క శైలి ఎలా ఉంటుంది?" to listOf("స్పష్టమైన మరియు విశ్లేషణాత్మకత", "చాలా క్లిష్టంగా", "భాషా దోషాలతో", "సాధారణం"),
                "నేటి సమాజ పరిస్థితులకు '$chapterName' ఎలా సరిపోతుంది?" to listOf("జీవన దృక్పథాన్ని మార్చగల శక్తి కలిగి ఉంది", "అసలు సంబంధం లేదు", "ప్రాచీన కాలానికి పరిమితం", "మార్పు అవసరం"),
                "'$chapterName' నుండి మనం నేర్చుకోవలసిన ముఖ్యమైన గుణపాఠం ఏమిటి?" to listOf("ప్రశ్నించే తత్వం మరియు సామాజిక బాధ్యత", "దాసరి తత్వం", "స్వార్థం", "మౌనం"),
                "గ్రేడ్ $grade స్థాయికి '$chapterName' వంటి పాఠాలు ఎలా ఉపయోగపడతాయి?" to listOf("వ్యక్తిత్వ వికాసానికి తోడ్పడతాయి", "కేవలం మార్కుల కోసం", "అనవసర భారం", "ఏమీ లేదు")
            ).map { Question(it.first, it.second, 0) }
        } else if (subject == "Science") {
            val cn = chapterName.lowercase()
            when {
                cn.contains("crop") || cn.contains("microorganism") || cn.contains("food") -> listOf(
                    "Kharif crops are sown in which season?" to listOf("Rainy (June-Sept)", "Winter (Oct-March)", "Summer (Mar-Jun)", "All year"),
                    "Which practice helps in nitrogen fixation in soil?" to listOf("Growing leguminous crops", "Adding pesticides", "Deep ploughing only", "Burning stubble"),
                    "Rhizobium bacteria are found in:" to listOf("Root nodules of legumes", "Leaves of ferns", "Soil surface only", "River water"),
                    "Pasteurization of milk involves heating at:" to listOf("70°C for 15-30 seconds", "100°C for 1 minute", "40°C for 10 minutes", "200°C for 5 seconds"),
                    "Which microorganism is used in baking bread?" to listOf("Yeast", "Lactobacillus", "Rhizobium", "Algae"),
                    "Antibiotics were first discovered by:" to listOf("Alexander Fleming", "Louis Pasteur", "Edward Jenner", "Robert Hooke"),
                    "Vaccine for smallpox was developed by:" to listOf("Edward Jenner", "Louis Pasteur", "Alexander Fleming", "Robert Koch"),
                    "Which is NOT a method of food preservation?" to listOf("Ploughing", "Salting", "Deep freezing", "Pasteurization"),
                    "Drip irrigation is best for:" to listOf("Water-scarce regions", "Flooded areas", "Heavy rainfall zones", "Underwater crops"),
                    "Which of these is a Rabi crop?" to listOf("Wheat", "Paddy", "Maize", "Soybean")
                )
                cn.contains("fibre") || cn.contains("plastic") || cn.contains("metal") || cn.contains("coal") || cn.contains("combustion") -> listOf(
                    "The first fully synthetic fibre is:" to listOf("Nylon", "Rayon", "Cotton", "Silk"),
                    "Thermoplastics can be:" to listOf("Remoulded on heating", "Never reshaped", "Only used once", "Made from natural fibres"),
                    "Rayon is made from:" to listOf("Wood pulp", "Petroleum", "Coal tar", "Animal hair"),
                    "Which metal is liquid at room temperature?" to listOf("Mercury", "Iron", "Copper", "Aluminium"),
                    "Coal is formed by the process of:" to listOf("Carbonisation", "Pasteurization", "Fermentation", "Crystallisation"),
                    "Petroleum is also known as:" to listOf("Black Gold", "White Gold", "Liquid Silver", "Yellow Metal"),
                    "CNG stands for:" to listOf("Compressed Natural Gas", "Carbon Nitrogen Gas", "Chemical Natural Gas", "Crude Natural Gas"),
                    "The zone of a candle flame that is hottest is:" to listOf("Outermost (non-luminous)", "Middle (luminous)", "Innermost (dark)", "All are equal"),
                    "Calorific value measures:" to listOf("Heat produced by 1 kg of fuel", "Weight of fuel", "Volume of fuel", "Color of flame"),
                    "5R principle stands for:" to listOf("Reduce, Reuse, Recycle, Recover, Refuse", "Read, Run, Rest, Repeat, Review", "Reduce only", "Recycle only")
                )
                cn.contains("cell") || cn.contains("reproduction") || cn.contains("adolescence") || cn.contains("tissue") || cn.contains("diversity") -> listOf(
                    "The basic structural and functional unit of life is:" to listOf("Cell", "Tissue", "Organ", "Atom"),
                    "Who discovered cells?" to listOf("Robert Hooke", "Louis Pasteur", "Galileo", "Newton"),
                    "Plant cells have but animal cells lack:" to listOf("Cell wall", "Cell membrane", "Nucleus", "Cytoplasm"),
                    "Prokaryotic cells lack a:" to listOf("Well-defined nucleus", "Cell membrane", "Cytoplasm", "Ribosomes"),
                    "Fertilization that occurs inside the body is called:" to listOf("Internal fertilization", "External fertilization", "Budding", "Binary fission"),
                    "Amoeba reproduces by:" to listOf("Binary fission", "Budding", "Fragmentation", "Spore formation"),
                    "Sex of a child is determined by chromosomes from:" to listOf("Father", "Mother", "Both equally", "Neither"),
                    "XX chromosomes determine:" to listOf("Female", "Male", "Both", "Neither"),
                    "The master gland of the endocrine system is:" to listOf("Pituitary gland", "Thyroid", "Adrenal", "Pancreas"),
                    "Metamorphosis is seen in:" to listOf("Frog", "Dog", "Cow", "Human")
                )
                cn.contains("force") || cn.contains("friction") || cn.contains("sound") || cn.contains("light") || cn.contains("pressure") -> listOf(
                    "Pressure is defined as:" to listOf("Force per unit area", "Force times area", "Mass times velocity", "Weight times height"),
                    "SI unit of pressure is:" to listOf("Pascal (Pa)", "Newton (N)", "Joule (J)", "Watt (W)"),
                    "Which type of friction is the largest?" to listOf("Static friction", "Sliding friction", "Rolling friction", "Fluid friction"),
                    "Sound cannot travel through:" to listOf("Vacuum", "Solids", "Liquids", "Gases"),
                    "Frequency of sound is measured in:" to listOf("Hertz (Hz)", "Decibel (dB)", "Newton (N)", "Meter (m)"),
                    "The human audible range is:" to listOf("20 Hz to 20,000 Hz", "0 to 50 Hz", "20,000 to 50,000 Hz", "100 to 500 Hz"),
                    "Angle of incidence equals angle of:" to listOf("Reflection", "Refraction", "Diffraction", "Dispersion"),
                    "Lateral inversion is seen in:" to listOf("Plane mirror image", "Concave lens", "Convex lens", "Magnifying glass"),
                    "Streamlined shapes are designed to reduce:" to listOf("Fluid friction (drag)", "Static friction", "Weight", "Pressure"),
                    "Atmospheric pressure is caused by:" to listOf("Weight of air column above us", "Earth's rotation", "Sunlight", "Wind")
                )
                cn.contains("matter") || cn.contains("atom") || cn.contains("chemical") || cn.contains("acid") || cn.contains("reaction") -> listOf(
                    "The smallest particle of an element is:" to listOf("Atom", "Molecule", "Ion", "Electron"),
                    "pH value of a neutral solution is:" to listOf("7", "0", "14", "1"),
                    "In a chemical reaction, the total mass of reactants equals:" to listOf("Total mass of products", "Zero", "Twice the products", "Half the products"),
                    "Electroplating uses:" to listOf("Electric current", "Magnetic force", "Gravitational force", "Nuclear energy"),
                    "An electrolyte is a liquid that:" to listOf("Conducts electricity", "Does not conduct", "Produces light", "Absorbs heat"),
                    "Chromium plating on car parts provides:" to listOf("Shiny, rust-proof surface", "Color", "Weight", "Magnetism"),
                    "Pure distilled water is:" to listOf("A poor conductor of electricity", "A good conductor", "An insulator only", "Both acid and base"),
                    "Chemical effects of electric current include:" to listOf("Gas bubbles and metal deposit", "Only heat", "Only light", "No change"),
                    "LED stands for:" to listOf("Light Emitting Diode", "Light Energy Device", "Low Electric Device", "Limited Emission Diode"),
                    "Tin plating on food containers is used because tin is:" to listOf("Non-toxic", "Magnetic", "Radioactive", "Very heavy")
                )
                cn.contains("star") || cn.contains("solar") || cn.contains("pollution") || cn.contains("natural") || cn.contains("resource") || cn.contains("earthquake") -> listOf(
                    "A light year is a unit of:" to listOf("Distance", "Time", "Speed", "Mass"),
                    "The Pole Star appears stationary because it is:" to listOf("Above Earth's axis of rotation", "Inside our galaxy", "Very close to Earth", "It doesn't move at all"),
                    "Asteroids are found between:" to listOf("Mars and Jupiter", "Earth and Mars", "Jupiter and Saturn", "Venus and Earth"),
                    "Lightning is caused by:" to listOf("Electric discharge", "Magnetic force", "Gravitational pull", "Wind"),
                    "The Richter scale measures:" to listOf("Earthquake magnitude", "Temperature", "Rainfall", "Wind speed"),
                    "An earthquake-proof building should have:" to listOf("Light and flexible structure", "Very heavy roof", "All glass walls", "No foundation"),
                    "Greenhouse effect leads to:" to listOf("Global warming", "Global cooling", "Ozone creation", "Acid rain only"),
                    "CFC damages the:" to listOf("Ozone layer", "Troposphere", "Lithosphere", "Hydrosphere"),
                    "Potable water means water that is:" to listOf("Safe for drinking", "Salty", "Industrial grade", "Distilled only"),
                    "Ganga Action Plan was launched in:" to listOf("1985", "2000", "1950", "2010")
                )
                cn.contains("heredity") || cn.contains("evolution") || cn.contains("improvement") || cn.contains("work") || cn.contains("energy") || cn.contains("gravitation") -> listOf(
                    "The SI unit of work is:" to listOf("Joule", "Newton", "Watt", "Pascal"),
                    "Work = Force × :" to listOf("Displacement", "Time", "Velocity", "Mass"),
                    "Kinetic energy of a body depends on:" to listOf("Mass and velocity", "Mass only", "Velocity only", "Height"),
                    "Potential energy = m × g × :" to listOf("h (height)", "v (velocity)", "t (time)", "a (acceleration)"),
                    "Power is defined as:" to listOf("Work done per unit time", "Force per unit time", "Energy per mass", "Velocity per time"),
                    "1 kWh equals:" to listOf("3.6 × 10⁶ Joules", "1000 Joules", "100 Joules", "360 Joules"),
                    "The gravitational constant G is:" to listOf("6.674 × 10⁻¹¹ Nm²/kg²", "9.8 m/s²", "3 × 10⁸ m/s", "1.6 × 10⁻¹⁹ C"),
                    "According to conservation of energy:" to listOf("Energy can neither be created nor destroyed", "Energy is always lost", "Energy increases over time", "Energy can be created"),
                    "Sound above 20,000 Hz is called:" to listOf("Ultrasonic", "Infrasonic", "Audible", "Subsonic"),
                    "Speed of sound in air at room temperature is approximately:" to listOf("340 m/s", "3 × 10⁸ m/s", "1500 m/s", "100 m/s")
                )
                else -> listOf(
                    "The correct scientific method starts with:" to listOf("Observation", "Conclusion", "Publication", "Ignoring evidence"),
                    "A hypothesis is:" to listOf("A testable prediction", "A proven fact", "A wild guess", "An opinion"),
                    "The SI system is used for:" to listOf("Standard measurement worldwide", "Only in India", "Only in labs", "Cooking only"),
                    "Which is a physical change?" to listOf("Melting of ice", "Burning of paper", "Rusting of iron", "Cooking food"),
                    "Which is a chemical change?" to listOf("Rusting of iron", "Breaking glass", "Melting ice", "Tearing paper"),
                    "The process of converting liquid to gas is:" to listOf("Evaporation", "Condensation", "Sublimation", "Freezing"),
                    "Which state of matter has definite shape and volume?" to listOf("Solid", "Liquid", "Gas", "Plasma"),
                    "Why is carbon dioxide called a greenhouse gas?" to listOf("It traps heat in the atmosphere", "It cools the Earth", "It creates oxygen", "It produces rain"),
                    "Review the core principles of '$chapterName' for Grade $grade." to listOf("Focus on definitions and key experiments", "Memorize without understanding", "Skip the chapter", "Read only the summary"),
                    "Which skill is essential for studying Science?" to listOf("Critical thinking and observation", "Only memorization", "Speed reading", "None of the above")
                )
            }.map { Question(it.first, it.second, 0) }
        } else {
            listOf(
                "Evaluate the theoretical context of '$chapterName' for Grade $grade $subject." to listOf("Apply the core principles with relevant examples.", "Ignore all foundational concepts.", "Reset the assumptions entirely.", "None of the above."),
                "Which concept from '$chapterName' is most fundamental to understanding $subject?" to listOf("The primary definition and its direct applications.", "An unrelated mathematical formula.", "A concept from a different subject.", "None — all are equally irrelevant."),
                "How does '$chapterName' contribute to overall $subject knowledge at Grade $grade?" to listOf("It builds foundational understanding for advanced topics.", "It has no connection to other chapters.", "It contradicts other chapters.", "It is purely theoretical."),
                "What is the best way to prepare for '$chapterName' in $subject?" to listOf("Practice problems and understand concepts deeply.", "Memorize without comprehension.", "Skip the chapter entirely.", "Only read the first paragraph."),
                "If a question from '$chapterName' appears in the exam, the best strategy is:" to listOf("Apply learned concepts step by step.", "Guess randomly.", "Leave it blank.", "Copy from a neighbor."),
                "The key takeaway from '$chapterName' is:" to listOf("Understanding core principles for real-world applications.", "Unnecessary information.", "Only formulas with no context.", "Nothing useful."),
                "Which study method is most effective for '$chapterName'?" to listOf("Active recall and spaced repetition.", "Reading once and forgetting.", "Only highlighting text.", "Watching unrelated videos."),
                "In the context of '$chapterName', which statement reflects critical thinking?" to listOf("Questioning assumptions and verifying with evidence.", "Accepting everything without proof.", "Ignoring contradicting data.", "Following only popular opinion."),
                "Why is '$chapterName' included in the Grade $grade $subject curriculum?" to listOf("It develops essential analytical and conceptual skills.", "It is a filler chapter.", "It has no educational purpose.", "It was added by mistake."),
                "How can the concepts in '$chapterName' be applied in daily life?" to listOf("Through practical observation and problem-solving.", "They cannot be applied at all.", "Only in a laboratory.", "Only during exams.")
            ).map { Question(it.first, it.second, 0) }
        }

        // Combine and limit to 10
        val combined = (formulaQuestions + templates).take(10)

        // Shuffle options and fix correct index
        return combined.map { template ->
            val correctSpokenStr = template.options[template.correctAnswerIndex]
            val shuffledOptions = template.options.shuffled(random)
            val newCorrectIndex = shuffledOptions.indexOf(correctSpokenStr)
            Question(template.text, shuffledOptions, newCorrectIndex, "Review chapter concepts to understand why $correctSpokenStr is the correct answer.")
        }
    }
}
