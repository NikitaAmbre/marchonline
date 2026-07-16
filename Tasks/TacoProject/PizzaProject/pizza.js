document.addEventListener("DOMContentLoaded", () => {

    const pizzaData = [

        {
            id: 1,
            name: "BBQ Chicken Pizza",
            price: 499,
            rating: 4.6,
            image: "https://images.unsplash.com/photo-1513104890138-7c749659a591"
        },

        {
            id: 2,
            name: "Hawaiian Pizza",
            price: 399,
            rating: 4.0,
            image: "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38"
        },

        {
            id: 3,
            name: "Vegetarian Pizza",
            price: 349,
            rating: 4.2,
            image: "https://images.unsplash.com/photo-1594007654729-407eedc4be65"
        },

        {
            id: 4,
            name: "Pepperoni Pizza",
            price: 599,
            rating: 5.0,
            image: "https://images.unsplash.com/photo-1534308983496-4fabb1a015ee"
        },

        {
            id: 5,
            name: "Margherita Pizza",
            price: 299,
            rating: 4.8,
            image: "https://images.unsplash.com/photo-1604382355076-af4b0eb60143"
        },

        {
            id: 6,
            name: "Onion Pizza",
            price: 249,
            rating: 3.9,
            image: "https://images.unsplash.com/photo-1511689660979-10d2b1aada49"
        },

        {
            id: 7,
            name: "Garlic Pizza",
            price: 279,
            rating: 4.5,
            image: "https://images.unsplash.com/photo-1574071318508-1cdbab80d002"
        },

        {
            id: 8,
            name: "Cheesy Pizza",
            price: 449,
            rating: 4.7,
            image: "https://images.unsplash.com/photo-1541745537411-b8046dc6d66c"
        }
    ];

    const pizzaGrid = document.getElementById("pizza-grid");
    const searchInput = document.getElementById("pizza-search");

    function renderPizzas(items) {

        pizzaGrid.innerHTML = "";

        if(items.length === 0){

            pizzaGrid.innerHTML = `
                <h3 style="grid-column:1/-1;text-align:center;">
                    No Pizza Found 🍕
                </h3>
            `;
            return;
        }

        items.forEach(pizza => {

            const card = document.createElement("div");

            card.classList.add("pizza-card");

            card.innerHTML = `
                <img src="${pizza.image}" class="pizza-img">

                <div class="pizza-info">

                    <h3 class="pizza-name">
                        ${pizza.name}
                    </h3>

                    <div class="pizza-meta">

                        <span class="rating">
                            ⭐ ${pizza.rating}
                        </span>

                        <span class="price">
                            ₹${pizza.price}
                        </span>

                    </div>

                </div>
            `;

            card.addEventListener("click", () => {
                alert(`${pizza.name} selected!`);
            });

            pizzaGrid.appendChild(card);

        });
    }

    renderPizzas(pizzaData);

    searchInput.addEventListener("input", function(){

        const value = this.value.toLowerCase();

        const filtered = pizzaData.filter(pizza =>
            pizza.name.toLowerCase().includes(value)
        );

        renderPizzas(filtered);
    });

    const subscribeBtn = document.getElementById("subscribe-btn");
    const subscribeEmail = document.getElementById("subscribe-email");

    subscribeBtn.addEventListener("click", () => {

        const email = subscribeEmail.value.trim();

        if(email === ""){
            alert("Please enter email");
            return;
        }

        alert("Subscribed Successfully!");

        subscribeEmail.value = "";
    });

});