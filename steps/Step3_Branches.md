# Step 3: Branches

**Time:** about 10 minutes

A **branch** is a separate line of work. You can try something out on a branch without touching `main`, and only bring it in once it works. On a team, everyone works on their own branch, so nobody breaks anybody else's code.

Still in `practice-repo`, on your own for one more step.

---

## 3a. Make a branch and work on it

```
# Which branches exist? The * marks the one you're on.
git branch

# Make a new branch called "captain" AND switch to it.
git switch -c captain
```

In `src/TeamRoster.java`, add this method directly **below** `printRoster`:

```java
    // The first player added is the team captain.
    public String captain() {
        return players.get(0);
    }
```

And at the end of `main`, after `roster.printRoster();`:

```java
        System.out.println("Captain: " + roster.captain());
```

Compile, run (it should finish with `Captain: Priya`), then commit:

```
javac -d out src/TeamRoster.java
java -cp out TeamRoster
git add src/TeamRoster.java
git commit -m "Add team captain"
```

## 3b. Branches are parallel versions

Switch back to `main`:

```
git switch main
```

Now look at `TeamRoster.java` in your editor. The `captain` method is **gone**. Nothing was deleted: Git swapped the files to match `main`, which doesn't have that commit. Switch back and it returns:

```
git switch captain
git switch main
```

(If your editor complains the file changed on disk, let it reload.)

## 3c. Merge the branch in

The feature works, so bring it into `main`:

```
# Be on the branch you want to merge INTO, then name the one to merge FROM.
git switch main
git merge captain
```

Git says **Fast-forward**: `main` hadn't changed since the branch started, so Git just moved `main` forward to include the new commit. (When both sides have new work, Git makes a merge commit instead. That's Step 5.)

The branch has done its job, so delete it:

```
git branch -d captain
```

## 3d. Put work aside with `stash`

Start a change on `main`: add `roster.addPlayer("Lena");` before `roster.printRoster();`, and save **without** committing.

Now someone asks you to check how the program runs *without* your half-finished change. Rather than committing unfinished work, tuck it away:

```
git stash
git status    # clean: the change is put aside
```

Look at the file: the Lena line is gone, and `main` is exactly as last committed.

Bring it back:

```
git stash pop
git status    # your Lena change is back
```

We don't actually want Lena, so throw the change away:

```
git restore src/TeamRoster.java
```

---

**Checkpoint:**

```
git log --oneline --graph
git branch
```

Six commits in a straight line (the captain one on top), and only the `main` branch left.
