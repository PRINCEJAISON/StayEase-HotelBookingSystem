import React from 'react';
import { Link } from 'react-router-dom';
import { api } from '../services/api.js';
import { money, date } from '../utils/format.js';
export default function ManageBookings({ rows, busy, act }) {
    return <div className="table-wrap">
        <table>
            <thead>
                <tr>
                    {['ID', 'Guest', 'Room', 'Dates', 'Total', 'Status', 'Actions'].map(h => <th key={h}>
                        {h}
                    </th>)}
                </tr>
            </thead>
            <tbody>
                {rows.map(x => <tr key={x.id}>
                    <>
                        <td>
                            <Link to={`/confirmation/${x.id}`}>
                                {x.id}
                            </Link>
                        </td>
                        <td>
                            {x.customer?.name}
                        </td>
                        <td>
                            {x.room?.roomNumber}
                        </td>
                        <td>
                            {x.checkIn}
                            <br />
                            {x.checkOut}
                        </td>
                        <td>
                            {money(x.totalAmount)}
                        </td>
                        <td>
                            {x.status}
                        </td>
                        <td>
                            {x.status === 'CONFIRMED' && <>
                                {x.checkIn > date() && <button disabled={busy} onClick={() => {
                                        if (confirm('Cancel booking?'))
                            act(() => api.status(x.id, 'cancel'));
                                    }}>Cancel</button>}
                                {x.checkOut <= date() && <button disabled={busy} onClick={() => {
                                        if (confirm('Complete stay?'))
                            act(() => api.status(x.id, 'complete'));
                                    }}>Complete</button>}
                            </>}
                        </td>
                    </>
                </tr>)}
            </tbody>
        </table>
        {!rows.length && <p>No records found.</p>}
    </div>;
}
