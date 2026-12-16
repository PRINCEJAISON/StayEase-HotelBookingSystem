import { http } from './http.js';
export const bookingService = {
    book: data => http.post('/room/book', data),
    bookings: () => http.get('/room/bookings'),
    booking: id => http.get(`/room/booking/find/${id}`),
    history: id => http.get(`/room/find/bookings/${id}`),
    status: (id, action) => http.patch(`/room/bookings/${id}/${action}`)
};
