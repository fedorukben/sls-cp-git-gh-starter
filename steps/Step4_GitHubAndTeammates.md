# Step 4: GitHub, and a team of two

**Time:** about 12 minutes

So far your history only exists on your computer. **GitHub** keeps a copy online: a backup, and the shared copy a whole team pushes to and pulls from. Git is the tool; GitHub is a website that hosts Git repos.

Team Git only gets interesting when two people push to the same repo. Since this workshop is online, you'll play **both** teammates, **Alex** and **Sam**. Each gets their own folder, exactly like two laptops on a real team.

```
team-roster   (on GitHub, the shared repo)
   ├── alex/  (Alex's laptop)
   └── sam/   (Sam's laptop)
```

---

## 4a. Sign in to GitHub from the terminal

You'll need a free account at [github.com](https://github.com). GitHub doesn't accept your account password from the terminal, so you sign in once through the browser instead. The simplest way is the GitHub CLI:

1. Install it from [cli.github.com](https://cli.github.com) (or `brew install gh` on a Mac, `winget install GitHub.cli` on Windows).
2. Run:
   ```
   gh auth login
   ```
   Choose **GitHub.com**, **HTTPS**, say **Yes** to authenticating Git, and **Login with a web browser**. Copy the code it shows into the browser page.

On Windows, Git for Windows also includes Git Credential Manager, which opens a browser sign-in by itself the first time you push. Either way works.

## 4b. Create an empty repo on GitHub

1. On GitHub, click **New repository**.
2. Name it `team-roster`.
3. Leave **"Add a README"** (and the `.gitignore` and license options) **unticked**. Your repo already has a history, and anything GitHub adds would clash with it.
4. Click **Create repository** and copy the HTTPS address it shows, e.g. `https://github.com/YOUR-USERNAME/team-roster.git`.

## 4c. Push your history

In `practice-repo`:

```
# Tell Git where the online copy lives. "origin" is the usual name for it.
# Paste YOUR address in place of this one.
git remote add origin https://github.com/YOUR-USERNAME/team-roster.git

# Send main to GitHub. -u links your main to GitHub's main, so next
# time plain "git push" and "git pull" are enough.
git push -u origin main
```

Refresh the GitHub page. Your files are there, and clicking the commit count shows **every commit from Steps 1 to 3**, typo-free message included. The whole history went up, not just the latest files.

## 4d. Give each teammate a laptop

Go up one folder (`cd ..`) so you're *beside* `practice-repo`, not inside it, then clone the repo twice:

```
# Two clones of the same repo = two teammates.
git clone https://github.com/YOUR-USERNAME/team-roster.git alex
git clone https://github.com/YOUR-USERNAME/team-roster.git sam
```

You're finished with `practice-repo` now. From here on, everything happens in Alex's and Sam's folders.

Open **two terminal windows** side by side, one for each teammate. It makes it much easier to keep track of who's who.

## 4e. Give each teammate a name

```
# In Alex's terminal:
cd alex
git config user.name "Alex"

# In Sam's terminal:
cd sam
git config user.name "Sam"
```

There's no `--global` this time on purpose: the name only applies inside that one folder, so the history will show which "teammate" did what.

---

**Checkpoint:** in each terminal, run

```
git log --oneline
```

Both show the same six commits. Two laptops, one shared history.
