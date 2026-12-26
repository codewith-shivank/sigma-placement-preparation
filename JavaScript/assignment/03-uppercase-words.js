const uppercaseWords = (words) => words.map((word) => word.toUpperCase());

if (require.main === module) {
    console.log(uppercaseWords(['JavaScript', 'spread', 'rest']));
}

module.exports = uppercaseWords;
