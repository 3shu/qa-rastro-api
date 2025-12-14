# language: es
@authentication @logout
Característica: Cierre de sesión de usuarios en API Rastro
  Como usuario autenticado del sistema
  Quiero poder cerrar sesión
  Para proteger mi cuenta y terminar mi sesión activa

  Antecedentes:
    Dado que la API está disponible en el ambiente de "dev"

  @smoke @happy-path
  Escenario: Logout exitoso con sesión activa
    Dado estoy autenticado como "Admin"
    Cuando envío una solicitud de logout
    Entonces el código de respuesta debe ser 200
    Y la sesión debe cerrarse correctamente

  @regression @happy-path
  Esquema del escenario: Logout exitoso con diferentes roles
    Dado estoy autenticado como "<role>"
    Cuando envío una solicitud de logout
    Entonces el código de respuesta debe ser 200
    Y la sesión debe cerrarse correctamente

    Ejemplos:
      | role    |
      | Admin   |
      | Analyst |
      | Viewer  |

  @regression @non-happy-path
  Escenario: Logout fallido sin autenticación
    Dado que la API está disponible en el ambiente de "dev"
    Cuando envío una solicitud de logout
    Entonces el código de respuesta debe ser 401
    Y el mensaje debe indicar "Unauthorized"

  @regression @non-happy-path
  Escenario: Logout con token inválido
    Dado que la API está disponible en el ambiente de "dev"
    Cuando envío una solicitud de logout
    Entonces el código de respuesta debe ser 401
    Y el mensaje debe indicar "Invalid token"
