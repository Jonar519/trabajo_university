# Sistema de notificaciones universitarias

## Justificacion del patron
Se utiliza el patron Strategy para encapsular la logica de envio por canal. Cada medio (EMAIL, SMS, PUSH) implementa su propia estrategia de envio y el servicio selecciona la adecuada segun el canal de la notificacion. Esta decision favorece el principio Open/Closed porque permite agregar nuevos canales creando nuevas estrategias y fabricas sin modificar la logica central.

## Principios SOLID aplicados
- SRP: controlador, servicio, repositorio, mapper, estrategias y fabricas tienen responsabilidades separadas.
- OCP: nuevos canales se agregan mediante nuevas implementaciones de `NotificationSenderStrategy` y `NotificationFactory`.
- LSP: las subclases de `Notification` pueden usarse polimorficamente desde el servicio y el repositorio.
- ISP: las interfaces de estrategias, fabricas y servicio exponen solo lo necesario.
- DIP: `NotificationServiceImpl` depende de abstracciones e inyeccion de dependencias, no de clases concretas.

## Endpoints
- `POST /api/notifications`
- `GET /api/notifications`
- `POST /api/notifications/{code}/send`

## Ejemplos curl
```bash
curl -X POST http://localhost:8080/api/notifications \
  -H "Content-Type: application/json" \
  -d '{
    "code": "NOT-001",
    "recipient": "Juan Perez",
    "message": "Sus calificaciones del semestre han sido publicadas.",
    "channel": "EMAIL",
    "type": "GRADE_PUBLICATION",
    "emailAddress": "juan.perez@universidad.edu.co",
    "emailSubject": "Publicacion de calificaciones"
  }'
```

```bash
curl http://localhost:8080/api/notifications
```

```bash
curl -X POST http://localhost:8080/api/notifications/NOT-001/send
```

## Estructura por capas
- `controller`: expone la API REST.
- `service`: orquesta reglas de negocio.
- `repository`: acceso a datos con JPA.
- `model`: entidades y enums.
- `dto`: contratos de entrada y salida.
- `strategy`: envio por canal.
- `factory`: construccion de la entidad adecuada por canal.
- `exception`: manejo global de errores.
