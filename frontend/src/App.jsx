import { useEffect, useState } from 'react'
import Estadisticas from './components/Estadisticas.jsx'
import TarjetaPartido from './components/TarjetaPartido.jsx'
import TablaPosiciones from './components/TablaPosiciones.jsx'

// ============================================================
//  COMPONENTE PRINCIPAL
//  ---------------------
//  Igual que el HTML viejo: solo PINTA en pantalla lo que envia
//  el servidor de Spring (el controlador). Toda la logica de
//  futbol vive en Java, en la capa de servicio.
//
//  React guarda los datos en "estado" (useState) y los vuelve a
//  pedir cada 5 segundos (useEffect + setInterval).
// ============================================================
export default function App() {
  const [partidos, setPartidos] = useState([])
  const [tabla, setTabla] = useState([])
  const [estadisticas, setEstadisticas] = useState({
    partidosFinalizados: 0,
    totalGoles: 0,
    totalGoleadas: 0,
  })

  // Pide los tres conjuntos de datos a la API al mismo tiempo
  async function cargarTodo() {
    const [resPartidos, resTabla, resEstadisticas] = await Promise.all([
      fetch('/api/partidos'),
      fetch('/api/tabla'),
      fetch('/api/estadisticas'),
    ])
    setPartidos(await resPartidos.json())
    setTabla(await resTabla.json())
    setEstadisticas(await resEstadisticas.json())
  }

  // Suma un gol y vuelve a cargar todo para refrescar la pantalla
  async function anotarGol(id, equipo) {
    await fetch(`/api/partidos/${id}/gol?equipo=${equipo}`, { method: 'POST' })
    await cargarTodo()
  }

  // Carga inicial + refresco automatico cada 5 segundos
  useEffect(() => {
    cargarTodo()
    const intervalo = setInterval(cargarTodo, 5000)
    return () => clearInterval(intervalo) // se limpia al salir
  }, [])

  return (
    <div className="cancha min-h-screen text-white">
      {/* ENCABEZADO */}
      <header className="text-center pt-10 pb-6 px-4">
        <h1 className="text-4xl md:text-6xl font-extrabold tracking-tight">
          ⚽{' '}
          <span className="bg-gradient-to-r from-yellow-300 via-green-300 to-blue-300 bg-clip-text text-transparent">
            MUNDIAL EN VIVO
          </span>
        </h1>
        <p className="text-slate-300 mt-2 text-sm md:text-base">
          Marcadores de futbol en tiempo real · Logica de Programacion
        </p>
      </header>

      {/* ESTADISTICAS GENERALES */}
      <Estadisticas estadisticas={estadisticas} />

      <main className="max-w-5xl mx-auto px-4 pb-16 grid lg:grid-cols-2 gap-8">
        {/* PARTIDOS */}
        <section>
          <h2 className="text-2xl font-bold mb-4 flex items-center gap-2">
            📺 Partidos
          </h2>
          <div className="space-y-4">
            {partidos.map((p) => (
              <TarjetaPartido key={p.id} partido={p} onGol={anotarGol} />
            ))}
          </div>
        </section>

        {/* TABLA DE POSICIONES */}
        <section>
          <h2 className="text-2xl font-bold mb-4 flex items-center gap-2">
            🏆 Tabla de posiciones
          </h2>
          <TablaPosiciones tabla={tabla} />
        </section>
      </main>

      <footer className="text-center text-slate-400 text-xs pb-8">
        Hecho con Spring Boot + React + Tailwind · Capas: modelo · repositorio · servicio · controlador
      </footer>
    </div>
  )
}
