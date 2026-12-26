import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// Port fixe : c'est l'origine autorisée par le CORS de l'API
export default defineConfig({ plugins: [react()], server: { port: 5173, strictPort: true } })
