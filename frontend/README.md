# License Management System - Frontend

Modern React + TypeScript frontend for the License Management System.

## Features

- 🔐 Authentication (Admin & Customer)
- 📊 Admin Dashboard with statistics
- 📦 Subscription Pack Management
- 👥 Customer Management
- 📋 Subscription Management
- 👤 Customer Self-Service Portal
- 🎨 Modern UI with Tailwind CSS
- ⚡ Fast with Vite
- 🔄 Real-time updates with React Query

## Tech Stack

- **React 18** - UI library
- **TypeScript** - Type safety
- **Vite** - Build tool
- **React Router** - Routing
- **React Query** - Data fetching
- **Zustand** - State management
- **Tailwind CSS** - Styling
- **Axios** - HTTP client
- **React Hot Toast** - Notifications
- **Lucide React** - Icons

## Getting Started

### Prerequisites

- Node.js 18+ and npm/yarn/pnpm
- Backend API running on `http://localhost:8080`

### Installation

```bash
cd frontend
npm install
```

### Development

```bash
npm run dev
```

The app will be available at `http://localhost:3000`

### Build

```bash
npm run build
```

### Preview Production Build

```bash
npm run preview
```

## Project Structure

```
frontend/
├── src/
│   ├── api/          # API client and endpoints
│   ├── components/   # Reusable components
│   ├── pages/        # Page components
│   │   ├── admin/    # Admin pages
│   │   └── customer/ # Customer pages
│   ├── store/        # Zustand stores
│   ├── App.tsx       # Main app component
│   └── main.tsx      # Entry point
├── public/           # Static assets
└── package.json
```

## Available Scripts

- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm run preview` - Preview production build
- `npm run lint` - Run ESLint

## Environment Variables

The app uses proxy configuration in `vite.config.ts` to forward API requests to the backend.

## Testing

1. Start the backend API on `http://localhost:8080`
2. Start the frontend: `npm run dev`
3. Open `http://localhost:3000`
4. Login with admin or customer credentials

## Default Credentials

You'll need to create users via the API or database first.

## Features by Role

### Admin
- Dashboard with statistics
- Manage subscription packs
- Manage customers
- View and approve subscriptions
- Assign subscriptions to customers

### Customer
- View current subscription
- Request new subscriptions
- View subscription history
- Deactivate subscription

## Troubleshooting

**CORS Issues**: Make sure the backend CORS is configured to allow `http://localhost:3000`

**API Connection**: Verify the backend is running on `http://localhost:8080`

**Authentication**: Clear browser storage if you encounter auth issues
