const eventContainer =
document.getElementById(
    "eventContainer"
);

const spinner =
document.getElementById(
    "spinner"
);


// Display Events

function displayEvents(events){

    eventContainer.innerHTML = "";

    const eventNames = [

        "Music Festival 2026",
        "Coding Workshop",
        "Food Carnival",
        "Dance Competition",
        "Sports Meet",
        "Career Guidance Session"

    ];

    events.forEach((event,index) => {

        const card =
        document.createElement("div");

        card.classList.add("card");

        card.innerHTML = `

            <h3>
                ${eventNames[index]}
            </h3>

            <p>
                Event ID:
                ${event.id}
            </p>

            <p>
                Location:
                Andhra Pradesh
            </p>

            <p>
                Seats Available:
                ${50 - index * 5}
            </p>

        `;

        eventContainer.appendChild(card);

    });

}

// PROMISES

function loadEventsWithPromises(){

    spinner.style.display = "block";

    fetch(
    "https://jsonplaceholder.typicode.com/posts?_limit=6"
    )

    .then(response =>
        response.json()
    )

    .then(data => {

        displayEvents(data);

        spinner.style.display = "none";

    })

    .catch(error => {

        console.error(error);

        spinner.style.display = "none";

        alert("Failed to load events");

    });

}



// ASYNC AWAIT

async function loadEventsAsync(){

    try{

        spinner.style.display = "block";

        const response =
        await fetch(
        "https://jsonplaceholder.typicode.com/posts?_limit=6"
        );

        const data =
        await response.json();

        displayEvents(data);

        spinner.style.display = "none";

    }

    catch(error){

        console.error(error);

        spinner.style.display = "none";

        alert("Unable to load events");

    }

}