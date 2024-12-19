# Deploying Nexora CRM

## Option A: any server with Docker

```bash
cp .env.example .env          # then fill in AUTH_SECRET and the rest
mkdir secrets                 # put the Firebase service-account key here as firebase.json
docker compose up --build -d
```

Open http://your-server:5174. Put it behind HTTPS (for example Caddy or an nginx reverse proxy with Let's Encrypt) before real use.

