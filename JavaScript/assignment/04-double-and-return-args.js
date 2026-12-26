function doubleAndReturnArgs(array, ...args) {
    return [...array, ...args.map((number) => number * 2)];
}

if (require.main === module) {
    console.log(doubleAndReturnArgs([1, 2, 3], 4, 5));
}

module.exports = doubleAndReturnArgs;
