// Validación en el navegador: lo mismo que comprueba IncidenciasServlet,
// pero sin esperar al servidor.
const formulario = document.querySelector('#nueva');
const titulo = document.querySelector('#titulo');
const error = document.querySelector('#error');

formulario.addEventListener('submit', function (evento) {
    if (titulo.value.trim().length < 3) {
        evento.preventDefault();
        error.textContent = 'El título necesita al menos 3 letras.';
        titulo.focus();
    }
});
