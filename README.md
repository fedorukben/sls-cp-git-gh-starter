# Git and GitHub

A complete live workshop on Git and GitHub from Ontario Tech's **Student Learning Support** (Coding and Programming), made for **CSCI 2020U** (Software Systems Development and Integration), from a first commit to a team workflow. You follow along in your own terminal, and you don't need any Git experience. By the end, you'll have:

- made commits, used `.gitignore`, and read the history
- undone mistakes at every stage (unstaged, staged, committed)
- branched, merged and stashed
- pushed to GitHub and, playing two teammates, used pull requests
- caused and resolved a real merge conflict
- caught a bug in code review

## Getting the files

Download this repo with the green **Code** button → **Download ZIP**, and unzip it. **Don't clone it:** in Step 1 you'll turn the `practice-repo` folder into a Git repo of your own, and that's easiest in a plain downloaded folder.

Then open the guides in `steps/` in order, starting with `Step1_FirstRepo.md`. Each one ends with a checkpoint so you can tell you're on track.

## How it works

Steps 1 to 3 are solo, in one local repo. From Step 4 on, team Git needs two people pushing to one repo, so you'll play **both** teammates: you clone your GitHub repo into two folders, `alex/` and `sam/`, and switch between them. It behaves exactly like two laptops on a real team, and nobody has to wait for a partner.

From Step 4 on, keep two terminal windows side by side, one per teammate. It makes it much easier to keep track of who's who.

## Before the session

Do these before the session. Install and sign-in problems take a while to sort out on the day.

1. **Install Git** ([git-scm.com](https://git-scm.com/downloads); on a Mac, `xcode-select --install` also works) and check `git --version`.
2. **Install a JDK, version 17 or newer** (for example [Eclipse Temurin](https://adoptium.net/)), and check `javac -version`. The practice program is plain Java, compiled with `javac`; there's no build tool.
3. **Make a free GitHub account** at [github.com](https://github.com).
4. **Install the GitHub CLI** ([cli.github.com](https://cli.github.com)) and run `gh auth login` (GitHub.com → HTTPS → Yes → Login with a web browser). Step 4a walks through this, but doing it beforehand is much smoother.

## Files

| File | What it covers |
|---|---|
| `steps/Step1_FirstRepo.md` | Configure Git, `init`, staging and committing, `.gitignore`, `diff`, `log`. |
| `steps/Step2_UndoAndHistory.md` | `restore`, `restore --staged`, `commit --amend`, `revert`, `show`, and which undo to use when. |
| `steps/Step3_Branches.md` | Make, switch and merge branches (fast-forward), delete them, and `stash`. |
| `steps/Step4_GitHubAndTeammates.md` | Sign in, create a GitHub repo, `remote` and `push`, then clone twice as Alex and Sam. |
| `steps/Step5_PullRequests.md` | One clean branch → PR → merge cycle, then everyone pulls. |
| `steps/Step6_MergeConflicts.md` | Both teammates edit the same line. Sam resolves the conflict locally, compiles, and merges. |
| `steps/Step7_CodeReview.md` | Sam's PR has a `==` String bug; Alex catches it in review; Sam fixes it on the same PR. Ends with a cheat sheet of every command from the session and a table of team habits. |
| `steps/Step8_Bonus_AutomaticChecks.md` | Optional: a GitHub Actions check that compiles and runs every PR, a deliberately broken build, and making the check required. |
| `bonus/compile-check.yml` | The workflow file for the bonus step. |
| `practice-repo/` | The starting code: `src/TeamRoster.java` and a `README.md`. You'll create the `.gitignore` yourself in Step 1. |

## Common errors

**"command not found: git"** or **"javac: command not found"**
It isn't installed, or was installed after the terminal was opened. Install it and open a new terminal.

**"Author identity unknown. Please tell me who you are"**
You skipped the `git config --global user.name` / `user.email` lines in Step 1a.

**"fatal: not a git repository"**
The terminal is in the wrong folder. Run `pwd`. You should be inside `practice-repo/` (Steps 1–4c) or `alex/` / `sam/` (from Step 4e).

**`out/` still shows in `git status` after making `.gitignore`**
The file is misnamed: Windows Notepad often saves it as `.gitignore.txt`, and macOS TextEdit may add `.txt` or save rich text. Create it from your IDE instead, or with `touch .gitignore` / `ni .gitignore` and then edit it.

**Vim opens (a screen full of `~` lines) during a commit, revert or merge**
Git wants a message. Type `:wq` and press Enter to accept the default. To avoid it in future: `git config --global core.editor "code --wait"` (VS Code) or your editor of choice.

**"error: Your local changes would be overwritten by checkout"** when switching branches
You have uncommitted changes. Commit them, `git stash` them, or `git restore` them, then switch.

**"Updates were rejected because the remote contains work that you do not have locally"** (Step 4c)
You ticked "Add a README" (or a `.gitignore` or license) when creating the GitHub repo. Easiest fix: delete the GitHub repo and create it again with nothing ticked.

**Authentication fails, or Git asks for a password on push**
GitHub doesn't accept account passwords from the terminal. Run `gh auth login` and choose "Yes" when asked to authenticate Git. On Windows, Git Credential Manager should open a browser sign-in instead.

**"error: remote origin already exists"**
You ran `git remote add` twice. Fix the address with `git remote set-url origin <address>`.

**Cloned `alex/` and `sam/` inside `practice-repo/`**
Git copes, but it gets confusing fast. Delete both folders, `cd ..`, and clone again.

**"hint: You have divergent branches and need to specify how to reconcile them"**
You skipped the `pull.rebase false` setting in Step 1a. Run `git config --global pull.rebase false`, then pull again.

**The PR in Step 6 merged without a conflict**
Usually Sam pulled `main` *after* Alex's merge, or one of them edited a different line. Both must change the line `System.out.println("Team Roster");` exactly, on branches made before either merge.

**Step 6 conflict "resolved" but won't compile**
A marker line (`<<<<<<<`, `=======` or `>>>>>>>`) is still in the file. `git grep -n -e "<<<<<<<" -e ">>>>>>>"` finds the leftovers; `=======` is the easiest to miss by eye.

**Commits show the wrong name**
You ran `git config user.name` in the wrong folder. Each teammate's folder sets its own name; run it again in the right one. Past commits keep the old name, which doesn't matter today.

**Can't "Request changes" in Step 7**
Expected. GitHub doesn't allow reviewing your own PR, and both teammates are on one account. A line comment does the job here.

**Bonus step: no check appears on the PR**
The workflow file must be at exactly `.github/workflows/compile-check.yml` (note the dot in `.github`), and it only runs once it's been pushed.

## Getting help

For help with your own project repos, book a 1:1 with a Coding and Programming Subject Specialist through QuadC, or drop in to Coding and Programming Study Hall.

## License

Code is released under the MIT License (see `LICENSE`). This is a learning resource, not an assignment solution. Don't submit it, or adapt it and submit it, as your own work.
