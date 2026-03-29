import AddRoundedIcon from "@mui/icons-material/AddRounded";
import DeleteOutlineRoundedIcon from "@mui/icons-material/DeleteOutlineRounded";
import EditRoundedIcon from "@mui/icons-material/EditRounded";
import LocalShippingRoundedIcon from "@mui/icons-material/LocalShippingRounded";
import PrecisionManufacturingRoundedIcon from "@mui/icons-material/PrecisionManufacturingRounded";
import RailwayAlertRoundedIcon from "@mui/icons-material/RailwayAlertRounded";
import RestartAltRoundedIcon from "@mui/icons-material/RestartAltRounded";
import RuleFolderRoundedIcon from "@mui/icons-material/RuleFolderRounded";
import ScaleRoundedIcon from "@mui/icons-material/ScaleRounded";
import SearchRoundedIcon from "@mui/icons-material/SearchRounded";
import TuneRoundedIcon from "@mui/icons-material/TuneRounded";
import {
  Alert,
  Box,
  Button,
  Card,
  CardContent,
  Chip,
  CircularProgress,
  Dialog,
  DialogActions,
  DialogContent,
  DialogTitle,
  Divider,
  FormControlLabel,
  Grid,
  IconButton,
  Paper,
  Snackbar,
  Stack,
  Switch,
  Tab,
  Tabs,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  TextField,
  Typography,
} from "@mui/material";
import { type ReactNode, useEffect, useMemo, useState } from "react";
import { formatDateTime, toErrorMessage } from "@olymp-platform/shared";
import { createAppApi } from "../api";
import { useAuthSession } from "../auth/AuthSessionProvider";
import type {
  CalculationCreateRequest,
  CalculationResponse,
  CalculationSummaryResponse,
  DiameterResponse,
  LoadingRuleResponse,
  PipeResponse,
  ThicknessResponse,
  TransportCode,
  TransportResponse,
} from "../shipment/types";

const defaultPageQuery = {
  page: 0,
  size: 100,
  sort: "createdAt,DESC",
};

type AlertState = {
  message: string;
  severity: "success" | "error" | "info";
} | null;

type DiameterDialogState = {
  open: boolean;
  diameterId: string | null;
  valueMm: string;
  active: boolean;
};

type ThicknessDialogState = {
  open: boolean;
  thicknessId: string | null;
  valueMm: string;
  active: boolean;
};

type PipeDialogState = {
  open: boolean;
  pipeId: string | null;
  diameterId: string;
  thicknessId: string;
  weightMinTons: string;
  weightMaxTons: string;
  lengthMeters: string;
  active: boolean;
};

type TransportDialogState = {
  open: boolean;
  transportId: string | null;
  code: TransportCode;
  name: string;
  payloadTons: string;
  innerWidthMeters: string;
  innerHeightMeters: string;
  innerLengthMeters: string;
  active: boolean;
};

type LoadingRuleDialogState = {
  open: boolean;
  loadingRuleId: string | null;
  pipeId: string;
  transportId: string;
  minUnits: string;
  maxUnits: string;
  active: boolean;
};

const initialDiameterDialog = (): DiameterDialogState => ({
  open: false,
  diameterId: null,
  valueMm: "",
  active: true,
});

const initialThicknessDialog = (): ThicknessDialogState => ({
  open: false,
  thicknessId: null,
  valueMm: "",
  active: true,
});

const initialPipeDialog = (): PipeDialogState => ({
  open: false,
  pipeId: null,
  diameterId: "",
  thicknessId: "",
  weightMinTons: "",
  weightMaxTons: "",
  lengthMeters: "11",
  active: true,
});

const initialTransportDialog = (): TransportDialogState => ({
  open: false,
  transportId: null,
  code: "TRUCK",
  name: "",
  payloadTons: "",
  innerWidthMeters: "",
  innerHeightMeters: "",
  innerLengthMeters: "",
  active: true,
});

const initialLoadingRuleDialog = (): LoadingRuleDialogState => ({
  open: false,
  loadingRuleId: null,
  pipeId: "",
  transportId: "",
  minUnits: "",
  maxUnits: "",
  active: true,
});

export function ShipmentWorkspacePage() {
  const { session, user } = useAuthSession();
  const isAdmin = Boolean(user?.roles.includes("ADMIN"));

  const [tab, setTab] = useState(0);
  const [loading, setLoading] = useState(true);
  const [busy, setBusy] = useState(false);
  const [alertState, setAlertState] = useState<AlertState>(null);

  const [diameters, setDiameters] = useState<DiameterResponse[]>([]);
  const [thicknesses, setThicknesses] = useState<ThicknessResponse[]>([]);
  const [pipes, setPipes] = useState<PipeResponse[]>([]);
  const [transports, setTransports] = useState<TransportResponse[]>([]);
  const [loadingRules, setLoadingRules] = useState<LoadingRuleResponse[]>([]);
  const [calculations, setCalculations] = useState<CalculationSummaryResponse[]>([]);
  const [latestCalculation, setLatestCalculation] = useState<CalculationResponse | null>(null);
  const [selectedCalculation, setSelectedCalculation] = useState<CalculationResponse | null>(null);

  const [diameterDialog, setDiameterDialog] = useState<DiameterDialogState>(initialDiameterDialog);
  const [thicknessDialog, setThicknessDialog] = useState<ThicknessDialogState>(initialThicknessDialog);
  const [pipeDialog, setPipeDialog] = useState<PipeDialogState>(initialPipeDialog);
  const [transportDialog, setTransportDialog] = useState<TransportDialogState>(initialTransportDialog);
  const [loadingRuleDialog, setLoadingRuleDialog] = useState<LoadingRuleDialogState>(initialLoadingRuleDialog);

  const [calculationForm, setCalculationForm] = useState({
    pipeId: "",
    requestedQuantity: "73",
    preferredTransportId: "",
  });

  useEffect(() => {
    if (!session?.accessToken) {
      return;
    }

    void loadAll();
  }, [session?.accessToken]);

  useEffect(() => {
    if (pipes.length === 0) {
      return;
    }

    setCalculationForm((current) => {
      const hasCurrentPipe = pipes.some((pipe) => pipe.pipeId === current.pipeId);
      if (hasCurrentPipe) {
        return current;
      }

      return {
        ...current,
        pipeId: pipes[0].pipeId,
      };
    });
  }, [pipes]);

  const summaryCards = useMemo(
    () => [
      { label: "Сортамент", value: pipes.length, icon: <PrecisionManufacturingRoundedIcon color="primary" /> },
      { label: "Транспорт", value: transports.length, icon: <LocalShippingRoundedIcon color="primary" /> },
      { label: "Нормы загрузки", value: loadingRules.length, icon: <RuleFolderRoundedIcon color="primary" /> },
      { label: "История расчетов", value: calculations.length, icon: <RailwayAlertRoundedIcon color="primary" /> },
    ],
    [calculations.length, loadingRules.length, pipes.length, transports.length],
  );

  async function loadAll() {
    if (!session?.accessToken) {
      return;
    }

    setLoading(true);
    try {
      const shipmentApi = createAppApi(session.accessToken).shipment;
      const [diameterPage, thicknessPage, pipePage, transportPage, loadingRulePage, calculationPage] = await Promise.all([
        shipmentApi.listDiameters(defaultPageQuery),
        shipmentApi.listThicknesses(defaultPageQuery),
        shipmentApi.listPipes(defaultPageQuery),
        shipmentApi.listTransports(defaultPageQuery),
        shipmentApi.listLoadingRules(defaultPageQuery),
        shipmentApi.listCalculations(defaultPageQuery),
      ]);

      setDiameters(diameterPage.items);
      setThicknesses(thicknessPage.items);
      setPipes(pipePage.items);
      setTransports(transportPage.items);
      setLoadingRules(loadingRulePage.items);
      setCalculations(calculationPage.items);

      setCalculationForm((current) => ({
        ...current,
        pipeId: current.pipeId || pipePage.items[0]?.pipeId || "",
      }));

      if (calculationPage.items.length > 0) {
        const targetCalculationId = latestCalculation?.calculationId ?? calculationPage.items[0].calculationId;
        const latest = await shipmentApi.getCalculation(targetCalculationId);
        setLatestCalculation(latest);
        if (selectedCalculation?.calculationId === targetCalculationId) {
          setSelectedCalculation(latest);
        }
      } else {
        setLatestCalculation(null);
      }
    } catch (error) {
      setAlertState({ message: toErrorMessage(error), severity: "error" });
    } finally {
      setLoading(false);
    }
  }

  async function runMutation(action: () => Promise<void>, successMessage: string) {
    setBusy(true);
    try {
      await action();
      await loadAll();
      setAlertState({ message: successMessage, severity: "success" });
    } catch (error) {
      setAlertState({ message: toErrorMessage(error), severity: "error" });
    } finally {
      setBusy(false);
    }
  }

  function shipmentApi() {
    if (!session?.accessToken) {
      throw new Error("Требуется авторизация");
    }
    return createAppApi(session.accessToken).shipment;
  }

  async function openDiameterDialog(diameterId?: string) {
    if (!diameterId) {
      setDiameterDialog(initialDiameterDialog());
      setDiameterDialog((current) => ({ ...current, open: true }));
      return;
    }

    setBusy(true);
    try {
      const item = await shipmentApi().getDiameter(diameterId);
      setDiameterDialog({
        open: true,
        diameterId: item.diameterId,
        valueMm: String(item.valueMm),
        active: item.active,
      });
    } catch (error) {
      setAlertState({ message: toErrorMessage(error), severity: "error" });
    } finally {
      setBusy(false);
    }
  }

  async function openThicknessDialog(thicknessId?: string) {
    if (!thicknessId) {
      setThicknessDialog(initialThicknessDialog());
      setThicknessDialog((current) => ({ ...current, open: true }));
      return;
    }

    setBusy(true);
    try {
      const item = await shipmentApi().getThickness(thicknessId);
      setThicknessDialog({
        open: true,
        thicknessId: item.thicknessId,
        valueMm: String(item.valueMm),
        active: item.active,
      });
    } catch (error) {
      setAlertState({ message: toErrorMessage(error), severity: "error" });
    } finally {
      setBusy(false);
    }
  }

  async function openPipeDialog(pipeId?: string) {
    if (!pipeId) {
      setPipeDialog(initialPipeDialog());
      setPipeDialog((current) => ({
        ...current,
        open: true,
        diameterId: diameters[0]?.diameterId ?? "",
        thicknessId: thicknesses[0]?.thicknessId ?? "",
      }));
      return;
    }

    setBusy(true);
    try {
      const item = await shipmentApi().getPipe(pipeId);
      setPipeDialog({
        open: true,
        pipeId: item.pipeId,
        diameterId: item.diameterId,
        thicknessId: item.thicknessId,
        weightMinTons: String(item.weightMinTons),
        weightMaxTons: String(item.weightMaxTons),
        lengthMeters: String(item.lengthMeters),
        active: item.active,
      });
    } catch (error) {
      setAlertState({ message: toErrorMessage(error), severity: "error" });
    } finally {
      setBusy(false);
    }
  }

  async function openTransportDialog(transportId?: string) {
    if (!transportId) {
      setTransportDialog(initialTransportDialog());
      setTransportDialog((current) => ({ ...current, open: true, name: "Новый транспорт" }));
      return;
    }

    setBusy(true);
    try {
      const item = await shipmentApi().getTransport(transportId);
      setTransportDialog({
        open: true,
        transportId: item.transportId,
        code: item.code,
        name: item.name,
        payloadTons: String(item.payloadTons),
        innerWidthMeters: String(item.innerWidthMeters),
        innerHeightMeters: String(item.innerHeightMeters),
        innerLengthMeters: String(item.innerLengthMeters),
        active: item.active,
      });
    } catch (error) {
      setAlertState({ message: toErrorMessage(error), severity: "error" });
    } finally {
      setBusy(false);
    }
  }

  async function openLoadingRuleDialog(loadingRuleId?: string) {
    if (!loadingRuleId) {
      setLoadingRuleDialog(initialLoadingRuleDialog());
      setLoadingRuleDialog((current) => ({
        ...current,
        open: true,
        pipeId: pipes[0]?.pipeId ?? "",
        transportId: transports[0]?.transportId ?? "",
      }));
      return;
    }

    setBusy(true);
    try {
      const item = await shipmentApi().getLoadingRule(loadingRuleId);
      setLoadingRuleDialog({
        open: true,
        loadingRuleId: item.loadingRuleId,
        pipeId: item.pipeId,
        transportId: item.transportId,
        minUnits: String(item.minUnits),
        maxUnits: String(item.maxUnits),
        active: item.active,
      });
    } catch (error) {
      setAlertState({ message: toErrorMessage(error), severity: "error" });
    } finally {
      setBusy(false);
    }
  }

  async function openCalculationDetails(calculationId: string) {
    setBusy(true);
    try {
      const calculation = await shipmentApi().getCalculation(calculationId);
      setSelectedCalculation(calculation);
    } catch (error) {
      setAlertState({ message: toErrorMessage(error), severity: "error" });
    } finally {
      setBusy(false);
    }
  }

  async function handleDelete(message: string, action: () => Promise<void>) {
    if (!window.confirm("Удалить запись?")) {
      return;
    }
    await runMutation(action, message);
  }

  function pipeLabel(pipe: PipeResponse) {
    return `${pipe.diameterValueMm} x ${pipe.thicknessValueMm} мм, ${pipe.lengthMeters} м`;
  }

  function transportLabel(transport: TransportResponse) {
    return transport.name;
  }

  function transportCodeLabel(code: TransportCode | null | undefined) {
    if (code === "TRUCK") {
      return "Автотранспорт";
    }
    if (code === "RAIL_WAGON") {
      return "ЖД вагон";
    }
    return "Автоподбор";
  }

  async function submitDiameter() {
    await runMutation(async () => {
      const payload = {
        valueMm: Number(diameterDialog.valueMm),
        active: diameterDialog.active,
      };
      if (diameterDialog.diameterId) {
        await shipmentApi().updateDiameter(diameterDialog.diameterId, payload);
      } else {
        await shipmentApi().createDiameter(payload);
      }
      setDiameterDialog(initialDiameterDialog());
    }, diameterDialog.diameterId ? "Диаметр обновлен" : "Диаметр создан");
  }

  async function submitThickness() {
    await runMutation(async () => {
      const payload = {
        valueMm: Number(thicknessDialog.valueMm),
        active: thicknessDialog.active,
      };
      if (thicknessDialog.thicknessId) {
        await shipmentApi().updateThickness(thicknessDialog.thicknessId, payload);
      } else {
        await shipmentApi().createThickness(payload);
      }
      setThicknessDialog(initialThicknessDialog());
    }, thicknessDialog.thicknessId ? "Толщина стенки обновлена" : "Толщина стенки создана");
  }

  async function submitPipe() {
    await runMutation(async () => {
      const payload = {
        diameterId: pipeDialog.diameterId,
        thicknessId: pipeDialog.thicknessId,
        weightMinTons: Number(pipeDialog.weightMinTons),
        weightMaxTons: Number(pipeDialog.weightMaxTons),
        lengthMeters: Number(pipeDialog.lengthMeters),
        active: pipeDialog.active,
      };
      if (pipeDialog.pipeId) {
        await shipmentApi().updatePipe(pipeDialog.pipeId, payload);
      } else {
        await shipmentApi().createPipe(payload);
      }
      setPipeDialog(initialPipeDialog());
    }, pipeDialog.pipeId ? "Сортамент обновлен" : "Сортамент создан");
  }

  async function submitTransport() {
    await runMutation(async () => {
      const payload = {
        code: transportDialog.code,
        name: transportDialog.name,
        payloadTons: Number(transportDialog.payloadTons),
        innerWidthMeters: Number(transportDialog.innerWidthMeters),
        innerHeightMeters: Number(transportDialog.innerHeightMeters),
        innerLengthMeters: Number(transportDialog.innerLengthMeters),
        active: transportDialog.active,
      };
      if (transportDialog.transportId) {
        await shipmentApi().updateTransport(transportDialog.transportId, payload);
      } else {
        await shipmentApi().createTransport(payload);
      }
      setTransportDialog(initialTransportDialog());
    }, transportDialog.transportId ? "Транспорт обновлен" : "Транспорт создан");
  }

  async function submitLoadingRule() {
    await runMutation(async () => {
      const payload = {
        pipeId: loadingRuleDialog.pipeId,
        transportId: loadingRuleDialog.transportId,
        minUnits: Number(loadingRuleDialog.minUnits),
        maxUnits: Number(loadingRuleDialog.maxUnits),
        active: loadingRuleDialog.active,
      };
      if (loadingRuleDialog.loadingRuleId) {
        await shipmentApi().updateLoadingRule(loadingRuleDialog.loadingRuleId, payload);
      } else {
        await shipmentApi().createLoadingRule(payload);
      }
      setLoadingRuleDialog(initialLoadingRuleDialog());
    }, loadingRuleDialog.loadingRuleId ? "Норма загрузки обновлена" : "Норма загрузки создана");
  }

  async function submitCalculation() {
    await runMutation(async () => {
      const payload: CalculationCreateRequest = {
        pipeId: calculationForm.pipeId,
        requestedQuantity: Number(calculationForm.requestedQuantity),
        preferredTransportId: calculationForm.preferredTransportId || null,
      };
      const response = await shipmentApi().createCalculation(payload);
      setLatestCalculation(response);
      setSelectedCalculation(response);
      setCalculationForm((current) => ({ ...current, requestedQuantity: current.requestedQuantity }));
    }, "Расчет выполнен");
  }

  return (
    <Box sx={{ display: "flex", flexDirection: "column", gap: 3 }}>
      <Card sx={{ background: "linear-gradient(135deg, rgba(15,76,92,0.98), rgba(19,69,86,0.94))", color: "common.white" }}>
        <CardContent sx={{ p: { xs: 3, md: 4 } }}>
          <Stack spacing={2.5}>
            <Stack direction={{ xs: "column", md: "row" }} spacing={1.5} justifyContent="space-between" alignItems={{ xs: "flex-start", md: "center" }}>
              <Box>
                <Typography variant="h4">Расчет отгрузки труб</Typography>
                <Typography sx={{ maxWidth: 820, color: "rgba(255,255,255,0.82)", mt: 1 }}>
                  Выберите сортамент и количество, чтобы получить оптимальный вариант перевозки по действующим нормам загрузки.
                </Typography>
              </Box>
              <Stack direction="row" spacing={1} flexWrap="wrap" useFlexGap>
                <Chip label={isAdmin ? "Полный доступ" : "Просмотр справочников"} sx={{ bgcolor: "rgba(255,255,255,0.16)", color: "common.white" }} />
                <Chip label={`${diameters.length} диаметров`} sx={{ bgcolor: "rgba(255,255,255,0.12)", color: "common.white" }} />
              </Stack>
            </Stack>
          </Stack>
        </CardContent>
      </Card>

      <Grid container spacing={2.5}>
        {summaryCards.map((item) => (
          <Grid size={{ xs: 12, sm: 6, lg: 3 }} key={item.label}>
            <Card>
              <CardContent>
                <Stack direction="row" justifyContent="space-between" alignItems="center">
                  <Box>
                    <Typography variant="overline" color="text.secondary">
                      {item.label}
                    </Typography>
                    <Typography variant="h4">{item.value}</Typography>
                  </Box>
                  <Box sx={{ opacity: 0.8 }}>{item.icon}</Box>
                </Stack>
              </CardContent>
            </Card>
          </Grid>
        ))}
      </Grid>

      <Paper sx={{ overflow: "hidden" }}>
        <Tabs
          value={tab}
          onChange={(_, value) => setTab(value)}
          variant="scrollable"
          scrollButtons="auto"
          sx={{ px: 2, pt: 1 }}
        >
          <Tab label="Расчеты" />
          <Tab label="Диаметры" />
          <Tab label="Толщины" />
          <Tab label="Сортамент" />
          <Tab label="Транспорт" />
          <Tab label="Нормы загрузки" />
        </Tabs>
        <Divider />

        <Box sx={{ p: { xs: 2, md: 3 } }}>
          {loading ? (
            <Stack direction="row" spacing={1.5} alignItems="center" sx={{ py: 3, justifyContent: "center" }}>
              <CircularProgress size={24} />
              <Typography color="text.secondary">Загрузка данных...</Typography>
            </Stack>
          ) : (
            <>
              {tab === 0 && (
                <Stack spacing={3}>
                  <Grid container spacing={3}>
                    <Grid size={{ xs: 12, lg: 4 }}>
                      <Card>
                        <CardContent>
                          <Stack spacing={2}>
                            <Stack direction="row" spacing={1.5} alignItems="center">
                              <SearchRoundedIcon color="primary" />
                              <Typography variant="h6">Новый расчет</Typography>
                            </Stack>
                            <TextField
                              select
                              label="Сортамент трубы"
                              value={calculationForm.pipeId}
                              onChange={(event) => setCalculationForm((current) => ({ ...current, pipeId: event.target.value }))}
                              SelectProps={{ native: true }}
                              fullWidth
                            >
                              <option value="">Выберите сортамент</option>
                              {pipes.map((pipe) => (
                                <option key={pipe.pipeId} value={pipe.pipeId}>
                                  {pipeLabel(pipe)}
                                </option>
                              ))}
                            </TextField>
                            <TextField
                              label="Количество труб"
                              type="number"
                              value={calculationForm.requestedQuantity}
                              onChange={(event) => setCalculationForm((current) => ({ ...current, requestedQuantity: event.target.value }))}
                              fullWidth
                            />
                            <TextField
                              select
                              label="Приоритетный транспорт"
                              value={calculationForm.preferredTransportId}
                              onChange={(event) => setCalculationForm((current) => ({ ...current, preferredTransportId: event.target.value }))}
                              SelectProps={{ native: true }}
                              fullWidth
                            >
                              <option value="">Автоподбор</option>
                              {transports.map((transport) => (
                                <option key={transport.transportId} value={transport.transportId}>
                                  {transportLabel(transport)}
                                </option>
                              ))}
                            </TextField>
                            <Button
                              variant="contained"
                              startIcon={<TuneRoundedIcon />}
                              disabled={busy || !calculationForm.pipeId || !calculationForm.requestedQuantity}
                              onClick={() => void submitCalculation()}
                            >
                              Выполнить расчет
                            </Button>
                          </Stack>
                        </CardContent>
                      </Card>
                    </Grid>
                    <Grid size={{ xs: 12, lg: 8 }}>
                      <Card>
                        <CardContent>
                          <Stack spacing={2}>
                            <Stack direction="row" spacing={1.5} alignItems="center">
                              <LocalShippingRoundedIcon color="primary" />
                              <Typography variant="h6">Последний расчет</Typography>
                            </Stack>
                            {!latestCalculation ? (
                              <Typography color="text.secondary">История расчетов пока пуста. Выполните первый расчет, чтобы увидеть рекомендации.</Typography>
                            ) : (
                              <>
                                <Stack direction={{ xs: "column", md: "row" }} spacing={1} justifyContent="space-between">
                                  <Typography color="text.secondary">
                                    Сортамент: {latestCalculation.diameterValueMm} x {latestCalculation.thicknessValueMm} мм, количество:{" "}
                                    {latestCalculation.requestedQuantity}
                                  </Typography>
                                  {latestCalculation.options[0] ? (
                                    <Chip
                                      color="secondary"
                                      label={`Лучший вариант: ${latestCalculation.options[0].transportName}, ${latestCalculation.options[0].requiredUnits} ед.`}
                                      sx={{ alignSelf: "flex-start" }}
                                    />
                                  ) : null}
                                </Stack>
                                <Grid container spacing={2}>
                                  {latestCalculation.options.map((option, index) => (
                                    <Grid size={{ xs: 12, md: 6 }} key={option.optionId}>
                                      <Paper
                                        variant="outlined"
                                        sx={{
                                          p: 2,
                                          borderRadius: 3,
                                          background: option.transportCode === "RAIL_WAGON"
                                            ? "linear-gradient(145deg, rgba(255,247,237,0.8), rgba(255,255,255,1))"
                                            : "linear-gradient(145deg, rgba(239,246,255,0.9), rgba(255,255,255,1))",
                                        }}
                                      >
                                        <Stack spacing={1}>
                                          <Stack direction="row" spacing={1} alignItems="center" justifyContent="space-between">
                                            <Typography variant="h6">{option.transportName}</Typography>
                                            {index === 0 ? <Chip size="small" color="secondary" label="Рекомендуется" /> : null}
                                          </Stack>
                                          <Typography color="text.secondary">
                                            Нужно единиц транспорта: <strong>{option.requiredUnits}</strong>
                                          </Typography>
                                          <Typography color="text.secondary">
                                            Вместимость одной единицы: {option.capacityPerUnit} труб
                                          </Typography>
                                          <Typography color="text.secondary">
                                            Резерв: {option.spareCapacity} труб
                                          </Typography>
                                        </Stack>
                                      </Paper>
                                    </Grid>
                                  ))}
                                </Grid>
                              </>
                            )}
                          </Stack>
                        </CardContent>
                      </Card>
                    </Grid>
                  </Grid>

                  <Card>
                    <CardContent>
                      <Stack direction="row" justifyContent="space-between" alignItems="center" sx={{ mb: 2 }}>
                        <Typography variant="h6">История расчетов</Typography>
                        <Button variant="text" startIcon={<RestartAltRoundedIcon />} onClick={() => void loadAll()} disabled={busy}>
                          Обновить
                        </Button>
                      </Stack>
                      <EntityTable
                        headers={["Дата", "Сортамент", "Количество", "Лучший вариант", "Приоритет", ""]}
                        emptyText="Расчеты еще не выполнялись"
                      >
                        {calculations.map((calculation) => (
                          <TableRow key={calculation.calculationId} hover>
                            <TableCell>{formatDateTime(calculation.createdAt)}</TableCell>
                            <TableCell>
                              {calculation.diameterValueMm} x {calculation.thicknessValueMm} мм
                            </TableCell>
                            <TableCell>{calculation.requestedQuantity}</TableCell>
                            <TableCell>{calculation.bestTransportName ? `${calculation.bestTransportName} • ${calculation.bestRequiredUnits} ед.` : "Нет варианта"}</TableCell>
                            <TableCell>{transportCodeLabel(calculation.preferredTransportCode)}</TableCell>
                            <TableCell align="right">
                              <Button variant="outlined" size="small" onClick={() => void openCalculationDetails(calculation.calculationId)}>
                                Детали
                              </Button>
                            </TableCell>
                          </TableRow>
                        ))}
                      </EntityTable>
                    </CardContent>
                  </Card>
                </Stack>
              )}

              {tab === 1 && (
                <CrudCard
                  title="Диаметры труб"
                  description="Наружные диаметры, используемые в сортаменте и нормах загрузки."
                  action={isAdmin ? (
                    <Button variant="contained" startIcon={<AddRoundedIcon />} onClick={() => void openDiameterDialog()}>
                      Добавить диаметр
                    </Button>
                  ) : undefined}
                >
                  <EntityTable headers={["Значение", "Статус", ""]} emptyText="Диаметры отсутствуют">
                    {diameters.map((item) => (
                      <TableRow key={item.diameterId} hover>
                        <TableCell>{item.valueMm} мм</TableCell>
                        <TableCell><StatusChip active={item.active} /></TableCell>
                        <TableCell align="right">
                          <RowActions
                            canManage={isAdmin}
                            onEdit={() => void openDiameterDialog(item.diameterId)}
                            onDelete={() => void handleDelete("Диаметр удален", () => shipmentApi().deleteDiameter(item.diameterId))}
                          />
                        </TableCell>
                      </TableRow>
                    ))}
                  </EntityTable>
                </CrudCard>
              )}

              {tab === 2 && (
                <CrudCard
                  title="Толщины стенки"
                  description="Толщины стенки, доступные для выбора в сортаменте."
                  action={isAdmin ? (
                    <Button variant="contained" startIcon={<AddRoundedIcon />} onClick={() => void openThicknessDialog()}>
                      Добавить толщину
                    </Button>
                  ) : undefined}
                >
                  <EntityTable headers={["Значение", "Статус", ""]} emptyText="Толщины стенки отсутствуют">
                    {thicknesses.map((item) => (
                      <TableRow key={item.thicknessId} hover>
                        <TableCell>{item.valueMm} мм</TableCell>
                        <TableCell><StatusChip active={item.active} /></TableCell>
                        <TableCell align="right">
                          <RowActions
                            canManage={isAdmin}
                            onEdit={() => void openThicknessDialog(item.thicknessId)}
                            onDelete={() => void handleDelete("Толщина стенки удалена", () => shipmentApi().deleteThickness(item.thicknessId))}
                          />
                        </TableCell>
                      </TableRow>
                    ))}
                  </EntityTable>
                </CrudCard>
              )}

              {tab === 3 && (
                <CrudCard
                  title="Сортамент труб"
                  description="Комбинации диаметра, толщины, длины и диапазона веса трубы."
                  action={isAdmin ? (
                    <Button variant="contained" startIcon={<AddRoundedIcon />} onClick={() => void openPipeDialog()}>
                      Добавить сортамент
                    </Button>
                  ) : undefined}
                >
                  <EntityTable headers={["Сортамент", "Вес, т", "Длина, м", "Статус", ""]} emptyText="Сортамент не заполнен">
                    {pipes.map((item) => (
                      <TableRow key={item.pipeId} hover>
                        <TableCell>{pipeLabel(item)}</TableCell>
                        <TableCell>{item.weightMinTons} - {item.weightMaxTons}</TableCell>
                        <TableCell>{item.lengthMeters}</TableCell>
                        <TableCell><StatusChip active={item.active} /></TableCell>
                        <TableCell align="right">
                          <RowActions
                            canManage={isAdmin}
                            onEdit={() => void openPipeDialog(item.pipeId)}
                            onDelete={() => void handleDelete("Сортамент удален", () => shipmentApi().deletePipe(item.pipeId))}
                          />
                        </TableCell>
                      </TableRow>
                    ))}
                  </EntityTable>
                </CrudCard>
              )}

              {tab === 4 && (
                <CrudCard
                  title="Виды транспорта"
                  description="Транспортные единицы с габаритами и грузоподъемностью."
                  action={isAdmin ? (
                    <Button variant="contained" startIcon={<AddRoundedIcon />} onClick={() => void openTransportDialog()}>
                      Добавить транспорт
                    </Button>
                  ) : undefined}
                >
                  <EntityTable headers={["Транспорт", "Грузоподъемность", "Габариты", "Статус", ""]} emptyText="Транспорт не заполнен">
                    {transports.map((item) => (
                      <TableRow key={item.transportId} hover>
                        <TableCell>{transportLabel(item)}</TableCell>
                        <TableCell>{item.payloadTons} т</TableCell>
                        <TableCell>{item.innerWidthMeters} × {item.innerHeightMeters} × {item.innerLengthMeters} м</TableCell>
                        <TableCell><StatusChip active={item.active} /></TableCell>
                        <TableCell align="right">
                          <RowActions
                            canManage={isAdmin}
                            onEdit={() => void openTransportDialog(item.transportId)}
                            onDelete={() => void handleDelete("Транспорт удален", () => shipmentApi().deleteTransport(item.transportId))}
                          />
                        </TableCell>
                      </TableRow>
                    ))}
                  </EntityTable>
                </CrudCard>
              )}

              {tab === 5 && (
                <CrudCard
                  title="Нормы загрузки"
                  description="Нормативы загрузки по сочетанию сортамента и транспорта."
                  action={isAdmin ? (
                    <Button variant="contained" startIcon={<AddRoundedIcon />} onClick={() => void openLoadingRuleDialog()}>
                      Добавить норму
                    </Button>
                  ) : undefined}
                >
                  <EntityTable headers={["Сортамент", "Транспорт", "Диапазон", "Статус", ""]} emptyText="Нормы загрузки отсутствуют">
                    {loadingRules.map((item) => (
                      <TableRow key={item.loadingRuleId} hover>
                        <TableCell>{item.diameterValueMm} x {item.thicknessValueMm} мм</TableCell>
                        <TableCell>{item.transportName}</TableCell>
                        <TableCell>{item.minUnits} - {item.maxUnits} труб</TableCell>
                        <TableCell><StatusChip active={item.active} /></TableCell>
                        <TableCell align="right">
                          <RowActions
                            canManage={isAdmin}
                            onEdit={() => void openLoadingRuleDialog(item.loadingRuleId)}
                            onDelete={() => void handleDelete("Норма загрузки удалена", () => shipmentApi().deleteLoadingRule(item.loadingRuleId))}
                          />
                        </TableCell>
                      </TableRow>
                    ))}
                  </EntityTable>
                </CrudCard>
              )}
            </>
          )}
        </Box>
      </Paper>

      <CrudDialog
        open={diameterDialog.open}
        title={diameterDialog.diameterId ? "Изменить диаметр" : "Новый диаметр"}
        busy={busy}
        onClose={() => setDiameterDialog(initialDiameterDialog())}
        onSubmit={() => void submitDiameter()}
      >
        <TextField
          label="Диаметр, мм"
          type="number"
          value={diameterDialog.valueMm}
          onChange={(event) => setDiameterDialog((current) => ({ ...current, valueMm: event.target.value }))}
          fullWidth
        />
        <FormControlLabel
          control={
            <Switch
              checked={diameterDialog.active}
              onChange={(event) => setDiameterDialog((current) => ({ ...current, active: event.target.checked }))}
            />
          }
          label="Активен"
        />
      </CrudDialog>

      <CrudDialog
        open={thicknessDialog.open}
        title={thicknessDialog.thicknessId ? "Изменить толщину стенки" : "Новая толщина стенки"}
        busy={busy}
        onClose={() => setThicknessDialog(initialThicknessDialog())}
        onSubmit={() => void submitThickness()}
      >
        <TextField
          label="Толщина стенки, мм"
          type="number"
          value={thicknessDialog.valueMm}
          onChange={(event) => setThicknessDialog((current) => ({ ...current, valueMm: event.target.value }))}
          fullWidth
        />
        <FormControlLabel
          control={
            <Switch
              checked={thicknessDialog.active}
              onChange={(event) => setThicknessDialog((current) => ({ ...current, active: event.target.checked }))}
            />
          }
          label="Активна"
        />
      </CrudDialog>

      <CrudDialog
        open={pipeDialog.open}
        title={pipeDialog.pipeId ? "Изменить сортамент" : "Новый сортамент"}
        busy={busy}
        onClose={() => setPipeDialog(initialPipeDialog())}
        onSubmit={() => void submitPipe()}
      >
        <Stack spacing={2}>
          <TextField
            select
            label="Диаметр"
            value={pipeDialog.diameterId}
            onChange={(event) => setPipeDialog((current) => ({ ...current, diameterId: event.target.value }))}
            SelectProps={{ native: true }}
            fullWidth
          >
            <option value="">Выберите диаметр</option>
            {diameters.map((item) => (
              <option key={item.diameterId} value={item.diameterId}>
                {item.valueMm} мм
              </option>
            ))}
          </TextField>
          <TextField
            select
            label="Толщина стенки"
            value={pipeDialog.thicknessId}
            onChange={(event) => setPipeDialog((current) => ({ ...current, thicknessId: event.target.value }))}
            SelectProps={{ native: true }}
            fullWidth
          >
            <option value="">Выберите толщину</option>
            {thicknesses.map((item) => (
              <option key={item.thicknessId} value={item.thicknessId}>
                {item.valueMm} мм
              </option>
            ))}
          </TextField>
          <Grid container spacing={2}>
            <Grid size={{ xs: 12, md: 4 }}>
              <TextField
                label="Минимальный вес, т"
                type="number"
                value={pipeDialog.weightMinTons}
                onChange={(event) => setPipeDialog((current) => ({ ...current, weightMinTons: event.target.value }))}
                fullWidth
              />
            </Grid>
            <Grid size={{ xs: 12, md: 4 }}>
              <TextField
                label="Максимальный вес, т"
                type="number"
                value={pipeDialog.weightMaxTons}
                onChange={(event) => setPipeDialog((current) => ({ ...current, weightMaxTons: event.target.value }))}
                fullWidth
              />
            </Grid>
            <Grid size={{ xs: 12, md: 4 }}>
              <TextField
                label="Длина, м"
                type="number"
                value={pipeDialog.lengthMeters}
                onChange={(event) => setPipeDialog((current) => ({ ...current, lengthMeters: event.target.value }))}
                fullWidth
              />
            </Grid>
          </Grid>
          <FormControlLabel
            control={<Switch checked={pipeDialog.active} onChange={(event) => setPipeDialog((current) => ({ ...current, active: event.target.checked }))} />}
            label="Активен"
          />
        </Stack>
      </CrudDialog>

      <CrudDialog
        open={transportDialog.open}
        title={transportDialog.transportId ? "Изменить транспорт" : "Новый транспорт"}
        busy={busy}
        onClose={() => setTransportDialog(initialTransportDialog())}
        onSubmit={() => void submitTransport()}
      >
        <Stack spacing={2}>
          <TextField
            select
            label="Код транспорта"
            value={transportDialog.code}
            onChange={(event) => setTransportDialog((current) => ({ ...current, code: event.target.value as TransportCode }))}
            SelectProps={{ native: true }}
            fullWidth
          >
            <option value="TRUCK">Автотранспорт</option>
            <option value="RAIL_WAGON">ЖД вагон</option>
          </TextField>
          <TextField
            label="Название"
            value={transportDialog.name}
            onChange={(event) => setTransportDialog((current) => ({ ...current, name: event.target.value }))}
            fullWidth
          />
          <Grid container spacing={2}>
            <Grid size={{ xs: 12, md: 6 }}>
              <TextField
                label="Грузоподъемность, т"
                type="number"
                value={transportDialog.payloadTons}
                onChange={(event) => setTransportDialog((current) => ({ ...current, payloadTons: event.target.value }))}
                fullWidth
              />
            </Grid>
            <Grid size={{ xs: 12, md: 6 }}>
              <TextField
                label="Длина, м"
                type="number"
                value={transportDialog.innerLengthMeters}
                onChange={(event) => setTransportDialog((current) => ({ ...current, innerLengthMeters: event.target.value }))}
                fullWidth
              />
            </Grid>
            <Grid size={{ xs: 12, md: 6 }}>
              <TextField
                label="Ширина, м"
                type="number"
                value={transportDialog.innerWidthMeters}
                onChange={(event) => setTransportDialog((current) => ({ ...current, innerWidthMeters: event.target.value }))}
                fullWidth
              />
            </Grid>
            <Grid size={{ xs: 12, md: 6 }}>
              <TextField
                label="Высота, м"
                type="number"
                value={transportDialog.innerHeightMeters}
                onChange={(event) => setTransportDialog((current) => ({ ...current, innerHeightMeters: event.target.value }))}
                fullWidth
              />
            </Grid>
          </Grid>
          <FormControlLabel
            control={<Switch checked={transportDialog.active} onChange={(event) => setTransportDialog((current) => ({ ...current, active: event.target.checked }))} />}
            label="Активен"
          />
        </Stack>
      </CrudDialog>

      <CrudDialog
        open={loadingRuleDialog.open}
        title={loadingRuleDialog.loadingRuleId ? "Изменить норму загрузки" : "Новая норма загрузки"}
        busy={busy}
        onClose={() => setLoadingRuleDialog(initialLoadingRuleDialog())}
        onSubmit={() => void submitLoadingRule()}
      >
        <Stack spacing={2}>
          <TextField
            select
            label="Сортамент трубы"
            value={loadingRuleDialog.pipeId}
            onChange={(event) => setLoadingRuleDialog((current) => ({ ...current, pipeId: event.target.value }))}
            SelectProps={{ native: true }}
            fullWidth
          >
            <option value="">Выберите сортамент</option>
            {pipes.map((pipe) => (
              <option key={pipe.pipeId} value={pipe.pipeId}>
                {pipeLabel(pipe)}
              </option>
            ))}
          </TextField>
          <TextField
            select
            label="Транспорт"
            value={loadingRuleDialog.transportId}
            onChange={(event) => setLoadingRuleDialog((current) => ({ ...current, transportId: event.target.value }))}
            SelectProps={{ native: true }}
            fullWidth
          >
            <option value="">Выберите транспорт</option>
            {transports.map((transport) => (
              <option key={transport.transportId} value={transport.transportId}>
                {transportLabel(transport)}
              </option>
            ))}
          </TextField>
          <Grid container spacing={2}>
            <Grid size={{ xs: 12, md: 6 }}>
              <TextField
                label="Минимум труб"
                type="number"
                value={loadingRuleDialog.minUnits}
                onChange={(event) => setLoadingRuleDialog((current) => ({ ...current, minUnits: event.target.value }))}
                fullWidth
              />
            </Grid>
            <Grid size={{ xs: 12, md: 6 }}>
              <TextField
                label="Максимум труб"
                type="number"
                value={loadingRuleDialog.maxUnits}
                onChange={(event) => setLoadingRuleDialog((current) => ({ ...current, maxUnits: event.target.value }))}
                fullWidth
              />
            </Grid>
          </Grid>
          <FormControlLabel
            control={<Switch checked={loadingRuleDialog.active} onChange={(event) => setLoadingRuleDialog((current) => ({ ...current, active: event.target.checked }))} />}
            label="Активна"
          />
        </Stack>
      </CrudDialog>

      <Dialog open={Boolean(selectedCalculation)} onClose={() => setSelectedCalculation(null)} maxWidth="md" fullWidth>
        <DialogTitle>Детали расчета</DialogTitle>
        <DialogContent dividers>
          {!selectedCalculation ? null : (
            <Stack spacing={2}>
              <Stack direction={{ xs: "column", md: "row" }} spacing={1} justifyContent="space-between">
                <Typography>
                  Сортамент: {selectedCalculation.diameterValueMm} x {selectedCalculation.thicknessValueMm} мм
                </Typography>
                <Chip label={`Статус: ${selectedCalculation.status}`} color="primary" variant="outlined" sx={{ alignSelf: "flex-start" }} />
              </Stack>
              <Typography>Количество: {selectedCalculation.requestedQuantity}</Typography>
              <Typography>Дата расчета: {formatDateTime(selectedCalculation.createdAt)}</Typography>
              <EntityTable headers={["Транспорт", "Нужно единиц", "Вместимость", "Резерв", "Загрузка последней"]} emptyText="Нет вариантов">
                {selectedCalculation.options.map((option) => (
                  <TableRow key={option.optionId}>
                    <TableCell>{option.transportName}</TableCell>
                    <TableCell>{option.requiredUnits}</TableCell>
                    <TableCell>{option.capacityPerUnit}</TableCell>
                    <TableCell>{option.spareCapacity}</TableCell>
                    <TableCell>{option.lastUnitLoad}</TableCell>
                  </TableRow>
                ))}
              </EntityTable>
            </Stack>
          )}
        </DialogContent>
        <DialogActions>
          <Button onClick={() => setSelectedCalculation(null)}>Закрыть</Button>
        </DialogActions>
      </Dialog>

      <Snackbar
        open={Boolean(alertState)}
        autoHideDuration={3500}
        onClose={() => setAlertState(null)}
        anchorOrigin={{ vertical: "bottom", horizontal: "right" }}
      >
        <Alert onClose={() => setAlertState(null)} severity={alertState?.severity ?? "info"} variant="filled">
          {alertState?.message}
        </Alert>
      </Snackbar>
    </Box>
  );
}

function CrudCard(props: {
  title: string;
  description: string;
  action?: ReactNode;
  children: ReactNode;
}) {
  return (
    <Card>
      <CardContent>
        <Stack spacing={2}>
          <Stack direction={{ xs: "column", md: "row" }} justifyContent="space-between" alignItems={{ xs: "flex-start", md: "center" }} spacing={2}>
            <Box>
              <Typography variant="h6">{props.title}</Typography>
              <Typography color="text.secondary" sx={{ mt: 0.5 }}>{props.description}</Typography>
            </Box>
            {props.action}
          </Stack>
          {props.children}
        </Stack>
      </CardContent>
    </Card>
  );
}

function EntityTable(props: {
  headers: string[];
  emptyText: string;
  children: ReactNode;
}) {
  const rows = Array.isArray(props.children) ? props.children : [props.children];
  const hasRows = rows.filter(Boolean).length > 0;

  return (
    <TableContainer component={Paper} variant="outlined" sx={{ borderRadius: 4 }}>
      <Table size="small">
        <TableHead>
          <TableRow>
            {props.headers.map((header) => (
              <TableCell key={header}>{header}</TableCell>
            ))}
          </TableRow>
        </TableHead>
        <TableBody>
          {hasRows ? (
            props.children
          ) : (
            <TableRow>
              <TableCell colSpan={props.headers.length}>
                <Typography color="text.secondary" sx={{ py: 1 }}>
                  {props.emptyText}
                </Typography>
              </TableCell>
            </TableRow>
          )}
        </TableBody>
      </Table>
    </TableContainer>
  );
}

function RowActions(props: {
  canManage: boolean;
  onEdit: () => void;
  onDelete: () => void;
}) {
  if (!props.canManage) {
    return null;
  }

  return (
    <Stack direction="row" justifyContent="flex-end" spacing={1}>
      <IconButton color="primary" onClick={props.onEdit}>
        <EditRoundedIcon />
      </IconButton>
      <IconButton color="error" onClick={props.onDelete}>
        <DeleteOutlineRoundedIcon />
      </IconButton>
    </Stack>
  );
}

function StatusChip(props: { active: boolean }) {
  return <Chip size="small" color={props.active ? "success" : "default"} label={props.active ? "Активно" : "Неактивно"} />;
}

function CrudDialog(props: {
  open: boolean;
  title: string;
  busy: boolean;
  onClose: () => void;
  onSubmit: () => void;
  children: ReactNode;
}) {
  return (
    <Dialog open={props.open} onClose={props.onClose} maxWidth="sm" fullWidth>
      <DialogTitle>{props.title}</DialogTitle>
      <DialogContent dividers>{props.children}</DialogContent>
      <DialogActions>
        <Button onClick={props.onClose}>Отмена</Button>
        <Button variant="contained" onClick={props.onSubmit} disabled={props.busy}>
          Сохранить
        </Button>
      </DialogActions>
    </Dialog>
  );
}
