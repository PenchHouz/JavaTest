## Task 1: Mark Calculator (Black-Box Testing)

>>>
### Important
The files `MarkCalculator0` through `MarkCalculator13` contain fourteen different implementations of the function `calculateMark`. Thirteen of these implementations contain an error; only one is correct.

You must write some test cases such that only one calculator passes all test cases, and each other calculator fails. But please don't look at any of the `MarkCalculator`s unless you are really stuck! The purpose of this task is to build black-box test cases based off the program requirements, not the implementations themselves. In fact, the code is written in a way that is deliberately complicated, to make it less feasible to just read the code.
>>>

## Mark calculation definition

The interface `MarkCalculator` uses the method `calculateMark` to return a student's overall grade given six inputs:

1. an integer lab mark between 0 and 10
2. an integer Assignment 1 mark between 0 and 10
3. an integer Assignment 2 mark between 0 and 10
4. an integer final exam mark between 0 and 100
5. a boolean representing whether the student attended the final exam
6. a boolean representing whether all assessment items are redeemable against the final exam

All input ranges mentioned above are inclusive. If any of these inputs are not within the expected range, a `ComponentOutOfRangeException` should be thrown.

Otherwise, if a student does not attend the final exam, they receive the grade `NCN` and their final mark is `null`.

If all assessment items are redeemable on the final exam, the returned mark and grade will be the greater of the calculated overall grade, or the grade resulting from just the final exam.

The calculated overall grade is calculated by
1. the lab mark (marked out of 10), worth 10% of the final grade
2. the assignments (marked out of 10), each worth 15% of the final grade
3. the final exam (marked out of 100), worth 60% of the final grade

These marks are combined absolutely, and then rounded to produce an integer out of 100. Then, a grade is determined using the following ranges:

| numeric grade | letter grade |
|----------|----|
|  0 ~ 44  | N  |
| 45 ~ 49  | PX |
| 50 ~ 59  | P  |
| 60 ~ 69  | C  |
| 70 ~ 79  | D  |
| 80 ~ 100 | HD |

**The 'correct' implementation is the one that follows this specification.**




## Task Rules

You are permitted to look at `ComponentOutOfRangeException.java`, `Grade.java`, `MarkGrade.java`, `MarkCalculatorTest.java`, and `MarkCalculator.java` (but try to avoid looking at `MarkCalculator<n>.java` for as long as possible).

Write your test cases inside `MarkCalculatorTest.java` using the JUnit4 library. You do not need to create an instance of the class under testing for each test; this is already done.  You may modify only the test cases inside `MarkCalculatorTest.java`. Do not modify the other files, or the array of calculators inside `MarkCalculatorTest.java`.

Once again, please try to write the test cases without looking at the implementations.

Once you've finished task 1, push your work to the GitLab fork to check your work passes all the hidden test cases for the task in the CI.

![where to find marking tests](manual/img/navigatingToPipelineTestsLab1Example.png "where to find marking tests")

>>>
### Hint
This task requires you to find bugs without looking at the implementation. Consider writing test cases for some important situations:
- **edge cases** that are on discontinuities between multiple types of behaviour. For example, the grades associated with the marks 69 and 70 are different, so it's reasonable to write test cases for both of these marks. This helps catch off-by-one errors: for example, the condition in an if statement might use `x > 70` instead of `x >= 70`.
- **extreme cases** that are at the bounds of what inputs are acceptable. What happens if the calculated mark is negative? What if it's zero? What if it's 100? What if it's more than 100? This helps catch missing exceptions and other off-by-one errors.
- **rounding of floats** that might act differently based on the implementation. According to the specification above, what should happen if the student has a calculated grade of 82.71? This helps catch minor bugs where the program doesn't quite adhere to the specification.
- **exceptions** might not be thrown consistently, or at all. You should test invalid situations for inputs both alone (so only one parameter is invalid) and in combination.
- **multiple function calls** in succession. It's possible that changes to state in an instance of a class cause only the first call to a function to return the correct value.

Are there any other important types of test cases you should consider writing? Remember, you can always check the lectures slides.
>>>
