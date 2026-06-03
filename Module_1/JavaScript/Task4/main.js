// Event Storage

const events = [];


// Function 1: Add Event

function addEvent(name, category, seats){

    const event = {

        name,
        category,
        seats

    };

    events.push(event);

}


// Function 2: Register User

function registerUser(eventName){

    const event = events.find(
        item => item.name === eventName
    );

    if(event && event.seats > 0){

        event.seats--;

        registrationTracker(event.category);

        console.log(
            `Registered for ${eventName}`
        );

    }

    else{

        console.log(
            `No seats available for ${eventName}`
        );

    }

}


// Function 3: Filter Events

function filterEventsByCategory(category){

    return events.filter(
        event => event.category === category
    );

}


// Closure

function createRegistrationCounter(){

    let totalRegistrations = 0;

    return function(category){

        totalRegistrations++;

        console.log(
            `${category} registrations: ${totalRegistrations}`
        );

    };

}


const registrationTracker =
createRegistrationCounter();


// Higher Order Function

function searchEvents(callback){

    const result = callback();

    displayEvents(result);

}



// Display Function

function displayEvents(eventArray){

    const container =
    document.getElementById("eventList");

    container.innerHTML = "";

    eventArray.forEach(event => {

        container.innerHTML += `
            <div class="event">
                <h3>${event.name}</h3>
                <p class="category">
                    Category: ${event.category}
                </p>
                <p>
                    Available Seats: ${event.seats}
                </p>
            </div>
        `;

    });

}



// Sample Data

addEvent(
    "Live Music Night",
    "Music",
    30
);

addEvent(
    "JavaScript Workshop",
    "Workshop",
    25
);

addEvent(
    "Dance Competition",
    "Music",
    20
);

addEvent(
    "Career Guidance Session",
    "Workshop",
    15
);



// Filter Buttons

function showAllEvents(){

    displayEvents(events);

}

function showMusicEvents(){

    searchEvents(() =>
        filterEventsByCategory("Music")
    );

}

function showWorkshopEvents(){

    searchEvents(() =>
        filterEventsByCategory("Workshop")
    );

}



// Registration Demo

registerUser("Live Music Night");
registerUser("JavaScript Workshop");



// Initial Display

showAllEvents();