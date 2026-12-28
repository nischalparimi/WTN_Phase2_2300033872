import { Component, useEffect, useRef, useState } from 'react'
import './App.css'

class ClassLifecycleDemo extends Component {
  componentDidMount() { console.info('Class lifecycle: componentDidMount') }
  componentDidUpdate(previousProps) {
    if (previousProps.value !== this.props.value) console.info('Class lifecycle: componentDidUpdate')
  }
  componentWillUnmount() { console.info('Class lifecycle: componentWillUnmount') }

  render() { return <p>Class component received “{this.props.value}”. Watch lifecycle logs in the browser console.</p> }
}

function HookLifecycleDemo({ value }) {
  useEffect(() => {
    console.info('Hook lifecycle: effect setup for', value)
    return () => console.info('Hook lifecycle: cleanup for', value)
  }, [value])
  return <p>Hook component received “{value}”. Watch setup and cleanup in the browser console.</p>
}

function App() {
  const [name, setName] = useState('')
  const [submittedName, setSubmittedName] = useState('No name submitted yet')
  const [showLifecycle, setShowLifecycle] = useState(true)
  const inputRef = useRef(null)

  function handleSubmit(event) {
    event.preventDefault()
    const value = inputRef.current.value.trim()
    setSubmittedName(value || 'Please enter a name')
  }

  return (
    <main className="page-shell">
      <header><p className="eyebrow">React Lab 04 · Events, Refs and Lifecycle</p><h1>Respond to the page</h1><p>Try each event and observe component lifecycle behavior.</p></header>
      <section className="panel">
        <h2>Focus, change, and submit</h2>
        <form onSubmit={handleSubmit}>
          <label htmlFor="student-name">Student name</label>
          <input id="student-name" ref={inputRef} value={name} onChange={(event) => setName(event.target.value)} placeholder="Type a name" />
          <div className="actions"><button type="button" onClick={() => inputRef.current.focus()}>Focus input</button><button type="submit">Submit name</button></div>
        </form>
        <p className="feedback">Controlled value: {name || 'empty'}</p>
        <p className="feedback">Submitted value read from ref: <strong>{submittedName}</strong></p>
      </section>
      <section className="panel lifecycle-panel">
        <div className="section-heading"><h2>Lifecycle</h2><button className="quiet-button" onClick={() => setShowLifecycle((visible) => !visible)}>{showLifecycle ? 'Unmount demos' : 'Mount demos'}</button></div>
        {showLifecycle ? <><ClassLifecycleDemo value={name || 'no input'} /><HookLifecycleDemo value={name || 'no input'} /></> : <p>Lifecycle demos are unmounted. Check the console for cleanup messages.</p>}
      </section>
      <p className="hint">Class lifecycle methods log mount, updates, and unmount. The Hook uses effect setup and cleanup for equivalent functional-component behavior.</p>
    </main>
  )
}

export default App
