# Step 6: The merge conflict

**Time:** about 20 minutes. This is the main event.

A merge conflict happens when two branches change **the same lines** and Git can't tell which version you want. It is not an error, and nothing is broken or lost. Git is just stopping to ask you a question.

You're going to cause one on purpose, so that the first one you meet isn't the night before a deadline.

---

## 6a. Both teammates start a branch from the same `main`

Both of you pulled at the end of Step 5, so both start from the same point.

```
# In Alex's terminal:
git switch -c alex/fancy-heading

# In Sam's terminal:
git switch -c sam/player-count
```

## 6b. Both edit the SAME line

Both teammates change the heading line in `printRoster`:

```java
        System.out.println("Team Roster");
```

**Alex** changes it in `alex/src/TeamRoster.java` to:

```java
        System.out.println("=== Team Roster ===");
```

**Sam** changes it in `sam/src/TeamRoster.java` to:

```java
        System.out.println("Team Roster (" + players.size() + " players)");
```

Each of them compiles, runs and commits. In **Alex's** terminal:

```
javac -d out src/TeamRoster.java
java -cp out TeamRoster
git add src/TeamRoster.java
git commit -m "Fancier roster heading"
```

In **Sam's** terminal:

```
javac -d out src/TeamRoster.java
java -cp out TeamRoster
git add src/TeamRoster.java
git commit -m "Show player count in heading"
```

## 6c. Alex gets there first

In **Alex's** terminal:

```
git push -u origin alex/fancy-heading
```

On GitHub: open the PR, then **Merge pull request** → **Confirm merge** → **Delete branch**. No problems, because `main` hadn't changed since Alex started.

## 6d. Sam gets there second

In **Sam's** terminal:

```
git push -u origin sam/player-count
```

Open the PR on GitHub. This time it says:

> **This branch has conflicts that must be resolved**

`main` moved on while Sam was working, and both branches changed the same line. Someone has to decide what the heading should be, and that someone is Sam.

GitHub has a **Resolve conflicts** button for small cases like this. We'll do it on the laptop instead, because that works for every conflict and lets you **compile before you push**.

## 6e. Sam brings the new `main` into the branch

Still on `sam/player-count`:

```
# Fetch main from GitHub and merge it INTO this branch.
git pull origin main
```

Git reports:

```
CONFLICT (content): Merge conflict in src/TeamRoster.java
Automatic merge failed; fix conflicts and then commit the result.
```

Don't panic. Run `git status`: the file is listed under **"Unmerged paths"**. That's the to-do list.

## 6f. Read the conflict markers

Open `sam/src/TeamRoster.java`. Where the heading was, you'll find:

```java
<<<<<<< HEAD
        System.out.println("Team Roster (" + players.size() + " players)");
=======
        System.out.println("=== Team Roster ===");
>>>>>>> 2424ca86f33d1c8c784e15cee46497b333fb716b
```

(Your long code after `>>>>>>>` will be different. It's the ID of the commit being merged in.)

Read it as:

- `<<<<<<< HEAD` to `=======`: **your** version (Sam's branch, where you are now).
- `=======` to `>>>>>>>`: **their** version (what's on `main` now, which is Alex's).

The file won't compile in this state. The markers aren't Java.

## 6g. Decide, and clean up

You can keep yours, keep theirs, or combine them. Good teams usually combine. Replace **all five lines** (both versions and all three marker lines) with:

```java
        System.out.println("=== Team Roster (" + players.size() + " players) ===");
```

Then make sure nothing is left behind:

```
# Should print nothing. If it prints a line, there's a marker you missed.
git grep -n -e "<<<<<<<" -e ">>>>>>>"
```

## 6h. Prove it, then finish the merge

```
# Compile and run BEFORE you commit. A conflict "resolved" into code
# that doesn't compile is worse than the conflict.
javac -d out src/TeamRoster.java
java -cp out TeamRoster

# Mark the file as resolved, then finish the merge with a commit.
git add src/TeamRoster.java
git commit -m "Merge main into sam/player-count, combine headings"

git push
```

Refresh Sam's PR on GitHub. The conflict warning is gone. **Merge pull request** → **Confirm merge** → **Delete branch**.

## 6i. If it goes badly wrong

Lost in the middle of a conflict? This puts the branch back exactly as it was before `git pull origin main`, so you can start the merge again:

```
git merge --abort
```

---

**Checkpoint:** catch both teammates up and look at the history:

```
# In both terminals:
git switch main
git pull
git log --oneline --graph
```

The graph shows the two branches splitting apart and joining back together, with Sam's merge commit where they met.
