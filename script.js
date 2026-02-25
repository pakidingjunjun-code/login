document.getElementById('form').addEventListener('submit', loginUser);

function loginUser(event) {
  event.preventDefault(); // prevent page reload

  const correctUsername = 'admin';
  const correctPassword = '1234';

  const username = document.getElementById('username').value;
  const password = document.getElementById('password').value;
  const error = document.getElementById('error');

  if (username === correctUsername && password === correctPassword) {
    alert('Login successful!');
    window.location.href = 'calendar.html';
  } else {
    error.textContent = 'Invalid username or password';
  }
}

