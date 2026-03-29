import PersonAddAlt1RoundedIcon from "@mui/icons-material/PersonAddAlt1Rounded";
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

const initialState = {
  username: "",
  password: "",
  fullName: "",
  email: "",
};

export function RegisterPage() {
  const navigate = useNavigate();
  const { register } = useAuthSession();
  const [formState, setFormState] = useState(initialState);
  const [error, setError] = useState<string | null>(null);
  const [submitting, setSubmitting] = useState(false);

  async function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    setSubmitting(true);
    setError(null);

    try {
      await register(formState);
      navigate("/shipment");
    } catch (caughtError) {
      setError(toErrorMessage(caughtError));
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <AuthPageCard
      icon={<PersonAddAlt1RoundedIcon />}
      title="Регистрация"
      description="Создайте учетную запись, чтобы получить доступ к расчетам и личному профилю."
      width={640}
      footer={
        <Link component={RouterLink} to="/login" underline="hover">
          Вернуться ко входу
        </Link>
      }
    >
      <form onSubmit={handleSubmit}>
        <Stack spacing={2}>
          <TextField label="Логин" value={formState.username} onChange={(event) => setFormState((current) => ({ ...current, username: event.target.value }))} autoComplete="username" fullWidth />
          <TextField label="Пароль" type="password" value={formState.password} onChange={(event) => setFormState((current) => ({ ...current, password: event.target.value }))} autoComplete="new-password" fullWidth />
          <TextField label="ФИО" value={formState.fullName} onChange={(event) => setFormState((current) => ({ ...current, fullName: event.target.value }))} autoComplete="name" fullWidth />
          <TextField label="Электронная почта" type="email" value={formState.email} onChange={(event) => setFormState((current) => ({ ...current, email: event.target.value }))} autoComplete="email" fullWidth />
          <Button type="submit" size="large" variant="contained" disabled={submitting}>
            {submitting ? "Создаем учетную запись..." : "Зарегистрироваться"}
          </Button>
        </Stack>
      </form>

      {error && <Alert severity="error">{error}</Alert>}
    </AuthPageCard>
  );
}
