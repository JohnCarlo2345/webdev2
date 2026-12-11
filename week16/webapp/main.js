let csrfToken = null;

async function getCsrfToken() {
    const res = await fetch("/api/csrf", { credentials: "same-origin" });
    csrfToken = await res.json();
}

async function loadItems() {
    await getCsrfToken();
    try {
        const res = await fetch("/api/items", { credentials: "same-origin" });
        const items = await res.json();
        const div = document.getElementById("itemList");
        div.innerHTML = "";
        items.forEach(i => {
            div.innerHTML += `<p>${i.name}</p>`;
        });
    } catch (err) {
        console.log("Not authorized");
    }
}

async function createNewItem() {
    await getCsrfToken();
    const nameInput = document.getElementById("itemNameInput");
    await fetch("/api/items", {
        method: "POST",
        credentials: "same-origin",
        headers: {
            "Content-Type": "application/json",
            [csrfToken.headerName]: csrfToken.token
        },
        body: JSON.stringify({ name: nameInput.value })
    });
    nameInput.value = "";
    loadItems();
}

async function doLogout() {
    await getCsrfToken();
    await fetch("/logout", {
        method: "POST",
        credentials: "same-origin",
        headers: {
            [csrfToken.headerName]: csrfToken.token
        }
    });
    location.reload();
}

getCsrfToken();
loadItems();
