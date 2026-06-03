const form =
document.getElementById(
    "registrationForm"
);

const loading =
document.getElementById(
    "loading"
);

const message =
document.getElementById(
    "message"
);

form.addEventListener(
    "submit",
    function(event){

        event.preventDefault();

        const userData = {

            name:
            document.getElementById(
                "name"
            ).value,

            email:
            document.getElementById(
                "email"
            ).value,

            eventName:
            document.getElementById(
                "event"
            ).value
        };

        loading.textContent =
        "Submitting registration...";

        message.textContent = "";



        // Simulate Server Delay

        setTimeout(() => {

            fetch(
            "https://jsonplaceholder.typicode.com/posts",
            {

                method:"POST",

                headers:{
                    "Content-Type":
                    "application/json"
                },

                body:
                JSON.stringify(
                    userData
                )

            })

            .then(response => {

                if(!response.ok){

                    throw new Error(
                        "Request Failed"
                    );

                }

                return response.json();

            })

            .then(data => {

                loading.textContent = "";

                message.style.color =
                "green";

                message.textContent =

                "✅ Registration Submitted Successfully!";

                console.log(data);

                form.reset();

            })

            .catch(error => {

                loading.textContent = "";

                message.style.color =
                "red";

                message.textContent =

                "❌ Registration Failed!";

                console.error(error);

            });

        },2000);

    }
);