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
        seats:25
    },

    {
        name:"Football Tournament",
        category:"Sports",
        location:"Visakhapatnam",
        seats:40
    },

    {
        name:"Dance Night",
        category:"Music",
        location:"Guntur",
        seats:30
    }

];

const container =
document.getElementById("eventContainer");


// Display Events

function displayEvents(eventList){

    container.innerHTML = "";

    eventList.forEach(event => {

        const card = document.createElement("div");

        card.classList.add("card");

        card.innerHTML = `

            <h3>${event.name}</h3>

            <p>
                Category:
                ${event.category}
            </p>

            <p>
                Location:
                ${event.location}
            </p>

            <p>
                Seats:
                ${event.seats}
            </p>

            <button
            onclick="registerEvent('${event.name}')">
            Register
            </button>

        `;

        container.appendChild(card);

    });

}


// onclick

function registerEvent(eventName){

    alert(
        `Successfully registered for ${eventName}`
    );

}


// onchange

document
.getElementById("categoryFilter")
.onchange = function(){

    const selectedCategory =
    this.value;

    if(selectedCategory === "All"){

        displayEvents(events);

    }
    else{

        const filteredEvents =
        events.filter(event =>
            event.category === selectedCategory
        );

        displayEvents(filteredEvents);

    }

};


// keydown

document
.getElementById("searchBox")
.addEventListener(
    "keydown",
    function(){

        setTimeout(() => {

            const searchText =
            this.value.toLowerCase();

            const searchResult =
            events.filter(event =>
                event.name
                .toLowerCase()
                .includes(searchText)
            );

            displayEvents(searchResult);

        },100);

    }
);


// Initial Display

displayEvents(events);