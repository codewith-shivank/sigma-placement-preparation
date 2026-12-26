const assert = require('node:assert/strict');
const test = require('node:test');
const squareSumAverage = require('./01-square-sum-average');
const addFive = require('./02-add-five');
const uppercaseWords = require('./03-uppercase-words');
const doubleAndReturnArgs = require('./04-double-and-return-args');
const mergeObjects = require('./05-merge-objects');

test('Q1: sums and averages squares, with no average for an empty array', () => {
    assert.deepEqual(squareSumAverage([-2, 0, 3]), { sumOfSquares: 13, average: 13 / 3 });
    assert.deepEqual(squareSumAverage([]), { sumOfSquares: 0, average: null });
});

test('Q2: adds five without changing the source array', () => {
    const numbers = Object.freeze([-7, 0, 2]);
    assert.deepEqual(addFive(numbers), [-2, 5, 7]);
});

test('Q3: uppercases each word without changing the source array', () => {
    const words = Object.freeze(['hello', '', 'MiXeD']);
    assert.deepEqual(uppercaseWords(words), ['HELLO', '', 'MIXED']);
});

test('Q4: doubles only the extra arguments and returns a copy even without extras', () => {
    const array = Object.freeze([1, 2]);
    assert.deepEqual(doubleAndReturnArgs(array, -3, 0, 4), [1, 2, -6, 0, 8]);
    const copy = doubleAndReturnArgs(array);
    assert.deepEqual(copy, array);
    assert.notStrictEqual(copy, array);
});

test('Q5: combines both objects, giving the second object precedence on duplicate keys', () => {
    const first = Object.freeze({ name: 'Sam', level: 1 });
    const second = Object.freeze({ level: 2, active: false });
    assert.deepEqual(mergeObjects(first, second), { name: 'Sam', level: 2, active: false });
});
