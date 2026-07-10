# ShopEZ - Full Stack E-commerce Platform

A comprehensive full-stack e-commerce application built with **Java Spring Boot** backend and **React** frontend, powered by **MySQL** database.

## Features

### Customer Features
- User authentication and account management
- Product browsing with advanced search and filtering
- Product details with customer reviews and ratings
- Shopping cart management
- Order placement and tracking
- Order history and status updates
- Review submission and management

### Seller Features
- Seller dashboard for product management
- Product listing and inventory management
- Order management and tracking
- Sales analytics and revenue tracking
- Performance metrics and ratings

### Admin Features
- Platform administration dashboard
- User management
- Product moderation and management
- Order and payment oversight
- Revenue analytics

## Technology Stack

### Backend
- **Framework**: Spring Boot 3.1.0
- **Language**: Java 17
- **Database**: MySQL 8.0
- **Security**: Spring Security, JWT Authentication
- **ORM**: JPA/Hibernate
- **Build Tool**: Maven

### Frontend
- **Library**: React 18.2.0
- **Build Tool**: Vite
- **Styling**: Tailwind CSS
- **HTTP Client**: Axios
- **State Management**: Zustand
- **Routing**: React Router v6
- **Icons**: Lucide React

## Project Structure

```
ShopEZ/
├── shopez-backend/              # Spring Boot Application
│   ├── src/
│   │   ├── main/java/com/shopez/
│   │   │   ├── controller/      # REST Controllers
│   │   │   ├── service/         # Business Logic
│   │   │   ├── model/           # Entity Classes
│   │   │   ├── repository/      # Database Access
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── security/        # JWT & Security Config
│   │   │   └── config/          # Spring Configuration
│   │   └── resources/
│   │       └── application.properties
│   └── pom.xml
│
└── shopez-frontend/             # React Application
    ├── src/
    │   ├── pages/               # Page Components
    │   ├── components/          # Reusable Components
    │   ├── api/                 # API Client & Axios Config
    │   ├── store/               # Zustand Store
    │   ├── App.jsx
    │   └── main.jsx
    ├── package.json
    ├── vite.config.js
    └── tailwind.config.js
```

## Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Node.js 16+ and npm
- Maven 3.6+

## Installation & Setup

### Backend Setup

1. **Navigate to backend directory:**
   ```bash
   cd shopez-backend
   ```

2. **Create MySQL Database:**
   ```sql
   CREATE DATABASE shopez;
   ```

3. **Configure database connection** in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/shopez?useSSL=false&serverTimezone=UTC
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

4. **Build and run:**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

   Backend will be available at: `http://localhost:8080`

### Frontend Setup

1. **Navigate to frontend directory:**
   ```bash
   cd shopez-frontend
   ```

2. **Install dependencies:**
   ```bash
   npm install
   ```

3. **Start development server:**
   ```bash
   npm run dev
   ```

   Frontend will be available at: `http://localhost:3000`

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login user
- `GET /api/auth/me` - Get current user

### Products
- `GET /api/products` - Get all products (paginated)
- `GET /api/products/{id}` - Get product by ID
- `GET /api/products/category/{categoryId}` - Get products by category
- `GET /api/products/search` - Search products
- `GET /api/products/trending` - Get trending products
- `GET /api/products/new-arrivals` - Get new arrivals
- `POST /api/products` - Create product (Seller/Admin)
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product

### Cart
- `GET /api/cart/{userId}` - Get user cart
- `POST /api/cart/{userId}/add` - Add item to cart
- `DELETE /api/cart/{userId}/item/{productId}` - Remove item from cart
- `PUT /api/cart/{userId}/item/{productId}` - Update cart item quantity
- `DELETE /api/cart/{userId}/clear` - Clear cart

### Orders
- `POST /api/orders` - Create order
- `GET /api/orders/{id}` - Get order by ID
- `GET /api/orders/user/{userId}` - Get user orders
- `PUT /api/orders/{id}/status` - Update order status
- `PUT /api/orders/{id}/payment-status` - Update payment status

### Categories
- `GET /api/categories` - Get all categories
- `GET /api/categories/{id}` - Get category by ID
- `POST /api/categories` - Create category
- `PUT /api/categories/{id}` - Update category
- `DELETE /api/categories/{id}` - Delete category

### Reviews
- `POST /api/reviews` - Create review
- `GET /api/reviews/product/{productId}` - Get product reviews
- `PUT /api/reviews/{id}` - Update review
- `DELETE /api/reviews/{id}` - Delete review

## Database Schema

### Key Tables
- **users** - User accounts and authentication
- **categories** - Product categories
- **products** - Product listings
- **product_images** - Product images
- **carts** - Shopping carts
- **cart_items** - Cart items
- **orders** - User orders
- **order_items** - Order items
- **reviews** - Product reviews
- **addresses** - User addresses

## Default Admin Credentials

```
Email: admin@shopez.com
Password: admin123
```

## Running Tests

### Backend Tests
```bash
cd shopez-backend
mvn test
```

### Frontend Tests
```bash
cd shopez-frontend
npm test
```

## Build for Production

### Backend
```bash
cd shopez-backend
mvn clean package
java -jar target/shopez-backend-1.0.0.jar
```

### Frontend
```bash
cd shopez-frontend
npm run build
# Deploy dist folder to your hosting
```

## Security Features

- JWT-based authentication
- Password encryption with BCrypt
- CORS enabled for frontend communication
- Role-based access control (CUSTOMER, SELLER, ADMIN)
- Secure API endpoints with Spring Security

## Future Enhancements

- Payment gateway integration (Stripe, PayPal)
- Email notifications
- SMS alerts
- Advanced analytics
- Wishlist functionality
- Product recommendations
- Live chat support
- Mobile app (React Native)
- Real-time notifications

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License.

## Support

For issues and questions, please open an issue on GitHub or contact support@shopez.com

---

**Built with ❤️ by ShopEZ Team**
