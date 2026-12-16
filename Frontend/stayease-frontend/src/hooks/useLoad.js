import { useState, useEffect } from 'react';
import { errorMessage } from '../services/api.js';
export default function useLoad(fn, deps = []) {
    const [data, setData] = useState(null), [error, setError] = useState(''), [loading, setLoading] = useState(true);
    const load = async () => {
        setLoading(true);
        setError('');
        try {
            setData((await fn()).data);
        }
        catch (e) {
            setError(errorMessage(e));
        }
        finally {
            setLoading(false);
        }
    };
    useEffect(() => {
        load();
    }, deps);
    return { data, error, loading, load };
}
