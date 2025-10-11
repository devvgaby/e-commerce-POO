package com.devvgaby;

import java.sql.Connection;
import java.util.ArrayList;

import com.devvgaby.dao.AdminDAO;
import com.devvgaby.dao.CartDAO;
import com.devvgaby.dao.CustomerDAO;
import com.devvgaby.dao.PaymentBankSlipDAO;
import com.devvgaby.dao.PaymentCardDAO;
import com.devvgaby.dao.ProductDAO;
import com.devvgaby.dao.UserDAO;
import com.devvgaby.database.DatabaseConnection;
import com.devvgaby.models.Admin;
import com.devvgaby.models.Cart;
import com.devvgaby.models.Customer;
import com.devvgaby.models.PaymentBankSlip;
import com.devvgaby.models.PaymentCard;
import com.devvgaby.models.Product;
import com.devvgaby.models.User;

import io.javalin.Javalin;

public class App {

    public static ArrayList<Product> dbProducts = new ArrayList<>();

    public static void main(String[] args) {
        // System.out.println("Hello World!");

        // Configuration cfg = new Configuration(Configuration.VERSION_2_3_34);
        // cfg.setClassForTemplateLoading(App.class, "/templates");
        // cfg.setDefaultEncoding("UTF-8");
        // Javalin app = Javalin.create(config -> {
        //     config.staticFiles.add(staticFiles -> {
        //         // staticFiles.directory = "/public"; 
        //         staticFiles.location = Location.CLASSPATH;
        //     });
        //     config.fileRenderer(new JavalinFreemarker(cfg));
        // }).start(7070);
        // app.get("/", ctx -> {
        //     Map<String, String> model = Map.of("nome", "Gabrielly");
        //     ctx.render("index.ftl", model);
        // });
        // app.get("/register", ctx -> {
        //     ctx.render("register.ftl");
        // });
        // app.post("/products", ctx -> {
        //     String name = ctx.formParam("name");
        //     String title = ctx.formParam("title");
        //     String singer = ctx.formParam("singer");
        //     Double price = Double.parseDouble(ctx.formParam("price"));
        //     String category = ctx.formParam("category");
        //     Product product = new Product(0, name, title, singer, price, category);
        //     ctx.render("products.ftl", Map.of("product", product));
        // });
        Connection conn = DatabaseConnection.getConnection();

        UserDAO userDAO = new UserDAO(conn);
        AdminDAO adminDAO = new AdminDAO(conn);
        CustomerDAO customerDAO = new CustomerDAO(conn);
        ProductDAO productDAO = new ProductDAO(conn);
        PaymentCardDAO cardDAO = new PaymentCardDAO(conn);
        PaymentBankSlipDAO slipDAO = new PaymentBankSlipDAO(conn);
        CartDAO cartDAO = new CartDAO(conn);

        Javalin app = Javalin.create().start(7000);

        // ----------------- USER ROUTES -----------------
        app.get("/users", ctx -> ctx.json(userDAO.findAllUsers()));

        app.post("/users", ctx -> {
            User user = ctx.bodyAsClass(User.class);
            userDAO.saveUser(user);
            ctx.status(201).result("User created successfully!");
        });

        app.get("/users/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            User user = userDAO.findUserById(id);
            if (user != null) {
                ctx.json(user); 
            }else {
                ctx.status(404).result("User not found");
            }
        });

        app.put("/users/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            User user = ctx.bodyAsClass(User.class);
            user.setId(id);
            boolean updated = userDAO.updateUser(user);
            ctx.result(updated ? "User updated" : "User not found");
        });

        app.delete("/users/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            boolean deleted = userDAO.deleteUser(id);
            ctx.result(deleted ? "User deleted" : "User not found");
        });

        // ----------------- ADMIN ROUTES -----------------
        app.get("/admins", ctx -> ctx.json(adminDAO.findAllAdmins()));

        app.post("/admins", ctx -> {
            Admin admin = ctx.bodyAsClass(Admin.class);
            adminDAO.saveAdmin(admin);
            ctx.status(201).result("Admin created successfully!");
        });

        app.get("/admins/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Admin admin = adminDAO.findAdminById(id);
            if (admin != null) {
                ctx.json(admin); 
            }else {
                ctx.status(404).result("Admin not found");
            }
        });

        app.put("/admins/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Admin admin = ctx.bodyAsClass(Admin.class);
            admin.setId(id);
            boolean updated = adminDAO.updateAdmin(admin);
            ctx.result(updated ? "Admin updated" : "Admin not found");
        });

        app.delete("/admins/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            boolean deleted = adminDAO.deleteAdmin(id);
            ctx.result(deleted ? "Admin deleted" : "Admin not found");
        });

        // ----------------- CUSTOMER ROUTES -----------------
        app.get("/customers", ctx -> ctx.json(customerDAO.findAllCustomers()));

        app.post("/customers", ctx -> {
            Customer customer = ctx.bodyAsClass(Customer.class);
            customerDAO.saveCustomer(customer);
            ctx.status(201).result("Customer created successfully!");
        });

        app.get("/customers/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Customer customer = customerDAO.findCustomerById(id);
            if (customer != null) {
                ctx.json(customer); 
            }else {
                ctx.status(404).result("Customer not found");
            }
        });

        app.put("/customers/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Customer customer = ctx.bodyAsClass(Customer.class);
            customer.setId(id);
            boolean updated = customerDAO.updateCustomer(customer);
            ctx.result(updated ? "Customer updated" : "Customer not found");
        });

        app.delete("/customers/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            boolean deleted = customerDAO.deleteCustomer(id);
            ctx.result(deleted ? "Customer deleted" : "Customer not found");
        });

        // ----------------- PRODUCT ROUTES -----------------
        app.get("/products", ctx -> ctx.json(productDAO.findAllProducts()));

        app.post("/products", ctx -> {
            Product product = ctx.bodyAsClass(Product.class);
            productDAO.saveProduct(product);
            ctx.status(201).result("Product created successfully!");
        });

        app.get("/products/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Product product = productDAO.findProductById(id);
            if (product != null) {
                ctx.json(product); 
            }else {
                ctx.status(404).result("Product not found");
            }
        });

        app.put("/products/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Product product = ctx.bodyAsClass(Product.class);
            product.setId(id);
            boolean updated = productDAO.updateProduct(product);
            ctx.result(updated ? "Product updated" : "Product not found");
        });

        app.delete("/products/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            boolean deleted = productDAO.deleteProduct(id);
            ctx.result(deleted ? "Product deleted" : "Product not found");
        });

        // ----------------- PAYMENT CARD ROUTES -----------------
        app.get("/cards", ctx -> ctx.json(cardDAO.findAllPaymentCards()));

        app.post("/cards", ctx -> {
            PaymentCard card = ctx.bodyAsClass(PaymentCard.class);
            cardDAO.savePaymentCard(card);
            ctx.status(201).result("PaymentCard created!");
        });

        app.get("/cards/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            PaymentCard card = cardDAO.findPaymentCardById(id);
            if (card != null) {
                ctx.json(card); 
            }else {
                ctx.status(404).result("PaymentCard not found");
            }
        });

        app.put("/cards/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            PaymentCard card = ctx.bodyAsClass(PaymentCard.class);
            card.setId(id);
            boolean updated = cardDAO.updatePaymentCard(card);
            ctx.result(updated ? "PaymentCard updated" : "PaymentCard not found");
        });

        app.delete("/cards/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            boolean deleted = cardDAO.deletePaymentCard(id);
            ctx.result(deleted ? "PaymentCard deleted" : "PaymentCard not found");
        });

        // ----------------- PAYMENT BANK SLIP ROUTES -----------------
        app.get("/slips", ctx -> ctx.json(slipDAO.findAllPaymentBankSlips()));

        app.post("/slips", ctx -> {
            PaymentBankSlip slip = ctx.bodyAsClass(PaymentBankSlip.class);
            slipDAO.savePaymentBankSlip(slip);
            ctx.status(201).result("PaymentBankSlip created!");
        });

        app.get("/slips/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            PaymentBankSlip slip = slipDAO.findPaymentBankSlipById(id);
            if (slip != null) {
                ctx.json(slip); 
            }else {
                ctx.status(404).result("PaymentBankSlip not found");
            }
        });

        app.put("/slips/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            PaymentBankSlip slip = ctx.bodyAsClass(PaymentBankSlip.class);
            slip.setId(id);
            boolean updated = slipDAO.updatePaymentBankSlip(slip);
            ctx.result(updated ? "PaymentBankSlip updated" : "PaymentBankSlip not found");
        });

        app.delete("/slips/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            boolean deleted = slipDAO.deletePaymentBankSlip(id);
            ctx.result(deleted ? "PaymentBankSlip deleted" : "PaymentBankSlip not found");
        });

        // ----------------- CART ROUTES -----------------
        app.get("/carts", ctx -> ctx.json(cartDAO.findAllCarts()));

        app.post("/carts", ctx -> {
            Cart cart = ctx.bodyAsClass(Cart.class);
            cartDAO.saveCart(cart);
            ctx.status(201).result("Cart created successfully!");
        });

        app.get("/carts/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Cart cart = cartDAO.findCartById(id);
            if (cart != null) {
                ctx.json(cart); 
            }else {
                ctx.status(404).result("Cart not found");
            }
        });

        app.put("/carts/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Cart cart = ctx.bodyAsClass(Cart.class);
            boolean updated = cartDAO.updateCart(id, cart);
            ctx.result(updated ? "Cart updated" : "Cart not found");
        });

        app.delete("/carts/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            boolean deleted = cartDAO.deleteCart(id);
            ctx.result(deleted ? "Cart deleted" : "Cart not found");
        });
    }
}
