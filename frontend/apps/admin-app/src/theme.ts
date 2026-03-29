import { createTheme } from "@mui/material/styles";
import { ruRU } from "@mui/material/locale";

export const appTheme = createTheme(
  {
    palette: {
      mode: "light",
      primary: {
        main: "#0f4c5c",
        light: "#3c7382",
        dark: "#0b3945",
      },
      secondary: {
        main: "#b86a1f",
        light: "#d08a46",
        dark: "#8a4f15",
      },
      background: {
        default: "#f5f7fa",
        paper: "#ffffff",
      },
      text: {
        primary: "#18324a",
        secondary: "#516175",
      },
      success: {
        main: "#2e7d32",
      },
      warning: {
        main: "#d97706",
      },
      error: {
        main: "#b42318",
      },
    },
    shape: {
      borderRadius: 16,
    },
    typography: {
      fontFamily: '"Roboto", "Helvetica", "Arial", sans-serif',
      h1: {
        fontWeight: 700,
      },
      h2: {
        fontWeight: 700,
      },
      h3: {
        fontWeight: 700,
      },
      h4: {
        fontWeight: 700,
      },
      button: {
        textTransform: "none",
        fontWeight: 700,
      },
    },
    components: {
      MuiPaper: {
        styleOverrides: {
          root: {
            backgroundImage: "none",
            borderColor: "rgba(24, 50, 74, 0.08)",
          },
        },
      },
      MuiAppBar: {
        styleOverrides: {
          root: {
            backgroundImage: "linear-gradient(135deg, #0f4c5c 0%, #134556 100%)",
          },
        },
      },
      MuiButton: {
        defaultProps: {
          disableElevation: true,
        },
        styleOverrides: {
          root: {
            borderRadius: 14,
            paddingInline: 18,
          },
        },
      },
      MuiCard: {
        styleOverrides: {
          root: {
            borderRadius: 22,
            boxShadow: "0 12px 32px rgba(17, 40, 61, 0.08)",
            border: "1px solid rgba(17, 40, 61, 0.06)",
          },
        },
      },
      MuiChip: {
        styleOverrides: {
          root: {
            borderRadius: 12,
          },
        },
      },
      MuiTableCell: {
        styleOverrides: {
          head: {
            fontWeight: 700,
            backgroundColor: "rgba(15, 76, 92, 0.04)",
          },
        },
      },
    },
  },
  ruRU,
);
