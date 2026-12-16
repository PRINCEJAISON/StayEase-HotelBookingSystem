import React from 'react';
import { Routes, Route, Link } from 'react-router-dom';
import Header from './components/Header.jsx';
import Footer from './components/Footer.jsx';
import Home from './pages/Home.jsx';
import Rooms from './pages/Rooms.jsx';
import RoomDetails from './pages/RoomDetails.jsx';
import BookingConfirmation from './pages/BookingConfirmation.jsx';
import MyBookings from './pages/MyBookings.jsx';
import Dashboard from './admin/Dashboard.jsx';
export default function App() {
    return <>
        <Header />
        <Routes>
            <Route path="/" element={<Home />}/>
            <Route path="/rooms" element={<Rooms />}/>
            <Route path="/rooms/:id" element={<RoomDetails />}/>
            <Route path="/confirmation/:id" element={<BookingConfirmation />}/>
            <Route path="/bookings" element={<MyBookings />}/>
            <Route path="/admin" element={<Dashboard />}/>
            <Route path="*" element={<main className="wrap section">
                <h1>Page not found.</h1>
                <Link to="/">Return home</Link>
            </main>}/>
        </Routes>
        <Footer />
    </>;
}
