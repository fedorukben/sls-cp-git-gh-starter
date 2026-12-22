# Step 1: Your first repository

**Time:** about 12 minutes

Git keeps a history of your project: every saved version, who made it, and why. You can look back at any version, undo mistakes, and (later) share the work with a team. Everything in this step happens on your own computer. GitHub comes in Step 4.

---

## 1a. Check Git, and tell it who you are

```
git --version
```

Any version number is fine. If you get "command not found", install Git from [git-scm.com](https://git-scm.com/downloads) (on a Mac, `xcode-select --install` also works), then open a **new** terminal.

Git stamps every commit with a name and email. Set them once for your whole computer:

```
git config --global user.name "Your Name"
git config --global user.email "you@example.com"
```

Use the email you'll sign up to GitHub with, so GitHub can link your commits to your account.

Two more one-time settings that prevent confusing messages later:

```
# New repos start on a branch called "main" (older Git calls it "master").
git config --global init.defaultBranch main

# When you pull and both sides have new work, merge them (Step 5 explains).
git config --global pull.rebase false
```

## 1b. Turn a folder into a repo

In a terminal, go into the `practice-repo` folder from the workshop download, then:

```
git init
git status
```

`git init` creates a hidden `.git` folder: that's where the whole history will live. `git status` shows the files as **untracked**: Git can see them, but isn't saving their history yet.

`git status` is the most useful command in Git. Whenever you're not sure what's going on, run it.

## 1c. Your first commit

Saving a version in Git takes two moves:

```
# 1. STAGE: choose which changes go into the next save.
git add src/TeamRoster.java README.md LICENSE
git status

# 2. COMMIT: save the staged changes as a new version, with a message.
git commit -m "Starting code for the team roster"
```

Think of it as three places your work can be:

```
working folder  --git add-->  staging area  --git commit-->  history
(files you edit)              (the next save)                (saved versions)
```

Why two steps? Staging lets you save *some* of your changes and not others: for example, commit a finished bug fix while leaving a half-done feature out.

## 1d. Keep junk out with `.gitignore`

Compile and run the program:

```
javac -d out src/TeamRoster.java
java -cp out TeamRoster
git status
```

Now `out/` shows up as untracked. Those `.class` files get rebuilt every time you compile, so they don't belong in the history. On a team, committing them causes constant pointless conflicts.

Create a file called `.gitignore` (starting with a dot) in `practice-repo`, containing:

```
# Compiled files: rebuilt from the source every time.
out/
*.class

# Editor and operating-system clutter
.idea/
.vscode/
*.iml
.DS_Store
Thumbs.db
```

Run `git status` again: `out/` has disappeared, and `.gitignore` itself is listed. The ignore file **should** be committed, so the whole team shares it:

```
git add .gitignore
git commit -m "Ignore compiled files"
```

## 1e. Change, look, commit

Open `src/TeamRoster.java` and add a player in `main`, just before `roster.printRoster();`:

```java
        roster.addPlayer("Aisha");
```

Before committing, always look at what you changed:

```
git diff
```

Lines starting with `+` were added, `-` were removed. Then:

```
git add src/TeamRoster.java
git commit -m "Add Aisha to the roster"
```

**Good commit messages** say what the change does, in a few words: "Add Aisha to the roster", not "update" or "stuff".

---

**Checkpoint:**

```
git log --oneline
```

You should see three commits, newest at the top. Each line starts with a short ID (like `a1b2c3d`) that names that exact version.
