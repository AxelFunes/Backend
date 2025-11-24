-- Datos iniciales para servicio-flota

INSERT INTO transportista (id, nombre, apellido, telefono)
VALUES (1, 'Juan', 'Pérez', '+549111234567'),
       (2, 'María', 'Gómez', '+549116543210');

INSERT INTO camion (id, patente, capacidad_peso, capacidad_volumen, disponible, costo_base_km,
                    consumo_combustible_promedio,
                    id_transportista)
VALUES (1, 'ABC123', 10000.0, 50.0, TRUE, 10.0, 8.5, 1),
       (2, 'DEF456', 8000.0, 40.0, TRUE, 9.0, 9.0, 2);

