import React, { useState } from "react";
export default function CustomerForm({
  initial = {},
  onSave,
  label = "Register guest",
}) {
  const [f, set] = useState({
    name: initial.name || "",
    email: initial.email || "",
    phone: initial.phone || "",
  });
  return (
    <form
      className="form"
      onSubmit={(e) => {
        e.preventDefault();
        onSave({...f,email:f.email.toLowerCase()});
      }}
    >
      {["name", "email", "phone"].map((k) => (
        <label key={k}>
          {k}
          <input
            required
            type={k === "email" ? "email" : k === "phone" ? "tel" : "text"}
            value={f[k]}
            maxLength={k === "phone" ? 20 : k === "email" ? 150 : 100}
            onChange={(e) => set({ ...f, [k]: e.target.value })}
          />
        </label>
      ))}
      <button className="button">{label}</button>
    </form>
  );
}
