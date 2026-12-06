# 🧩 LeetCode Solutions

Solved LeetCode problems for **[Ganesh_282008](https://leetcode.com/u/Ganesh_282008/)**, organized by topic/pattern with per-problem write-ups, test cases, and working code.

![Solutions](https://img.shields.io/badge/Solved-19%2F4137-brightgreen)
![Easy](https://img.shields.io/badge/Easy-15%2F979-success)
![Medium](https://img.shields.io/badge/Medium-2%2F2160-yellow)
![Hard](https://img.shields.io/badge/Hard-2%2F998-red)
![Java](https://img.shields.io/badge/Java-13%20solved-ED8B00?logo=openjdk&logoColor=white)
![C++](https://img.shields.io/badge/C%2B%2B-6%20solved-00599C?logo=cplusplus&logoColor=white)
![Contest Rating](https://img.shields.io/badge/Contest%20Rating-Unrated-lightgrey)
![Streak](https://img.shields.io/badge/Max%20Streak-3%20days-orange)
![Last Updated](https://img.shields.io/badge/Last%20Updated-2026--12--06-lightgrey)

> **19 / 4,137** problems solved · 21 topic folders in this repo · profile rank **5,000,001** · contest rating **Unrated**.

---

## 📖 Table of Contents

- [Profile Snapshot](#-profile-snapshot)
- [Difficulty Split](#%EF%B8%8F-difficulty-split)
- [Top Topics](#-top-topics)
- [Topics at a Glance](#-topics-at-a-glance)
- [Repository Structure](#-repository-structure)
- [Anatomy of a Problem Folder](#-anatomy-of-a-problem-folder)
- [How to Navigate](#-how-to-navigate)
- [Notes](#-notes)

---

## 👤 Profile Snapshot

| Metric                     | Value                                                          |
| -------------------------- | -------------------------------------------------------------- |
| 🧠 Problems solved          | **19** / 4,137                                                 |
| 🟢 Easy                     | **15** / 979                                                   |
| 🟡 Medium                   | **2** / 2,160                                                  |
| 🔴 Hard                     | **2** / 998                                                    |
| ☕ Java                     | **13** problems                                                |
| 💻 C++                      | **6** problems                                                 |
| 🔁 Solved in both languages | **0** problems                                                 |
| 🏆 Contest rating           | Unrated (0 contests attended)                                  |
| 🌐 Site rank                | **5,000,001**                                                  |
| 🎖️ Badges                  | **0**                                                          |
| 🔥 Activity (past year)     | **38** submissions · **11** active days · **3**-day max streak |

---

## ⚖️ Difficulty Split

<p align="center">
  <img src="https://quickchart.io/chart?w=420&h=320&c=%7B%22type%22%3A%20%22doughnut%22%2C%20%22data%22%3A%20%7B%22labels%22%3A%20%5B%22Easy%20%2815%2F979%29%22%2C%20%22Medium%20%282%2F2160%29%22%2C%20%22Hard%20%282%2F998%29%22%5D%2C%20%22datasets%22%3A%20%5B%7B%22data%22%3A%20%5B15%2C%202%2C%202%5D%2C%20%22backgroundColor%22%3A%20%5B%22%2336B37E%22%2C%20%22%23FFC400%22%2C%20%22%23FF5630%22%5D%7D%5D%7D%2C%20%22options%22%3A%20%7B%22plugins%22%3A%20%7B%22title%22%3A%20%7B%22display%22%3A%20true%2C%20%22text%22%3A%20%22Difficulty%20Split%20%2819%20Solved%29%22%7D%2C%20%22legend%22%3A%20%7B%22position%22%3A%20%22bottom%22%7D%7D%7D%7D" alt="Difficulty split chart" />
</p>

---

## 📊 Top Topics

Top 20 topics by problems solved (counted from this repo's topic folders):

![Topic chart](https://quickchart.io/chart?w=900&h=500&c=%7B%22type%22%3A%20%22bar%22%2C%20%22data%22%3A%20%7B%22labels%22%3A%20%5B%22Array%22%2C%20%22Hash%20Table%22%2C%20%22Math%22%2C%20%22Sorting%22%2C%20%22String%22%2C%20%22Binary%20Search%22%2C%20%22Dynamic%20Programming%22%2C%20%22Matrix%22%2C%20%22Simulation%22%2C%20%22Two%20Pointers%22%2C%20%22Backtracking%22%2C%20%22Bracket%20Sequences%22%2C%20%22Stack%22%2C%20%22Algorithm%20X%22%2C%20%22Bit%20Manipulation%22%2C%20%22Boyer%5Cu2013Moore%20Majority%20Vote%20Algorithm%22%2C%20%22Counting%22%2C%20%22Dancing%20Links%22%2C%20%22Divide%20and%20Conquer%22%2C%20%22Monotonic%20Stack%22%5D%2C%20%22datasets%22%3A%20%5B%7B%22label%22%3A%20%22Problems%20Solved%22%2C%20%22data%22%3A%20%5B14%2C%206%2C%204%2C%204%2C%204%2C%203%2C%203%2C%203%2C%203%2C%203%2C%202%2C%202%2C%202%2C%201%2C%201%2C%201%2C%201%2C%201%2C%201%2C%201%5D%2C%20%22backgroundColor%22%3A%20%5B%22%234C9AFF%22%2C%20%22%2379E2F2%22%2C%20%22%2357D9A3%22%2C%20%22%23FFC400%22%2C%20%22%23FF991F%22%2C%20%22%23FF5630%22%2C%20%22%236554C0%22%2C%20%22%2300B8D9%22%2C%20%22%2336B37E%22%2C%20%22%238777D9%22%2C%20%22%234C9AFF%22%2C%20%22%2379E2F2%22%2C%20%22%2357D9A3%22%2C%20%22%23FFC400%22%2C%20%22%23FF991F%22%2C%20%22%23FF5630%22%2C%20%22%236554C0%22%2C%20%22%2300B8D9%22%2C%20%22%2336B37E%22%2C%20%22%238777D9%22%5D%7D%5D%7D%2C%20%22options%22%3A%20%7B%22plugins%22%3A%20%7B%22legend%22%3A%20%7B%22display%22%3A%20false%7D%2C%20%22title%22%3A%20%7B%22display%22%3A%20true%2C%20%22text%22%3A%20%22Top%2020%20Topics%20by%20Problems%20Solved%22%7D%7D%2C%20%22scales%22%3A%20%7B%22xAxes%22%3A%20%5B%7B%22ticks%22%3A%20%7B%22autoSkip%22%3A%20false%2C%20%22fontSize%22%3A%209%7D%7D%5D%7D%7D%7D)

---

## 🗂 Topics at a Glance

<details>
<summary><strong>Click to expand all 21 topic folders in this repo</strong></summary>

Counts are taken from this repo's own topic folders (the LeetCode profile card truncates its skill list). A problem tagged with several topics is counted under each.

| Topic                                                                                      | Solved  | Progress               |
| ------------------------------------------------------------------------------------------ | ------- | ---------------------- |
| 🧮 [Array](Array)                                                                           | **14**  | `████████████████████` |
| 🔑 [Hash Table](Hash%20Table)                                                               | **6**   | `█████████░░░░░░░░░░░` |
| ➗ [Math](Math)                                                                             | **4**   | `██████░░░░░░░░░░░░░░` |
| 📶 [Sorting](Sorting)                                                                       | **4**   | `██████░░░░░░░░░░░░░░` |
| 🔤 [String](String)                                                                         | **4**   | `██████░░░░░░░░░░░░░░` |
| 🔍 [Binary Search](Binary%20Search)                                                         | **3**   | `████░░░░░░░░░░░░░░░░` |
| 🧠 [Dynamic Programming](Dynamic%20Programming)                                             | **3**   | `████░░░░░░░░░░░░░░░░` |
| 🔲 [Matrix](Matrix)                                                                         | **3**   | `████░░░░░░░░░░░░░░░░` |
| 🎛️ [Simulation](Simulation)                                                                | **3**   | `████░░░░░░░░░░░░░░░░` |
| 👉 [Two Pointers](Two%20Pointers)                                                           | **3**   | `████░░░░░░░░░░░░░░░░` |
| 🔙 [Backtracking](Backtracking)                                                             | **2**   | `███░░░░░░░░░░░░░░░░░` |
| 🔣 [Bracket Sequences](Bracket%20Sequences)                                                 | **2**   | `███░░░░░░░░░░░░░░░░░` |
| 📚 [Stack](Stack)                                                                           | **2**   | `███░░░░░░░░░░░░░░░░░` |
| ❌ [Algorithm X](Algorithm%20X)                                                             | **1**   | `█░░░░░░░░░░░░░░░░░░░` |
| 🧩 [Bit Manipulation](Bit%20Manipulation)                                                   | **1**   | `█░░░░░░░░░░░░░░░░░░░` |
| 📌 [Boyer–Moore Majority Vote Algorithm](Boyer%E2%80%93Moore%20Majority%20Vote%20Algorithm) | **1**   | `█░░░░░░░░░░░░░░░░░░░` |
| 🔢 [Counting](Counting)                                                                     | **1**   | `█░░░░░░░░░░░░░░░░░░░` |
| 💃 [Dancing Links](Dancing%20Links)                                                         | **1**   | `█░░░░░░░░░░░░░░░░░░░` |
| ⚔️ [Divide and Conquer](Divide%20and%20Conquer)                                            | **1**   | `█░░░░░░░░░░░░░░░░░░░` |
| 📈 [Monotonic Stack](Monotonic%20Stack)                                                     | **1**   | `█░░░░░░░░░░░░░░░░░░░` |
| ➕ [Prefix Sum](Prefix%20Sum)                                                               | **1**   | `█░░░░░░░░░░░░░░░░░░░` |

</details>

---

## 🏗 Repository Structure

Solutions are organized **by topic/pattern first**, not by difficulty or problem number, so a single problem can (and often does) live under several folders if it touches several patterns:

```
leetcode_solutions/
├── Array/
│   ├── 1-two-sum/
│   ├── 15-3sum/
│   └── ...
├── Hash Table/
│   ├── 1-two-sum/          ← same problem, different tag
│   └── ...
├── Dynamic Programming/
├── Binary Search/
├── Graph Theory/
├── _uncategorized/         ← recently added problems awaiting a tag
└── README.md
```

Folder names match LeetCode's own topic tags where possible (e.g. `Sliding Window`, `Union-Find`, `Monotonic Stack`), so you can jump straight to a pattern you want to practice.

---

## 🧬 Anatomy of a Problem Folder

Every problem folder — e.g. [`Array/1-two-sum`](Array/1-two-sum) — follows the same layout:

```
1-two-sum/
├── README.md                                          ← problem statement, constraints, tags
├── solution.java                                       ← cleanest/latest accepted Java solution
├── 2026-07-01 22.45.54 - Accepted - runtime 3ms....cpp  ← timestamped submission w/ runtime & memory
├── 2026-07-01 22.54.58 - Accepted - runtime 2ms....java
└── ...
```

- **`README.md`** — the problem statement, difficulty, a link to LeetCode, sample test cases, and an `Approach` section for notes.
- **Timestamped `.cpp` / `.java` files** — real accepted submissions, named `<date> - Accepted - runtime <x>ms - memory <y>MB`, so you can see how a solution evolved (brute force → optimized) and compare runtime/memory across attempts.
- **`solution.java` / loose `.cpp` files** — a clean, de-duplicated copy of the final approach where present.
- Some folders also include a raw test-case `.txt` file exported directly from LeetCode.

---

## 🧭 How to Navigate

- **Browsing by pattern?** Start from the [Topics at a Glance](#-topics-at-a-glance) table and click into a folder.
- **Looking for a specific problem?** Every folder is named `<problem-number>-<slug>` (e.g. `76-minimum-window-substring`), matching LeetCode's own URL slug — use your editor's fuzzy file search (`Ctrl/Cmd + P`) with the problem number or name.
- **Comparing solutions?** Open a problem's folder directly — timestamps in the filenames let you trace the progression from a first brute-force pass to the final optimized version.
- **Want just the working code?** Prefer the highest-runtime-ranked / most recent timestamp, or `solution.java` where available.

---

## 📝 Notes

- The **19 / 4,137** headline number and the difficulty split come straight from the LeetCode profile card, so they're the ground truth. The topic table and chart are counted from this repo's folders.
- This repo has 19 unique problem folders. A problem gets its own folder under **every** topic tag it carries (cross-listing), so topic counts add up to more than that.
- `_uncategorized` holds problems that haven't been assigned a topic tag yet.
- Charts are rendered live via [QuickChart](https://quickchart.io/) — if they don't load, GitHub may be rate-limiting the embed; refresh or view the image URL directly.
- Contributions/PRs aren't expected (this is a personal solutions log), but feel free to fork it for your own practice tracker.

---

<p align="center"><i>Happy grinding 🚀</i></p>
