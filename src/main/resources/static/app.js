document.querySelectorAll('.delete').forEach(form => form.addEventListener('submit', event => { if (!confirm('Delete this vehicle?')) event.preventDefault(); }));
const summary = document.querySelector('#fleet-summary');
if (summary) fetch('/api/summary').then(response => response.json()).then(data => { summary.textContent = `${data.total} vehicles | ${data.available} enabled for rental`; }).catch(() => {});
