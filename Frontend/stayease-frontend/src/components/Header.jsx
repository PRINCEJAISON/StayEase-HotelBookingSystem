import React, { useState } from 'react';
import { Link, NavLink } from 'react-router-dom';
import { Menu, X, BedDouble } from 'lucide-react';
import ThemeToggle from './ThemeToggle.jsx';
export default function Header() {
    const [open, setOpen] = useState(false);
    return <header>
        <div className="header-inner">
            <Link className="brand" to="/"><BedDouble size={26}/>Stay<span>Ease</span></Link>
            <nav className={open ? 'open' : ''} onClick={() => setOpen(false)}>
                <NavLink to="/" end>Home</NavLink>
                <NavLink to="/rooms">Explore rooms</NavLink>
                <NavLink to="/bookings">My bookings</NavLink>
                <NavLink to="/admin">Management</NavLink>
            </nav>
            <div className="header-actions">
                <ThemeToggle />
                <Link className="button header-book" to="/rooms">Book a room</Link>
                <button className="mobile" aria-label="Toggle navigation" aria-expanded={open} onClick={() => setOpen(!open)}>
                    {open ? <X /> : <Menu />}
                </button>
            </div>
        </div>
    </header>;
}
