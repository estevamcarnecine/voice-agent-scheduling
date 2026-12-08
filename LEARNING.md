# Learning Log

One entry per study day. Three lines minimum: what I learned, what I built, what confused me.

## M0 checklist (problems from my own clean-clone audit, Nov 18)

- [x] No @SpringBootApplication main class in repo
- [x] Controller and service folders don't match their package names
- [ ] Frontend files not pushed (or README claims removed)
- [x] target/ and .vscode/ committed, no .gitignore
- [ ] DB credentials hardcoded in application.properties
- [ ] ddl-auto=update instead of migrations (M1)
- [x] No Maven wrapper
- [ ] README has no "how to run" section

---

## 2026-11-30 (Mon) - Week 1, Day 1

**Learned:**
- Why Spring would never find my controller and service: because they are in the wrong folders.
- Corrected answer:I thought Spring Boot looked at folder paths but it actually scans from main class, and I missed the main application class.

**Built / changed in Sebastian:**
- Fresh clone, branch chore/m0-project-runs, .gitignore and .gitattributes, stopped tracking target/ and .vscode/

**Confused me / look up later:**
-

## 2026-12-01 (Tue) - Week 1, Day 2

**Learned:**
Maven is an automation tool used in Java/Kotlin.
Summarizing, it organizes how a project is structured.

A parent inherits default configs and dependency version management.
A dependency is an external library declared in pom.xml

runtime scope is only available during run time.
test scope is for tests. 

a parent pom is a pom.xml file that another project's pom.xml references.

**Built / changed in Sebastian:**

**Confused me / look up later:**

## 2026-12-03 (Thu) - Week 1, Day 4

Docker:

An image: is a read-only blueprint containing everything needed to run an application.
A container: is a live, running (or stopped) instance created from that image.

Corrected: 5433 is my computer's port, and 5432 is the port inside the container.

## 2026-12-04 (Fri) - Week 1, Day 5

04:40 a.m.

Git:
Working directory: is the actual folder on the machine where you open, edit, create and delete files. Git sees our live changes here, whether you plan to keep them or not.

Staging area (also called the index)
I got it know, it's a temporary prep list inside Git where you put the exact changes you want included in your next save points.

Commit:
Happens locally before git push.
A commit is a saved snapshot of everything currently in your staging area, recorded permanently in your local repository with a message and ID.

## 2026-12-08 (Tue) - Week 2, Day 1

Correction: 5433 is my computer's port, 5432 is the port inside my container.

Built:
Sebastian is now possible to run on a clean clone.

