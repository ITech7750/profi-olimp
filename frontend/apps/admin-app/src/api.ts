import { createAuthApiClient } from "@olymp-platform/auth-client";
import { createShipmentApiClient } from "./shipment/client";

const shipmentBaseUrl = import.meta.env.VITE_SHIPMENT_API_BASE_URL ?? "http://localhost:8081/api/shipment";
const authBaseUrl = import.meta.env.VITE_AUTH_BASE_URL ?? "http://localhost:8082";

export function createAppApi(accessToken?: string) {
  return {
    auth: createAuthApiClient({ baseUrl: authBaseUrl, accessToken }),
    shipment: createShipmentApiClient({ baseUrl: shipmentBaseUrl, accessToken }),
  };
}
