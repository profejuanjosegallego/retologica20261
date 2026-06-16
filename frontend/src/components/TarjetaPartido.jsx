// ============================================================
//  Tarjeta de UN partido: banderas, marcador, estado, goleada
//  y los dos botones "+ Gol".
//
//  Recibe:
//    - partido : los datos del partido (incluye "resultado" y
//                "goleada", que los calcula el servicio en Java)
//    - onGol   : funcion que avisa a App para sumar un gol
// ============================================================
export default function TarjetaPartido({ partido: p, onGol }) {
  const enVivo = p.estado === 'EN_JUEGO'
  const finalizado = p.estado === 'FINALIZADO'

  // Resalta en verde al equipo que va ganando (dato del servicio)
  const claseLocal = p.resultado === 'LOCAL' ? 'text-green-300' : 'text-white'
  const claseVisitante = p.resultado === 'VISITANTE' ? 'text-green-300' : 'text-white'

  return (
    <div className="bg-white/10 backdrop-blur rounded-2xl p-4 border border-white/10 shadow-xl">
      <div className="flex justify-between items-center mb-3">
        <span className="text-xs text-slate-300 font-semibold">{p.grupo}</span>
        <span className="flex items-center gap-2">
          <EtiquetaEstado enVivo={enVivo} finalizado={finalizado} />
          {p.goleada && (
            <span className="bg-pink-500/30 text-pink-200 text-[10px] px-2 py-0.5 rounded-full font-bold">
              GOLEADA 🔥
            </span>
          )}
        </span>
      </div>

      <div className="flex items-center justify-between gap-2">
        <div className="flex-1 text-center">
          <div className="text-3xl">{p.banderaLocal}</div>
          <div className={`${claseLocal} font-semibold text-sm mt-1`}>{p.equipoLocal}</div>
        </div>
        <div className="text-center px-2">
          <div className="text-4xl font-extrabold tracking-wider">
            {p.golesLocal} <span className="text-slate-400">-</span> {p.golesVisitante}
          </div>
        </div>
        <div className="flex-1 text-center">
          <div className="text-3xl">{p.banderaVisitante}</div>
          <div className={`${claseVisitante} font-semibold text-sm mt-1`}>{p.equipoVisitante}</div>
        </div>
      </div>

      <div className="flex gap-2 mt-4">
        <button
          onClick={() => onGol(p.id, 'local')}
          className="flex-1 bg-green-500/80 hover:bg-green-500 active:scale-95 transition rounded-xl py-2 text-sm font-bold"
        >
          + Gol {p.banderaLocal}
        </button>
        <button
          onClick={() => onGol(p.id, 'visitante')}
          className="flex-1 bg-blue-500/80 hover:bg-blue-500 active:scale-95 transition rounded-xl py-2 text-sm font-bold"
        >
          + Gol {p.banderaVisitante}
        </button>
      </div>
    </div>
  )
}

// Pequena etiqueta segun el estado del partido
function EtiquetaEstado({ enVivo, finalizado }) {
  if (enVivo) {
    return <span className="en-vivo text-red-400 font-bold text-xs">🔴 EN VIVO</span>
  }
  if (finalizado) {
    return <span className="text-slate-400 text-xs font-semibold">FINAL</span>
  }
  return <span className="text-blue-300 text-xs font-semibold">⏰ PROGRAMADO</span>
}
