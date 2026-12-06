const API_BASE = "http://localhost:8080";

async function getJson(path) {
  const response = await fetch(`${API_BASE}${path}`);
  if (!response.ok) {
    throw new Error(`Request failed (${response.status})`);
  }
  return response.json();
}

function setStatus(text, type) {
  const el = document.getElementById("status");
  el.textContent = text;
  el.className = "status " + type;
}

async function loadItems() {
  const list = document.getElementById("items");
  list.innerHTML = "";
  setStatus("Loading…", "loading");

  try {
    const page = await getJson("/api/products?page=0&size=20");
    const rows = page.content;
    if (!Array.isArray(rows)) throw new Error("Unexpected list response");

    if (rows.length === 0) {
      setStatus("No items yet.", "empty");
      return;
    }
    setStatus("", "");

    for (const item of rows) {
      const li = document.createElement("li");
      li.textContent = `${item.id} — ${item.name}`;
      li.addEventListener("click", () => loadDetail(item.id));
      list.appendChild(li);
    }
  } catch (error) {
    setStatus(error.message, "error");
  }
}

async function loadDetail(id) {
  const detail = document.getElementById("detail");
  detail.innerHTML = "<p>Loading detail…</p>";

  try {
    const item = await getJson(`/api/products/${id}`);
    detail.innerHTML = `
      <h3>${item.name}</h3>
      <p><strong>ID:</strong> ${item.id}</p>
      <p><strong>Description:</strong> ${item.description || "—"}</p>
      <p><strong>Price:</strong> ₱${item.price?.toFixed(2) || "0.00"}</p>
      <p><strong>Stock:</strong> ${item.stock || 0} units</p>
      <button class="btn" onclick="clearDetail()">Close</button>
    `;
  } catch (err) {
    detail.innerHTML = `
      <p style="color:#9b2c2c"><strong>Not Found / Error:</strong> ${err.message}</p>
      <button class="btn" onclick="clearDetail()">Close</button>
    `;
  }
}

function clearDetail() {
  document.getElementById("detail").innerHTML = "<p>Click a product from the list.</p>";
}

document.addEventListener("DOMContentLoaded", loadItems);