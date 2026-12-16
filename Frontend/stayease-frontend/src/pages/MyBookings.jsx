import React, { useState } from "react";
import { api, errorMessage } from "../services/api.js";
import { date } from "../utils/format.js";
import ErrorBox from "../components/ErrorBox.jsx";
import BookingCard from "../components/BookingCard.jsx";
export default function MyBookings() {
  const [email, setEmail] = useState(""),
    [rows, setRows] = useState(null),
    [error, setError] = useState(""),
    [busy, setBusy] = useState(false);
  async function load() {
    setBusy(true);
    setError("");
    try {
      const c = (await api.email(email)).data;
      setRows((await api.history(c.id)).data);
    } catch (e) {
      setError(errorMessage(e));
      setRows(null);
    } finally {
      setBusy(false);
    }
  }
  async function cancel(id) {
    if (!confirm("Cancel this reservation?")) return;
    setBusy(true);
    try {
      await api.status(id, "cancel");
      await load();
    } catch (e) {
      setError(errorMessage(e));
    } finally {
      setBusy(false);
    }
  }
  return (
    <main className="wrap section narrow">
      <p className="eyebrow">Guest services</p>
      <h1>My bookings</h1>
      <p>
        Look up reservations using your registered email. Local demo only; this
        is not authentication.
      </p>
      <form
        className="form"
        onSubmit={(e) => {
          e.preventDefault();
          load();
        }}
      >
        <label>
          Email address
          <input
            required
            type="email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
          />
        </label>
        <button className="button" disabled={busy}>
          Find reservations
        </button>
      </form>
      <ErrorBox error={error} />
      {rows?.length === 0 && <p>No reservations found.</p>}
      {rows?.map((b) => (
        <BookingCard
          key={b.id}
          b={b}
          action={
            b.status === "CONFIRMED" &&
            b.checkIn > date() && (
              <button
                className="outline"
                disabled={busy}
                onClick={() => cancel(b.id)}
              >
                Cancel booking
              </button>
            )
          }
        />
      ))}
    </main>
  );
}
