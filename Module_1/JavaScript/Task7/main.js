// Event Data

const events = [

    {
        id:1,
        name:"Music Festival",
        location:"Hyderabad",
        seats:50
    },

    {
        id:2,
        name:"Coding Workshop",
        location:"Vijayawada",
        seats:25
    },

    {
        id:3,
        name:"Food Carnival",
        location:"Visakhapatnam",
        seats:40
    }

];


// Access DOM using querySelector

const container =
document.querySelector(
    ".event-container"
);


// Render Events

function displayEvents(){

    container.innerHTML = "";

    events.forEach(event => {

        // Create Card

        const card =
        document.createElement("div");

        card.classList.add("card");

        card.innerHTML = `

            <h2>${event.name}</h2>

            <p>
                📍 ${event.location}
            </p>

            <p>
                Available Seats:
                <strong>${event.seats}</strong>
            </p>

            <div class="buttons">

                <button
                class="register"
                onclick="register(${event.id})">
                Register
                </button>

                <button
                class="cancel"
                onclick="cancelRegistration(${event.id})">
                Cancel
                </button>

            </div>

        `;

        // Append Card

        container.appendChild(card);

    });

}



// Register

function register(id){

    const event =
    events.find(
        item => item.id === id
    );

    if(event.seats > 0){

        event.seats--;

        displayEvents();

    }
    else{

        alert(
            "No seats available!"
        );

    }

}



// Cancel Registration

function cancelRegistration(id){

    const event =
    events.find(
        item => item.id === id
    );

    event.seats++;

    displayEvents();

}



// Initial Render

displayEvents();