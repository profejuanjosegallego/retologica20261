-- Partidos de ejemplo del Mundial. Se cargan solos al arrancar la app.
-- Hay partidos FINALIZADOS (para la tabla), EN_JUEGO y PROGRAMADOS.

INSERT INTO partido (grupo, equipo_local, equipo_visitante, bandera_local, bandera_visitante, goles_local, goles_visitante, estado) VALUES
('Grupo A', 'Argentina', 'Mexico',   '🇦🇷', '🇲🇽', 2, 0, 'FINALIZADO'),
('Grupo A', 'Brasil',    'Croacia',  '🇧🇷', '🇭🇷', 4, 1, 'FINALIZADO'),
('Grupo A', 'Argentina', 'Brasil',   '🇦🇷', '🇧🇷', 1, 1, 'EN_JUEGO'),
('Grupo A', 'Mexico',    'Croacia',  '🇲🇽', '🇭🇷', 0, 0, 'PROGRAMADO'),

('Grupo B', 'Espana',    'Alemania', '🇪🇸', '🇩🇪', 3, 3, 'FINALIZADO'),
('Grupo B', 'Francia',   'Japon',    '🇫🇷', '🇯🇵', 5, 0, 'FINALIZADO'),
('Grupo B', 'Espana',    'Francia',  '🇪🇸', '🇫🇷', 0, 0, 'PROGRAMADO'),
('Grupo B', 'Alemania',  'Japon',    '🇩🇪', '🇯🇵', 2, 1, 'EN_JUEGO');
