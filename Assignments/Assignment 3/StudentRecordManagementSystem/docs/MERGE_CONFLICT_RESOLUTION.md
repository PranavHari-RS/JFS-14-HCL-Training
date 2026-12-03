# Merge Conflict Resolution

## Objective
To understand how Git merge conflicts occur and how to resolve them manually.

## Branches Used
- `feature/project-description`
- `update/project-documentation`

## Conflict Description
Both branches modified the Project Description section in the `README.md` file.

When the second branch was merged into the first branch, Git detected conflicting changes and stopped the automatic merge.

## Conflict Resolution
1. Opened the README.md file.
2. Identified the conflict markers:
    - `<<<<<<< HEAD`
    - `=======`
    - `>>>>>>> update/project-documentation`
3. Combined the changes from both branches.
4. Removed all conflict markers.
5. Saved the README.md file.
6. Staged and committed the resolved file.

## Git Commands Used

```bash
git checkout feature/project-description
git merge update/project-documentation
git add README.md
git commit -m "Resolve README merge conflict"
```

## Result
The merge conflict was successfully resolved by combining both changes into one README description.

This exercise demonstrates Git branching, merging, conflict detection, and manual conflict resolution.