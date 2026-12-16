import { http } from './http.js';
export const roomService = {
    rooms: (all = false) => http.get('/rooms/all', { params: { includeInactive: all } }),
    room: id => http.get(`/rooms/find/${id}`),
    available: params => http.get('/rooms/available', { params }),
    saveRoom: (data, id) => id ? http.put(`/rooms/update/${id}`, data) : http.post('/rooms', data),
    toggleRoom: (id, active) => http.patch(`/rooms/${active ? 'activate' : 'deactivate'}/${id}`)
};
