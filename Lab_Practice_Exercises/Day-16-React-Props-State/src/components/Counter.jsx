import { useState } from 'react'

function Counter() {
  const [count, setCount] = useState(0)
  return <div className="counter"><output aria-live="polite">{count}</output><div><button onClick={() => setCount((value) => value - 1)}>Decrease</button><button onClick={() => setCount((value) => value + 1)}>Increase</button><button className="quiet-button" onClick={() => setCount(0)}>Reset</button></div></div>
}

export default Counter
