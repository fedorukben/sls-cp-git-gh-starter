# Bonus step: Automatic checks on every pull request

**Time:** about 10 minutes, if there's time in the session, or try it on your own afterwards.

In Step 7, a human had to spot that the code was wrong. GitHub can also check every PR **automatically**: each time someone pushes, GitHub starts a fresh computer, compiles the code and runs it, and shows a green tick or a red cross on the PR. This is called **continuous integration** (CI), and GitHub's version is called **GitHub Actions**.

If your project has unit tests, the same check can run them too, so a PR that breaks a test gets a red cross before anyone merges it.

---

## 8a. Alex adds the check

In **Alex's** terminal, on an up-to-date `main`:

```
git switch main
git pull
git switch -c alex/compile-check
```

Copy `compile-check.yml` from the workshop's `bonus/` folder into Alex's repo at exactly this path (make the folders):

```
alex/.github/workflows/compile-check.yml
```

Open it and read the comments: it says *when* to run (every push and every PR) and *what* to run (set up Java, compile, run the program).

```
git add .github/workflows/compile-check.yml
git commit -m "Compile and run on every push and pull request"
git push -u origin alex/compile-check
```

Open the PR. Within a minute, a check called **compile-check** appears near the bottom with a yellow dot (running), then a **green tick**. Click **Details** to watch the steps it ran. Merge the PR and delete the branch.

## 8b. Sam breaks the build

```
# In Sam's terminal:
git switch main
git pull
git switch -c sam/oops
```

In `sam/src/TeamRoster.java`, delete the semicolon at the end of `players.add(name);`. Commit and push **without compiling** (the mistake real people make at 2 am):

```
git add src/TeamRoster.java
git commit -m "Tidy up addPlayer"
git push -u origin sam/oops
```

Open the PR. This time the check gets a **red cross**, and **Details** shows the exact compiler error. Nobody had to read the code to know this PR isn't safe to merge.

Put the semicolon back, commit and push. The check runs again and goes green. Merge it.

## 8c. Make the check required (on a real team project)

In the repo's **Settings → Branches** (or **Rules → Rulesets**), add a rule for `main` that requires the **compile-check** status to pass before merging. Then GitHub greys out the merge button on any red PR, so a broken build can't reach `main` even by accident.
