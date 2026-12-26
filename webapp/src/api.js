const API = import.meta.env.VITE_API_URL ?? 'http://127.0.0.1:8081'

// L'application ne connaît que cette adresse : la suite vient des liens HATEOAS (_links)
export const ENTRY = `${API}/v2`

export async function call(link, lang, { body, accept = 'application/json' } = {}) {
  const { href, method = 'GET' } = typeof link === 'string' ? { href: link } : link
  const response = await fetch(href, {
    method,
    cache: 'no-cache', // le navigateur revalide avec l'ETag : 304 si rien n'a changé
    headers: { Accept: accept, 'Accept-Language': lang, ...(body && { 'Content-Type': 'application/json' }) },
    body: body && JSON.stringify(body),
  })
  if (!response.ok) throw new Error((await response.json()).message)
  if (response.status === 204) return null
  return accept === 'application/json' ? response.json() : response.blob()
}

export function withParams(href, params) {
  const url = new URL(href)
  Object.entries(params).forEach(([k, v]) => v && url.searchParams.set(k, v))
  return url.href
}
