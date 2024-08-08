## Task 2: Coverage (White-Box Testing)

>>>

The next three mini-tasks require you to achieve different levels of testing coverage within the code coverage hierarchy. We are specifically looking at statement-complete, branch-complete, and path-complete coverage.
>>>

## Task 2.1: Statement Complete

In `StatementCompleteTest.java`, write the **minimum** number of test cases to hit each of the statements within the `sumAndMultiply` method found in `StatementComplete.java`.
To help you, we have included a comment on each statement you need to execute.

![sumAndMultiplyDiagram.png](img/sumAndMultiplyDiagram.png)

You might find it useful to think about these tasks visually. In this control flow diagram, your test cases need to collectively hit every rectangle (Statement block).



## Task 2.2: Branch Complete

In `BranchCompleteTest.java`, write the minimum number of test cases to go through the branches within the `attemptToMakeFriend` method found in `BranchComplete.java` at least once each.

Side note: In the above control flow diagram, there were four branches: two from each of the two condition blocks. Perhaps drawing a diagram for this method would make it easy to see how many branches must be tested.




## Task 2.3: Multiple Condition Path Complete

In `PathCompleteTest.java`, write the minimum number of test cases to go through each of the paths within the `findSomething` method found in `PathComplete.java`.

Start by identifying how many paths you are. Then, we recommend that you either visualise the code using a CFG or use a decision table to help you keep track of every condition you need to flip, achieving path-complete coverage. Take your time -- this part of the task is harder than the other two.


## Rules 
- Any call to the method you are testing counts towards the number of times a statement, branch or path is tested.
- All of your test cases must pass.
- You are not allowed to alter the signatures of the given methods, nor the package structures of the given classes.
- You are only allowed to edit the designated code segment indicated in the comments, inside: 
```
// Implement your test cases
// START YOUR CODE
<YOUR CODE SHOULD GO HERE>
//END YOUR CODE
```

## Testing your code

How can you check if your code is correct for task 2? 
- Ask the CI: click on the "View details" button in the tests in the pipeline
- Ask the people next to you, or your tutors.
- Put a post on the forum!
- Draw a control flow graph (like we provided above for task 2.1) and annotate it with all the test cases you have written.
