import MarkEmailReadRoundedIcon from "@mui/icons-material/MarkEmailReadRounded";
import {
  Alert,
  Button,
  Link,
  List,
  ListItem,
  ListItemText,
  Stack,
  TextField,
} from "@mui/material";
import { FormEvent, useState } from "react";
import { Link as RouterLink } from "react-router-dom";
import type { PasswordResetResponse } from "@olymp-platform/generated-clients";
import { toErrorMessage } from "@olymp-platform/shared";
import { createAppApi } from "../api";
import { AuthPageCard } from "../components/AuthPageCard";

export function ForgotPasswordPage() {
  const [usernameOrEmail, setUsernameOrEmail] = useState("user");
  const [result, setResult] = useState<PasswordResetResponse | null>(null);
  const [error, setError] = useState<string | null>(null);
  const [submitting, setSubmitting] = useState(false);

  async function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    setSubmitting(true);
    setError(null);
    setResult(null);

    try {
      const response = await createAppApi().auth.forgotPassword({ usernameOrEmail });
      setResult(response);
    } catch (caughtError) {
      setError(toErrorMessage(caughtError));
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <AuthPageCard
      icon={<MarkEmailReadRoundedIcon />}
      title="Восстановление доступа"
      description="Укажите логин или электронную почту. Система сформирует новый временный пароль."
      footer={
        <Link component={RouterLink} to="/login" underline="hover">
          Вернуться ко входу
        </Link>
      }
    >
      <form onSubmit={handleSubmit}>
        <Stack spacing={2}>
          <TextField label="Логин или электронная почта" value={usernameOrEmail} onChange={(event) => setUsernameOrEmail(event.target.value)} fullWidth />
          <Button type="submit" size="large" variant="contained" disabled={submitting}>
            {submitting ? "Формируем пароль..." : "Получить временный пароль"}
          </Button>
        </Stack>
      </form>

      {error && <Alert severity="error">{error}</Alert>}

      {result && (
        <Alert severity="success">
          <List dense disablePadding>
            <ListItem disablePadding>
              <ListItemText primary="Статус" secondary={result.message} />
            </ListItem>
            <ListItem disablePadding>
              <ListItemText primary="Пользователь" secondary={result.username} />
            </ListItem>
            <ListItem disablePadding>
              <ListItemText primary="Временный пароль" secondary={result.temporaryPassword} />
            </ListItem>
          </List>
        </Alert>
      )}
    </AuthPageCard>
  );
}
