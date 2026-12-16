import React from "react";
import { Link, useNavigate } from "react-router-dom";
import { ArrowRight } from "lucide-react";
import { api } from "../services/api.js";
import useLoad from "../hooks/useLoad.js";
import SearchBar from "../components/SearchBar.jsx";
import ErrorBox from "../components/ErrorBox.jsx";
import RoomCard from "../components/RoomCard.jsx";
export default function Home() {
  const nav = useNavigate();
  const r = useLoad(() => api.rooms());
  return (
    <main>
      <section className="hero">
        <div className="wrap hero-layout">
          <div className="hero-copy">
            <p className="eyebrow">Welcome to StayEase</p>
            <h1>
              Find your next
              <br />
              comfortable stay.
            </h1>
            <p>
              Explore our rooms, check availability and reserve your stay in a
              few simple steps.
            </p>
          </div>
          <div
            className="hero-photo"
            role="img"
            aria-label="Illustrative hotel exterior"
          />
        </div>
      </section>
      <div className="wrap search-wrap">
        <SearchBar onSearch={(f) => nav("/rooms?" + new URLSearchParams(f))} />
      </div>
      <section className="wrap section home-rooms">
        <div className="section-head">
          <div>
            <h2>Explore our rooms</h2>
            <p className="muted">Choose a room that suits your stay.</p>
          </div>
          <Link to="/rooms">
            View all rooms <ArrowRight size={16} />
          </Link>
        </div>
        {r.loading ? <p>Loading rooms…</p> : <ErrorBox error={r.error} />}
        <div className="room-grid">
          {(r.data || []).slice(0, 3).map((room) => (
            <RoomCard key={room.id} room={room} />
          ))}
        </div>
        {!r.loading && !r.error && !r.data?.length && (
          <p>No rooms are currently listed.</p>
        )}
      </section>
      <section className="wrap help-section">
        <div>
          <h2>Already booked?</h2>
          <p>
            Find your reservation, review your stay details or manage a
            cancellation.
          </p>
        </div>
        <Link to="/bookings" className="outline">
          Manage my bookings <ArrowRight size={16} />
        </Link>
      </section>
    </main>
  );
}
