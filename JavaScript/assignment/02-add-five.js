const addFive = (numbers) => numbers.map((number) => number + 5);

if (require.main === module) {
    console.log(addFive([1, 2, 3, 4]));
}

module.exports = addFive;
