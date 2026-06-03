const form =
document.getElementById(
    "registrationForm"
);

form.addEventListener(
    "submit",
    function(event){

        // Prevent Form Refresh

        event.preventDefault();

        // Clear Old Errors

        document.getElementById(
            "nameError"
        ).textContent = "";

        document.getElementById(
            "emailError"
        ).textContent = "";

        document.getElementById(
            "eventError"
        ).textContent = "";

        document.getElementById(
            "successMessage"
        ).textContent = "";



        // Using form.elements

        const name =
        form.elements.username.value.trim();

        const email =
        form.elements.email.value.trim();

        const selectedEvent =
        form.elements.eventName.value;


        let isValid = true;


        // Name Validation

        if(name === ""){

            document.getElementById(
                "nameError"
            ).textContent =
            "Name is required";

            isValid = false;
        }


        // Email Validation

        if(email === ""){

            document.getElementById(
                "emailError"
            ).textContent =
            "Email is required";

            isValid = false;

        }
        else if(
            !email.includes("@")
        ){

            document.getElementById(
                "emailError"
            ).textContent =
            "Enter a valid email";

            isValid = false;
        }


        // Event Validation

        if(selectedEvent === ""){

            document.getElementById(
                "eventError"
            ).textContent =
            "Please select an event";

            isValid = false;
        }


        // Success

        if(isValid){

            document.getElementById(
                "successMessage"
            ).textContent =

            `Registration successful for ${selectedEvent}!`;

            form.reset();
        }

    }
);