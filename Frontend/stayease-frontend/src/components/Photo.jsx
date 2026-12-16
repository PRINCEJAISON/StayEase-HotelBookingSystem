import React from 'react';
import { photo } from '../utils/images.js';
export default function Photo({ room }) {
    return <img className="room-photo" src={room.imageUrl || photo} alt={`${room.roomType.toLowerCase()} room`} onError={e => {
        if (e.currentTarget.src !== photo)
                e.currentTarget.src = photo;
            else
                e.currentTarget.style.visibility = 'hidden';
    }}/>;
}
