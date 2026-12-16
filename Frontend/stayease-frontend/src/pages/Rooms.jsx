import React from "react";
import { useSearchParams } from "react-router-dom";
import { api } from "../services/api.js";
import useLoad from "../hooks/useLoad.js";
import SearchBar from "../components/SearchBar.jsx";
import ErrorBox from "../components/ErrorBox.jsx";
import RoomCard from "../components/RoomCard.jsx";
export default function Rooms() {
  const [params, setParams] = useSearchParams();
  const q = params.toString();
  const filters = Object.fromEntries(params);
  const r = useLoad(
    () =>
      filters.checkIn
        ? api.available(
            Object.fromEntries(
              Object.entries(filters).filter(
                ([k, v]) =>
                  v &&
                  ["checkIn", "checkOut", "guests", "roomType"].includes(k),
              ),
            ),
          )
        : api.rooms(),
    [q],
  );
  return (
    <main className="wrap section">
      <p className="eyebrow">Accommodation</p>
      <h1>Find your room</h1>
      <SearchBar key={q} initial={filters} onSearch={(f) => setParams(f)} />
      <div className="section-head results">
        <h2>{filters.checkIn ? "Available rooms" : "All rooms"}</h2>
        {filters.checkIn && (
          <button className="text-button" onClick={() => setParams({})}>
            Clear search
          </button>
        )}
      </div>
      <ErrorBox error={r.error} />
      {r.loading ? (
        <p>Checking rooms…</p>
      ) : (
        <>
          <p className="muted">{(r.data || []).length} rooms found</p>
          <div className="room-grid">
            {(r.data || []).map((room) => (
              <RoomCard key={room.id} room={room} query={q} />
            ))}
          </div>
        </>
      )}
    </main>
  );
}
