// ============================================================
//  Tres tarjetas con los numeros generales del Mundial.
//  Recibe el objeto "estadisticas" desde App (por props).
// ============================================================
export default function Estadisticas({ estadisticas }) {
  return (
    <section className="max-w-5xl mx-auto px-4 grid grid-cols-3 gap-3 md:gap-5 mb-10">
      <Tarjeta valor={estadisticas.partidosFinalizados} color="text-green-300" texto="Partidos jugados" />
      <Tarjeta valor={estadisticas.totalGoles} color="text-yellow-300" texto="Goles totales" />
      <Tarjeta valor={estadisticas.totalGoleadas} color="text-pink-300" texto="Goleadas" />
    </section>
  )
}

// Tarjeta individual (componente pequeno reutilizable)
function Tarjeta({ valor, color, texto }) {
  return (
    <div className="bg-white/10 backdrop-blur rounded-2xl p-4 md:p-6 text-center border border-white/10 shadow-xl">
      <div className={`text-3xl md:text-5xl font-extrabold ${color}`}>{valor}</div>
      <div className="text-xs md:text-sm text-slate-300 mt-1">{texto}</div>
    </div>
  )
}
