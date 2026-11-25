<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Passion Colombia - Iniciar sesión</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>

    <header>
        <h1>Passion Colombia</h1>
        <p>Inicia sesión para continuar</p>
    </header>

    <main>
        <section class="contenedor">

            <h2>Iniciar sesión</h2>

            <p style="color: red;">${error}</p>

            <form action="login" method="POST">

                <label for="correo">Correo electrónico</label>
                <input type="email" id="correo" name="correo"
                       placeholder="Ingresa tu correo" required>

                <label for="clave">Contraseña</label>
                <input type="password" id="clave" name="clave"
                       placeholder="Ingresa tu contraseña" required>

                <br><br>

                <button type="submit" style="width: 100%;">
                    Iniciar sesión
                </button>

            </form>

        </section>
    </main>

</body>
</html>