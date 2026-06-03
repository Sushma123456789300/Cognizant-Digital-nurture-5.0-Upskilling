console.log("Welcome to the Community Portal");
window.onload = function () {
    alert("Page fully loaded!");
};
const eventName = "Community Cultural Fest";
const eventDate = "2026-06-10";

let availableSeats = 50;

let eventInfo = `Event: ${eventName} | Date: ${eventDate} | Seats: ${availableSeats}`;

console.log(eventInfo);



const events = [
  { name: "Cultural Fest", date: "2026-06-10", seats: 5, category: "cultural" },
  { name: "Sports Meet", date: "2026-07-01", seats: 10, category: "sports" },
  { name: "Food Festival", date: "2026-08-15", seats: 20, category: "food" }
];
function addEvent(name, date, seats, category) {
  events.push({ name, date, seats, category });
}
function isEventValid(event) {
  let today = new Date();
  let eventDate = new Date(event.date);

  if (eventDate < today || event.seats <= 0) {
    return false;
  } else {
    return true;
  }
}


function displayEvents() {
  let eventSection = document.getElementById("events");

  let output = "<h2>Available Events</h2><ul>";

  events.forEach(event => {
    if (isEventValid(event)) {
      output += `<li>${event.name} | Seats: ${event.seats}</li>`;
    }
  });

  output += "</ul>";

  eventSection.innerHTML = output;
}
displayEvents();

function registerUser(event) {
  try {
    if (event.seats <= 0) {
      throw "No seats available!";
    }

    event.seats--;
    showEventCards();
    console.log("Registered for: " + event.name);
    console.log("Seats left: " + event.seats);

  } catch (error) {
    console.log("Error: " + error);
  }
}
function filterEventsByCategory(category, callback) {
  let filtered = events.filter(event => event.category === category);

  callback(filtered);
}


function categoryCounter() {
  let count = 0;

  return function () {
    count++;
    return count;
  };
}
let culturalCount = categoryCounter();
let sportsCount = categoryCounter();
let foodCount = categoryCounter();




function displayFilteredEvents(list) {
  console.log("Filtered Events:");

  list.forEach(event => {
    console.log(event.name + " - " + event.category);
  });
}
filterEventsByCategory("sports", displayFilteredEvents);




console.log(culturalCount());
console.log(culturalCount());

class Event {
  constructor(name, date, seats, category) {
    this.name = name;
    this.date = date;
    this.seats = seats;
    this.category = category;
  }
}

Event.prototype.checkAvailability = function () {
  if (this.seats > 0) {
    return "Available";
  } else {
    return "Full";
  }
};

let event1 = new Event("Cultural Fest", "2026-06-10", 5, "cultural");
let event2 = new Event("Sports Meet", "2026-07-01", 0, "sports");

console.log(event1.name + " is " + event1.checkAvailability());
console.log(event2.name + " is " + event2.checkAvailability());

console.log("Event 1 Details:");

for (let [key, value] of Object.entries(event1)) {
  console.log(key + " : " + value);
}

addEvent("Music Night", "2026-09-10", 30, "music");
addEvent("Coding Workshop", "2026-10-05", 25, "workshop");
addEvent("Dance Show", "2026-11-01", 40, "music");

let musicEvents = events.filter(event => event.category === "music");

console.log("Music Events:");
console.log(musicEvents);

let eventCards = events.map(event => {
  return `Event: ${event.name} | Date: ${event.date} | Category: ${event.category}`;
});

console.log("Formatted Event Cards:");
console.log(eventCards);

let eventContainer = document.querySelector("#eventContainer");

function showEventCards() {

  eventContainer.innerHTML = "";

  events.forEach(event => {

    let card = document.createElement("div");

    card.innerHTML = `
      <h3>${event.name}</h3>
      <p>Date: ${event.date}</p>
      <p>Seats: ${event.seats}</p>
      <p>Category: ${event.category}</p>

      <button onclick="registerUser(events[${events.indexOf(event)}])">
      Register
      </button>

      <button onclick="cancelRegistration(events[${events.indexOf(event)}])">
      Cancel
      </button>

      <hr>
    `;

    eventContainer.appendChild(card);

  });
}

showEventCards();

function cancelRegistration(event) {

  event.seats++;

  showEventCards();

  console.log("Registration cancelled");

}
function filterByCategory() {

  let selected =
    document.getElementById("categoryFilter").value;

  console.log("Selected Category: " + selected);

}

function searchEvent() {

  let text =
    document.getElementById("searchBox").value;

  console.log("Searching: " + text);

}


const apiURL = "https://jsonplaceholder.typicode.com/posts";

function fetchEvents() {

  console.log("Loading events...");

  fetch(apiURL)

    .then(response => response.json())

    .then(data => {

      console.log("Events fetched successfully");

      console.log(data);

    })

    .catch(error => {

      console.log("Error fetching events");

      console.log(error);

    });

}

fetchEvents();

async function fetchEventsAsync() {

  document.getElementById("loading").style.display = "block";

  try {

    let response = await fetch(apiURL);

    let data = await response.json();

    console.log("Async/Await Events:");

    console.log(data);

  }

  catch(error) {

    console.log("Async Error:");

    console.log(error);

  }

  finally {

    document.getElementById("loading").style.display = "none";

  }

}

fetchEventsAsync();

function greetUser(name = "Guest") {

  console.log("Welcome " + name);

}

greetUser();

greetUser("Sushma");

let eventDetails = {
  name: "Music Night",
  date: "2026-09-10",
  seats: 30
};

let { name, date, seats } = eventDetails;

console.log(name);
console.log(date);
console.log(seats);

let clonedEvents = [...events];

let filteredEvents = clonedEvents.filter(event => event.category === "music");

console.log(filteredEvents);
let form = document.querySelector("#registrationForm");

form.addEventListener("submit", function(event) {

  event.preventDefault();

  let name = form.elements["name"].value;
  let email = form.elements["email"].value;
  let selectedEvent = form.elements["eventType"].value;
  console.log("Form submitted");
console.log("Name:", name);
console.log("Email:", email);
console.log("Selected Event:", selectedEvent);

  document.getElementById("nameError").innerHTML = "";
  document.getElementById("emailError").innerHTML = "";
  document.getElementById("eventError").innerHTML = "";

  let valid = true;

  if (name === "") {

    document.getElementById("nameError").innerHTML =
      "Name is required";

    valid = false;
  }

  if (email === "") {

    document.getElementById("emailError").innerHTML =
      "Email is required";

    valid = false;
  }

  if (selectedEvent === "") {

    document.getElementById("eventError").innerHTML =
      "Please select an event";

    valid = false;
  }

  if (valid) {

  document.getElementById("result").innerHTML =
    "Submitting...";

  setTimeout(() => {
    console.log("Sending data to server...");
    fetch("https://jsonplaceholder.typicode.com/posts", {

      method: "POST",

      headers: {
        "Content-Type": "application/json"
      },

      body: JSON.stringify({
        name: name,
        email: email,
        event: selectedEvent
      })

    })

    .then(response => response.json())

    .then(data => {

      document.getElementById("result").innerHTML =
        "✔ Registration Successful";

      console.log(data);

    })

    .catch(error => {

      document.getElementById("result").innerHTML =
        "❌ Submission Failed";

      console.log(error);

    });

  }, 2000);

}
});
$('#registerBtn').click(function () {
    console.log("Register button clicked (jQuery working)");
});

$('#hideEvents').click(function () {
    $('#eventContainer').fadeOut();
});

$('#showEvents').click(function () {
    $('#eventContainer').fadeIn();
});