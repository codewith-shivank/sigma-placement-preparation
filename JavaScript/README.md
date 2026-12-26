# JavaScript Practice

- [`examples/spread.js`](./examples/spread.js): array and object spread examples.
- [`assignment/`](./assignment/): five solutions for the JavaScript Part 8 assignment.
- `assignment/source/` and `scratch/`: local-only folders for the original PDF and Code Runner scratch file. They are not tracked by Git.

## Assignment solutions

| Question | Script | Behavior |
| --- | --- | --- |
| 1 | [`01-square-sum-average.js`](./assignment/01-square-sum-average.js) | Returns the sum and mean of the squared values. The mean is `null` for an empty array. |
| 2 | [`02-add-five.js`](./assignment/02-add-five.js) | Adds five to every number in a new array. |
| 3 | [`03-uppercase-words.js`](./assignment/03-uppercase-words.js) | Converts each word to uppercase in a new array. |
| 4 | [`04-double-and-return-args.js`](./assignment/04-double-and-return-args.js) | Copies the original values unchanged, then appends the doubled extra arguments. |
| 5 | [`05-merge-objects.js`](./assignment/05-merge-objects.js) | Combines two objects in a new object. The second object wins on duplicate keys. |

## Run locally

Use Node.js 22 or later. No dependencies to install. Run commands from the project root; replace the assignment path with any script from the table to run its demo.

```powershell
node .\examples\spread.js
node .\assignment\01-square-sum-average.js
node --test .\assignment\assignment.test.js
```
