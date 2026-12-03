import { mkdtemp, rm } from 'node:fs/promises'
import { tmpdir } from 'node:os'
import { join } from 'node:path'
import { createServer, type ViteDevServer } from 'vite'
import { expect, it } from 'vitest'

it('serves the Spanish Areté page and its React entry in development', async () => {
  const cacheDir = await mkdtemp(join(tmpdir(), 'arete-vite-test-'))
  let server: ViteDevServer | undefined

  try {
    server = await createServer({ cacheDir, server: { host: '127.0.0.1' } })
    await server.listen()
    const url = server.resolvedUrls?.local[0]
    if (!url) throw new Error('Vite did not expose a local URL')

    const page = await fetch(url)
    expect(page.status).toBe(200)
    expect(page.headers.get('content-type')).toContain('text/html')
    const html = await page.text()
    expect(html).toContain('<html lang="es">')
    expect(html).toContain('<title>Areté</title>')
    const entry = '/src/main.tsx'
    expect(html).toContain(`<script type="module" src="${entry}"></script>`)

    const script = await fetch(new URL(entry, url))
    expect(script.status).toBe(200)
    expect(script.headers.get('content-type')).toContain('javascript')

    // Follow the React import as a browser would, so optimization finishes before teardown.
    const reactImport = (await script.text()).match(/from\s+["']([^"']*\/react\.js(?:\?[^"']+)?)["']/)?.[1]
    if (!reactImport) throw new Error('Vite did not resolve the React import')
    const react = await fetch(new URL(reactImport, url))
    expect(react.status).toBe(200)
    expect(react.headers.get('content-type')).toContain('javascript')
    await react.text()
  } finally {
    try {
      await server?.close()
    } finally {
      await rm(cacheDir, { recursive: true, force: true })
    }
  }
})
