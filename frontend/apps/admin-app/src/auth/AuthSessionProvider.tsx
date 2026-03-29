import {
  type CurrentUserResponse,
  type LoginRequest,
  type RegisterRequest,
  type UpdateProfileRequest,
} from "@olymp-platform/generated-clients";
import { createContext, PropsWithChildren, useContext, useEffect, useMemo, useState } from "react";
import { createAppApi } from "../api";

type SessionTokens = {
  accessToken: string;
  refreshToken: string;
};

type AuthSessionContextValue = {
  isAuthenticated: boolean;
  isBootstrapping: boolean;
  user: CurrentUserResponse | null;
  session: SessionTokens | null;
  login: (payload: LoginRequest) => Promise<void>;
  register: (payload: RegisterRequest) => Promise<void>;
  logout: () => void;
  reloadProfile: () => Promise<void>;
  updateProfile: (payload: UpdateProfileRequest) => Promise<void>;
};

const storageKey = "olymp-platform.admin.session";

const AuthSessionContext = createContext<AuthSessionContextValue | null>(null);

export function AuthSessionProvider(props: PropsWithChildren) {
  const [session, setSession] = useState<SessionTokens | null>(readStoredSession);
  const [user, setUser] = useState<CurrentUserResponse | null>(null);
  const [isBootstrapping, setBootstrapping] = useState(() => Boolean(readStoredSession()));

  useEffect(() => {
    if (!session) {
      localStorage.removeItem(storageKey);
      setUser(null);
      setBootstrapping(false);
      return;
    }

    localStorage.setItem(storageKey, JSON.stringify(session));
    reloadProfileInternal(session).catch(() => {
      setSession(null);
      setUser(null);
    });
  }, [session]);

  async function reloadProfileInternal(tokens: SessionTokens) {
    setBootstrapping(true);
    try {
      const profile = await createAppApi(tokens.accessToken).auth.me();
      setUser(profile);
    } finally {
      setBootstrapping(false);
    }
  }

  async function login(payload: LoginRequest) {
    const tokenPair = await createAppApi().auth.login(payload);
    setSession({
      accessToken: tokenPair.accessToken,
      refreshToken: tokenPair.refreshToken,
    });
  }

  async function register(payload: RegisterRequest) {
    const tokenPair = await createAppApi().auth.register(payload);
    setSession({
      accessToken: tokenPair.accessToken,
      refreshToken: tokenPair.refreshToken,
    });
  }

  async function reloadProfile() {
    if (!session) {
      return;
    }
    await reloadProfileInternal(session);
  }

  async function updateProfile(payload: UpdateProfileRequest) {
    if (!session) {
      return;
    }

    const updatedUser = await createAppApi(session.accessToken).auth.updateProfile(payload);
    setUser(updatedUser);
  }

  function logout() {
    setSession(null);
    setUser(null);
    setBootstrapping(false);
  }

  const value = useMemo<AuthSessionContextValue>(
    () => ({
      isAuthenticated: Boolean(session?.accessToken),
      isBootstrapping,
      user,
      session,
      login,
      register,
      logout,
      reloadProfile,
      updateProfile,
    }),
    [isBootstrapping, session, user],
  );

  return <AuthSessionContext.Provider value={value}>{props.children}</AuthSessionContext.Provider>;
}

export function useAuthSession() {
  const value = useContext(AuthSessionContext);
  if (!value) {
    throw new Error("AuthSessionProvider is not mounted");
  }
  return value;
}

function readStoredSession(): SessionTokens | null {
  if (typeof window === "undefined") {
    return null;
  }

  const rawValue = localStorage.getItem(storageKey);
  if (!rawValue) {
    return null;
  }

  try {
    const payload = JSON.parse(rawValue) as SessionTokens;
    if (!payload.accessToken || !payload.refreshToken) {
      return null;
    }
    return payload;
  } catch {
    return null;
  }
}
