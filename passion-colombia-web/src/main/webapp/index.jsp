
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Passion Colombia - Registro</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
    <header>
        <h1>Passion Colombia</h1>
        <p style="color: red;">${error}</p>
        <p>Descubre la magia de Colombia</p>
    </header>

    <main>
        <section class="contenedor">
            <h2>Registro de usuario</h2>

            <form action="clientes" method="POST">

    <label for="nombre">Nombre</label>
    <input type="text" id="nombre" name="nombre"
           placeholder="Ingresa el nombre" required>

    <label for="apellido">Apellido</label>
    <input type="text" id="apellido" name="apellido"
           placeholder="Ingresa el apellido" required>

    <label for="celular">Celular</label>
    <input type="tel" id="celular" name="celular"
           placeholder="Ingresa el celular" required>

    <label for="correo">Correo electrónico</label>
    <input type="email" id="correo" name="correo"
           placeholder="ejemplo@correo.com">

    <label for="interes">Interés del cliente</label>
    <input type="text" id="interes" name="interes"
           placeholder="¿Qué producto o servicio le interesa?">

    <br><br>

    <button type="submit" style="width: 100%;">
        Registrar cliente
    </button>

</form>
            <p style="text-align: center; margin-top: 20px;">
                Explora destinos increíbles y vive nuevas experiencias.
            </p>
        </section>
    </main>

    <footer>
        <p>© 2026 Passion Colombia</p>
    </footer>
</body>
</html>