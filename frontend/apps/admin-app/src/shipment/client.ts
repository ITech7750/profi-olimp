import { normalizeApiBaseUrl, toQueryString } from "@olymp-platform/shared";
import type {
  CalculationCreateRequest,
  CalculationResponse,
  CalculationSummaryResponse,
  DiameterResponse,
  DiameterUpsertRequest,
  LoadingRuleResponse,
  LoadingRuleUpsertRequest,
  PageQuery,
  PageResponse,
  PipeResponse,
  PipeUpsertRequest,
  ThicknessResponse,
  ThicknessUpsertRequest,
  TransportResponse,
  TransportUpsertRequest,
} from "./types";

type RequestOptions = {
  method?: "GET" | "POST" | "PUT" | "DELETE";
  body?: unknown;
  accessToken?: string;
};

type ApiEnvelope<T> = {
  data: T;
};

export type ShipmentApiClientOptions = {
  baseUrl: string;
  accessToken?: string;
  fetchImpl?: typeof fetch;
};

export function createShipmentApiClient(options: ShipmentApiClientOptions) {
  const baseUrl = normalizeApiBaseUrl(options.baseUrl);
  const fetchImpl = options.fetchImpl ?? fetch;

  const request = <T>(path: string, requestOptions?: RequestOptions) =>
    requestJson<T>(fetchImpl, `${baseUrl}${path}`, requestOptions ?? {});

  const list = <T>(path: string, pageQuery: PageQuery) =>
    request<PageResponse<T>>(`${path}?${toQueryString(pageQuery)}`, { accessToken: options.accessToken });

  return {
    listDiameters: (pageQuery: PageQuery) => list<DiameterResponse>("/diameters", pageQuery),
    getDiameter: (diameterId: string) => request<DiameterResponse>(`/diameters/${diameterId}`, { accessToken: options.accessToken }),
    createDiameter: (payload: DiameterUpsertRequest) =>
      request<DiameterResponse>("/diameters", { method: "POST", body: payload, accessToken: options.accessToken }),
    updateDiameter: (diameterId: string, payload: DiameterUpsertRequest) =>
      request<DiameterResponse>(`/diameters/${diameterId}`, { method: "PUT", body: payload, accessToken: options.accessToken }),
    deleteDiameter: (diameterId: string) =>
      request<void>(`/diameters/${diameterId}`, { method: "DELETE", accessToken: options.accessToken }),

    listThicknesses: (pageQuery: PageQuery) => list<ThicknessResponse>("/thicknesses", pageQuery),
    getThickness: (thicknessId: string) => request<ThicknessResponse>(`/thicknesses/${thicknessId}`, { accessToken: options.accessToken }),
    createThickness: (payload: ThicknessUpsertRequest) =>
      request<ThicknessResponse>("/thicknesses", { method: "POST", body: payload, accessToken: options.accessToken }),
    updateThickness: (thicknessId: string, payload: ThicknessUpsertRequest) =>
      request<ThicknessResponse>(`/thicknesses/${thicknessId}`, { method: "PUT", body: payload, accessToken: options.accessToken }),
    deleteThickness: (thicknessId: string) =>
      request<void>(`/thicknesses/${thicknessId}`, { method: "DELETE", accessToken: options.accessToken }),

    listPipes: (pageQuery: PageQuery) => list<PipeResponse>("/pipes", pageQuery),
    getPipe: (pipeId: string) => request<PipeResponse>(`/pipes/${pipeId}`, { accessToken: options.accessToken }),
    createPipe: (payload: PipeUpsertRequest) =>
      request<PipeResponse>("/pipes", { method: "POST", body: payload, accessToken: options.accessToken }),
    updatePipe: (pipeId: string, payload: PipeUpsertRequest) =>
      request<PipeResponse>(`/pipes/${pipeId}`, { method: "PUT", body: payload, accessToken: options.accessToken }),
    deletePipe: (pipeId: string) =>
      request<void>(`/pipes/${pipeId}`, { method: "DELETE", accessToken: options.accessToken }),

    listTransports: (pageQuery: PageQuery) => list<TransportResponse>("/transports", pageQuery),
    getTransport: (transportId: string) =>
      request<TransportResponse>(`/transports/${transportId}`, { accessToken: options.accessToken }),
    createTransport: (payload: TransportUpsertRequest) =>
      request<TransportResponse>("/transports", { method: "POST", body: payload, accessToken: options.accessToken }),
    updateTransport: (transportId: string, payload: TransportUpsertRequest) =>
      request<TransportResponse>(`/transports/${transportId}`, { method: "PUT", body: payload, accessToken: options.accessToken }),
    deleteTransport: (transportId: string) =>
      request<void>(`/transports/${transportId}`, { method: "DELETE", accessToken: options.accessToken }),

    listLoadingRules: (pageQuery: PageQuery) => list<LoadingRuleResponse>("/loading-rules", pageQuery),
    getLoadingRule: (loadingRuleId: string) =>
      request<LoadingRuleResponse>(`/loading-rules/${loadingRuleId}`, { accessToken: options.accessToken }),
    createLoadingRule: (payload: LoadingRuleUpsertRequest) =>
      request<LoadingRuleResponse>("/loading-rules", { method: "POST", body: payload, accessToken: options.accessToken }),
    updateLoadingRule: (loadingRuleId: string, payload: LoadingRuleUpsertRequest) =>
      request<LoadingRuleResponse>(`/loading-rules/${loadingRuleId}`, { method: "PUT", body: payload, accessToken: options.accessToken }),
    deleteLoadingRule: (loadingRuleId: string) =>
      request<void>(`/loading-rules/${loadingRuleId}`, { method: "DELETE", accessToken: options.accessToken }),

    listCalculations: (pageQuery: PageQuery) => list<CalculationSummaryResponse>("/calculations", pageQuery),
    getCalculation: (calculationId: string) =>
      request<CalculationResponse>(`/calculations/${calculationId}`, { accessToken: options.accessToken }),
    createCalculation: (payload: CalculationCreateRequest) =>
      request<CalculationResponse>("/calculations", { method: "POST", body: payload, accessToken: options.accessToken }),
  };
}

async function requestJson<T>(
  fetchImpl: typeof fetch,
  url: string,
  options: RequestOptions,
): Promise<T> {
  const headers = new Headers({
    "Content-Type": "application/json",
  });

  if (options.accessToken) {
    headers.set("Authorization", `Bearer ${options.accessToken}`);
  }

  const response = await fetchImpl(url, {
    method: options.method ?? "GET",
    headers,
    body: options.body === undefined ? undefined : JSON.stringify(options.body),
  });

  if (!response.ok) {
    throw new Error(await readErrorMessage(response));
  }

  if (response.status === 204) {
    return undefined as T;
  }

  const rawText = await response.text();
  if (!rawText) {
    return undefined as T;
  }

  const payload = JSON.parse(rawText) as ApiEnvelope<T>;
  return payload.data;
}

async function readErrorMessage(response: Response): Promise<string> {
  const rawText = await response.text();
  if (!rawText) {
    return `HTTP ${response.status}`;
  }

  try {
    const payload = JSON.parse(rawText) as {
      message?: string;
      code?: string;
      error?: { message?: string };
    };
    return payload.message ?? payload.error?.message ?? payload.code ?? rawText;
  } catch {
    return rawText;
  }
}
