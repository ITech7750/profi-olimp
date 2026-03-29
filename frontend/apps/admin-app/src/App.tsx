import AccountCircleRoundedIcon from "@mui/icons-material/AccountCircleRounded";
import CalculateRoundedIcon from "@mui/icons-material/CalculateRounded";
import LoginRoundedIcon from "@mui/icons-material/LoginRounded";
import LogoutRoundedIcon from "@mui/icons-material/LogoutRounded";
import MenuRoundedIcon from "@mui/icons-material/MenuRounded";
import PasswordRoundedIcon from "@mui/icons-material/PasswordRounded";
import PersonAddRoundedIcon from "@mui/icons-material/PersonAddRounded";
import {
  AppBar,
  Avatar,
  Box,
  Chip,
  CircularProgress,
  Divider,
  Drawer,
  IconButton,
  List,
  ListItemButton,
  ListItemIcon,
  ListItemText,
  Stack,
  Toolbar,
  Tooltip,
  Typography,
} from "@mui/material";
import { type ReactElement, useState } from "react";
import { Link as RouterLink, Navigate, Route, Routes, useLocation, useNavigate } from "react-router-dom";
import { useAuthSession } from "./auth/AuthSessionProvider";
import { ForgotPasswordPage } from "./pages/ForgotPasswordPage";
import { LoginPage } from "./pages/LoginPage";
import { ProfilePage } from "./pages/ProfilePage";
import { RegisterPage } from "./pages/RegisterPage";
import { ShipmentWorkspacePage } from "./pages/ShipmentWorkspacePage";

const drawerWidth = 308;

type NavigationItem = {
  href: string;
  label: string;
  icon: ReactElement;
};

function ProtectedRoute(props: { children: ReactElement }) {
  const { isAuthenticated, isBootstrapping } = useAuthSession();

  if (isBootstrapping) {
    return (
      <Box sx={{ display: "grid", placeItems: "center", minHeight: "60vh", gap: 2 }}>
        <CircularProgress size={28} />
        <Typography color="text.secondary">Проверяем сессию...</Typography>
      </Box>
    );
  }

  if (!isAuthenticated) {
    return <Navigate replace to="/login" />;
  }

  return props.children;
}

export default function App() {
  const location = useLocation();
  const navigate = useNavigate();
  const { isAuthenticated, logout, user } = useAuthSession();
  const [mobileOpen, setMobileOpen] = useState(false);
  const primaryRoleLabel = user?.roles.includes("ADMIN") ? "Администратор" : "Пользователь";

  const navigationItems: NavigationItem[] = isAuthenticated
    ? [
        { href: "/shipment", label: "Отгрузка", icon: <CalculateRoundedIcon /> },
        { href: "/profile", label: "Профиль", icon: <AccountCircleRoundedIcon /> },
      ]
    : [
        { href: "/login", label: "Вход", icon: <LoginRoundedIcon /> },
        { href: "/register", label: "Регистрация", icon: <PersonAddRoundedIcon /> },
        { href: "/forgot-password", label: "Сброс пароля", icon: <PasswordRoundedIcon /> },
      ];

  const drawerContent = (
    <Box sx={{ display: "flex", flexDirection: "column", height: "100%" }}>
      <Box sx={{ p: 3 }}>
        <Stack spacing={1.5}>
          <Typography variant="h5">Оптимальная отгрузка</Typography>
          <Typography color="text.secondary" sx={{ lineHeight: 1.6 }}>
            Расчеты, справочники и профиль пользователя в одном рабочем контуре.
          </Typography>
          {user ? <Chip label={primaryRoleLabel} color={user.roles.includes("ADMIN") ? "secondary" : "default"} size="small" sx={{ alignSelf: "flex-start" }} /> : null}
        </Stack>
      </Box>
      <Divider />
      <Box sx={{ px: 3, py: 2 }}>
        <Typography variant="body2" color="text.secondary">
          {isAuthenticated
            ? "Доступ к расчетам и данным открыт."
            : "После входа станут доступны расчеты и профиль."}
        </Typography>
      </Box>
      <List sx={{ px: 2, py: 1, flexGrow: 1 }}>
        {navigationItems.map((item) => (
          <ListItemButton
            key={item.href}
            component={RouterLink}
            to={item.href}
            selected={location.pathname === item.href}
            onClick={() => setMobileOpen(false)}
            sx={{ borderRadius: 3, mb: 0.5 }}
          >
            <ListItemIcon sx={{ minWidth: 44 }}>{item.icon}</ListItemIcon>
            <ListItemText primary={item.label} />
          </ListItemButton>
        ))}
      </List>
      <Divider />
      <Box sx={{ p: 2.5 }}>
        {user ? (
          <Stack direction="row" spacing={1.5} alignItems="center">
            <Avatar sx={{ bgcolor: "primary.main" }}>{user.fullName.charAt(0).toUpperCase()}</Avatar>
            <Box sx={{ flexGrow: 1 }}>
              <Typography fontWeight={700}>{user.fullName}</Typography>
              <Typography variant="body2" color="text.secondary">
                {primaryRoleLabel}
              </Typography>
            </Box>
            <Tooltip title="Выйти">
              <IconButton
                color="primary"
                onClick={() => {
                  logout();
                  navigate("/login");
                }}
              >
                <LogoutRoundedIcon />
              </IconButton>
            </Tooltip>
          </Stack>
        ) : (
          <Typography color="text.secondary">Войдите, чтобы открыть рабочее место расчета.</Typography>
        )}
      </Box>
    </Box>
  );

  return (
    <Box sx={{ display: "flex", minHeight: "100vh" }}>
      <AppBar position="fixed" sx={{ width: { md: `calc(100% - ${drawerWidth}px)` }, ml: { md: `${drawerWidth}px` } }}>
        <Toolbar sx={{ minHeight: "78px !important" }}>
          <IconButton color="inherit" edge="start" sx={{ mr: 2, display: { md: "none" } }} onClick={() => setMobileOpen(true)}>
            <MenuRoundedIcon />
          </IconButton>
          <Box sx={{ flexGrow: 1 }}>
            <Typography variant="h6">Система расчета отгрузки</Typography>
          </Box>
          {user && (
            <Stack direction="row" spacing={1}>
              <Chip label={primaryRoleLabel} sx={{ bgcolor: "rgba(255,255,255,0.12)", color: "common.white" }} />
              <Chip label={user.username} sx={{ bgcolor: "rgba(255,255,255,0.12)", color: "common.white" }} />
            </Stack>
          )}
        </Toolbar>
      </AppBar>

      <Box component="nav" sx={{ width: { md: drawerWidth }, flexShrink: { md: 0 } }}>
        <Drawer
          variant="temporary"
          open={mobileOpen}
          onClose={() => setMobileOpen(false)}
          ModalProps={{ keepMounted: true }}
          sx={{ display: { xs: "block", md: "none" }, "& .MuiDrawer-paper": { width: drawerWidth } }}
        >
          {drawerContent}
        </Drawer>
        <Drawer
          variant="permanent"
          open
          sx={{
            display: { xs: "none", md: "block" },
            "& .MuiDrawer-paper": {
              width: drawerWidth,
              boxSizing: "border-box",
              borderRight: "1px solid rgba(15,76,92,0.08)",
            },
          }}
        >
          {drawerContent}
        </Drawer>
      </Box>

      <Box
        component="main"
        sx={{
          flexGrow: 1,
          width: { md: `calc(100% - ${drawerWidth}px)` },
          p: { xs: 2, md: 4 },
          pt: { xs: 12, md: 14 },
        }}
      >
        <Routes>
          <Route path="/" element={<Navigate replace to={isAuthenticated ? "/shipment" : "/login"} />} />
          <Route path="/login" element={<LoginPage />} />
          <Route path="/register" element={<RegisterPage />} />
          <Route path="/forgot-password" element={<ForgotPasswordPage />} />
          <Route
            path="/profile"
            element={
              <ProtectedRoute>
                <ProfilePage />
              </ProtectedRoute>
            }
          />
          <Route
            path="/shipment"
            element={
              <ProtectedRoute>
                <ShipmentWorkspacePage />
              </ProtectedRoute>
            }
          />
        </Routes>
      </Box>
    </Box>
  );
}
