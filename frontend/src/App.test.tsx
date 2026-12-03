// @vitest-environment jsdom

import { cleanup, render, screen, within } from '@testing-library/react'
import { afterEach, expect, it } from 'vitest'
import { App } from './App'

afterEach(cleanup)

it('presents the Areté starter in a main landmark', () => {
  render(<App />)

  const main = within(screen.getByRole('main'))
  expect(main.getByRole('heading', { level: 1, name: 'Areté' })).toBeDefined()
  expect(main.getByText('Base inicial de la aplicación.')).toBeDefined()
})
