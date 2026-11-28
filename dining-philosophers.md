# Dining Philosophers — Java

## Problem

Simulate N philosophers sitting around a circular table with N forks. One fork is placed between each pair of adjacent philosophers.

Each philosopher alternates between three states: **eating, sleeping, and thinking**.

## Rules

- Each philosopher runs in a separate thread.
- A philosopher needs both adjacent forks to eat.
- A fork can only be held by one philosopher at a time.
- A philosopher releases both forks after eating.
- A philosopher dies if they have not started eating within `time_to_die` milliseconds since their last meal began, or since the simulation started.
- The simulation stops when a philosopher dies or everyone completes the required number of meals, if specified.

## Program arguments

```bash
java Main 5 800 200 200 7
```

| Argument | Meaning |
|---|---|
| `5` | Number of philosophers |
| `800` | Time to die (ms) |
| `200` | Time to eat (ms) |
| `200` | Time to sleep (ms) |
| `7` | Required meals per philosopher (optional) |

## Expected output

```text
0 1 has taken a fork
0 1 has taken a fork
0 1 is eating
200 1 is sleeping
400 1 is thinking
```

Format: `timestamp philosopher_id action`

Timestamps are elapsed milliseconds since the simulation started. The example shows only one philosopher's actions; actual ordering may vary.

## Constraints

- No data races.
- No deadlocks.
- Prevent starvation where possible.
- No overlapping log messages.
- Death must be detected promptly and logged as `timestamp philosopher_id died`.
- All threads must terminate properly.

## Objective

Design the architecture, manage shared resources, coordinate concurrent execution, and ensure consistent shared state.

Choose your own classes, interfaces, data structures, and synchronization mechanisms.
