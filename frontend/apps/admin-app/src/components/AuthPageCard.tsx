import { Box, Card, CardContent, Stack, Typography } from "@mui/material";
import { type ReactNode } from "react";

type AuthPageCardProps = {
  icon: ReactNode;
  title: string;
  description: string;
  children: ReactNode;
  footer?: ReactNode;
  width?: number;
};

export function AuthPageCard(props: AuthPageCardProps) {
  return (
    <Box sx={{ display: "grid", placeItems: "center", minHeight: "calc(100vh - 180px)" }}>
      <Card sx={{ width: `min(100%, ${props.width ?? 560}px)` }}>
        <CardContent sx={{ p: { xs: 3, md: 4 } }}>
          <Stack spacing={3}>
            <Stack spacing={1.5}>
              <Box
                sx={{
                  display: "inline-flex",
                  p: 1.25,
                  bgcolor: "primary.main",
                  color: "common.white",
                  borderRadius: 3,
                  width: "fit-content",
                }}
              >
                {props.icon}
              </Box>
              <Typography variant="h4">{props.title}</Typography>
              <Typography color="text.secondary">{props.description}</Typography>
            </Stack>

            {props.children}

            {props.footer ? <Box>{props.footer}</Box> : null}
          </Stack>
        </CardContent>
      </Card>
    </Box>
  );
}
