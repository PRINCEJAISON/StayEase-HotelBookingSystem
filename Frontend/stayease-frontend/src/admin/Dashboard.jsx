import React, { useState } from "react";
import { api, errorMessage } from "../services/api.js";
import useLoad from "../hooks/useLoad.js";
import ErrorBox from "../components/ErrorBox.jsx";
import RoomForm from "../components/RoomForm.jsx";
import CustomerForm from "../components/CustomerForm.jsx";
import ManageRooms from "./ManageRooms.jsx";
import ManageCustomers from "./ManageCustomers.jsx";
import ManageBookings from "./ManageBookings.jsx";
export default function Dashboard() {
  const [tab, setTab] = useState("rooms"),
    [edit, setEdit] = useState(null),
    [error, setError] = useState(""),
    [busy, setBusy] = useState(false),
    [filter, setFilter] = useState("");
  const r = useLoad(
    () =>
      tab === "rooms"
        ? api.rooms(true)
        : tab === "customers"
          ? api.customers()
          : api.bookings(),
    [tab],
  );
  async function act(fn) {
    setBusy(true);
    setError("");
    try {
      await fn();
      setEdit(null);
      await r.load();
    } catch (e) {
      setError(errorMessage(e));
    } finally {
      setBusy(false);
    }
  }
  const rows = (r.data || []).filter((x) =>
    JSON.stringify(x).toLowerCase().includes(filter.toLowerCase()),
  );
  return (
    <main className="wrap section admin">
      <p className="eyebrow">Hotel operations</p>
      <h1>Management</h1>
      <p className="muted">Local development only · No authentication</p>
      <div className="tabs">
        {["rooms", "customers", "bookings"].map((t) => (
          <button
            key={t}
            className={tab === t ? "selected" : ""}
            onClick={() => {
              setTab(t);
              setEdit(null);
              setFilter("");
              setError("");
            }}
          >
            {t}
          </button>
        ))}
      </div>
      <div className="section-head">
        <h2>{tab}</h2>
        {tab !== "bookings" && (
          <button className="button" onClick={() => setEdit({})}>
            Add {tab === "rooms" ? "room" : "customer"}
          </button>
        )}
      </div>
      <ErrorBox error={error || r.error} />
      {edit && (
        <section className="panel">
          <div className="section-head">
            <h3>
              {edit.id ? "Edit" : "New"} {tab === "rooms" ? "room" : "customer"}
            </h3>
            <button className="text-button" onClick={() => setEdit(null)}>
              Close
            </button>
          </div>
          <fieldset disabled={busy}>
            {tab === "rooms" ? (
              <RoomForm
                key={edit.id || "new"}
                initial={edit}
                onSave={(d) => act(() => api.saveRoom(d, edit.id))}
              />
            ) : (
              <CustomerForm
                key={edit.id || "new"}
                initial={edit}
                label="Save customer"
                onSave={(d) => act(() => api.saveCustomer(d, edit.id))}
              />
            )}
          </fieldset>
        </section>
      )}
      <input
        className="filter"
        placeholder={`Search ${tab}`}
        value={filter}
        onChange={(e) => setFilter(e.target.value)}
      />
      {r.loading ? (
        <p>Loading…</p>
      ) : tab === "rooms" ? (
        <ManageRooms rows={rows} busy={busy} setEdit={setEdit} act={act} />
      ) : tab === "customers" ? (
        <ManageCustomers rows={rows} setEdit={setEdit} />
      ) : (
        <ManageBookings rows={rows} busy={busy} act={act} />
      )}
    </main>
  );
}
