-- SCRIPT PARA VERIFICAR DATOS DEL DASHBOARD
-- Ejecutar para diagnosticar por qué no se muestran los huéspedes

USE bd_proyecto_reserva;

-- 1. VERIFICAR QUE EXISTEN LAS TABLAS
SELECT 'VERIFICANDO TABLAS:' as mensaje;
SHOW TABLES;

-- 2. VERIFICAR DATOS EN CADA TABLA
SELECT 'VERIFICANDO DATOS:' as mensaje;

SELECT 'TIPOS DE HABITACIÓN:' as tabla, COUNT(*) as cantidad FROM tipo_habitacion
UNION ALL
SELECT 'USUARIOS:' as tabla, COUNT(*) as cantidad FROM usuario
UNION ALL
SELECT 'HABITACIONES:' as tabla, COUNT(*) as cantidad FROM habitacion
UNION ALL
SELECT 'HUÉSPEDES:' as tabla, COUNT(*) as cantidad FROM huesped
UNION ALL
SELECT 'RESERVAS:' as tabla, COUNT(*) as cantidad FROM reserva;

-- 3. VERIFICAR ESTRUCTURA DE RESERVAS
SELECT 'ESTRUCTURA DE RESERVAS:' as mensaje;
SELECT 
    id_reserva,
    fecha_checkin,
    fecha_checkout,
    id_habitacion,
    id_huesped,
    id_empleado,
    monto_total,
    fecha_registro
FROM reserva 
LIMIT 5;

-- 4. VERIFICAR RESERVAS ACTIVAS (HOY)
SELECT 'RESERVAS ACTIVAS HOY:' as mensaje;
SELECT 
    r.id_reserva,
    r.fecha_checkin,
    r.fecha_checkout,
    r.id_huesped,
    h.nombres as huesped_nombre,
    r.id_habitacion,
    hab.nombre_tematica as habitacion_nombre
FROM reserva r
JOIN huesped h ON r.id_huesped = h.id_huesped
JOIN habitacion hab ON r.id_habitacion = hab.id_habitacion
WHERE CURDATE() BETWEEN r.fecha_checkin AND r.fecha_checkout;

-- 5. VERIFICAR HUÉSPEDES CON RESERVAS ACTIVAS
SELECT 'HUÉSPEDES CON RESERVAS ACTIVAS:' as mensaje;
SELECT DISTINCT
    h.id_huesped,
    h.nombres,
    h.apellidos,
    COUNT(r.id_reserva) as reservas_activas
FROM huesped h
JOIN reserva r ON h.id_huesped = r.id_huesped
WHERE CURDATE() BETWEEN r.fecha_checkin AND r.fecha_checkout
GROUP BY h.id_huesped, h.nombres, h.apellidos;

-- 6. VERIFICAR RELACIONES ENTRE TABLAS
SELECT 'VERIFICANDO RELACIONES:' as mensaje;

-- Verificar que las reservas tienen huéspedes válidos
SELECT 'RESERVAS SIN HUÉSPEDES VÁLIDOS:' as mensaje;
SELECT COUNT(*) as reservas_sin_huesped
FROM reserva r
LEFT JOIN huesped h ON r.id_huesped = h.id_huesped
WHERE h.id_huesped IS NULL;

-- Verificar que las reservas tienen habitaciones válidas
SELECT 'RESERVAS SIN HABITACIONES VÁLIDAS:' as mensaje;
SELECT COUNT(*) as reservas_sin_habitacion
FROM reserva r
LEFT JOIN habitacion h ON r.id_habitacion = h.id_habitacion
WHERE h.id_habitacion IS NULL;

-- 7. VERIFICAR FECHAS DE RESERVAS
SELECT 'VERIFICANDO FECHAS:' as mensaje;
SELECT 
    'Reservas con fechas pasadas' as tipo,
    COUNT(*) as cantidad
FROM reserva 
WHERE fecha_checkout < CURDATE()
UNION ALL
SELECT 
    'Reservas activas hoy' as tipo,
    COUNT(*) as cantidad
FROM reserva 
WHERE CURDATE() BETWEEN fecha_checkin AND fecha_checkout
UNION ALL
SELECT 
    'Reservas futuras' as tipo,
    COUNT(*) as cantidad
FROM reserva 
WHERE fecha_checkin > CURDATE();

-- 8. VERIFICAR DATOS DE PRUEBA
SELECT 'DATOS DE PRUEBA:' as mensaje;
SELECT 
    'Primera reserva' as info,
    MIN(fecha_checkin) as fecha_min,
    MAX(fecha_checkout) as fecha_max
FROM reserva
UNION ALL
SELECT 
    'Última reserva' as info,
    MIN(fecha_checkin) as fecha_min,
    MAX(fecha_checkout) as fecha_max
FROM reserva;

-- 9. VERIFICAR QUE NO HAY DATOS DUPLICADOS
SELECT 'VERIFICANDO DUPLICADOS:' as mensaje;
SELECT 
    'Huéspedes duplicados' as tipo,
    COUNT(*) as cantidad
FROM (
    SELECT dni, COUNT(*) as cnt
    FROM huesped
    GROUP BY dni
    HAVING cnt > 1
) duplicados;

-- 10. RESUMEN FINAL
SELECT 'RESUMEN FINAL:' as mensaje;
SELECT 
    'Total Huéspedes' as metric,
    COUNT(*) as valor
FROM huesped
UNION ALL
SELECT 
    'Total Reservas' as metric,
    COUNT(*) as valor
FROM reserva
UNION ALL
SELECT 
    'Huéspedes Activos Hoy' as metric,
    COUNT(DISTINCT r.id_huesped) as valor
FROM reserva r
WHERE CURDATE() BETWEEN r.fecha_checkin AND r.fecha_checkout
UNION ALL
SELECT 
    'Habitaciones Ocupadas Hoy' as metric,
    COUNT(DISTINCT r.id_habitacion) as valor
FROM reserva r
WHERE CURDATE() BETWEEN r.fecha_checkin AND r.fecha_checkout;

