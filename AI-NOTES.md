# What it got wrong

### Failure #1: Missing Git Setup

- **What I asked for:** Instructions for pushing my StudyRacer project to GitHub.
- **What it gave me:** Commands like `git add`, `git commit`, and `git push`.
- **Why it was wrong:** The instructions assumed my project folder was already a Git repository. When I tried the commands, I received the error `fatal: not a git repository`.
- **How I figured out it was wrong:** The commands failed immediately and Git displayed an error message saying no repository existed in the folder.
- **How I fixed it:** I learned that I either needed to initialize Git with `git init` or upload the files directly through the GitHub website. After understanding the difference between a local folder and a Git repository, I was able to continue.

### Failure #2: Repository Organization Mistake

- **What I asked for:** Help setting up my StudyRacer project and GitHub repository.
- **What it gave me:** Instructions that I followed, but I accidentally cloned and organized files in the wrong location.
- **Why it was wrong:** I accidentally put my StudyRacer project inside an old `karel-starter` repository. This caused files from two different assignments to become mixed together, making the repository confusing and difficult to manage.
- **How I figured out it was wrong:** When I looked through the project structure, I noticed files from the Karel assignment were appearing alongside the StudyRacer files. The repository contents did not match the project I was trying to submit.
- **How I fixed it:** I cloned the Karel repository separately, removed the incorrect files from my StudyRacer repository, and recreated the StudyRacer project in its own clean folder. After reorganizing everything, I uploaded only the files that belonged to the StudyRacer application.

# What I had to understand myself

One area where I still had to think for myself was configuring GitHub and understanding how Git repositories work. The AI provided commands and guidance, but I needed to understand whether my folder was already connected to a repository and troubleshoot errors when the commands did not work. I also had to organize my project files correctly and make sure they were being uploaded to the proper repository.

# What I'd do differently

Next time I would create and organize my repository structure before writing code. I would verify that I was working in the correct project folder and connected to the correct repository before uploading files. I would also test
