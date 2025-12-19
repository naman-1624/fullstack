
// LOAD PROJECTS
fetch("http://localhost:8080/api/projects")
.then(res => res.json())
.then(data => {
    document.getElementById("projects").innerHTML =
        data.map(p => `
            <div class="card">
                <img src="${p.image}">
                <h3>${p.name}</h3>
                <p>${p.description}</p>
                <button>Read More</button>
            </div>
        `).join("");
});

// LOAD CLIENTS
fetch("http://localhost:8080/api/clients")
.then(res => res.json())
.then(data => {
    document.getElementById("clients").innerHTML =
        data.map(c => `
            <div class="card">
                <img src="${c.image}">
                <p>${c.description}</p>
                <b>${c.name}</b><br>
                <small>${c.designation}</small>
            </div>
        `).join("");
});

// CONTACT FORM
document.getElementById("contactForm").onsubmit = function(e) {
    e.preventDefault();

    fetch("http://localhost:8080/api/contact", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            fullName: name.value,
            email: email.value,
            mobile: mobile.value,
            city: city.value
        })
    });

    alert("Contact Submitted");
    this.reset();
};

// NEWSLETTER
function subscribe() {
    fetch("http://localhost:8080/api/subscribe", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            email: newsletterEmail.value
        })
    });

    alert("Subscribed Successfully");
}
