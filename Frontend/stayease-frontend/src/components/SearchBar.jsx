import React, { useState } from "react";
import { Search as SearchIcon } from "lucide-react";
import { date, types } from "../utils/format.js";
export default function SearchBar({ initial = {}, onSearch }) {
  const [f, set] = useState({
    checkIn: initial.checkIn || date(),
    checkOut: initial.checkOut || date(1),
    guests: initial.guests || 2,
    roomType: initial.roomType || "",
  });
  const change = (e) => set({ ...f, [e.target.name]: e.target.value });
  return (
    <form
      className="search"
      onSubmit={(e) => {
        e.preventDefault();
        onSearch(f);
      }}
    >
      <label>
        Check-in
        <input
          type="date"
          name="checkIn"
          min={date()}
          value={f.checkIn}
          onChange={change}
          required
        />
      </label>
      <label>
        Check-out
        <input
          type="date"
          name="checkOut"
          min={f.checkIn}
          value={f.checkOut}
          onChange={change}
          required
        />
      </label>
      <label>
        Guests
        <input
          type="number"
          name="guests"
          min="1"
          value={f.guests}
          onChange={change}
          required
        />
      </label>
      <label>
        Room type
        <select name="roomType" value={f.roomType} onChange={change}>
          <option value="">Any room</option>
          {types.map((t) => (
            <option key={t}>{t}</option>
          ))}
        </select>
      </label>
      <button className="button">
        <SearchIcon size={18} /> Search rooms
      </button>
    </form>
  );
}
