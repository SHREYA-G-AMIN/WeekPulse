export function PulseGraphic({ compact = false }) {
  const days = ["M", "T", "W", "T", "F", "S", "S"];
  return (
    <div className={`pulse-graphic ${compact ? "compact" : ""}`} aria-hidden="true">
      <svg viewBox="0 0 760 220" role="presentation">
        <defs>
          <linearGradient id="pulseGlow" x1="0" x2="1">
            <stop offset="0" stopColor="#d9f56d" stopOpacity=".2" />
            <stop offset=".45" stopColor="#d9f56d" />
            <stop offset="1" stopColor="#72d6a0" />
          </linearGradient>
          <filter id="softGlow"><feGaussianBlur stdDeviation="5" result="blur"/><feMerge><feMergeNode in="blur"/><feMergeNode in="SourceGraphic"/></feMerge></filter>
        </defs>
        <path className="pulse-ghost" d="M20 142 C82 142 84 95 136 95 S196 150 245 150 S298 62 350 62 S406 130 460 130 S520 90 568 90 S632 135 740 104" />
        <path className="pulse-path" pathLength="1" d="M20 142 C82 142 84 95 136 95 S196 150 245 150 S298 62 350 62 S406 130 460 130 S520 90 568 90 S632 135 740 104" />
        <circle className="pulse-runner" r="7" filter="url(#softGlow)"><animateMotion dur="5s" repeatCount="indefinite" path="M20 142 C82 142 84 95 136 95 S196 150 245 150 S298 62 350 62 S406 130 460 130 S520 90 568 90 S632 135 740 104" /></circle>
      </svg>
      <div className="day-track">{days.map((day, index) => <span key={index} style={{ "--delay": `${index * .08}s` }}>{day}</span>)}</div>
      {!compact && <div className="pulse-caption"><span>MONDAY</span><strong>Momentum, visualised.</strong><span>SUNDAY</span></div>}
    </div>
  );
}

export function AmbientGrid() {
  return <div className="ambient-grid" aria-hidden="true"><i/><i/><i/></div>;
}
