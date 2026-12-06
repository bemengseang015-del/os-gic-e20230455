# Lab 4 — Redirection and Pipelines: Individual Report

- **Name / student ID:** Be Mengseang / e20230455
- **Linux account:** gic-be-mengseang
- **Personal status and other word:** shipped / done

## Commands I Used

Actual commands are recorded in `evidence/commands.txt`. They were entered individually, not executed as a script.

| Stage | My command | Input received | Output produced |
|---|---|---|---|
| Select exact first field | `grep '^shipped,' data/events.csv` | `data/events.csv` | Three matching rows: `shipped,9`, `shipped,5`, `shipped,2` |
| Extract field 2 | `grep '^shipped,' data/events.csv` piped to `cut -d, -f2` | Matching rows | `9`, `5`, `2` |
| Count selected records | `grep '^shipped,' data/events.csv` piped to `wc -l` | Three matching rows | `3` |
| Save stdout and stderr separately | `cat data/missing.csv > evidence/stdout.txt 2> evidence/stderr.txt` | Missing input file | Empty stdout and a missing-file diagnostic in stderr |
| Save exit status immediately | `echo $? > evidence/status.txt` | Previous `cat` command's exit status | `1` |
| Checkpoint selection | `grep '^shipped,' data/pencil.csv > evidence/checkpoint-selected.txt` | `data/pencil.csv` | Two matching rows |
| Checkpoint record count | `wc -l < evidence/checkpoint-selected.txt > checkpoint.txt` | Two matching rows | `2` |

## What My Tests Show

| Test | Expected | Observed | Mistake it would catch |
|---|---|---|---|
| Original records | 3 exact matches | 3 | Incorrect matching or including `shipped-late` |
| No match | 0 records | 0 | Incorrect matching of another status |
| Changed input | 4 exact matches | 4 | Counting the look-alike `shipped-late` |
| Missing input | Empty stdout, diagnostic on stderr, nonzero status | Empty stdout, diagnostic saved in `stderr.txt`, status `1` | Mixing stdout and stderr or losing the exit status |
| Checkpoint | 2 exact matching records | 2 | Incorrect selection or record counting |

## Explain the Commands

1. **Why does the comma in `grep '^WORD,'` matter?**

   The comma ensures that the first field is exactly `WORD`. It prevents matching look-alike values such as `shipped-late`.

2. **Why does `wc -l` count records here, rather than add quantities?**

   `wc -l` counts the number of lines. It does not calculate the sum of numerical values in the lines.

3. **Where did you use `>>`, and what would `>` do instead?**

   I used `>>` to append the second count to `evidence/edge.txt` and to append data to `data/changed.csv`. Using `>` would replace the existing file contents.

4. **What does `tee` do that `>` alone does not?**

   `tee` displays the output on the terminal and saves it to a file. `>` redirects output to a file without displaying it on the terminal.

5. **Why must `echo $?` immediately follow the command being checked?**

   `$?` stores the exit status of the most recently executed command. Running another command first would change its value.

6. **Why can `cat missing-file | wc -l` report pipeline status 0?**

   The missing-file diagnostic goes to stderr, not through the pipe. `wc -l` receives no input, counts zero lines, and succeeds. By default, the pipeline reports the exit status of its last command.

## Limits and Evidence

These commands assume simple comma-separated text without quoted commas. Saved results describe one run; they do not prove every future input works or who typed a command.

The submission includes `checkpoint.txt` and the required evidence files, including the empty `stdout.txt`. No `report.sh` is required.
