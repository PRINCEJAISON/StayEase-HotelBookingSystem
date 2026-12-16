import React from 'react';
import { Link } from 'react-router-dom';
import { ArrowRight, Users } from 'lucide-react';
import Photo from './Photo.jsx';
import { money } from '../utils/format.js';
export default function RoomCard({ room, query = '' }) {
    return <article className="room-card">
        <Photo room={room}/>
        <div className="room-info">
            <p className="eyebrow">Room {room.roomNumber}</p>
            <h3>{room.roomType.toLowerCase()} room</h3>
            <p>
                {room.description || 'A comfortable space for a restful stay.'}
            </p>
            <span className="muted"><Users size={16}/> Up to {room.capacity} guests</span>
            <div className="room-bottom">
                <span>
                    <strong>
                        {money(room.pricePerNight)}
                    </strong>
                    <small> / night</small>
                </span>
                <Link to={`/rooms/${room.id}${query ? '?' + query : ''}`}>View room <ArrowRight size={16}/></Link>
            </div>
        </div>
    </article>;
}
