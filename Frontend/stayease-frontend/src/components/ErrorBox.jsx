import React from 'react';
export default function ErrorBox({ error }) {
    return error ? <p className="error" role="alert">
        {error}
    </p> : null;
}
