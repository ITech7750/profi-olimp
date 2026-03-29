#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"

normalize_feature_slug() {
  echo "$1" \
    | tr '[:upper:]' '[:lower:]' \
    | sed -E 's/[^a-z0-9]+/-/g; s/^-+//; s/-+$//; s/-+/-/g'
}

to_pascal_case() {
  local slug="$1"
  awk -F- '{for (i = 1; i <= NF; i++) printf toupper(substr($i,1,1)) substr($i,2)}' <<<"$slug"
}

feature_var() {
  local key="$1"
  local raw_name="$2"
  local slug
  local class_name
  slug="$(normalize_feature_slug "$raw_name")"
  class_name="$(to_pascal_case "$slug")"

  case "$key" in
    slug) echo "$slug" ;;
    class) echo "$class_name" ;;
    package) echo "${slug//-/}" ;;
    table) echo "${slug//-/_}" ;;
    title) echo "${slug//-/ }" ;;
    plural) echo "${slug}s" ;;
    feature_id) echo "${slug//-/_}_id" ;;
    feature_id_field)
      local pkg="${slug//-/}"
      echo "${pkg}Id"
      ;;
    *)
      echo "Unknown key: $key" >&2
      return 1
      ;;
  esac
}

render_template() {
  local src="$1"
  local dest="$2"
  local raw_name="$3"
  local slug class_name package_name table_name title plural feature_id feature_id_field upper_name

  slug="$(feature_var slug "$raw_name")"
  class_name="$(feature_var class "$raw_name")"
  package_name="$(feature_var package "$raw_name")"
  table_name="$(feature_var table "$raw_name")"
  title="$(feature_var title "$raw_name")"
  plural="$(feature_var plural "$raw_name")"
  feature_id="$(feature_var feature_id "$raw_name")"
  feature_id_field="$(feature_var feature_id_field "$raw_name")"
  upper_name="$(echo "$slug" | tr '[:lower:]-' '[:upper:]_')"

  mkdir -p "$(dirname "$dest")"

  sed \
    -e "s/{{FeatureName}}/${class_name}/g" \
    -e "s/{{feature_package}}/${package_name}/g" \
    -e "s/{{table_name}}/${table_name}/g" \
    -e "s/{{aggregate_table}}/${table_name}/g" \
    -e "s/{{feature_title}}/${title}/g" \
    -e "s/{{feature_plural}}/${plural}/g" \
    -e "s/{{feature_id}}/${feature_id}/g" \
    -e "s/{{aggregate_id}}/${feature_id}/g" \
    -e "s/{{featureIdField}}/${feature_id_field}/g" \
    -e "s/{{read_model_table}}/${table_name}_rm/g" \
    -e "s/{{child_table}}/${table_name}_item/g" \
    -e "s/{{child_id}}/${table_name}_item_id/g" \
    -e "s/{{left_table}}/${table_name}/g" \
    -e "s/{{left_id}}/${feature_id}/g" \
    -e "s/{{right_table}}/${table_name}_right/g" \
    -e "s/{{right_id}}/${table_name}_right_id/g" \
    -e "s/{{link_id}}/${table_name}_link_id/g" \
    -e "s/{{lookup_table}}/${table_name}_status_lookup/g" \
    -e "s/{{demo_uuid}}/00000000-0000-0000-0000-000000000000/g" \
    -e "s/{{demo_code}}/${upper_name}_DEMO/g" \
    -e "s/{{demo_name}}/${class_name}_Demo/g" \
    -e "s/{{FEATURE_NAME}}/${upper_name}/g" \
    "$src" >"$dest"
}

next_migration_file() {
  local migrations_dir="$1"
  local name="$2"
  local slug
  local max_version=0

  slug="$(normalize_feature_slug "$name" | tr '-' '_')"

  shopt -s nullglob
  for file in "${migrations_dir}"/V*__*.sql; do
    local base version
    base="$(basename "$file")"
    version="$(sed -E 's/^V([0-9]+)__.*$/\1/' <<<"$base")"
    if [[ "$version" =~ ^[0-9]+$ ]] && (( version > max_version )); then
      max_version="$version"
    fi
  done
  shopt -u nullglob

  echo "${migrations_dir}/V$((max_version + 1))__${slug}.sql"
}
