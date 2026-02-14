# Git Push Instructions

## ✅ Git Repository Initialized Successfully!

Your code is committed locally. Now follow these steps to push to GitHub:

---

## Step 1: Create GitHub Repository

1. Go to https://github.com
2. Click the "+" icon (top right) → "New repository"
3. Fill in:
   - **Repository name:** `alumni-linkedin-searcher` (or any name you prefer)
   - **Description:** "Spring Boot application to search LinkedIn alumni profiles"
   - **Visibility:** Public or Private (your choice)
   - **DO NOT** initialize with README, .gitignore, or license (we already have these)
4. Click "Create repository"

---

## Step 2: Copy the Repository URL

After creating, GitHub will show you a URL like:
```
https://github.com/YOUR_USERNAME/alumni-linkedin-searcher.git
```

Copy this URL!

---

## Step 3: Push Your Code

Open terminal in the Alumni folder and run these commands:

### Add the remote repository:
```bash
git remote add origin https://github.com/YOUR_USERNAME/alumni-linkedin-searcher.git
```
(Replace YOUR_USERNAME with your actual GitHub username)

### Push the code:
```bash
git branch -M main
git push -u origin main
```

### If prompted for credentials:
- **Username:** Your GitHub username
- **Password:** Use a Personal Access Token (not your password)
  - Get token from: https://github.com/settings/tokens
  - Click "Generate new token (classic)"
  - Select "repo" scope
  - Copy the token and use it as password

---

## Step 4: Verify

1. Go to your GitHub repository URL
2. You should see all your files
3. Copy the repository URL to submit

---

## Quick Commands Summary

```bash
# 1. Add remote (replace YOUR_USERNAME)
git remote add origin https://github.com/YOUR_USERNAME/alumni-linkedin-searcher.git

# 2. Push to GitHub
git branch -M main
git push -u origin main
```

---

## What's Being Pushed

✅ All source code
✅ pom.xml (dependencies)
✅ README.md
✅ Postman collection
✅ .gitignore (properly configured)

❌ NOT being pushed (gitignored):
- target/ (build files)
- HELP.md
- application-local.properties (your credentials)
- IDE files (.idea, .classpath, etc.)

---

## Troubleshooting

### Error: "remote origin already exists"
```bash
git remote remove origin
git remote add origin YOUR_REPO_URL
```

### Error: "failed to push"
```bash
git pull origin main --allow-unrelated-histories
git push -u origin main
```

### Need to update after changes:
```bash
git add .
git commit -m "Updated code"
git push
```

---

## Your Repository is Ready!

Once pushed, share the GitHub repository URL for your assignment submission.

Example URL format:
```
https://github.com/YOUR_USERNAME/alumni-linkedin-searcher
```

Good luck with your submission! 🚀
