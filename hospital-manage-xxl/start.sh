#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")"

compose() {
  if command -v docker-compose >/dev/null 2>&1; then
    docker-compose "$@"
  else
    docker compose "$@"
  fi
}

build=false
pull=false
for arg in "$@"; do
  case "$arg" in
    --build) build=true ;;
    --pull) pull=true ;;
    *) echo "Unknown argument: $arg" >&2; exit 2 ;;
  esac
done

if [ "$pull" = true ]; then
  compose -f docker-compose.yml pull
fi

if [ "$build" = true ]; then
  compose -f docker-compose.yml build
fi

compose -f docker-compose.yml up -d
compose -f docker-compose.yml ps
