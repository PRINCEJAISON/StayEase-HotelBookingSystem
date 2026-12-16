import { roomService } from './roomService.js';
import { customerService } from './customerService.js';
import { bookingService } from './bookingService.js';
export const api = { ...roomService, ...customerService, ...bookingService };
export function errorMessage(e) {
    const d = e.response?.data;
    if (typeof d === 'string')
        return d;
    if (d?.errors instanceof Array)
        return d.errors.map(x => `${x.field}: ${x.defaultMessage}`).join('; ');
    if (d?.message)
        return d.message;
    if (d && typeof d === 'object')
        return Object.entries(d).filter(([k, v]) => typeof v === 'string' && k !== 'trace').map(([k, v]) => `${k}: ${v}`).join('; ') || 'Request failed';
    return e.message || 'Request failed';
}
