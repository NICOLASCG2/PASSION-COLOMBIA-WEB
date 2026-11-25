<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registro exitoso - Passion Colombia</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

    <header>
        <h1>Passion Colombia</h1>
        <p>Descubre la magia de Colombia</p>
    </header>

    <main>
        <section class="contenedor">
            <h2>¡Cliente registrado correctamente!</h2>

            <h3>Información del cliente</h3>

            <p><strong>Nombre:</strong> ${nombre}</p>
            <p><strong>Apellido:</strong> ${apellido}</p>
            <p><strong>Celular:</strong> ${celular}</p>
            <p><strong>Correo electrónico:</strong> ${correo}</p>
            <p><strong>Interés:</strong> ${interes}</p>

            <a href="clientes">Registrar otro cliente</a>
        </section>
    </main>

    <footer>
        <p>© 2026 Passion Colombia</p>
    </footer>

</body>
</html>