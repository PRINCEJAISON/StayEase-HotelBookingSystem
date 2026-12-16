# StayEase frontend

React + Vite, React Router, Axios, Lucide and custom CSS. Uses the actual hotellofin.zip REST contract. No backend changes.

## Run locally
1. Start PostgreSQL and your Spring Boot application on port 8080.
2. Open this folder in VS Code. Use Node 20.19+ or 22.12+ (your newer Node should also work).
3. `npm install`
4. `npm run dev`
5. Open the URL printed by Vite (usually http://localhost:5173).

Optional: copy `.env.example` to `.env` to change the API base URL. `npm run build` produces `dist/`.

Routes: `/`, `/rooms`, `/rooms/:id`, `/confirmation/:id`, `/bookings`, `/admin`. The backend controls final availability, totals and state transitions. The booking form sends numberOfGuests; responses read noOfGuests. Admin manages rooms, customers and bookings. Guest email lookup is not authentication. Do not deploy publicly with real data until authentication/authorization are added. No real payment integration.

Design uses external Unsplash fallback/hero images and Google Fonts (Inter); internet is needed for these assets. Room image URLs from the database take precedence. Fallback image is illustrative, not a photo of the actual room. Vite 8.4.1 and React plugin 6.3.1 pinned to the versions reported working on your Windows machine; no devtools plugin. Light/dark theme is saved in localStorage. Dependencies must be installed locally. No live backend or browser verification was performed here.

## Source organization (v2.1)
- `main.jsx`: application entry and providers.
- `App.jsx`: routing and shared layout.
- `components/`: reusable UI, forms, navigation and theme toggle.
- `pages/`: customer-facing screens.
- `admin/`: dashboard and separate management tables.
- `services/`: Axios client and room/customer/booking API modules.
- `hooks/`: shared API loading hook.
- `context/`: theme state and persistence.
- `utils/`: formatting, dates and image fallback.
- `styles/`: unchanged v2 stylesheet.

This is a structural refactor of v2, not a visual redesign. Routes, endpoint paths, request/response fields, theme storage key and dependency versions are preserved. The original local-demo security limitations still apply.
