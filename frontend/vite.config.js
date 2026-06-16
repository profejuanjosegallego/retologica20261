import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'
import tailwindcss from '@tailwindcss/vite'

// ============================================================
//  Configuracion de Vite (el servidor de desarrollo de React)
// ============================================================
//  - El plugin de React permite usar JSX y recarga en caliente.
//  - El plugin de Tailwind activa las clases de estilo.
//  - El "proxy" hace que cualquier peticion que empiece por /api
//    se reenvie al servidor de Spring Boot (puerto 8080). Asi el
//    front (puerto 5173) y el back se comunican sin problemas.
//
//  Para produccion, "npm run build" genera la carpeta que Spring
//  Boot sirve desde src/main/resources/static (ver "outDir").
// ============================================================
export default defineConfig({
  plugins: [react(), tailwindcss()],
  server: {
    port: 5173,
    proxy: {
      '/api': 'http://localhost:8080',
    },
  },
  build: {
    outDir: '../backend/src/main/resources/static',
    emptyOutDir: true,
  },
})
