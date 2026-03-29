export function formatDateTime(value: string | null | undefined): string {
  if (!value) {
    return "n/a";
  }

  return new Date(value).toLocaleString("ru-RU");
}

export function normalizeApiBaseUrl(value: string): string {
  return value.endsWith("/") ? value.slice(0, -1) : value;
}

export type AsyncStatus = "idle" | "loading" | "success" | "error";

export type AsyncState<T> = {
  status: AsyncStatus;
  data: T | null;
  error: string | null;
};

export function initialAsyncState<T>(): AsyncState<T> {
  return {
    status: "idle",
    data: null,
    error: null,
  };
}

export function toErrorMessage(value: unknown): string {
  if (value instanceof Error) {
    return value.message;
  }

  if (typeof value === "string") {
    return value;
  }

  return "Неизвестная ошибка";
}

export function toQueryString(query: Record<string, string | number | boolean | null | undefined>): string {
  const params = new URLSearchParams();

  Object.entries(query).forEach(([key, value]) => {
    if (value === null || value === undefined || value === "") {
      return;
    }
    params.set(key, String(value));
  });

  return params.toString();
}
