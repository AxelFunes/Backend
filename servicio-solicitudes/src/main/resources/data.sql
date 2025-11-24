-- Datos iniciales para servicio-solicitudes

INSERT INTO cliente (nombre, apellido, email)
VALUES ('Empresa A', 'S.A.', 'contacto@empresaa.com'),
       ('Cliente B', 'Gonzalez', 'cliente.b@example.com');

INSERT INTO contenedor (identificador, volumen, peso, estado, id_ubicacion)
VALUES ('CONT-0001', 10.5, 2500.0, 'PENDIENTE_TRANSPORTE', 2),
       ('CONT-0002', 12.0, 3000.0, 'PENDIENTE_TRANSPORTE', 2);

INSERT INTO solicitud (costo_estimado, tiempo_estimado_dias, costo_final, tiempo_final_dias, estado, id_contenedor,
                       id_cliente, ubicacion_origen, ubicacion_destino, id_ruta, id_tarifa)
VALUES (1500.0, 5, NULL, NULL, 'BORRADOR', 1, 1, '-34.6037,-58.3816', '-34.6158,-58.3772', NULL, 1),
       (800.0, 3, NULL, NULL, 'BORRADOR', 2, 2, '-34.5580,-58.4250', '-34.6000,-58.4000', NULL, 1);

