# Step 2: Undo and history

**Time:** about 12 minutes

The real reason to use Git: mistakes stop being scary. This step covers the four undos you'll actually use, depending on **how far** the mistake got.

| The mistake is... | Undo it with |
|---|---|
| in a file, not staged yet | `git restore <file>` |
| staged, not committed | `git restore --staged <file>` |
| in the last commit, not pushed yet | `git commit --amend` |
| in a commit (pushed or not) | `git revert <commit>` |

Stay in `practice-repo` for this whole step.

---

## 2a. Throw away changes you haven't staged

Break the heading line in `printRoster`. Change `"Team Roster"` to `"Team Rooster"` and save.

```
git status    # modified: src/TeamRoster.java
git diff      # shows the typo
```

Throw the change away:

```
git restore src/TeamRoster.java
```

The file is back to the last committed version. **Careful:** this really does delete your uncommitted changes. There's no undo for the undo.

## 2b. Unstage something

Make the same typo again, and this time stage it:

```
git add src/TeamRoster.java
git status    # "Changes to be committed"
```

Changed your mind before committing? Take it back out of the staging area:

```
git restore --staged src/TeamRoster.java
git status    # back to "Changes not staged". Your edit is still in the file.
```

`--staged` only unstages: the typo is still in the file. Get rid of it with `git restore src/TeamRoster.java`, like in 2a.

## 2c. Fix the last commit with `--amend`

Add another player before `roster.printRoster();`:

```java
        roster.addPlayer("Diego");
```

Commit it with a typo in the message:

```
git add src/TeamRoster.java
git commit -m "Add Deigo"
git log --oneline     # there's the typo
```

Fix the message:

```
git commit --amend -m "Add Diego to the roster"
git log --oneline     # the typo is gone
```

`--amend` replaces the last commit with a new one. (If you'd forgotten to stage a file, you could `git add` it first and amend to slip it in.)

**The rule:** only amend commits you **haven't pushed** yet. Once teammates have a commit, replacing it rewrites history they're building on.

## 2d. Undo a commit with `revert`

The team decides Diego shouldn't be on the roster after all. Undo that whole commit:

```
git revert HEAD --no-edit
git log --oneline
```

`HEAD` means "the commit I'm on now". `revert` doesn't delete anything from history. It adds a **new** commit that does the exact opposite of the old one. Open the file: the Diego line is gone.

Because it only adds, `revert` is the safe way to undo a commit that's already been pushed and shared.

(You may read about `git reset --hard` online. It does delete commits, and on shared work it causes real trouble. Leave it alone until you know exactly why you need it.)

## 2e. Look back through history

```
# The list of versions
git log --oneline

# Everything about one commit: who, when, and the exact changes.
# Paste an ID from your own log in place of a1b2c3d.
git show a1b2c3d

# What changed between two commits ago and now?
git diff HEAD~2 HEAD
```

`HEAD~1` means "one commit before HEAD", `HEAD~2` two before, and so on.

---

**Checkpoint:**

```
git log --oneline
```

Five commits: the starting code, the `.gitignore`, Aisha, Diego, and `Revert "Add Diego to the roster"`. The program prints Priya, Marcus, Jun and Aisha.
