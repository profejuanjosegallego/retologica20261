# Front del Mundial (React + Tailwind)

Interfaz hecha con **React + Vite + Tailwind v4**. Consume la API de
Spring Boot (`/api/partidos`, `/api/tabla`, `/api/estadisticas`).

## Como trabajar (modo desarrollo)

Necesitas **DOS terminales** abiertas a la vez:

**Terminal 1 — el back (Spring Boot, puerto 8080):**

```bash
cd backend
mvn spring-boot:run
```

**Terminal 2 — el front (React, puerto 5173):**

```bash
cd frontend
npm install     # solo la primera vez
npm run dev
```

Luego abre el navegador en **http://localhost:5173**

Vite reenvia automaticamente las peticiones `/api` al back (puerto 8080),
asi que todo funciona junto. Ademas, al guardar un archivo `.jsx` la
pagina se recarga sola.

## Generar la version final (un solo servidor)

```bash
cd frontend
npm run build
```

Esto crea la version compilada dentro de `../backend/src/main/resources/static`,
para que Spring Boot la sirva directamente en **http://localhost:8080**
(ya no haria falta Vite).
