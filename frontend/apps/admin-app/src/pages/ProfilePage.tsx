import BadgeRoundedIcon from "@mui/icons-material/BadgeRounded";
import {
  Alert,
  Box,
  Button,
  Card,
  CardContent,
  Chip,
  Divider,
  Grid,
  List,
  ListItem,
  ListItemText,
  Stack,
  TextField,
  Typography,
} from "@mui/material";
import { FormEvent, useEffect, useState } from "react";
import { toErrorMessage } from "@olymp-platform/shared";
import { useAuthSession } from "../auth/AuthSessionProvider";

export function ProfilePage() {
  const { isBootstrapping, user, updateProfile } = useAuthSession();
  const [formState, setFormState] = useState({
    fullName: "",
    email: "",
  });
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);
  const [submitting, setSubmitting] = useState(false);

  useEffect(() => {
    if (!user) {
      return;
    }

    setFormState({
      fullName: user.fullName,
      email: user.email,
    });
  }, [user]);

  async function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    setSubmitting(true);
    setError(null);
    setSuccess(null);

    try {
      await updateProfile(formState);
      setSuccess("Профиль обновлен");
    } catch (caughtError) {
      setError(toErrorMessage(caughtError));
    } finally {
      setSubmitting(false);
    }
  }

  if (isBootstrapping && !user) {
    return <Alert severity="info">Загрузка профиля...</Alert>;
  }

  if (!user) {
    return <Alert severity="error">Пользователь не найден</Alert>;
  }

  return (
    <Grid container spacing={3}>
      <Grid size={{ xs: 12, lg: 4 }}>
        <Card>
          <CardContent>
            <Stack spacing={2}>
              <Box sx={{ display: "inline-flex", p: 1.2, bgcolor: "primary.main", color: "common.white", borderRadius: 3, width: "fit-content" }}>
                <BadgeRoundedIcon />
              </Box>
              <Typography variant="h5">{user.fullName}</Typography>
              <Typography color="text.secondary">{user.email}</Typography>
              <Divider />
              <List dense disablePadding>
                <ListItem disablePadding sx={{ pb: 1 }}>
                  <ListItemText primary="Логин" secondary={user.username} />
                </ListItem>
                <ListItem disablePadding sx={{ pb: 1 }}>
                  <ListItemText primary="Идентификатор пользователя" secondary={user.userId} secondaryTypographyProps={{ sx: { wordBreak: "break-all" } }} />
                </ListItem>
              </List>
              <Stack direction="row" spacing={1} flexWrap="wrap" useFlexGap>
                {user.roles.map((role) => (
                  <Chip key={role} label={role === "ADMIN" ? "Администратор" : role} color={role === "ADMIN" ? "secondary" : "default"} />
                ))}
              </Stack>
            </Stack>
          </CardContent>
        </Card>
      </Grid>

      <Grid size={{ xs: 12, lg: 8 }}>
        <Card>
          <CardContent>
            <Stack spacing={3}>
              <Box>
                <Typography variant="h5">Профиль</Typography>
                <Typography color="text.secondary">Актуальные контактные данные используются во всех пользовательских сценариях.</Typography>
              </Box>

              <Box component="form" onSubmit={handleSubmit}>
                <Stack spacing={2}>
                  <TextField label="ФИО" value={formState.fullName} onChange={(event) => setFormState((current) => ({ ...current, fullName: event.target.value }))} autoComplete="name" fullWidth />
                  <TextField label="Email" type="email" value={formState.email} onChange={(event) => setFormState((current) => ({ ...current, email: event.target.value }))} autoComplete="email" fullWidth />
                  <Button type="submit" variant="contained" size="large" disabled={submitting}>
                    {submitting ? "Сохраняем..." : "Сохранить изменения"}
                  </Button>
                </Stack>
              </Box>

              {success && <Alert severity="success">{success}</Alert>}
              {error && <Alert severity="error">{error}</Alert>}
            </Stack>
          </CardContent>
        </Card>
      </Grid>
    </Grid>
  );
}
