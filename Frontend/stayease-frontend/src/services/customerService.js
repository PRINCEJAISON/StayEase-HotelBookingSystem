import { http } from "./http.js";
export const customerService = {
  customers: () => http.get("/customer/findall"),
  customer: (id) => http.get(`/customer/find/${id}`),
  email: (email) =>
    http.get(`/customer/find/email/${encodeURIComponent(email)}`),
  saveCustomer: (data, id) =>
    id
      ? http.put(`/customer/update/${id}`, data)
      : http.post("/customer/register", data),
};
