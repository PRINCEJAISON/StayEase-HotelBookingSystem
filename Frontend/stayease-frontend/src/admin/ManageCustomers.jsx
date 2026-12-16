import React from 'react';
export default function ManageCustomers({ rows, setEdit }) {
    return <div className="table-wrap">
        <table>
            <thead>
                <tr>
                    {['ID', 'Name', 'Email', 'Phone', 'Actions'].map(h => <th key={h}>
                        {h}
                    </th>)}
                </tr>
            </thead>
            <tbody>
                {rows.map(x => <tr key={x.id}>
                    <>
                        <td>
                            {x.id}
                        </td>
                        <td>
                            {x.name}
                        </td>
                        <td>
                            {x.email}
                        </td>
                        <td>
                            {x.phone}
                        </td>
                        <td>
                            <button onClick={() => setEdit(x)}>Edit</button>
                        </td>
                    </>
                </tr>)}
            </tbody>
        </table>
        {!rows.length && <p>No records found.</p>}
    </div>;
}
