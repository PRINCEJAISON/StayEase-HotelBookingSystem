import React from 'react';
import { api } from '../services/api.js';
import { money } from '../utils/format.js';
export default function ManageRooms({ rows, busy, setEdit, act }) {
    return <div className="table-wrap">
        <table>
            <thead>
                <tr>
                    {['Room', 'Type', 'Rate', 'Capacity', 'Status', 'Actions'].map(h => <th key={h}>
                        {h}
                    </th>)}
                </tr>
            </thead>
            <tbody>
                {rows.map(x => <tr key={x.id}>
                    <>
                        <td>
                            {x.roomNumber}
                        </td>
                        <td>
                            {x.roomType}
                        </td>
                        <td>
                            {money(x.pricePerNight)}
                        </td>
                        <td>
                            {x.capacity}
                        </td>
                        <td>
                            {x.active ? 'Active' : 'Inactive'}
                        </td>
                        <td><button disabled={busy} onClick={() => setEdit(x)}>Edit</button> <button disabled={busy} onClick={() => {
                                    if (confirm('Change room availability?'))
                    act(() => api.toggleRoom(x.id, !x.active));
                                }}>
                                {x.active ? 'Deactivate' : 'Activate'}
                            </button></td>
                    </>
                </tr>)}
            </tbody>
        </table>
        {!rows.length && <p>No records found.</p>}
    </div>;
}
