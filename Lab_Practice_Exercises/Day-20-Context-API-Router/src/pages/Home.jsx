import { Link } from 'react-router'

function Home() {
  return <section className="page-card"><p className="eyebrow">React Lab 07 · Context API and Router</p><h1>Student portal</h1><p>Explore public pages, then sign in to open the protected student dashboard.</p><Link className="primary-link" to="/students">Open student dashboard</Link></section>
}

export default Home
