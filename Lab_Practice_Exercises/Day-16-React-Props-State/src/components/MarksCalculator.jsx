import { useState } from 'react'

function MarksCalculator({ initialMarks }) {
  const [marks, setMarks] = useState(initialMarks)
  const total = marks.reduce((sum, mark) => sum + Number(mark), 0)
  const average = marks.length ? total / marks.length : 0
  const updateMark = (index, value) => setMarks((current) => current.map((mark, itemIndex) => itemIndex === index ? value : mark))

  return (
    <div className="marks-calculator">
      <div className="marks-inputs">{marks.map((mark, index) => <label key={index}>Subject {index + 1}<input type="number" min="0" max="100" value={mark} onChange={(event) => updateMark(index, event.target.value)} /></label>)}</div>
      <p>Total <strong>{total}</strong> / {marks.length * 100}</p>
      <p>Average <strong>{average.toFixed(1)}%</strong></p>
      <p className={average >= 40 ? 'pass-status' : 'fail-status'}>{average >= 40 ? 'Pass' : 'Fail'}</p>
    </div>
  )
}

export default MarksCalculator
