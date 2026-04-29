FROM node:20-bookworm AS build

WORKDIR /workspace/hospital-manage/hospital-ui-admin-vue3
COPY hospital-manage/hospital-ui-admin-vue3/ ./

RUN corepack enable && corepack prepare pnpm@10.31.0 --activate
RUN pnpm install --frozen-lockfile
RUN pnpm rebuild esbuild
RUN pnpm build:local

FROM nginx:1.27-alpine

COPY hospital-manage-xxl/docker/nginx/default.conf /etc/nginx/conf.d/default.conf
COPY --from=build /workspace/hospital-manage/hospital-ui-admin-vue3/dist /usr/share/nginx/html

EXPOSE 80
