const API = '/api';

// --- CATEGORIES ---
async function loadCategories() {
  const res = await fetch(`${API}/categories`);
  const data = await res.json();
  const list = document.getElementById('catList');
  const select = document.getElementById('itemCat');
  
  list.innerHTML = '';
  select.innerHTML = '<option value="">-- Select Category --</option>';
  
  data.forEach(c => {
    list.innerHTML += `
      <div class="item">
        <strong>${c.name}</strong>
        <button class="edit" onclick="editCat(${c.id}, '${c.name}')">Edit</button>
        <button class="del" onclick="delCat(${c.id})">Delete</button>
      </div>`;
    select.innerHTML += `<option value="${c.id}">${c.name}</option>`;
  });
}

document.getElementById('catForm').addEventListener('submit', async e => {
  e.preventDefault();
  const name = document.getElementById('catName').value;
  await fetch(`${API}/categories`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ name })
  });
  e.target.reset();
  loadCategories();
});

window.editCat = async function(id, name) {
  const newName = prompt('Enter new name:', name);
  if (!newName) return;
  await fetch(`${API}/categories/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ name: newName })
  });
  loadCategories();
};

window.delCat = async function(id) {
  if (!confirm('Delete this category?')) return;
  await fetch(`${API}/categories/${id}`, { method: 'DELETE' });
  loadCategories();
};

// --- ITEMS ---
async function loadItems() {
  const res = await fetch(`${API}/items`);
  const data = await res.json();
  const list = document.getElementById('itemList');
  list.innerHTML = '';
  data.forEach(i => {
    list.innerHTML += `
      <div class="item">
        <strong>${i.name}</strong> — ${i.description || 'No description'}
        <em>(${i.category?.name || 'Unknown'})</em>
        <button class="edit" onclick="editItem(${i.id}, '${i.name}', '${i.description || ''}', ${i.category?.id})">Edit</button>
        <button class="del" onclick="delItem(${i.id})">Delete</button>
      </div>`;
  });
}

document.getElementById('itemForm').addEventListener('submit', async e => {
  e.preventDefault();
  const name = document.getElementById('itemName').value;
  const desc = document.getElementById('itemDesc').value;
  const catId = parseInt(document.getElementById('itemCat').value);
  
  await fetch(`${API}/items`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ name, description: desc, category: { id: catId } })
  });
  e.target.reset();
  loadItems();
});

window.editItem = async function(id, name, desc, catId) {
  const newName = prompt('New name:', name);
  if (!newName) return;
  const newDesc = prompt('New description:', desc);
  const newCat = parseInt(prompt('New category ID:', catId));
  await fetch(`${API}/items/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ name: newName, description: newDesc, category: { id: newCat } })
  });
  loadItems();
};

window.delItem = async function(id) {
  if (!confirm('Delete this item?')) return;
  await fetch(`${API}/items/${id}`, { method: 'DELETE' });
  loadItems();
};

// Load on start
loadCategories();
loadItems();
