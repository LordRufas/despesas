function updateBar() {
  const value = document.getElementById('valueInput').value;
  const bar = document.getElementById('myBar');

  if (value >= 0 && value <= 100) {
    bar.style.width = value + '%';
    bar.textContent = value + '%';
  } else {
    alert('Enter a value between 0 and 100');
  }
}