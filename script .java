const puzzle = document.getElementById("puzzle");

const movesDisplay = document.getElementById("moves");

const timerDisplay = document.getElementById("timer");

const shuffleBtn = document.getElementById("shuffleBtn");

const message = document.getElementById("message");


let tiles = [];

let moves = 0;

let seconds = 0;

let timerInterval = null;

let gameStarted = false;


const size = 4;


// Create solved puzzle
function createPuzzle() {

    tiles = [];

    for (let i = 1; i <= 15; i++) {

        tiles.push(i);

    }

    // Empty space
    tiles.push(null);
}


// Display puzzle
function renderPuzzle() {

    puzzle.innerHTML = "";

    tiles.forEach((number, index) => {

        const tile = document.createElement("button");

        tile.classList.add("tile");


        // Empty tile
        if (number === null) {

            tile.classList.add("empty");

            tile.disabled = true;

        }

        // Number tile
        else {

            tile.textContent = number;

            tile.addEventListener("click", () => {

                selectTile(tile);

                moveTile(index);

            });

        }


        puzzle.appendChild(tile);

    });
}


// Make clicked tile glow
function selectTile(tile) {

    document
        .querySelectorAll(".tile")
        .forEach(t => {

            t.classList.remove("selected");

        });


    tile.classList.add("selected");


    setTimeout(() => {

        tile.classList.remove("selected");

    }, 300);

}


// Find empty space
function getEmptyIndex() {

    return tiles.indexOf(null);

}


// Check if tiles are beside each other
function isAdjacent(index1, index2) {

    const row1 = Math.floor(index1 / size);

    const col1 = index1 % size;


    const row2 = Math.floor(index2 / size);

    const col2 = index2 % size;


    const rowDifference =
        Math.abs(row1 - row2);

    const colDifference =
        Math.abs(col1 - col2);


    return rowDifference + colDifference === 1;

}


// Move selected tile
function moveTile(index) {

    const emptyIndex = getEmptyIndex();


    // Tile cannot move
    if (!isAdjacent(index, emptyIndex)) {

        return;

    }


    // Start timer on first move
    if (!gameStarted) {

        startTimer();

        gameStarted = true;

    }


    // Swap tile and empty space
    [
        tiles[index],
        tiles[emptyIndex]
    ] =
    [
        tiles[emptyIndex],
        tiles[index]
    ];


    moves++;

    movesDisplay.textContent = moves;


    renderPuzzle();


    // Check for victory
    if (checkWin()) {

        stopTimer();


        message.textContent =
            `🎉 Congratulations! You solved it in ${moves} moves!`;

    }

}


// Shuffle puzzle
function shufflePuzzle() {

    createPuzzle();


    let emptyIndex = tiles.length - 1;


    // Perform many valid moves
    for (let i = 0; i < 500; i++) {

        const possibleMoves = [];


        const row =
            Math.floor(emptyIndex / size);

        const col =
            emptyIndex % size;


        // Move up
        if (row > 0) {

            possibleMoves.push(
                emptyIndex - size
            );

        }


        // Move down
        if (row < size - 1) {

            possibleMoves.push(
                emptyIndex + size
            );

        }


        // Move left
        if (col > 0) {

            possibleMoves.push(
                emptyIndex - 1
            );

        }


        // Move right
        if (col < size - 1) {

            possibleMoves.push(
                emptyIndex + 1
            );

        }


        // Pick random move
        const randomIndex =
            possibleMoves[
                Math.floor(
                    Math.random() *
                    possibleMoves.length
                )
            ];


        // Swap
        [
            tiles[emptyIndex],
            tiles[randomIndex]
        ] =
        [
            tiles[randomIndex],
            tiles[emptyIndex]
        ];


        emptyIndex = randomIndex;

    }


    // Reset game information
    moves = 0;

    seconds = 0;

    gameStarted = false;


    movesDisplay.textContent = "0";

    timerDisplay.textContent = "00:00";

    message.textContent = "";


    stopTimer();

    renderPuzzle();

}


// Check if puzzle is solved
function checkWin() {

    for (let i = 0; i < 15; i++) {

        if (tiles[i] !== i + 1) {

            return false;

        }

    }


    return tiles[15] === null;

}


// Start timer
function startTimer() {

    stopTimer();


    timerInterval = setInterval(() => {

        seconds++;


        const minutes =
            Math.floor(seconds / 60);


        const remainingSeconds =
            seconds % 60;


        timerDisplay.textContent =

            `${String(minutes).padStart(2, "0")}:` +

            `${String(remainingSeconds).padStart(2, "0")}`;

    }, 1000);

}


// Stop timer
function stopTimer() {

    clearInterval(timerInterval);

    timerInterval = null;

}


// Shuffle button
shuffleBtn.addEventListener(
    "click",
    shufflePuzzle
);


// Start the game
createPuzzle();

shufflePuzzle();