<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>MiniIncidencias</title>
    <link rel="stylesheet" href="estilos.css">
    <script src="incidencias.js" defer></script>
</head>
<body>
    <header>
        <h1>MiniIncidencias</h1>
        <p>Las incidencias del aula, en un solo sitio</p>
    </header>
    <main>
        <form id="nueva" action="incidencias" method="post">
            <label for="titulo">Nueva incidencia</label>
            <input type="text" id="titulo" name="titulo" maxlength="100"
                   placeholder="Por ejemplo: el ratón del puesto 5 no va">
            
            <label for="aula">Aula</label>
            <input type ="text" id="aula" name="aula" maxlength ="20" required>
            <button type="submit">Añadir</button>
        </form>
        <p id="error" class="error" role="alert">
            <c:if test="${param.error == 'titulo'}">El título necesita al menos 3 letras.</c:if>
        </p>
        <table>
            <tr>
                <th>Nº</th>
                <th>Incidencia</th>
                <<th>Aula</th>
                
            <c:forEach var="i" items="${incidencias}">
                <tr>
                    <td>${i.id}</td>
                    <td><c:out value="${i.titulo}"/></td>
                    <td><c:out value="${i.aula}"/></td>
                  
                    
                </tr>
            </c:forEach>
        </table>
        
        <p class="total">Hay ${incidencias.size()} incidencias</p>
    </main>
</body>
</html>
