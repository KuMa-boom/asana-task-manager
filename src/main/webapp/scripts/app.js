fetch('/api/tasks')
  .then(res => res.json())
  .then(data => {
    const container = document.getElementById('task-list');
    container.innerHTML = data.map(t => `<p>${t.title} - ${t.status}</p>`).join('');
  });
