# language: es
@authentication @login
Característica: Autenticación de usuarios en API Rastro
  Como usuario del sistema
  Quiero poder iniciar sesión con mis credenciales
  Para acceder a las funcionalidades protegidas de la API

  Antecedentes:
    Dado que la API está disponible en el ambiente de "dev"
    Y existen usuarios registrados en el sistema

  @smoke @happy-path
  Escenario: Login exitoso con credenciales válidas
    Dado que tengo credenciales válidas para el usuario "admin_test"
    Cuando envío una solicitud POST a "/auth/login" con las credenciales
    Entonces el código de respuesta debe ser 200
    Y el response debe contener un token de acceso válido
    Y el response debe contener un token de refresco válido
    Y el token debe contener la información del usuario
    Y guardo el token para futuras solicitudes

  @regression @happy-path
  Esquema del escenario: Login exitoso con diferentes roles
    Dado que tengo credenciales válidas para el rol "<role>"
    Cuando envío una solicitud POST a "/auth/login" con las credenciales
    Entonces el código de respuesta debe ser 200
    Y el token debe contener el rol "<role>"
    Y el usuario debe tener los permisos correspondientes al rol

    Ejemplos:
      | role    |
      | Admin   |
      | Analyst |
      | Viewer  |

  @regression @non-happy-path
  Escenario: Login fallido con contraseña incorrecta
    Dado que tengo un usuario válido "admin_test"
    Y uso una contraseña incorrecta
    Cuando envío una solicitud POST a "/auth/login" con las credenciales
    Entonces el código de respuesta debe ser 401
    Y el mensaje de error debe ser "Invalid credentials"
    Y no debe retornar ningún token

  @regression @non-happy-path
  Esquema del escenario: Login fallido con datos inválidos
    Dado que tengo datos de login con "<field>" igual a "<value>"
    Cuando envío una solicitud POST a "/auth/login" con los datos
    Entonces el código de respuesta debe ser <status>
    Y el mensaje de error debe contener "<error_message>"

    Ejemplos:
      | field    | value                    | status | error_message        |
      | username |                          | 400    | username is required |
      | password |                          | 400    | password is required |
      | username | nonexistent@test.com     | 401    | Invalid credentials  |
      | username | ' OR '1'='1              | 400    | Invalid format       |
      | password | <script>alert()</script> | 400    | Invalid format       |

  @security @non-happy-path
  Escenario: Protección contra ataques de fuerza bruta
    Dado que tengo un usuario válido "admin_test"
    Cuando intento iniciar sesión 5 veces con contraseña incorrecta
    Entonces el código de respuesta debe ser 429
    Y el mensaje debe indicar "Too many attempts"
    Y la cuenta debe bloquearse temporalmente

  @security @non-happy-path
  Escenario: Login con cuenta desactivada
    Dado que tengo credenciales de un usuario desactivado
    Cuando envío una solicitud POST a "/auth/login" con las credenciales
    Entonces el código de respuesta debe ser 403
    Y el mensaje debe indicar "Account is inactive"
