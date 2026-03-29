/* eslint-disable */
/* Автогенерируемый baseline. Источник истины: backend/contracts/contract-auth-api. */

export type LoginRequest = {
  username: string;
  password: string;
};

export type RegisterRequest = {
  username: string;
  password: string;
  fullName: string;
  email: string;
};

export type RefreshRequest = {
  refreshToken: string;
};

export type ForgotPasswordRequest = {
  usernameOrEmail: string;
};

export type UpdateProfileRequest = {
  fullName: string;
  email: string;
};

export type AuthTokenResponse = {
  accessToken: string;
  refreshToken: string;
  tokenType: string;
  expiresInSeconds: number;
};

export type CurrentUserResponse = {
  userId: string;
  username: string;
  fullName: string;
  email: string;
  roles: string[];
};

export type PasswordResetResponse = {
  username: string;
  temporaryPassword: string;
  message: string;
};

export function createAuthApiClient(config: { baseUrl: string; fetchImpl?: typeof fetch }) {
  const fetchImpl = config.fetchImpl ?? fetch;
  const baseUrl = config.baseUrl.replace(/\/$/, "");

  return {
    async login(payload: LoginRequest): Promise<AuthTokenResponse> {
      return request<AuthTokenResponse>(fetchImpl, `${baseUrl}/auth/login`, "POST", payload);
    },
    async refresh(payload: RefreshRequest): Promise<AuthTokenResponse> {
      return request<AuthTokenResponse>(fetchImpl, `${baseUrl}/auth/refresh`, "POST", payload);
    },
    async register(payload: RegisterRequest): Promise<AuthTokenResponse> {
      return request<AuthTokenResponse>(fetchImpl, `${baseUrl}/auth/register`, "POST", payload);
    },
    async forgotPassword(payload: ForgotPasswordRequest): Promise<PasswordResetResponse> {
      return request<PasswordResetResponse>(fetchImpl, `${baseUrl}/auth/forgot-password`, "POST", payload);
    },
    async me(): Promise<CurrentUserResponse> {
      return request<CurrentUserResponse>(fetchImpl, `${baseUrl}/auth/me`, "GET");
    },
    async updateProfile(payload: UpdateProfileRequest): Promise<CurrentUserResponse> {
      return request<CurrentUserResponse>(fetchImpl, `${baseUrl}/auth/me/profile`, "PUT", payload);
    },
  };
}

async function request<T>(
  fetchImpl: typeof fetch,
  url: string,
  method: "GET" | "POST" | "PUT",
  body?: unknown,
): Promise<T> {
  const response = await fetchImpl(url, {
    method,
    headers: {
      "Content-Type": "application/json",
    },
    body: body ? JSON.stringify(body) : undefined,
  });

  if (!response.ok) {
    throw new Error(await readErrorMessage(response));
  }

  const payload = (await response.json()) as { data: T };
  return payload.data;
}

async function readErrorMessage(response: Response): Promise<string> {
  const rawText = await response.text();
  if (!rawText) {
    return `HTTP ${response.status}`;
  }

  try {
    const payload = JSON.parse(rawText) as { message?: string; error?: { message?: string } };
    return payload.message ?? payload.error?.message ?? rawText;
  } catch {
    return rawText;
  }
}
