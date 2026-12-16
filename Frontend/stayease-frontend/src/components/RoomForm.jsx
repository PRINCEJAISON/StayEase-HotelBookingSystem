import React, { useState } from "react";
import { types } from "../utils/format.js";
export default function RoomForm({ initial = {}, onSave }) {
  const [f, set] = useState({
    roomNumber: initial.roomNumber || "",
    roomType: initial.roomType || "DOUBLE",
    pricePerNight: initial.pricePerNight || "",
    capacity: initial.capacity || 1,
    description: initial.description || "",
    imageUrl: initial.imageUrl || "",
    active: initial.active ?? true,
  });
  return (
    <form
      className="form"
      onSubmit={(e) => {
        e.preventDefault();
        onSave({
          ...f,
          pricePerNight: Number(f.pricePerNight),
          capacity: Number(f.capacity),
        });
      }}
    >
      {Object.keys(f)
        .filter((k) => k !== "active")
        .map((k) => (
          <label key={k}>
            {
              {
                roomNumber: "Room number",
                roomType: "Room type",
                pricePerNight: "Price per night",
                capacity: "Capacity",
                description: "Description",
                imageUrl: "Image URL",
              }[k]
            }
            {k === "roomType" ? (
              <select
                value={f[k]}
                onChange={(e) => set({ ...f, [k]: e.target.value })}
              >
                {types.map((t) => (
                  <option key={t}>{t}</option>
                ))}
              </select>
            ) : k === "description" ? (
              <textarea
                value={f[k]}
                onChange={(e) => set({ ...f, [k]: e.target.value })}
              />
            ) : (
              <input
                required={!["imageUrl"].includes(k)}
                type={
                  ["pricePerNight", "capacity"].includes(k)
                    ? "number"
                    : k === "imageUrl"
                      ? "url"
                      : "text"
                }
                min={
                  k === "capacity"
                    ? 1
                    : k === "pricePerNight"
                      ? 0.01
                      : undefined
                }
                step={k === "pricePerNight" ? "0.01" : undefined}
                value={f[k]}
                onChange={(e) => set({ ...f, [k]: e.target.value })}
              />
            )}
          </label>
        ))}
      <button className="button">Save room</button>
    </form>
  );
}
