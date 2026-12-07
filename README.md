# Advent of Code 2026

My solutions for [Advent of Code 2026](https://adventofcode.com/2026),
solved in Kotlin, then visualized with TypeScript and [p5.js](https://p5js.org).

Each day has its own folder:

```
day-1/
  input.txt        puzzle input (not committed)
  input_demo.txt   example from the puzzle (not committed)
  solution.kts     the solution, in Kotlin
  sketch.ts        the p5.js version
  index.html       the page that shows it
```

## Running

Solutions: open the project in IntelliJ IDEA and run a day's `solution.kts`.
The scripts read their input from their own folder, so that has to be the
working directory.

Visualizations:

```
npm install
npm run dev     # then open http://localhost:5173/day-1/
npm run check   # type check
```

Puzzle inputs stay out of the repo because Advent of Code
[asks people not to share them](https://adventofcode.com/about).
