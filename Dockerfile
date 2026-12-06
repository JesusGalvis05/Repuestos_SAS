# Alternativa con frontend incluido; la entrega académica usa backend/Dockerfile.
FROM node:24.13.1-alpine3.23 AS frontend
WORKDIR /web
COPY frontend/package.json frontend/package-lock.json ./
RUN npm ci
COPY frontend/ ./
RUN npm run build

FROM python:3.12.16-slim-bookworm
ENV PYTHONDONTWRITEBYTECODE=1 PYTHONUNBUFFERED=1 FRONTEND_DIST=/app/web PORT=8000
WORKDIR /app
COPY backend/requirements.lock ./
RUN pip install --no-cache-dir -r requirements.lock
COPY backend/app ./app
COPY backend/migrations ./migrations
COPY backend/alembic.ini ./
COPY --from=frontend /web/dist ./web
RUN useradd --create-home --uid 10001 jg
USER jg
EXPOSE 8000
CMD ["python", "-m", "app.deploy"]
