import { createReadStream, readFileSync } from 'node:fs'
import { createServer } from 'node:http'
import { fileURLToPath } from 'node:url'

const dataPath = fileURLToPath(new URL('./students.json', import.meta.url))
const port = Number(process.env.PORT ?? 3001)

function sendJson(response, statusCode, value) {
  const payload = Buffer.from(JSON.stringify(value, null, 2))
  response.writeHead(statusCode, { 'Content-Type': 'application/json; charset=utf-8', 'Content-Length': payload.length })
  response.end(payload)
}

createServer((request, response) => {
  const url = new URL(request.url, `http://${request.headers.host}`)
  if (request.method !== 'GET') return sendJson(response, 405, { error: 'Only GET is supported.' })

  if (url.pathname === '/students-stream') {
    response.writeHead(200, { 'Content-Type': 'application/json; charset=utf-8' })
    return createReadStream(dataPath).pipe(response)
  }

  const students = JSON.parse(readFileSync(dataPath, 'utf8'))
  if (url.pathname === '/students') return sendJson(response, 200, students)

  const match = url.pathname.match(/^\/students\/(\d+)$/)
  if (match) {
    const student = students.find((item) => item.id === Number(match[1]))
    return student ? sendJson(response, 200, student) : sendJson(response, 404, { error: 'Student not found.' })
  }

  return sendJson(response, 404, { error: 'Route not found.' })
}).listen(port, '127.0.0.1', () => console.info(`Student Node server listening at http://127.0.0.1:${port}`))
