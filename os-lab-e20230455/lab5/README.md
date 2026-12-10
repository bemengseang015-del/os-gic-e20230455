# Lab 5 — Threads and Completion: individual report

 Student name/ID: Be Mengseang / e20230455
 Ubuntu username and environment: gic-be-mengseang / shared Ubuntu server (i4gic-os)
 My values (`oslab values lab5`): id_a = 4, id_b = 7, steps_a = 3, steps_b = 3
 Files: `two_workers.c`, `evidence/normal.txt`, `evidence/changed.txt`

# What I Did

| Step | My line or command | What it printed |
|---|---|---|
| The program before I added any join | Created two workers using `pthread_create()` | Workers ran without guaranteed completion before main continued |
| The join of worker A and the test of its return code | `pthread_join(ta, NULL)` and checked its return code | Worker A finished |
| The join of worker B and the test of its return code | `pthread_join(tb, NULL)` and checked its return code | Worker B finished |
| The report line, and where it is in the program | Printed after both successful joins | `A result=12 B result=21` |
| The changed case (A 0 steps, B 1 step): my prediction and the result | Tested A = 0 steps and B = 1 step | `A result=0 B result=7` |

# Explanation

After `pthread_join()` returns successfully, main knows that the joined worker has finished, so it can safely read that worker's result. The 20 ms delay is not a lock because it only pauses a thread and does not prevent another thread from accessing shared data. In `threads/trace.csv`, both workers read 0 before either writes, so both write 1 and one update is lost. A mutex can protect the complete read-modify-write operation.

# What My Tests Do Not Prove

A program that passes three runs can still have a race condition. Correct output in a few runs does not guarantee correct synchronization in every execution.

# Plus / Challenge (only if you did them)
*Plus:* Without joining worker B, main may read `b.result` before worker B finishes. Three successful runs do not guarantee that the result is always correct.

*Challenge:* Both workers read 0 and then write 1. The final value is 1 instead of 2. This is a lost-update race condition; a mutex is needed to protect the shared update.


# Checkpoint

I changed the worker step counts to A = 2 and B = 4 while keeping IDs 4 and 7.

- Worker A: 4 × 2 = 8
- Worker B: 7 × 4 = 28

*Checkpoint output:*

```text
A result=8 B result=28
```
