# Step 7: Code review on a pull request

**Time:** about 10 minutes

A pull request isn't only a merge button. It's also where a teammate reads your code **before** it reaches `main`. On a team project, that's the cheapest place to catch a bug: nobody depends on the code yet.

Here, Sam submits a PR with a classic Java bug, and Alex catches it in review.

---

## 7a. Sam writes a new feature, with a bug in it

In **Sam's** terminal, on an up-to-date `main` from the end of Step 6:

```
git switch -c sam/has-player
```

In `sam/src/TeamRoster.java`, add this method directly **below** `printRoster`:

```java
    // Is this name on the roster?
    public boolean hasPlayer(String name) {
        for (String player : players) {
            if (player == name) {
                return true;
            }
        }
        return false;
    }
```

And at the very end of `main`:

```java
        // In a real app this name would come from the keyboard or a file.
        // new String(...) makes a brand-new String object, just like input does.
        String typed = new String("Priya");
        System.out.println("Is Priya on the team? " + roster.hasPlayer(typed));
```

Run it:

```
javac -d out src/TeamRoster.java
java -cp out TeamRoster
```

It prints `Is Priya on the team? false`, even though Priya is clearly on the roster. Sam doesn't notice (it compiled!) and pushes anyway:

```
git add src/TeamRoster.java
git commit -m "Add hasPlayer"
git push -u origin sam/has-player
```

Open the PR on GitHub, but **don't merge it yet**.

## 7b. Alex reviews it

Now be Alex. On the PR, open **Files changed** and read the new code as if a teammate wrote it.

Spot the bug? `player == name` asks **"are these the same object?"**, not **"do these have the same letters?"** Two separate String objects holding `"Priya"` aren't the same object, so `==` says no.

To leave a review comment:

1. Hover over the `if (player == name)` line and click the blue **+**.
2. Write something useful. Name the problem and the fix:
   > `==` compares object identity for Strings, so this will miss names that came from input. Should be `player.equals(name)`.
3. Click **Add single comment**.

A good review comment says *what's wrong*, *why*, and *what to do*. "This is wrong" on its own isn't a review.

On a real team, Alex would also click **Review changes → Request changes**. GitHub won't let you request changes on your own PR, and today both teammates are on one account, so the comment is enough.

## 7c. Sam fixes it on the same branch

Back in **Sam's** terminal, still on `sam/has-player`, change the line to:

```java
            if (player.equals(name)) {
```

```
javac -d out src/TeamRoster.java
java -cp out TeamRoster        # now prints: Is Priya on the team? true

git add src/TeamRoster.java
git commit -m "Compare names with equals, not =="
git push
```

Refresh the PR. The fix appears in the **same** PR, because a PR follows its branch. Reply to Alex's comment ("Fixed in the latest commit"), click **Resolve conversation**, then merge and delete the branch.

---

## Cheat sheet: the commands from today

| To... | Run |
|---|---|
| see what's going on (always try this first) | `git status` |
| stage, then save a version | `git add <file>` then `git commit -m "message"` |
| see what you changed | `git diff` (unstaged) or `git diff --staged` |
| see the history | `git log --oneline --graph --all` |
| throw away unstaged changes to a file | `git restore <file>` |
| unstage a file | `git restore --staged <file>` |
| fix the last commit (not pushed yet) | `git commit --amend` |
| undo a commit safely | `git revert <commit>` |
| make and switch to a branch | `git switch -c <name>` |
| merge a branch into the one you're on | `git merge <name>` |
| put unfinished work aside, then get it back | `git stash` then `git stash pop` |
| download teammates' work | `git pull` |
| upload your branch | `git push` (first time: `git push -u origin <branch>`) |
| escape a merge that's gone wrong | `git merge --abort` |

## Team habits

| Habit | Why |
|---|---|
| Pull `main` before starting anything | Starting from an old `main` is the #1 cause of conflicts. |
| One branch per feature, named `who/what` | Small, clearly named branches are easy to review and merge. |
| Small PRs, merged often | A day-old branch conflicts a little. A week-old branch conflicts a lot. |
| Compile and run before every commit | `main` should always work for everyone. |
| Talk before editing the same file | Ten seconds of "I'm in `TeamRoster.java`" saves twenty minutes of conflict. |
| Never commit `out/`, `.class` files or IDE folders | Keep `.gitignore` up to date. Generated files conflict constantly. |
