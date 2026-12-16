import React from "react";
import { Link, useParams } from "react-router-dom";
import { api } from "../services/api.js";
import useLoad from "../hooks/useLoad.js";
import ErrorBox from "../components/ErrorBox.jsx";
import BookingCard from "../components/BookingCard.jsx";
export default function BookingConfirmation() {
  const { id } = useParams();
  const r = useLoad(() => api.booking(id), [id]);
  return (
    <main className="wrap section narrow">
      <p className="eyebrow">Your reservation</p>
      <h1>
        {r.data?.status === "CONFIRMED"
          ? "Your stay is reserved."
          : "Reservation details"}
      </h1>
      <ErrorBox error={r.error} />
      {r.loading ? <p>Loading…</p> : r.data && <BookingCard b={r.data} />}
      <Link className="button" to="/bookings">
        My bookings
      </Link>
    </main>
  );
}
