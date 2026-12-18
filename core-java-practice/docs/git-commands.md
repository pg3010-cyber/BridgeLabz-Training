# Git Commands Notes

## Setup
- `git config --global user.name "Name"` sets your name for commits
- `git config --global user.email "email"` sets your email for commits
- `git clone <url>` copies a repo from GitHub to your computer

## Branches
- `git checkout -b feature/name` creates a new branch and switches to it
- `git checkout develop` switches to an existing branch
- `git branch -d feature/name` deletes a merged local branch

## Saving work
- `git status` shows what changed
- `git add <path>` stages files for the next commit
- `git commit -m "[name] message"` saves a snapshot
- `git commit -am "[name] message"` stages tracked files and commits in one step

## Syncing with GitHub
- `git push -u origin feature/name` uploads a new branch
- `git push` uploads new commits
- `git pull` downloads the latest changes

## Workflow
1. Create a feature branch from develop
2. Make changes, then add and commit
3. Push the branch and open a pull request into develop
4. Merge the pull request, then pull develop and delete the branch
