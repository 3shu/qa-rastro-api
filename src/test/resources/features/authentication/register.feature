# language: es
@authentication @register
Característica: Registro de nuevos usuarios en API Rastro
  Como administrador del sistema
  Quiero poder registrar nuevos usuarios
  Para que puedan acceder a la API

  Antecedentes:
    Dado que la API está disponible en el ambiente de "dev"

  @smoke @happy-path
  Escenario: Registro exitoso de nuevo usuario
    Dado que tengo datos válidos para registrar un nuevo usuario
    Cuando envío una solicitud POST a "/auth/register" con los datos
    Entonces el código de respuesta debe ser 201
    Y el response debe contener el ID del usuario creado
    Y el usuario debe estar activo

  @regression @happy-path @csv-data
  Esquema del escenario: Registro exitoso con diferentes roles
    Dado cargo datos de registro desde "users.csv" para el escenario "<scenario>"
    Cuando envío una solicitud POST a "/auth/register" con los datos
    Entonces el código de respuesta debe ser 201
    Y el response debe contener el ID del usuario creado

    Ejemplos:
      | scenario            |
      | happy_path_admin    |
      | happy_path_analyst  |

  @regression @non-happy-path @csv-data
  Esquema del escenario: Registro fallido con datos inválidos
    Dado cargo datos de registro desde "users.csv" para el escenario "<scenario>"
    Cuando envío una solicitud POST a "/auth/register" con los datos
    Entonces el código de respuesta debe ser <expected_status>
    Y el mensaje de error debe contener "<error_keyword>"

    Ejemplos:
      | scenario         | expected_status | error_keyword |
      | invalid_email    | 400             | email         |
      | missing_password | 400             | password      |
      | weak_password    | 400             | password      |

  @regression @non-happy-path @csv-data
  Escenario: Registro fallido con email duplicado
    Dado cargo datos de registro desde "users.csv" para el escenario "duplicate_email"
    Cuando envío una solicitud POST a "/auth/register" con los datos
    Entonces el código de respuesta debe ser 409
    Y el mensaje debe indicar "already exists"

  @security @non-happy-path @csv-data
  Esquema del escenario: Protección contra ataques de inyección
    Dado cargo datos de registro desde "users.csv" para el escenario "<scenario>"
    Cuando envío una solicitud POST a "/auth/register" con los datos
    Entonces el código de respuesta debe ser 400
    Y el mensaje debe indicar "Invalid"

    Ejemplos:
      | scenario      |
      | sql_injection |
      | xss_attack    |
