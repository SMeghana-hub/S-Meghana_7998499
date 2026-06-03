// Event Array

const events = [];


// Using push()

events.push({

    name: "Music Fiesta",
    category: "Music",
    location: "Hyderabad"

});

events.push({

    name: "Workshop on Baking",
    category: "Workshop",
    location: "Vijayawada"

});

events.push({

    name: "Dance Night",
    category: "Music",
    location: "Visakhapatnam"

});

events.push({

    name: "Career Guidance",
    category: "Seminar",
    location: "Guntur"

});


// Display Function

function displayEvents(eventList){

    const container =
    document.getElementById(
        "eventContainer"
    );

    // Using map()

    const cards =
    eventList.map(event => {

        return `
            <div class="card">

                <h3>${event.name}</h3>

                <p>
                    Category:
                    ${event.category}
                </p>

                <p>
                    Location:
                    ${event.location}
                </p>

            </div>
        `;

    });

    container.innerHTML =
    cards.join("");

}


// Using filter()

function showMusicEvents(){

    const musicEvents =
    events.filter(event =>
        event.category === "Music"
    );

    displayEvents(
        musicEvents
    );

}


// Show All Events

function showAllEvents(){

    displayEvents(events);

}


// Initial Display

showAllEvents();