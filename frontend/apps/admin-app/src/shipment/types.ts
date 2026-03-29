export type PageQuery = {
  page: number;
  size: number;
  sort: string;
};

export type PageResponse<T> = {
  items: T[];
  page: number;
  size: number;
  totalElements: number;
  totalPages: number;
};

export type DiameterResponse = {
  diameterId: string;
  valueMm: number;
  active: boolean;
};

export type DiameterUpsertRequest = {
  valueMm: number;
  active: boolean;
};

export type ThicknessResponse = {
  thicknessId: string;
  valueMm: number;
  active: boolean;
};

export type ThicknessUpsertRequest = {
  valueMm: number;
  active: boolean;
};

export type PipeResponse = {
  pipeId: string;
  diameterId: string;
  diameterValueMm: number;
  thicknessId: string;
  thicknessValueMm: number;
  weightMinTons: number;
  weightMaxTons: number;
  lengthMeters: number;
  active: boolean;
};

export type PipeUpsertRequest = {
  diameterId: string;
  thicknessId: string;
  weightMinTons: number;
  weightMaxTons: number;
  lengthMeters: number;
  active: boolean;
};

export type TransportCode = "TRUCK" | "RAIL_WAGON";

export type TransportResponse = {
  transportId: string;
  code: TransportCode;
  name: string;
  payloadTons: number;
  innerWidthMeters: number;
  innerHeightMeters: number;
  innerLengthMeters: number;
  active: boolean;
};

export type TransportUpsertRequest = {
  code: TransportCode;
  name: string;
  payloadTons: number;
  innerWidthMeters: number;
  innerHeightMeters: number;
  innerLengthMeters: number;
  active: boolean;
};

export type LoadingRuleResponse = {
  loadingRuleId: string;
  pipeId: string;
  diameterValueMm: number;
  thicknessValueMm: number;
  transportId: string;
  transportCode: TransportCode;
  transportName: string;
  minUnits: number;
  maxUnits: number;
  active: boolean;
};

export type LoadingRuleUpsertRequest = {
  pipeId: string;
  transportId: string;
  minUnits: number;
  maxUnits: number;
  active: boolean;
};

export type CalculationCreateRequest = {
  pipeId: string;
  requestedQuantity: number;
  preferredTransportId?: string | null;
};

export type CalculationOptionResponse = {
  optionId: string;
  transportId: string;
  transportCode: TransportCode;
  transportName: string;
  requiredUnits: number;
  capacityPerUnit: number;
  totalCapacity: number;
  spareCapacity: number;
  lastUnitLoad: number;
};

export type CalculationSummaryResponse = {
  calculationId: string;
  pipeId: string;
  diameterValueMm: number;
  thicknessValueMm: number;
  requestedQuantity: number;
  preferredTransportId: string | null;
  preferredTransportCode: TransportCode | null;
  bestTransportName: string | null;
  bestRequiredUnits: number | null;
  createdAt: string;
};

export type CalculationResponse = {
  calculationId: string;
  pipeId: string;
  diameterValueMm: number;
  thicknessValueMm: number;
  requestedQuantity: number;
  preferredTransportId: string | null;
  preferredTransportCode: TransportCode | null;
  status: string;
  createdAt: string;
  options: CalculationOptionResponse[];
};
