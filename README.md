# Zestia Fashion

An online store, an admin dashboard and a point-of-sale system for a fashion shop, in one project.

Team graduation project at FPT Polytechnic, built from June to September 2026.

## Features

**Customers**
- Browse products by color and size, compare products, keep a wishlist and cart
- Pay by cash on delivery, MoMo or ZaloPay (test environments)
- Track orders, request returns and exchanges, review purchased items
- Chat with an AI assistant that can hand over to staff

**Staff**
- Confirm shifts, check in and out
- Sell at the counter with the point-of-sale screen
- Process orders, returns and support chats

**Admin**
- Dashboard and sales statistics
- Products, stock, orders, customers, employees and work schedules
- Vouchers, promotions and lucky wheel campaigns

The interface is available in Vietnamese and English.

## Tech

| Part | Used |
|---|---|
| Back end | Java 21, Spring Boot 3, Spring Security, JPA/Hibernate |
| Front end | Vue 3, Vue Router, Vue I18n, Vite, Bootstrap 5, Chart.js |
| Database | SQL Server |
| Connected services | MoMo and ZaloPay sandboxes, VietQR, Google Sign-In, Gmail SMTP, OpenAI API |

## How stock is protected

- Checkout locks the product variant, so two customers cannot buy the last item at the same time.
- Payment results are checked against the order amount and processed once, even if the gateway sends them twice.
- A failed or expired payment returns the stock and the voucher exactly once.
- Every stock change is recorded in the `Bien_dong_ton_kho` table.

## Run it locally

You need JDK 21, Node.js 22 or later, and SQL Server.

**1. Database.** This command deletes and recreates the `fashion_shop` database.

```bash
sqlcmd -S localhost,1433 -U sa -P <your-password> -C -f 65001 -i database/fashion_shop.sql
```

**2. Back end**, at http://localhost:8080. Copy the settings you need from `backend/.env.example` into environment variables. At minimum, set `DB_PASSWORD` and `JWT_SECRET`.

```bash
cd backend
./mvnw spring-boot:run
```

**3. Front end**, at http://localhost:5173.

```bash
cd frontend
npm install
npm run dev
```

Google Sign-In, email and the AI chat need your own keys. A longer guide in Vietnamese is in [HUONG_DAN_CHAY_DU_AN.md](HUONG_DAN_CHAY_DU_AN.md).

**Demo accounts** (local sample data, password `123456`):

| Role | Account |
|---|---|
| Admin | `admin` |
| Staff | `nv_pos` |
| Customer | `minhanh.tran@zestia.vn` |

Run the back-end tests with `./mvnw test` in the `backend` folder.

## My part

I worked on checkout with MoMo and ZaloPay, the point-of-sale screen, order tracking, the statistics dashboard and staff shift scheduling. I wrote 41 of the 68 commits in the original project. Some were made with AI assistance, and those commits name Claude as co-author.

## Team

GitHub accounts in the commit history: [Bao-Nhung](https://github.com/Bao-Nhung), [Thanhit0903](https://github.com/Thanhit0903), [phuongthuy2008](https://github.com/phuongthuy2008), [AMinh1176](https://github.com/AMinh1176)

## About this copy

This is a public copy, published with the team's agreement. Private keys, payment accounts and contact details were removed from the full commit history. In the sample data, real names, phone numbers and email addresses were replaced with made-up ones.
