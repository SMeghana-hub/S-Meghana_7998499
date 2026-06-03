// Event information

const eventName = "Music Night 2026";
const eventDate = "15 August 2026";

let availableSeats = 50;


// Display event details

function showEventDetails(){

    const details = `
        <p><strong>Event:</strong> ${eventName}</p>
        <p><strong>Date:</strong> ${eventDate}</p>
        <p><strong>Available Seats:</strong> ${availableSeats}</p>
    `;

    document.getElementById("eventInfo").innerHTML = details;
}


// Register user

function registerUser(){

    if(availableSeats > 0){

        availableSeats--;

        alert("Registration Successful!");

        showEventDetails();

    }
    else{

        alert("Sorry! No seats available.");

    }

}


// Cancel registration

function cancelRegistration(){

    availableSeats++;

    alert("Seat restored successfully!");

    showEventDetails();

}


// Initial display

showEventDetails();

console.log(
`Event Name: ${eventName},
Date: ${eventDate},
Seats: ${availableSeats}`
);