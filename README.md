# Ring + Reitit + Swagger POC

Proves Ring and Reitit can coexist where Reitit handles only route matching/dispatch, Ring owns all middleware, and Swagger is integrated.

## Architecture

```
HTTP request
  → wrap-content-type   (Ring, outermost)
  → wrap-catch          (Ring)
  → wrap-json-response  (Ring)
  → wrap-json-body      (Ring)
  → wrap-not-found      (Ring, turns nil → 404)
  → reitit-ring/routes
      → swagger-ui handler      (/swagger-ui/*)
      → reitit-ring/ring-handler
          → GET  /api/swagger.json
          → GET  /api/items
          → POST /api/items
          → GET  /api/items/:id
```

No `:middleware` in Reitit route data — all middleware is Ring.

`wrap-not-found` must be the innermost middleware (closest to reitit) so it can intercept the `nil` reitit returns for unmatched routes before any outer middleware tries to process the response.

## Run

```bash
clj -M:run
```

## Endpoints

```bash
curl http://localhost:3000/api/items
curl -XPOST -H 'Content-Type: application/json' -d '{"name":"Widget","price":9.99}' http://localhost:3000/api/items
curl http://localhost:3000/api/items/1
curl http://localhost:3000/api/swagger.json
open http://localhost:3000/swagger-ui/index.html
```

## File Structure

```
src/ring_reitit_poc/
├── core.clj          # http-kit server, -main
├── routes.clj        # reitit router + swagger-ui handler
├── routing.clj       # Ring middleware stack
└── handlers/
    └── items.clj     # route handlers, in-memory atom store
```
