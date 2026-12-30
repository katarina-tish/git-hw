const products = {
    mug: { name: "Кружка", price: 990 },
    notebook: { name: "Блокнот", price: 350 }
};
const page = document.body.dataset.page;

function getCart() {
    return JSON.parse(sessionStorage.getItem("cart") || "[]");
}

function saveCart(cart) {
    sessionStorage.setItem("cart", JSON.stringify(cart));
}

if (page === "login") {
    document.getElementById("login-form").addEventListener("submit", function (event) {
        event.preventDefault();
        const username = document.getElementById("username").value;
        const password = document.getElementById("password").value;
        if (username === "student" && password === "demo123") {
            sessionStorage.setItem("loggedIn", "true");
            window.location.href = "catalog.html";
        } else {
            document.getElementById("login-error").hidden = false;
        }
    });
} else if (sessionStorage.getItem("loggedIn") !== "true") {
    window.location.replace("login.html");
} else if (page === "catalog") {
    document.getElementById("cart-count").textContent = getCart().length;
    for (const id of Object.keys(products)) {
        document.getElementById("add-" + id).addEventListener("click", function () {
            const cart = getCart();
            if (!cart.includes(id)) {
                cart.push(id);
                saveCart(cart);
            }
            document.getElementById("cart-count").textContent = cart.length;
            document.getElementById("catalog-message").textContent = "Товар добавлен";
        });
    }
} else if (page === "cart") {
    function renderCart() {
        const cart = getCart();
        const items = document.getElementById("cart-items");
        items.replaceChildren();
        let total = 0;
        for (const id of cart) {
            const product = products[id];
            if (!product) continue;
            const item = document.createElement("article");
            item.className = "cart-item";
            const name = document.createElement("span");
            name.className = "item-name";
            name.textContent = product.name;
            const price = document.createElement("span");
            price.textContent = product.price + " ₽";
            const remove = document.createElement("button");
            remove.id = "remove-" + id;
            remove.textContent = "Удалить";
            remove.addEventListener("click", function () {
                saveCart(getCart().filter(value => value !== id));
                renderCart();
            });
            item.append(name, price, remove);
            items.append(item);
            total += product.price;
        }
        document.getElementById("empty-cart").hidden = cart.length !== 0;
        document.getElementById("cart-total").textContent = total + " ₽";
    }
    renderCart();
}
