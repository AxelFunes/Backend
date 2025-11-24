-- Inserts iniciales para ubicaciones, depósitos, rutas, tramos y estadías en el servicio de logística
INSERT INTO ubicacion (id, tipo, direccion, latitud, longitud)
VALUES (1, 'DEPOSITO', 'Av. Hipólito Yrigoyen 325, X5000 Córdoba', -31.423053891476, -64.18654153500863),
       (2, 'ORIGEN', 'Maestro M. Lopez esq, Cruz Roja Argentina S/N, Córdoba', -31.441289588106876, -64.19315049813741),
       (3, 'DESTINO', 'X5000 Córdoba', -31.417267527675914, -64.1838807836191),
       (4, 'DEPOSITO', 'Av. Vélez Sarsfield 361, X5000JJD Córdoba', -31.419559891915878, -64.1883647468862);

INSERT INTO deposito (id, nombre, direccion, latitud, longitud, costo_diario, id_ubicacion)
VALUES (1, 'Depósito Buen Pastor', 'Av. Hipólito Yrigoyen 325, X5000 Córdoba', -31.423053891476, -64.18654153500863,
        100.0, 1),
       (2, 'Depósito Patio Olmos', 'Av. Vélez Sarsfield 361, X5000JJD Córdoba', -31.419559891915878, -64.1883647468862,
        80.0, 4);

INSERT INTO ruta (id, id_ubicacion_origen, id_ubicacion_destino)
VALUES (1, 2, 3);


