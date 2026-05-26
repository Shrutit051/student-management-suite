function loadVolunteers() {

    // Create XMLHttpRequest object
    var xhr = new XMLHttpRequest();

    // Configure it
    xhr.open("GET", "469_assi3.xml", true);

    // When response is received
    xhr.onreadystatechange = function() {

        if (xhr.readyState === 4 && xhr.status === 200) {

            var xmlDoc = xhr.responseXML;

            var volunteers = xmlDoc.getElementsByTagName("volunteer");

            var output = "";

            for (var i = 0; i < volunteers.length; i++) {

                var name = volunteers[i]
                    .getElementsByTagName("name")[0]
                    .textContent;

                var dob = volunteers[i]
                    .getElementsByTagName("dob")[0]
                    .textContent;

                var email = volunteers[i]
                    .getElementsByTagName("email")[0]
                    .textContent;

                output += `
                    <div class="volunteer-card">
                        <h3>${name}</h3>
                        <p><strong>DOB:</strong> ${dob}</p>
                        <p><strong>Email:</strong> ${email}</p>
                    </div>
                `;
            }

            document.getElementById("output").innerHTML = output;
        }
    };

    // Send request
    xhr.send();
}
