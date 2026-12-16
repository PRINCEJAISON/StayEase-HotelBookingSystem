import React, { useState } from "react";
import {
  Link,
  useParams,
  useSearchParams,
  useNavigate,
} from "react-router-dom";
import { Users } from "lucide-react";
import { api, errorMessage } from "../services/api.js";
import useLoad from "../hooks/useLoad.js";
import { date, nights, money } from "../utils/format.js";
import Photo from "../components/Photo.jsx";
import ErrorBox from "../components/ErrorBox.jsx";
import CustomerForm from "../components/CustomerForm.jsx";
export default function RoomDetails() {
  const { id } = useParams();
  const [q] = useSearchParams();
  const r = useLoad(() => api.room(id), [id]);
  const [f, set] = useState({
    checkIn: q.get("checkIn") || date(),
    checkOut: q.get("checkOut") || date(1),
    numberOfGuests: q.get("guests") || 1,
  });
  const [email, setEmail] = useState(""),
    [customer, setCustomer] = useState(null),
    [error, setError] = useState(""),
    [busy, setBusy] = useState(false),
    [register, setRegister] = useState(false);
  const nav = useNavigate();
  async function run(fn) {
    setBusy(true);
    setError("");
    try {
      await fn();
    } catch (e) {
      setError(errorMessage(e));
    } finally {
      setBusy(false);
    }
  }
  const room = r.data;
  return (
    <main className="wrap section">
      <Link to="/rooms">← All rooms</Link>
      <ErrorBox error={r.error} />
      {r.loading ? (
        <p>Loading room…</p>
      ) : (
        room && (
          <>
            <h1>{room.roomType.toLowerCase()} room</h1>
            <div className="detail">
              <div>
                <Photo room={room} />
                <h2>Room {room.roomNumber}</h2>
                <p>{room.description}</p>
                <p>
                  <Users size={16} /> Up to {room.capacity} guests
                </p>
              </div>
              <aside className="panel">
                <h2>Reserve your stay</h2>
                <p>
                  <strong>{money(room.pricePerNight)}</strong> / night
                </p>
                <ErrorBox error={error} />
                <fieldset disabled={busy || !room.active}>
                  <form
                    className="form"
                    onSubmit={(e) => {
                      e.preventDefault();
                      run(async () => {
                        if (!customer)
                          throw Error("Find or register a guest first.");
                        if (nights(f.checkIn, f.checkOut) < 1)
                          throw Error("Check-out must be after check-in.");
                        const res = await api.book({
                          ...f,
                          numberOfGuests: Number(f.numberOfGuests),
                          customerId: customer.id,
                          roomId: Number(id),
                        });
                        nav(`/confirmation/${res.data.id}`);
                      });
                    }}
                  >
                    {["checkIn", "checkOut", "numberOfGuests"].map((k) => (
                      <label key={k}>
                        {
                          {
                            checkIn: "Check-in",
                            checkOut: "Check-out",
                            numberOfGuests: "Guests",
                          }[k]
                        }
                        <input
                          required
                          type={k === "numberOfGuests" ? "number" : "date"}
                          min={
                            k === "numberOfGuests"
                              ? 1
                              : k === "checkIn"
                                ? date()
                                : f.checkIn
                          }
                          max={
                            k === "numberOfGuests" ? room.capacity : undefined
                          }
                          value={f[k]}
                          onChange={(e) => set({ ...f, [k]: e.target.value })}
                        />
                      </label>
                    ))}
                    <div className="total">
                      Estimated total{" "}
                      <strong>
                        {money(
                          Math.max(0, nights(f.checkIn, f.checkOut)) *
                            room.pricePerNight,
                        )}
                      </strong>
                    </div>
                    {customer && (
                      <p>
                        Guest: {customer.name}{" "}
                        <button
                          type="button"
                          className="text-button"
                          onClick={() => setCustomer(null)}
                        >
                          Change
                        </button>
                      </p>
                    )}
                    <button className="button" disabled={!customer || busy}>
                      Confirm reservation
                    </button>
                  </form>
                  {!customer && (
                    <div className="guest">
                      <h3>Guest details</h3>
                      <form
                        className="form"
                        onSubmit={(e) => {
                          e.preventDefault();
                          run(async () =>
                            setCustomer((await api.email(email)).data),
                          );
                        }}
                      >
                        <label>
                          Existing guest email
                          <input
                            type="email"
                            required
                            value={email}
                            onChange={(e) => setEmail(e.target.value)}
                          />
                        </label>
                        <button className="outline">Find guest</button>
                      </form>
                      <button
                        className="text-button"
                        onClick={() => setRegister(!register)}
                      >
                        {register
                          ? "Close registration"
                          : "New guest? Register"}
                      </button>
                      {register && (
                        <CustomerForm
                          onSave={(data) =>
                            run(async () =>
                              setCustomer((await api.saveCustomer(data)).data),
                            )
                          }
                        />
                      )}
                    </div>
                  )}
                </fieldset>
                {!room.active && <p>This room is not currently available.</p>}
              </aside>
            </div>
          </>
        )
      )}
    </main>
  );
}
