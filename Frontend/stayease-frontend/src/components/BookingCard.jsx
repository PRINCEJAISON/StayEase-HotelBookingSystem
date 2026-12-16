import React from 'react';
import { CalendarDays } from 'lucide-react';
import { money } from '../utils/format.js';
export default function BookingCard({ b, action }) {
    return <article className="booking">
        <div>
            <p className="eyebrow">Reservation #{b.id}</p>
            <h3>{b.room?.roomType?.toLowerCase()} room · {b.room?.roomNumber}</h3>
            <p><CalendarDays size={16}/> {b.checkIn} — {b.checkOut}</p>
            <p>{b.noOfGuests} guests · {money(b.totalAmount)}</p>
        </div>
        <div>
            <span className={'status ' + b.status?.toLowerCase()}>
                {b.status}
            </span>
            {action}
        </div>
    </article>;
}
