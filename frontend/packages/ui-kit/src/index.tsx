import { ButtonHTMLAttributes, PropsWithChildren, ReactNode } from "react";

export function Button(
  props: PropsWithChildren<ButtonHTMLAttributes<HTMLButtonElement>>,
) {
  return (
    <button
      style={{
        border: 0,
        borderRadius: "14px",
        padding: "0.85rem 1.1rem",
        background: "#183b4d",
        color: "#fffdf7",
        fontWeight: 600,
        cursor: props.disabled ? "not-allowed" : "pointer",
        opacity: props.disabled ? 0.7 : 1,
      }}
      {...props}
    />
  );
}

export function Panel(props: { eyebrow: string; title: string; children: ReactNode }) {
  return (
    <section
      style={{
        width: "min(100%, 720px)",
        background: "#fffdf7",
        border: "1px solid #e5e1d8",
        borderRadius: "26px",
        padding: "1.6rem",
        boxShadow: "0 24px 60px rgba(24, 59, 77, 0.12)",
      }}
    >
      <div style={{ marginBottom: "1rem" }}>
        <div style={{ textTransform: "uppercase", letterSpacing: "0.12em", color: "#7a8f9a", fontSize: "0.75rem" }}>
          {props.eyebrow}
        </div>
        <h2 style={{ margin: "0.35rem 0 0", fontSize: "1.75rem" }}>{props.title}</h2>
      </div>
      {props.children}
    </section>
  );
}

export function PageShell(
  props: PropsWithChildren<{ eyebrow: string; title: string; actions?: ReactNode }>,
) {
  return (
    <section
      style={{
        width: "min(100%, 920px)",
        background: "#fff",
        border: "1px solid #e5e7eb",
        borderRadius: "20px",
        padding: "1.25rem",
      }}
    >
      <header
        style={{
          display: "flex",
          justifyContent: "space-between",
          alignItems: "center",
          gap: "0.75rem",
          marginBottom: "1rem",
        }}
      >
        <div>
          <p style={{ textTransform: "uppercase", letterSpacing: "0.1em", fontSize: "0.75rem", color: "#64748b" }}>
            {props.eyebrow}
          </p>
          <h2 style={{ margin: "0.25rem 0 0", fontSize: "1.4rem" }}>{props.title}</h2>
        </div>
        {props.actions}
      </header>
      {props.children}
    </section>
  );
}

export function LoadingState(props: { title?: string }) {
  return (
    <p style={{ padding: "0.75rem", borderRadius: "10px", background: "#eff6ff" }}>
      {props.title ?? "Загрузка..."}
    </p>
  );
}

export function EmptyState(props: { title?: string; action?: ReactNode }) {
  return (
    <div style={{ padding: "0.75rem", borderRadius: "10px", background: "#f8fafc" }}>
      <p>{props.title ?? "Данные отсутствуют"}</p>
      {props.action}
    </div>
  );
}

export function ErrorState(props: { message: string; action?: ReactNode }) {
  return (
    <div style={{ padding: "0.75rem", borderRadius: "10px", background: "#fff1f2", border: "1px solid #fecdd3" }}>
      <p>{props.message}</p>
      {props.action}
    </div>
  );
}

export function LoginRequiredState() {
  return (
    <p style={{ padding: "0.75rem", borderRadius: "10px", background: "#fffbeb", border: "1px solid #fde68a" }}>
      Требуется авторизация
    </p>
  );
}
