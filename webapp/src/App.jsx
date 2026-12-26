import { useCallback, useEffect, useState } from 'react'
import { call, ENTRY, withParams } from './api.js'

const TEXTS = {
  fr: { search: 'Rechercher par nom ou description', all: 'Tous les frameworks', recent: 'Plus récents', name: 'Nom', downloads: 'Plus téléchargés',
        total: 'modèle(s)', owner: 'Propriétaire', add: 'Ajouter', newModel: 'Nouveau modèle', description: 'Description', exportCsv: 'Exporter en CSV',
        confirm: 'Supprimer ce modèle et ses évaluations ?', empty: 'Aucun modèle ne correspond.', published: 'Publié le' },
  en: { search: 'Search by name or description', all: 'All frameworks', recent: 'Most recent', name: 'Name', downloads: 'Most downloaded',
        total: 'model(s)', owner: 'Owner', add: 'Add', newModel: 'New model', description: 'Description', exportCsv: 'Export as CSV',
        confirm: 'Delete this model and its evaluations?', empty: 'No matching model.', published: 'Published on' },
}
const FRAMEWORKS = ['pytorch', 'tensorflow', 'sklearn', 'xgboost', 'other']

export default function App() {
  const [lang, setLang] = useState('fr')
  const [home, setHome] = useState(null)
  const [users, setUsers] = useState([])
  const [filters, setFilters] = useState({ q: '', framework: '', sort: '-publishDate', limit: 5 })
  const [url, setUrl] = useState(null)
  const [page, setPage] = useState(null)
  const [error, setError] = useState('')
  const t = TEXTS[lang]
  const fail = e => setError(e.message)

  // 1. Point d'entrée : on y découvre les adresses des ressources
  useEffect(() => { call(ENTRY, lang).then(setHome).catch(fail) }, [lang])
  useEffect(() => {
    if (home) call(withParams(home._links.users.href, { sort: 'lastName', limit: 100 }), lang).then(p => setUsers(p.data)).catch(fail)
  }, [home, lang])

  // 2. Un filtre change : retour à la première page
  useEffect(() => {
    if (!home) return
    const timer = setTimeout(() => setUrl(withParams(home._links.models.href, filters)), 250)
    return () => clearTimeout(timer)
  }, [home, filters])

  const load = useCallback(() => {
    if (!url) return
    let active = true // ignore une réponse arrivée après un nouveau filtre
    call(url, lang).then(p => active && (setPage(p), setError(''))).catch(e => active && fail(e))
    return () => { active = false }
  }, [url, lang])
  useEffect(load, [load])

  const set = (key, value) => setFilters(f => ({ ...f, [key]: value }))

  async function remove(model) {
    if (!confirm(t.confirm)) return
    try { await call(model._links.delete, lang); load() } catch (e) { fail(e) }
  }

  async function add(event) {
    event.preventDefault()
    const form = event.target
    const { tags, ...model } = Object.fromEntries(new FormData(form))
    if (!model.description) delete model.description
    try {
      await call(page._links.create, lang, { body: { ...model, tags: tags.split(',') } })
      form.reset()
      load()
    } catch (e) { fail(e) }
  }

  async function exportCsv() {
    try {
      const blob = await call(url, lang, { accept: 'text/csv' })
      const a = Object.assign(document.createElement('a'), { href: URL.createObjectURL(blob), download: 'models.csv' })
      a.click()
      URL.revokeObjectURL(a.href)
    } catch (e) { fail(e) }
  }

  return (
    <main>
      <header>
        <h1>{home?.message ?? 'ML Registry'}</h1>
        <nav>{['fr', 'en'].map(l => <button key={l} className={l === lang ? 'on' : ''} onClick={() => setLang(l)}>{l.toUpperCase()}</button>)}</nav>
      </header>
      {error && <p className="error" role="alert">{error}</p>}

      <section className="filters">
        <input type="search" aria-label={t.search} placeholder={t.search} value={filters.q} onChange={e => set('q', e.target.value)} />
        <select aria-label="framework" value={filters.framework} onChange={e => set('framework', e.target.value)}>
          <option value="">{t.all}</option>{FRAMEWORKS.map(f => <option key={f}>{f}</option>)}
        </select>
        <select aria-label="sort" value={filters.sort} onChange={e => set('sort', e.target.value)}>
          <option value="-publishDate">{t.recent}</option><option value="name">{t.name}</option><option value="-downloads">{t.downloads}</option>
        </select>
        <button onClick={exportCsv} disabled={!page}>{t.exportCsv}</button>
      </section>

      {page && <>
        <p className="total">{page.total} {t.total}</p>
        {page.total === 0 && <p>{t.empty}</p>}
        <ul>{page.data.map(m => (
          <li key={m.id}>
            <div>
              <h2>{m.name} <small>v{m.version}</small></h2>
              <p>{m.description}</p>
              <p className="meta"><b>{m.framework}</b> · {t.owner} : {m.owner.firstName} {m.owner.lastName} · {t.published} {m.publishDateText} · ↓ {m.downloads}</p>
              {m.tags.map(tag => <span key={tag}>{tag}</span>)}
            </div>
            <button className="danger" title={m._links.delete.title} onClick={() => remove(m)}>✕</button>
          </li>))}
        </ul>
        <nav className="pages">{['first', 'prev', 'next', 'last'].map(rel => {
          const link = page._links[rel]
          return link && <button key={rel} onClick={() => setUrl(link.href)}>{link.title}</button>
        })}</nav>

        <form onSubmit={add}>
          <h2>{t.newModel}</h2>
          <input name="name" placeholder={t.name} minLength="3" maxLength="50" required />
          <input name="version" placeholder="1.0.0" pattern="\d+\.\d+\.\d+" required />
          <select name="framework">{FRAMEWORKS.map(f => <option key={f}>{f}</option>)}</select>
          <select name="owner" required>{users.map(u => <option key={u.id} value={u.id}>{u.firstName} {u.lastName}</option>)}</select>
          <input name="description" placeholder={t.description} minLength="6" />
          <input name="tags" placeholder="tags : nlp, vision" />
          <button>{t.add}</button>
        </form>
      </>}
    </main>
  )
}
