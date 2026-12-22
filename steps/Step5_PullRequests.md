# Step 5: Pull requests

**Time:** about 10 minutes

**The team rule:** nobody commits straight to `main`. You make a branch, push it to GitHub, and ask the team to merge it with a **pull request** (PR). That way `main` always works, and someone else looks at your code before it lands.

Here, Alex goes through the whole cycle once while nothing goes wrong. Step 6 is when things go wrong.

---

## 5a. Alex makes a branch

In **Alex's** terminal:

```
# Naming branches "who/what" keeps a team's branch list readable.
git switch -c alex/remove-player
```

## 5b. Alex writes the feature

Open `alex/src/TeamRoster.java`. Add this method directly **below** `addPlayer`:

```java
    // Remove a player from the roster (does nothing if they're not on it).
    public void removePlayer(String name) {
        players.remove(name);
    }
```

Then at the very end of `main`, add:

```java
        roster.removePlayer("Marcus");
        roster.printRoster();
```

Check it still works before committing:

```
javac -d out src/TeamRoster.java
java -cp out TeamRoster
```

The roster prints twice, the second time without Marcus.

## 5c. Alex commits and pushes the branch

```
git status
git diff
git add src/TeamRoster.java
git commit -m "Add removePlayer"

# Send the BRANCH to GitHub. -u links it, so next time "git push" is enough.
git push -u origin alex/remove-player
```

## 5d. Open and merge the pull request

1. Go to the repo on GitHub. A yellow banner offers **Compare & pull request**. Click it.
2. Check the arrow: **base: `main`** ← **compare: `alex/remove-player`**.
3. Write a short description of what the PR does, then click **Create pull request**.
4. Open the **Files changed** tab. This is what a teammate reviews: green lines added, red lines removed.
5. Back on **Conversation**, click **Merge pull request**, then **Confirm merge**.
6. Click **Delete branch**. It's merged, so the branch has done its job.

## 5e. Everyone catches up with `pull`

Sam's laptop doesn't know any of this happened. In **Sam's** terminal:

```
git switch main
git pull
```

`git pull` downloads new commits from GitHub and merges them into your branch. Open `sam/src/TeamRoster.java`: `removePlayer` is there now.

The merge happened on GitHub, not on Alex's laptop, so Alex needs to pull too:

```
# In Alex's terminal:
git switch main
git pull
```

**The habit:** pull `main` before you start any new piece of work. Most team Git pain comes from starting from an out-of-date `main`.

---

**Checkpoint:** in either terminal, run

```
git log --oneline --graph
```

Alex's commit and a "Merge pull request" commit sit on top of the history from Steps 1 to 3. That's one complete branch → PR → merge cycle.
