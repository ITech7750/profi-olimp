import { createAuthApiClient as createGeneratedAuthApiClient } from "@olymp-platform/generated-clients";
import { normalizeApiBaseUrl } from "@olymp-platform/shared";

export type AuthClientOptions = {
  baseUrl: string;
  accessToken?: string;
  fetchImpl?: typeof fetch;
};

export function createAuthApiClient(value: string | AuthClientOptions) {
  const options = typeof value === "string" ? { baseUrl: value } : value;
  const baseUrl = normalizeApiBaseUrl(options.baseUrl);
  const fetchImpl = options.accessToken
    ? createAuthFetch(options.accessToken, options.fetchImpl ?? fetch)
    : options.fetchImpl;

  return createGeneratedAuthApiClient({
    baseUrl,
    fetchImpl,
  });
}

function createAuthFetch(accessToken: string, fetchImpl: typeof fetch): typeof fetch {
  return async (input: RequestInfo | URL, init?: RequestInit): Promise<Response> => {
    const headers = new Headers(init?.headers ?? {});
    headers.set("Authorization", `Bearer ${accessToken}`);
    return fetchImpl(input, {
      ...init,
      headers,
    });
  };
}
