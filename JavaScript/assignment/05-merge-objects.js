function mergeObjects(first, second) {
    return { ...first, ...second };
}

if (require.main === module) {
    console.log(mergeObjects({ name: 'Sam', level: 1 }, { level: 2, active: true }));
}

module.exports = mergeObjects;
