// Using const

const events = [

    {
        name:"Music Festival",
        category:"Music",
        location:"Hyderabad",
        seats:50
    },

    {
        name:"JavaScript Workshop",
        category:"Workshop",
        location:"Vijayawada",
        seats:35
    },

    {
        name:"Dance Competition",
        category:"Music",
        location:"Visakhapatnam",
        seats:25
    },

    {
        name:"Career Guidance",
        category:"Seminar",
        location:"Guntur",
        seats:40
    }

];


// Default Parameter

function createCard(event, badge = "Upcoming"){

    // Destructuring

    const {
        name,
        category,
        location,
        seats
    } = event;

    return `

        <div class="card">

            <h3>${name}</h3>

            <p>
                Category: ${category}
            </p>

            <p>
                Location: ${location}
            </p>

            <p>
                Seats: ${seats}
            </p>

            <p>
                Status: ${badge}
            </p>

        </div>

    `;
}


// Display Events

function displayEvents(eventList){

    const container =
    document.getElementById(
        "eventContainer"
    );

    container.innerHTML = "";

    eventList.forEach(event => {

        container.innerHTML +=
        createCard(event);

    });

}


// Spread Operator

function showMusicEvents(){

    const clonedEvents =
    [...events];

    const musicEvents =
    clonedEvents.filter(
        event =>
        event.category === "Music"
    );

    displayEvents(musicEvents);

}


// Show All

function showAllEvents(){

    displayEvents(events);

}


// Using let

let portalMessage =
"Welcome to Community Event Hub";

console.log(portalMessage);


// Initial Display

showAllEvents();