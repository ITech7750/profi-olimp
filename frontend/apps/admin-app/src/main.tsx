import React from "react";
import ReactDOM from "react-dom/client";
import { BrowserRouter } from "react-router-dom";
import { CssBaseline, ThemeProvider } from "@mui/material";
import App from "./App";
import { AuthSessionProvider } from "./auth/AuthSessionProvider";
import { appTheme } from "./theme";
import "./styles.css";

ReactDOM.createRoot(document.getElementById("root")!).render(
  <React.StrictMode>
    <ThemeProvider theme={appTheme}>
      <CssBaseline />
      <AuthSessionProvider>
        <BrowserRouter>
          <App />
        </BrowserRouter>
      </AuthSessionProvider>
    </ThemeProvider>
  </React.StrictMode>,
);
