#!/usr/bin/env bash
set -euo pipefail

./gradlew \
  :backend:contracts:contract-auth-api:syncGeneratedContracts \
  :backend:contracts:contract-core-api:syncGeneratedContracts \
  :backend:contracts:contract-admin-api:syncGeneratedContracts
