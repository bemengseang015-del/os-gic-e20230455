# OS Lab 3 — Linux Wildcards and Links

**Student:** Mengseang  
**Repository:** os-gic-e20230455  
**Lab:** 03

## 1. Objectives

- Understand Linux wildcard expansion.
- Create and inspect hard links.
- Create and inspect symbolic links.
- Understand inode behavior when files are renamed or replaced.
- Repair broken symbolic links using relative paths.
- Verify file relationships using Linux commands.

## 2. Tasks Completed

### Task 1: Wildcards
Practiced wildcard patterns using `*`, `?`, and character classes.

Evidence: `evidence/wildcards.txt`

### Task 2: Hard Links
Created hard links and verified that linked filenames share the same inode.

Evidence: `links/rocket-hard.txt`, `links/rocket-old.txt`

### Task 3: Symbolic Links
Created relative symbolic links and examined how they behave when the original filename is replaced.

Evidence: `links/rocket-soft.txt`

### Task 4: File Replacement
Created a new file using the original filename and verified that it had a separate inode.

Evidence: `evidence/replacement.txt`

### Task 5: Repairing Symbolic Links
Repaired a broken symbolic link by updating its relative target. Verified that another symbolic link following it could access the data.

Evidence: `evidence/links.txt`

### Task 6: Final Checkpoint
Created a hard link before renaming the original file, repaired the symbolic link, and verified both links.

Evidence: `evidence/checkpoint.txt`

## 3. Important Commands

```bash
ls -li
ln
ln -s
readlink
mv
rm
cat
find
```

## 4. Key Learnings

- Hard links refer to the same inode.
- Symbolic links store a target path.
- Relative symbolic-link targets are resolved from the directory containing the symbolic link.
- Renaming or replacing a file can affect symbolic links differently from hard links.
- A symbolic link can be repaired by updating its stored target.

## 5. Verification

Lab checker result: **6/6 milestones passed**

All six Lab 3 milestones passed successfully.
