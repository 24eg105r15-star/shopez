# ShopEZ Frontend - React Application

Modern React-based frontend for ShopEZ e-commerce platform with Tailwind CSS and Vite.

## Getting Started

### Prerequisites
- Node.js 16+
- npm 7+

### Installation

```bash
npm install
```

### Development

```bash
npm run dev
```

Frontend runs on: `http://localhost:3000`

### Build

```bash
npm run build
```

Production-ready files in `dist/` folder.

### Preview

```bash
npm run preview
```

## Project Structure

```
src/
├── pages/           # Page components
├── components/      # Reusable components
├── api/            # API clients
├── store/          # Zustand store
├── App.jsx         # Main app
└── main.jsx        # Entry point
```

## Features

- ✅ Product browsing and search
- ✅ Shopping cart management
- ✅ User authentication
- ✅ Order management
- ✅ Product reviews and ratings
- ✅ Seller dashboard
- ✅ Admin dashboard
- ✅ Responsive design

## Environment Variables

Create `.env` file:

```
VITE_API_BASE_URL=http://localhost:8080/api
```

## Testing

```bash
npm test
```

## Linting

```bash
npm run lint
```

## Deployment

Build and deploy the `dist` folder to any static hosting:

```bash
npm run build
# Deploy dist/ to GitHub Pages, Vercel, Netlify, etc.
```
