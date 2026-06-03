const events = [

    {
        name: "Music Festival",
        seats: 20,
        upcoming: true
    },

    {
        name: "Food Carnival",
        seats: 0,
        upcoming: true
    },

    {
        name: "Sports Meet",
        seats: 50,
        upcoming: false
    },

    {
        name: "Coding Workshop",
        seats: 15,
        upcoming: true
    }

];

const container =
document.getElementById("eventContainer");


// Display valid events

events.forEach(event => {

    if(event.upcoming && event.seats > 0){

        const row =
        document.createElement("div");

        row.className = "event-row";

        row.innerHTML = `
            <span>${event.name}</span>
            <span class="active">Open</span>
            <span>${event.seats}</span>
        `;

        container.appendChild(row);

    }

});


// Registration Function

function registerForEvent(eventName){

    try{

        const selectedEvent =
        events.find(
            event => event.name === eventName
        );

        if(!selectedEvent){

            throw new Error(
                "Event Not Found"
            );

        }

        if(selectedEvent.seats <= 0){

            throw new Error(
                "No Seats Available"
            );

        }

        selectedEvent.seats--;

        console.log(
            `Registered for ${eventName}`
        );

    }

    catch(error){

        console.error(
            "Registration Error:",
            error.message
        );

    }

}


// Testing

registerForEvent("Music Festival");

registerForEvent("Unknown Event");