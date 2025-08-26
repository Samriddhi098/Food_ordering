const form = document.getElementById('loginForm');
const msg = document.getElementById('msg');


  form.addEventListener('submit', async (e) => {
    e.preventDefault();

    const formData = new FormData(form);
    const email = formData.get('email');
    const password = formData.get('password');

    try {
      const res = await fetch('/api/users/login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ email, password })
      });

      const data = await res.json();

      if (res.ok) {
        // ✅ Show success message in green
          // ✅ If backend sends message, show it, else show default text
             msg.textContent = data.message || "Login successful!";
             msg.style.color = "green";

             // ✅ Redirect after short delay
             setTimeout(() => {
               window.location.href = "index.html"; // or dashboard.html
             }, 1500);

           } else {
             const errorData = await res.json();

             // ❌ Show error message in red
             msg.textContent = errorData.message || "Invalid email or password";
             msg.style.color = "red";
           }

         } catch (err) {
           msg.textContent = "Server error, please try again later.";
           msg.style.color = "red";
           console.error(err);
         }
       });

