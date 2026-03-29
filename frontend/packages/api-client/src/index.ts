import { createCoreApiClient as createGeneratedCoreApiClient } from "@olymp-platform/generated-clients";
import { normalizeApiBaseUrl } from "@olymp-platform/shared";

export type ApiClientOptions = {
  baseUrl: string;
  accessToken?: string;
  fetchImpl?: typeof fetch;
};

export type ApiErrorPayload = {
  code?: string;
  message?: string;
  details?: Record<string, unknown>;
};

export function createCoreApiClient(value: string | ApiClientOptions) {
  const options = typeof value === "string" ? { baseUrl: value } : value;
  const baseUrl = normalizeApiBaseUrl(options.baseUrl);

  const fetchImpl = options.accessToken
    ? createAuthFetch(options.accessToken, options.fetchImpl ?? fetch)
    : options.fetchImpl;

  return createGeneratedCoreApiClient({
    baseUrl,
    fetchImpl,
  });
}

export function extractApiErrorMessage(payload: unknown): string {
  if (payload && typeof payload === "object" && "message" in payload) {
    return String((payload as ApiErrorPayload).message ?? "Ошибка запроса");
  }
  return "Ошибка запроса";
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
