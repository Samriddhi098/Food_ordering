const form = document.getElementById('signupForm');
const msg = document.getElementById('msg');

form.addEventListener('submit', async (e) => {
  e.preventDefault();

  const formData = new FormData(form);
  const name = formData.get('name');
  const email = formData.get('email');
  const password = formData.get('password');
  const confirmPassword = formData.get('confirmPassword');

  if (password !== confirmPassword) {
    msg.textContent = "Passwords do not match!";
    return;
  }

  try {
    const res = await fetch('/api/users', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ name, email, password })
    });

    if (res.ok) {
      const user = await res.json();
      msg.textContent = `Welcome, ${user.name}! Account created successfully.`;
      form.reset();
    } else {
      msg.textContent = "Sign up failed. Try again.";
    }
  } catch (err) {
    msg.textContent = "Network error. Please try later.";
  }
});
