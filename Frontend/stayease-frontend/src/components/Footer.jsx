import React from 'react';
import { Link } from 'react-router-dom';
import { BedDouble } from 'lucide-react';
export default function Footer() {
    return <footer>
        <Link className="brand" to="/"><BedDouble size={24}/>Stay<span>Ease</span></Link>
        <div className="footer-links">
            <Link to="/rooms">Explore rooms</Link>
            <Link to="/bookings">My bookings</Link>
            <Link to="/admin">Management</Link>
        </div>
        <small>StayEase · Local demonstration project</small>
    </footer>;
}
