// ============================================================
//  Tabla de posiciones. Recibe el arreglo "tabla" desde App.
//  Si esta vacia (los ejercicios aun no estan resueltos) muestra
//  un mensaje invitando a completarlos.
// ============================================================
export default function TablaPosiciones({ tabla }) {
  return (
    <div className="bg-white/10 backdrop-blur rounded-2xl border border-white/10 overflow-hidden shadow-xl">
      <table className="w-full text-sm">
        <thead className="bg-white/10 text-slate-200">
          <tr>
            <th className="py-3 px-2 text-left">Equipo</th>
            <th className="py-3 px-1" title="Partidos jugados">PJ</th>
            <th className="py-3 px-1" title="Ganados">G</th>
            <th className="py-3 px-1" title="Empatados">E</th>
            <th className="py-3 px-1" title="Perdidos">P</th>
            <th className="py-3 px-1" title="Diferencia de goles">DG</th>
            <th className="py-3 px-2 text-yellow-300" title="Puntos">Pts</th>
          </tr>
        </thead>
        <tbody>
          {tabla.map((fila, indice) => (
            <FilaEquipo key={fila.equipo} fila={fila} indice={indice} />
          ))}
        </tbody>
      </table>

      {tabla.length === 0 && (
        <div className="p-6 text-center text-slate-300 text-sm">
          Aun no hay datos. <br />
          Completa el <b>EJERCICIO 1 y 2</b> en <code>PartidoServicio.java</code> 😉
        </div>
      )}
    </div>
  )
}

// Una fila de la tabla (un equipo)
function FilaEquipo({ fila, indice }) {
  const medalla = indice === 0 ? '🥇' : indice === 1 ? '🥈' : indice === 2 ? '🥉' : indice + 1
  const signo = fila.diferenciaGoles > 0 ? '+' : ''

  return (
    <tr className="border-t border-white/5 hover:bg-white/5">
      <td className="py-2 px-2 text-left">
        <span className="text-slate-400 mr-1">{medalla}</span>
        {fila.bandera} <span className="font-semibold">{fila.equipo}</span>
      </td>
      <td className="text-center">{fila.partidosJugados}</td>
      <td className="text-center text-green-300">{fila.ganados}</td>
      <td className="text-center text-slate-300">{fila.empatados}</td>
      <td className="text-center text-red-300">{fila.perdidos}</td>
      <td className="text-center">{signo}{fila.diferenciaGoles}</td>
      <td className="text-center font-extrabold text-yellow-300">{fila.puntos}</td>
    </tr>
  )
}
