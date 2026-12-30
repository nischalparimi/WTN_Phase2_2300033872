import { mkdir } from 'node:fs/promises'
import { resolve } from 'node:path'
import { chromium } from 'playwright-core'

const baseUrl = process.env.CAPSTONE_FRONTEND_URL || 'http://127.0.0.1:5173'
const edgePath = process.env.EDGE_EXECUTABLE_PATH || 'C:\\Program Files (x86)\\Microsoft\\Edge\\Application\\msedge.exe'
const screenshotDir = resolve('screenshots')
await mkdir(screenshotDir, { recursive: true })

const browser = await chromium.launch({ headless: true, executablePath: edgePath, args: ['--no-sandbox'] })
const page = await browser.newPage({ viewport: { width: 1440, height: 1000 }, deviceScaleFactor: 1 })
page.setDefaultTimeout(20000)

async function capture(name) {
  await page.screenshot({ path: resolve(screenshotDir, name), fullPage: true })
  console.log(`Captured ${name}`)
}

async function signIn(email, password, expectedRole, file) {
  if (!email || !password) throw new Error(`Screenshot login settings missing for ${expectedRole}`)
  await page.goto(`${baseUrl}/login`, { waitUntil: 'networkidle' })
  await page.getByLabel('Email address').fill(email)
  await page.getByLabel('Password').fill(password)
  await page.getByRole('button', { name: /sign in/i }).click()
  await page.waitForURL('**/dashboard')
  await page.getByRole('heading', { level: 1 }).waitFor()
  await capture(file)
}

try {
  await page.goto(baseUrl, { waitUntil: 'networkidle' })
  await page.getByRole('heading', { name: /better food starts/i }).waitFor()
  await capture('00-landing.png')

  await signIn(process.env.CAPSTONE_CUSTOMER_EMAIL, process.env.CAPSTONE_CUSTOMER_PASSWORD, 'Customer', '01-customer-dashboard.png')
  await page.goto(`${baseUrl}/marketplace`, { waitUntil: 'networkidle' })
  await page.getByRole('heading', { name: 'The marketplace' }).waitFor()
  await page.getByText(/phase6 organic beans/i).waitFor()
  await capture('02-customer-marketplace.png')
  await page.goto(`${baseUrl}/orders`, { waitUntil: 'networkidle' })
  await page.getByRole('heading', { name: 'My orders' }).waitFor()
  await capture('03-customer-orders.png')

  await page.evaluate(() => { localStorage.removeItem('agri-session') })
  await signIn(process.env.CAPSTONE_FARMER_EMAIL, process.env.CAPSTONE_FARMER_PASSWORD, 'Farmer', '04-farmer-dashboard.png')
  await page.goto(`${baseUrl}/inventory`, { waitUntil: 'networkidle' })
  await page.getByRole('heading', { name: 'Inventory' }).waitFor()
  await page.getByText(/phase6 organic beans/i).waitFor()
  await capture('05-farmer-inventory.png')

  await page.evaluate(() => { localStorage.removeItem('agri-session') })
  await signIn(process.env.CAPSTONE_ADMIN_EMAIL, process.env.CAPSTONE_ADMIN_PASSWORD, 'Admin', '06-admin-dashboard.png')
  await page.goto(`${baseUrl}/categories`, { waitUntil: 'networkidle' })
  await page.getByRole('heading', { name: 'Categories' }).waitFor()
  await capture('07-admin-categories.png')
  await page.goto(`${baseUrl}/payments`, { waitUntil: 'networkidle' })
  await page.getByRole('heading', { name: 'Payment monitoring' }).waitFor()
  await capture('08-admin-payments.png')
} finally {
  await browser.close()
}
