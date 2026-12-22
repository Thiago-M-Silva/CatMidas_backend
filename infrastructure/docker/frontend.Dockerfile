# syntax=docker/dockerfile:1

# Build stage
FROM node:24-alpine AS build
WORKDIR /app

COPY frontend/web-app/package.json frontend/web-app/package-lock.json ./
RUN npm ci

COPY frontend/web-app/ ./
RUN npm run build

# Runtime stage
FROM nginx:stable-alpine AS runtime

COPY infrastructure/config/nginx.conf /etc/nginx/conf.d/default.conf
COPY --from=build /app/dist/browser /usr/share/nginx/html

EXPOSE 80

HEALTHCHECK --interval=30s --timeout=5s --start-period=10s --retries=3 \
  CMD wget -qO- http://localhost:80/ || exit 1

CMD ["nginx", "-g", "daemon off;"]
