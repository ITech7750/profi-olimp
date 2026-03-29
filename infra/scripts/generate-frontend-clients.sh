#!/usr/bin/env bash
set -euo pipefail

./gradlew \
  :backend:contracts:contract-auth-api:syncFrontendClient \
  :backend:contracts:contract-core-api:syncFrontendClient \
  :backend:contracts:contract-admin-api:syncFrontendClient
