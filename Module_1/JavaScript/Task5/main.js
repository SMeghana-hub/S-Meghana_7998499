// Event Class

class Event{

    constructor(name,date,seats,location){

        this.name = name;
        this.date = date;
        this.seats = seats;
        this.location = location;

    }

}


// Prototype Method

Event.prototype.checkAvailability =
function(){

    return this.seats > 0;

};


// Event Objects

const event1 =
new Event(
    "Music Festival",
    "15 Aug 2026",
    50,
    "Hyderabad"
);

const event2 =
new Event(
    "Coding Workshop",
    "22 Aug 2026",
    0,
    "Vijayawada"
);

const event3 =
new Event(
    "Food Carnival",
    "30 Aug 2026",
    25,
    "Visakhapatnam"
);


// Store Events

const events = [
    event1,
    event2,
    event3
];


// Display Events

const container =
document.getElementById(
    "eventContainer"
);

events.forEach(event => {

    const card =
    document.createElement("div");

    card.classList.add(
        "event-card"
    );

    let detailsHTML = "";

    Object.entries(event).forEach(
        ([key,value]) => {

            detailsHTML += `
                <p>
                    <strong>${key}:</strong>
                    ${value}
                </p>
            `;

        }
    );

    card.innerHTML = `

        <h2 class="event-title">
            ${event.name}
        </h2>

        <p class="status
        ${
            event.checkAvailability()
            ? "available"
            : "full"
        }">

        ${
            event.checkAvailability()
            ? "Seats Available"
            : "Event Full"
        }

        </p>

        <div class="details">

            ${detailsHTML}

        </div>

    `;

    container.appendChild(card);

});