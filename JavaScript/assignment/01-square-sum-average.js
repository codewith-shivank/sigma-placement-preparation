const squareSumAverage = (numbers) => {
    const sumOfSquares = numbers.reduce((sum, number) => sum + number ** 2, 0);
    const average = numbers.length === 0 ? null : sumOfSquares / numbers.length;
    return { sumOfSquares, average };
};

if (require.main === module) {
    console.log(squareSumAverage([1, 2, 3, 4]));
}

module.exports = squareSumAverage;
