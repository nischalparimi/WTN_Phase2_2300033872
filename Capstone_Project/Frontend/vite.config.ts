import { defineConfig } from 'vitest/config'
import react from '@vitejs/plugin-react'

const gatewayProxy = { target: 'http://localhost:8088', changeOrigin: true }

export default defineConfig({
  plugins: [react()],
  server: { proxy: { '/api': gatewayProxy } },
  preview: { proxy: { '/api': gatewayProxy } },
  test: { environment: 'jsdom', setupFiles: './src/testSetup.ts', clearMocks: true },
})
