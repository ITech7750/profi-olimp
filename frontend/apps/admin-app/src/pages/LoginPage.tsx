import LockOpenRoundedIcon from "@mui/icons-material/LockOpenRounded";
import {
  Alert,
  Button,
  Link,
  Stack,
  TextField,
} from "@mui/material";
import { FormEvent, useState } from "react";
import { Link as RouterLink, useNavigate } from "react-router-dom";
import { toErrorMessage } from "@olymp-platform/shared";
import { useAuthSession } from "../auth/AuthSessionProvider";
import { AuthPageCard } from "../components/AuthPageCard";

export function LoginPage() {
  const navigate = useNavigate();
  const { login } = useAuthSession();
  const [formState, setFormState] = useState({
    username: "admin",
    password: "admin",
  });
  const [error, setError] = useState<string | null>(null);
  const [submitting, setSubmitting] = useState(false);

  async function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    setSubmitting(true);
    setError(null);

    try {
      await login(formState);
      navigate("/shipment");
    } catch (caughtError) {
      setError(toErrorMessage(caughtError));
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <AuthPageCard
      icon={<LockOpenRoundedIcon />}
      title="Вход в систему"
      description="Введите учетные данные, чтобы открыть рабочее место расчета и справочники."
      footer={
        <Stack direction={{ xs: "column", sm: "row" }} spacing={2}>
          <Link component={RouterLink} to="/register" underline="hover">
            Регистрация
          </Link>
          <Link component={RouterLink} to="/forgot-password" underline="hover">
            Забыли пароль?
          </Link>
        </Stack>
      }
    >
      <form onSubmit={handleSubmit}>
        <Stack spacing={2}>
          <TextField
            label="Логин"
            value={formState.username}
            onChange={(event) => setFormState((current) => ({ ...current, username: event.target.value }))}
            autoComplete="username"
            fullWidth
          />
          <TextField
            label="Пароль"
            type="password"
            value={formState.password}
            onChange={(event) => setFormState((current) => ({ ...current, password: event.target.value }))}
            autoComplete="current-password"
            fullWidth
          />
          <Button type="submit" size="large" variant="contained" disabled={submitting}>
            {submitting ? "Выполняется вход..." : "Войти"}
          </Button>
        </Stack>
      </form>

      {error && <Alert severity="error">{error}</Alert>}
    </AuthPageCard>
  );
}
