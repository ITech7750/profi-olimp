/* eslint-disable */
/* Автогенерируемый baseline. Источник истины: backend/contracts/contract-core-api. */

export type BaseApiResponse<T> = {
  data: T;
  meta: Record<string, unknown>;
};

export type PageResponse<T> = {
  items: T[];
  page: number;
  size: number;
  totalElements: number;
  totalPages: number;
};

export type PageQuery = {
  page?: number;
  size?: number;
  sort?: string;
};

export type SeatCreateRequest = {
  code: string;
  zone: string;
};

export type SeatResponse = {
  seatId: string;
  code: string;
  zone: string;
};

export type VenueCreateRequest = {
  name: string;
  city: string;
  seats: SeatCreateRequest[];
};

export type VenueUpdateRequest = {
  name: string;
  city: string;
};

export type VenueResponse = {
  venueId: string;
  name: string;
  city: string;
  capacity: number;
  seats: SeatResponse[];
};

export type EventCreateRequest = {
  venueId: string;
  title: string;
  startsAt: string;
  endsAt: string;
  status: string;
};

export type EventUpdateRequest = {
  title: string;
  startsAt: string;
  endsAt: string;
  status: string;
};

export type EventResponse = {
  eventId: string;
  venueId: string;
  title: string;
  startsAt: string;
  endsAt: string;
  status: string;
};

export type BookingCreateRequest = {
  eventId: string;
  customerEmail: string;
  seatIds: string[];
};

export type BookingResponse = {
  bookingId: string;
  eventId: string;
  customerEmail: string;
  status: string;
  seatIds: string[];
  seatCodes: string[];
  createdAt: string | null;
};

export type BookingSummaryResponse = {
  bookingId: string;
  eventId: string;
  eventTitle: string;
  venueName: string;
  customerEmail: string;
  seatCodes: string[];
  seatCount: number;
  status: string;
  createdAt: string;
};

export type OrganizationUpsertRequest = {
  name: string;
  shortName?: string | null;
  status: string;
};

export type OrganizationResponse = {
  organizationId: string;
  name: string;
  shortName: string | null;
  status: string;
  createdAt: string;
  updatedAt: string;
};

export type LocationUpsertRequest = {
  organizationId?: string | null;
  name: string;
  city: string;
  address: string;
  status: string;
};

export type LocationResponse = {
  locationId: string;
  organizationId: string | null;
  organizationName: string | null;
  name: string;
  city: string;
  address: string;
  status: string;
  createdAt: string;
  updatedAt: string;
};

export type BankUpsertRequest = {
  name: string;
  code: string;
  status: string;
};

export type BankResponse = {
  bankId: string;
  name: string;
  code: string;
  status: string;
  createdAt: string;
  updatedAt: string;
};

export type AccountUpsertRequest = {
  bankId: string;
  organizationId?: string | null;
  accountNumber: string;
  ownerName: string;
  status: string;
};

export type AccountResponse = {
  accountId: string;
  bankId: string;
  bankName: string;
  organizationId: string | null;
  organizationName: string | null;
  accountNumber: string;
  ownerName: string;
  status: string;
  createdAt: string;
  updatedAt: string;
};

export type UserUpsertRequest = {
  username: string;
  fullName: string;
  email: string;
  status: string;
};

export type UserResponse = {
  userId: string;
  username: string;
  fullName: string;
  email: string;
  status: string;
  createdAt: string;
  updatedAt: string;
};

export type RoleUpsertRequest = {
  code: string;
  name: string;
  status: string;
};

export type RoleResponse = {
  roleId: string;
  code: string;
  name: string;
  status: string;
  createdAt: string;
  updatedAt: string;
};

export type PermissionUpsertRequest = {
  code: string;
  name: string;
  status: string;
};

export type PermissionResponse = {
  permissionId: string;
  code: string;
  name: string;
  status: string;
  createdAt: string;
  updatedAt: string;
};

export type MembershipUpsertRequest = {
  userId: string;
  roleId: string;
  organizationId?: string | null;
  locationId?: string | null;
  permissionIds?: string[];
  status: string;
};

export type MembershipResponse = {
  membershipId: string;
  userId: string;
  username: string;
  roleId: string;
  roleCode: string;
  organizationId: string | null;
  organizationName: string | null;
  locationId: string | null;
  locationName: string | null;
  permissionIds: string[];
  permissionCodes: string[];
  status: string;
  createdAt: string;
  updatedAt: string;
};

export function createCoreApiClient(config: { baseUrl: string; fetchImpl?: typeof fetch }) {
  const fetchImpl = config.fetchImpl ?? fetch;
  const baseUrl = config.baseUrl.replace(/\/$/, "");

  return {
    async listBookingSummaries(): Promise<PageResponse<BookingSummaryResponse>> {
      return request<PageResponse<BookingSummaryResponse>>(
        fetchImpl,
        `${baseUrl}/bookings/read-models?page=0&size=20&sort=createdAt,DESC`,
      );
    },
    async getBookingSummary(bookingId: string): Promise<BookingSummaryResponse> {
      return request<BookingSummaryResponse>(fetchImpl, `${baseUrl}/bookings/read-models/${bookingId}`);
    },
    async createBooking(payload: BookingCreateRequest): Promise<BookingResponse> {
      return request<BookingResponse>(fetchImpl, `${baseUrl}/bookings`, "POST", payload);
    },

    async listOrganizations(pageQuery: PageQuery = {}): Promise<PageResponse<OrganizationResponse>> {
      return request<PageResponse<OrganizationResponse>>(fetchImpl, withPageQuery(`${baseUrl}/organizations`, pageQuery));
    },
    async getOrganization(organizationId: string): Promise<OrganizationResponse> {
      return request<OrganizationResponse>(fetchImpl, `${baseUrl}/organizations/${organizationId}`);
    },
    async createOrganization(payload: OrganizationUpsertRequest): Promise<OrganizationResponse> {
      return request<OrganizationResponse>(fetchImpl, `${baseUrl}/organizations`, "POST", payload);
    },
    async updateOrganization(organizationId: string, payload: OrganizationUpsertRequest): Promise<OrganizationResponse> {
      return request<OrganizationResponse>(fetchImpl, `${baseUrl}/organizations/${organizationId}`, "PUT", payload);
    },
    async deleteOrganization(organizationId: string): Promise<void> {
      await request<unknown>(fetchImpl, `${baseUrl}/organizations/${organizationId}`, "DELETE");
    },

    async listLocations(pageQuery: PageQuery = {}): Promise<PageResponse<LocationResponse>> {
      return request<PageResponse<LocationResponse>>(fetchImpl, withPageQuery(`${baseUrl}/locations`, pageQuery));
    },
    async getLocation(locationId: string): Promise<LocationResponse> {
      return request<LocationResponse>(fetchImpl, `${baseUrl}/locations/${locationId}`);
    },
    async createLocation(payload: LocationUpsertRequest): Promise<LocationResponse> {
      return request<LocationResponse>(fetchImpl, `${baseUrl}/locations`, "POST", payload);
    },
    async updateLocation(locationId: string, payload: LocationUpsertRequest): Promise<LocationResponse> {
      return request<LocationResponse>(fetchImpl, `${baseUrl}/locations/${locationId}`, "PUT", payload);
    },
    async deleteLocation(locationId: string): Promise<void> {
      await request<unknown>(fetchImpl, `${baseUrl}/locations/${locationId}`, "DELETE");
    },

    async listBanks(pageQuery: PageQuery = {}): Promise<PageResponse<BankResponse>> {
      return request<PageResponse<BankResponse>>(fetchImpl, withPageQuery(`${baseUrl}/banks`, pageQuery));
    },
    async getBank(bankId: string): Promise<BankResponse> {
      return request<BankResponse>(fetchImpl, `${baseUrl}/banks/${bankId}`);
    },
    async createBank(payload: BankUpsertRequest): Promise<BankResponse> {
      return request<BankResponse>(fetchImpl, `${baseUrl}/banks`, "POST", payload);
    },
    async updateBank(bankId: string, payload: BankUpsertRequest): Promise<BankResponse> {
      return request<BankResponse>(fetchImpl, `${baseUrl}/banks/${bankId}`, "PUT", payload);
    },
    async deleteBank(bankId: string): Promise<void> {
      await request<unknown>(fetchImpl, `${baseUrl}/banks/${bankId}`, "DELETE");
    },

    async listAccounts(pageQuery: PageQuery = {}): Promise<PageResponse<AccountResponse>> {
      return request<PageResponse<AccountResponse>>(fetchImpl, withPageQuery(`${baseUrl}/accounts`, pageQuery));
    },
    async getAccount(accountId: string): Promise<AccountResponse> {
      return request<AccountResponse>(fetchImpl, `${baseUrl}/accounts/${accountId}`);
    },
    async createAccount(payload: AccountUpsertRequest): Promise<AccountResponse> {
      return request<AccountResponse>(fetchImpl, `${baseUrl}/accounts`, "POST", payload);
    },
    async updateAccount(accountId: string, payload: AccountUpsertRequest): Promise<AccountResponse> {
      return request<AccountResponse>(fetchImpl, `${baseUrl}/accounts/${accountId}`, "PUT", payload);
    },
    async deleteAccount(accountId: string): Promise<void> {
      await request<unknown>(fetchImpl, `${baseUrl}/accounts/${accountId}`, "DELETE");
    },

    async listUsers(pageQuery: PageQuery = {}): Promise<PageResponse<UserResponse>> {
      return request<PageResponse<UserResponse>>(fetchImpl, withPageQuery(`${baseUrl}/users`, pageQuery));
    },
    async getUser(userId: string): Promise<UserResponse> {
      return request<UserResponse>(fetchImpl, `${baseUrl}/users/${userId}`);
    },
    async createUser(payload: UserUpsertRequest): Promise<UserResponse> {
      return request<UserResponse>(fetchImpl, `${baseUrl}/users`, "POST", payload);
    },
    async updateUser(userId: string, payload: UserUpsertRequest): Promise<UserResponse> {
      return request<UserResponse>(fetchImpl, `${baseUrl}/users/${userId}`, "PUT", payload);
    },
    async deleteUser(userId: string): Promise<void> {
      await request<unknown>(fetchImpl, `${baseUrl}/users/${userId}`, "DELETE");
    },

    async listRoles(pageQuery: PageQuery = {}): Promise<PageResponse<RoleResponse>> {
      return request<PageResponse<RoleResponse>>(fetchImpl, withPageQuery(`${baseUrl}/roles`, pageQuery));
    },
    async getRole(roleId: string): Promise<RoleResponse> {
      return request<RoleResponse>(fetchImpl, `${baseUrl}/roles/${roleId}`);
    },
    async createRole(payload: RoleUpsertRequest): Promise<RoleResponse> {
      return request<RoleResponse>(fetchImpl, `${baseUrl}/roles`, "POST", payload);
    },
    async updateRole(roleId: string, payload: RoleUpsertRequest): Promise<RoleResponse> {
      return request<RoleResponse>(fetchImpl, `${baseUrl}/roles/${roleId}`, "PUT", payload);
    },
    async deleteRole(roleId: string): Promise<void> {
      await request<unknown>(fetchImpl, `${baseUrl}/roles/${roleId}`, "DELETE");
    },

    async listPermissions(pageQuery: PageQuery = {}): Promise<PageResponse<PermissionResponse>> {
      return request<PageResponse<PermissionResponse>>(fetchImpl, withPageQuery(`${baseUrl}/permissions`, pageQuery));
    },
    async getPermission(permissionId: string): Promise<PermissionResponse> {
      return request<PermissionResponse>(fetchImpl, `${baseUrl}/permissions/${permissionId}`);
    },
    async createPermission(payload: PermissionUpsertRequest): Promise<PermissionResponse> {
      return request<PermissionResponse>(fetchImpl, `${baseUrl}/permissions`, "POST", payload);
    },
    async updatePermission(permissionId: string, payload: PermissionUpsertRequest): Promise<PermissionResponse> {
      return request<PermissionResponse>(fetchImpl, `${baseUrl}/permissions/${permissionId}`, "PUT", payload);
    },
    async deletePermission(permissionId: string): Promise<void> {
      await request<unknown>(fetchImpl, `${baseUrl}/permissions/${permissionId}`, "DELETE");
    },

    async listMemberships(pageQuery: PageQuery = {}): Promise<PageResponse<MembershipResponse>> {
      return request<PageResponse<MembershipResponse>>(fetchImpl, withPageQuery(`${baseUrl}/memberships`, pageQuery));
    },
    async getMembership(membershipId: string): Promise<MembershipResponse> {
      return request<MembershipResponse>(fetchImpl, `${baseUrl}/memberships/${membershipId}`);
    },
    async createMembership(payload: MembershipUpsertRequest): Promise<MembershipResponse> {
      return request<MembershipResponse>(fetchImpl, `${baseUrl}/memberships`, "POST", payload);
    },
    async updateMembership(membershipId: string, payload: MembershipUpsertRequest): Promise<MembershipResponse> {
      return request<MembershipResponse>(fetchImpl, `${baseUrl}/memberships/${membershipId}`, "PUT", payload);
    },
    async deleteMembership(membershipId: string): Promise<void> {
      await request<unknown>(fetchImpl, `${baseUrl}/memberships/${membershipId}`, "DELETE");
    },
  };
}

function withPageQuery(baseUrl: string, pageQuery: PageQuery): string {
  const query = new URLSearchParams();
  query.set("page", String(pageQuery.page ?? 0));
  query.set("size", String(pageQuery.size ?? 20));
  query.set("sort", pageQuery.sort ?? "createdAt,DESC");
  return `${baseUrl}?${query.toString()}`;
}

async function request<T>(
  fetchImpl: typeof fetch,
  url: string,
  method: "GET" | "POST" | "PUT" | "DELETE" = "GET",
  body?: unknown,
): Promise<T> {
  const response = await fetchImpl(url, {
    method,
    headers: {
      "Content-Type": "application/json",
    },
    body: body ? JSON.stringify(body) : undefined,
  });

  if (!response.ok) {
    throw new Error(await readErrorMessage(response));
  }

  if (response.status === 204) {
    return undefined as T;
  }

  const rawText = await response.text();
  if (!rawText) {
    return undefined as T;
  }

  const payload = JSON.parse(rawText) as BaseApiResponse<T>;
  return payload.data;
}

async function readErrorMessage(response: Response): Promise<string> {
  const rawText = await response.text();
  if (!rawText) {
    return `HTTP ${response.status}`;
  }

  try {
    const payload = JSON.parse(rawText) as { message?: string; error?: { message?: string } };
    return payload.message ?? payload.error?.message ?? rawText;
  } catch {
    return rawText;
  }
}
