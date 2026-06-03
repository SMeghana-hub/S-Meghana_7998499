$(document).ready(function(){

    // Register Button

    $('#registerBtn').click(function(){

        alert(
            "Successfully Registered for Music Festival 2026!"
        );

    });


    // Fade Out

    $('#hideBtn').click(function(){

        $('#eventCard').fadeOut(1000);

    });


    // Fade In

    $('#showBtn').click(function(){

        $('#eventCard').fadeIn(1000);

    });

});