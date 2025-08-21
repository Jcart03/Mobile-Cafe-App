package com.mobile_cafe.model

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.database.sqlite.SQLiteStatement
import com.mobile_cafe.model.data.*
import com.mobile_cafe.model.dtos.AdminDTO
import com.mobile_cafe.model.dtos.CustomerDTO
import com.mobile_cafe.model.dtos.OrderDTO
import com.mobile_cafe.model.dtos.OrderDetailsDTO
import com.mobile_cafe.model.dtos.PaymentDTO
import com.mobile_cafe.model.dtos.ProductDTO



/* Database Config*/
private const val DataBaseName = "CourseWorkDB.db"
private const val ver : Int = 1

class DBHelper( val context: Context) : SQLiteOpenHelper(context, DataBaseName,null , ver) {

    /* Customer Table */
    private val CustomerTableName = "TCustomer"
    private val Customer_Column_ID = "CusId"
    private val Customer_Column_FullName = "CusFullName"
    private val Customer_Column_Email = "CusEmail"
    private val Customer_Column_PhoneNo = "CusPhoneNo"
    private val Customer_Column_UserName = "CusUserName"
    private val Customer_Column_Password = "CusPassword"
    private val Customer_Column_IsActive = "CusIsActive"

    /* Admin Table */
    private val AdminTableName = "TAdmin"
    private val Admin_Column_ID = "AdminId"
    private val Admin_Column_FullName = "AdminFullName"
    private val Admin_Column_Email = "AdminEmail"
    private val Admin_Column_PhoneNo = "AdminPhoneNo"
    private val Admin_Column_UserName = "AdminUserName"
    private val Admin_Column_Password = "AdminPassword"
    private val Admin_Column_IsActive = "AdminIsActive"

    private val OrderTableName = "TOrder"
    private val Order_Column_ID = "OrderId"
    private val Order_Column_CusId = "CusId"
    private val Order_Column_OrderDate = "OrderDate"
    private val Order_Column_OrderTime = "OrderTime"
    private val Order_Column_OrderStatus = "OrderStatus"

    private val OrderDetailsTableName = "TOrderDetails"
    private val OrderDetails_Column_ID = "OrderDetailsId"
    private val OrderDetails_Column_OrderID = "OrderId"
    private val OrderDetails_Column_ProductID = "ProductId"

    private val PaymentTableName = "TPayment"
    private val Payment_Column_ID = "PaymentId"
    private val Payment_Column_OrderID = "OrderId"
    private val Payment_Column_PaymentType = "PaymentType"
    private val Payment_Column_Amount = "Amount"
    private val Payment_Column_Date = "PaymentDate"

    private val ProductTableName = "TProduct"
    private val Product_Column_ID = "ProdId"
    private val Product_Column_Name = "ProdName"
    private val Product_Column_Image = "ProdImage"
    private val Product_Column_Price = "ProdPrice"
    private val Product_Column_IsAvailable = "ProdIsAvailable"
    // Define other tables here

    // ..............................................................................
    // This is called the first time a database is accessed
    // Create a new database if not exist
    override fun onCreate(db: SQLiteDatabase?) {

        // Create Customer table
        var sqlCreateStatement: String =
            "CREATE TABLE $CustomerTableName ( $Customer_Column_ID INTEGER PRIMARY KEY AUTOINCREMENT, $Customer_Column_FullName TEXT NOT NULL, " +
                    " $Customer_Column_Email TEXT NOT NULL, $Customer_Column_PhoneNo TEXT NOT NULL, $Customer_Column_UserName TEXT NOT NULL, " +
                    " $Customer_Column_Password TEXT NOT NULL, $Customer_Column_IsActive INTEGER NOT NULL )"

        db?.execSQL(sqlCreateStatement)
//..........................................................
        //Create Admin table
        sqlCreateStatement =
            "CREATE TABLE $AdminTableName ( $Admin_Column_ID INTEGER PRIMARY KEY AUTOINCREMENT, $Admin_Column_FullName TEXT NOT NULL, " +
                    " $Admin_Column_Email TEXT NOT NULL, $Admin_Column_PhoneNo TEXT NOT NULL, $Admin_Column_UserName TEXT NOT NULL, " +
                    " $Admin_Column_Password TEXT NOT NULL, $Admin_Column_IsActive INTEGER NOT NULL )"

        db?.execSQL(sqlCreateStatement)
//..........................................................
//     Create OrderDetails table
        sqlCreateStatement =
            "CREATE TABLE $OrderDetailsTableName ( $OrderDetails_Column_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    " $OrderDetails_Column_OrderID INTEGER NOT NULL," +
                    "$OrderDetails_Column_ProductID INTEGER NOT NULL )"

        db?.execSQL(sqlCreateStatement)
//..........................................................
//      Create Order table
        sqlCreateStatement = "CREATE TABLE $OrderTableName ( " +
                "$Order_Column_ID	INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$Order_Column_CusId	INTEGER NOT NULL, " +
                "$Order_Column_OrderDate	TEXT NOT NULL, " +
                "$Order_Column_OrderTime	TEXT NOT NULL, " +
                "$Order_Column_OrderStatus	INTEGER NOT NULL DEFAULT 0 )"

        db?.execSQL(sqlCreateStatement)
//..........................................................
//      Create Payment table
        sqlCreateStatement = "CREATE TABLE $PaymentTableName ( " +
                "$Payment_Column_ID	INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$Payment_Column_OrderID	INTEGER NOT NULL, " +
                "$Payment_Column_PaymentType	INTEGER NOT NULL, " +
                "$Payment_Column_Amount	REAL NOT NULL DEFAULT 0.0, " +
                "$Payment_Column_Date	TEXT NOT NULL )"

        db?.execSQL(sqlCreateStatement)
//..........................................................
//      Create Product table
        sqlCreateStatement = "CREATE TABLE $ProductTableName ( " +
                "$Product_Column_ID	INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$Product_Column_Name	TEXT NOT NULL, " +
                "$Product_Column_Image	BLOB, " +
                "$Product_Column_Price	REAL NOT NULL DEFAULT 0.0, " +
                "$Product_Column_IsAvailable	INTEGER NOT NULL DEFAULT 1 ) "

        db?.execSQL(sqlCreateStatement)
//............................... ...........................
        /**
         * testing...
         */
        val coffee = InitDatabase.convertToByteArray(InitDatabase.coffee, context)
        val cake = InitDatabase.convertToByteArray(InitDatabase.cake, context)
        val tea = InitDatabase.convertToByteArray(InitDatabase.tea, context)

        var sqlInsertStatement: String =
            "INSERT INTO $CustomerTableName ($Customer_Column_FullName, " +
                    "$Customer_Column_Email, " +
                    "$Customer_Column_PhoneNo, " +
                    "$Customer_Column_UserName, " +
                    "$Customer_Column_Password, " +
                    "$Customer_Column_IsActive) " +
                    "VALUES ('John Doe', 'johndoe@example.com', '123-456-7890', 'jdoe', 'password123', 0)"
        db?.execSQL(sqlInsertStatement)
//............................... ...........................
        sqlInsertStatement = "INSERT INTO $CustomerTableName ($Customer_Column_FullName, " +
                "$Customer_Column_Email, " +
                "$Customer_Column_PhoneNo, " +
                "$Customer_Column_UserName, " +
                "$Customer_Column_Password, " +
                "$Customer_Column_IsActive) " +
                "VALUES ('Jane Doe', 'janedoe@example.com', '234-567-8901', 'janedoe', 'password456', 0)"
        db?.execSQL(sqlInsertStatement)

        sqlInsertStatement = "INSERT INTO $ProductTableName ($Product_Column_Name, " +
                "$Product_Column_Image, " +
                "$Product_Column_Price, " +
                "$Product_Column_IsAvailable) " +
                "VALUES (?, ?, ?, 1)"
        db?.compileStatement(sqlInsertStatement)?.apply {
            bindString(1, "Cake")
            bindBlob(2, cake)
            bindDouble(3, 6.99)
        }?.executeInsert()
        sqlInsertStatement = "INSERT INTO $ProductTableName ($Product_Column_Name, " +
                "$Product_Column_Image, " +
                "$Product_Column_Price, " +
                "$Product_Column_IsAvailable) " +
                "VALUES (?, ?, ?, 1)"
        db?.compileStatement(sqlInsertStatement)?.apply {
            bindString(1, "Coffee")
            bindBlob(2, coffee)
            bindDouble(3, 4.99)
        }?.executeInsert()
        sqlInsertStatement = "INSERT INTO $ProductTableName ($Product_Column_Name, " +
                "$Product_Column_Image, " +
                "$Product_Column_Price, " +
                "$Product_Column_IsAvailable) " +
                "VALUES (?, ?, ?, 1)"
        db?.compileStatement(sqlInsertStatement)?.apply {
            bindString(1, "Tea")
            bindBlob(2, tea)
            bindDouble(3, 3.99)
        }?.executeInsert()

    }



    override fun onUpgrade(p0: SQLiteDatabase?, p1: Int, p2: Int) {
        //TODO("Not yet implemented")
    }




    // This is called if the database ver. is changed

//..........................................................
    // other functions
    /**
     * Simple function to abstract CUD elements to the repositories
     * @param sqlQuery: String
     * @return null
     */
    fun executeCUD(sqlQuery: String) {
        val db:SQLiteDatabase = this.writableDatabase
        db.execSQL(sqlQuery)
        db.close()
    }

    /**
     * adds a new customer to the table
     * @param customer: Customer
     * @return null
     */
    fun createCustomer(customer: CustomerDTO): Boolean {
        val db: SQLiteDatabase = this.writableDatabase
        try {
            val values = ContentValues().apply {
                put(Customer_Column_FullName, customer.fullName)
                put(Customer_Column_Email, customer.email)
                put(Customer_Column_PhoneNo, customer.phoneNo)
                put(Customer_Column_UserName, customer.userName)
                put(Customer_Column_Password, customer.hashPwd)
                put(Customer_Column_IsActive, customer.status)
            }
            db.insert(CustomerTableName, null, values)
            db.close()
        } catch (e: Exception) {
            return false
        }
       return true
   }
    /**
     * creates a new admin entry for the admin table
     * @param admin: Admin
     * @return null
     *
     */
    fun createAdmin(admin: AdminDTO) {
        val db: SQLiteDatabase = this.writableDatabase
        val values = ContentValues().apply {
            put(Admin_Column_FullName, admin.fullName)
            put(Admin_Column_Email, admin.email)
            put(Admin_Column_PhoneNo, admin.phoneNo)
            put(Admin_Column_UserName, admin.userName)
            put(Admin_Column_Password, admin.hashPwd)
            put(Admin_Column_IsActive, admin.status)
        }
        db.insert(AdminTableName, null, values)
        db.close()
    }
    /**
     * creates a new order entry for the order table
     * @param order: Order
     * @return null
     *
     */
    fun createOrder(order: OrderDTO) : Int {
        val db: SQLiteDatabase = this.writableDatabase
        val values = ContentValues().apply {
            put(Order_Column_CusId, order.cusId)
            put(Order_Column_OrderDate, order.date)
            put(Order_Column_OrderTime, order.time)
            put(Order_Column_OrderStatus, order.isAvailable)
        }
        val orderId =  db.insert(OrderTableName, null, values)

        return if (orderId != -1L) {
            orderId.toInt()
        } else {
            -1
        }
        db.close()
    }
    /**
     * creates a new product entry for the product table
     * @param product: Product
     * @return null
     */
    fun createProduct(product: ProductDTO) {
        val db: SQLiteDatabase = this.writableDatabase

        val query= ("INSERT INTO $ProductTableName " +
                "($Product_Column_Name, $Product_Column_Image, $Product_Column_Price, $Product_Column_IsAvailable)" +
                "VALUES (?, ?, ?, ${product.status}")
        val statement:SQLiteStatement = db.compileStatement(query)
        statement.bindString(1, product.name)
        statement.bindBlob(2, product.image.data)
        statement.bindDouble(3, product.price)
        statement.executeInsert()
        db.close()
    }
    /**
     * creates a new payment entry for the payment table
     * @param payment: Payment
     * @return null
     */
    fun createPayment(payment: PaymentDTO) {
        val db: SQLiteDatabase = this.writableDatabase

        val values = ContentValues().apply {
            put(Payment_Column_OrderID, payment.orderId)
            put(Payment_Column_PaymentType, payment.paymentType)
            put(Payment_Column_Amount, payment.amount)
            put(Payment_Column_Date, payment.date)
        }
        db.insert(PaymentTableName, null, values)
        db.close()
    }
    /**
     * creates a new OrderDetails entry for the OrderDetails table
     * @param orderDetails: OrderDetails
     * @return null
     */
    fun createOrderDetails(orderDetails: OrderDetailsDTO) {
        val db: SQLiteDatabase = this.writableDatabase
        val values = ContentValues().apply {
            put(OrderDetails_Column_OrderID, orderDetails.orderId)
            put(OrderDetails_Column_ProductID, orderDetails.productId)
        }
        db.insert(OrderDetailsTableName, null, values)
        db.close()
    }

    /**
     * Retrieves Customer Table as an arraylist<Customer>
     * @return ArrayList<Customer>?
     */
    fun getAllCustomers(): ArrayList<Customer> {
        val customerList = ArrayList<Customer>()
        var customer:Customer
        val db: SQLiteDatabase = this.readableDatabase
        val query = "SELECT * FROM $CustomerTableName"

        val cursor: Cursor = db.rawQuery(query, null)
       try {
           if (cursor.moveToFirst()) {
               do {
                   customer = Customer(
                       id = cursor.getInt(cursor.getColumnIndexOrThrow(Customer_Column_ID)),
                       fullName = cursor.getString(cursor.getColumnIndexOrThrow(Customer_Column_FullName)),
                       email = cursor.getString(cursor.getColumnIndexOrThrow(Customer_Column_Email)),
                       phoneNo = cursor.getString(cursor.getColumnIndexOrThrow(Customer_Column_PhoneNo)),
                       userName = cursor.getString(cursor.getColumnIndexOrThrow(Customer_Column_UserName)),
                       hashPwd = cursor.getString(cursor.getColumnIndexOrThrow(Customer_Column_Password)),
                       status = cursor.getInt(cursor.getColumnIndexOrThrow(Customer_Column_IsActive))
                   )
                   customerList.add(customer)
               } while (cursor.moveToNext())
           }
       } catch (e: Exception) {
           cursor.close()
           db.close()
           print(e.stackTraceToString()) //array not found or empty cells
       }
        cursor.close()
        db.close()

        return customerList
    }
    /**
     * Retrieves Order Table as an arraylist<Order>
     * @return ArrayList<Order>?
     */
    fun getAllOrders(): ArrayList<Order> {
        val orderList = ArrayList<Order>()
        var order:Order
        val db: SQLiteDatabase = this.readableDatabase
        val query = "SELECT * FROM $OrderTableName"

        val cursor: Cursor = db.rawQuery(query, null)
        try {
            if (cursor.moveToFirst()) {
                do {
                    order = Order(
                        id = cursor.getInt(cursor.getColumnIndexOrThrow(Order_Column_ID)),
                        cusId = cursor.getInt(cursor.getColumnIndexOrThrow(Order_Column_CusId)),
                        date = cursor.getString(cursor.getColumnIndexOrThrow(Order_Column_OrderDate)),
                        time = cursor.getString(cursor.getColumnIndexOrThrow(Order_Column_OrderTime)),
                        status = cursor.getInt(cursor.getColumnIndexOrThrow(Order_Column_OrderStatus))
                    )
                    orderList.add(order)
                } while (cursor.moveToNext())
            }
        } catch (e: Exception) {
            cursor.close()
            db.close()
            print(e.stackTraceToString()) //array not found or empty cells
        }
        cursor.close()
        db.close()

        return orderList
    }
    /**
     * Retrieves Payment Table as an arraylist<Payment>
     * @return ArrayList<Payment>?
     */
    fun getAllPayments(): ArrayList<Payment> {
        val paymentList = ArrayList<Payment>()
        val db: SQLiteDatabase = this.readableDatabase
        var payment: Payment
        val sqlStatement = "SELECT * FROM $PaymentTableName"

        val cursor: Cursor = db.rawQuery(sqlStatement, null)
    try {
        if (cursor.moveToFirst()) {
            do {
                payment = Payment(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(Payment_Column_ID)),
                    orderId = cursor.getInt(cursor.getColumnIndexOrThrow(Payment_Column_OrderID)),
                    paymentType = cursor.getInt(
                        cursor.getColumnIndexOrThrow(
                            Payment_Column_PaymentType
                        )
                    ),
                    amount = cursor.getDouble(cursor.getColumnIndexOrThrow(Payment_Column_Amount)),
                    date = cursor.getString(cursor.getColumnIndexOrThrow(Payment_Column_Date))
                )
                paymentList.add(payment)
            } while (cursor.moveToNext())
        }
    } catch (e: Exception) {
        cursor.close()
        db.close()
        print(e.stackTraceToString()) //array not found or empty cells
    }

        cursor.close()
        db.close()

        return paymentList
    }

    /**
     * Retrieves Admin Table as an arrayList<Admin>
     * @return ArrayList<Admin>?
     */
    fun getAllAdmins(): ArrayList<Admin> {
        val adminList = ArrayList<Admin>()
        var admin:Admin
        val db: SQLiteDatabase = this.readableDatabase
        val query = "SELECT * FROM $AdminTableName"

        val cursor: Cursor = db.rawQuery(query, null)
        try {
            if (cursor.moveToFirst()) {
                do {

                    admin = Admin(
                        id = cursor.getInt(cursor.getColumnIndexOrThrow(Admin_Column_ID)),
                        fullName = cursor.getString(cursor.getColumnIndexOrThrow(Admin_Column_FullName)),
                        email = cursor.getString(cursor.getColumnIndexOrThrow(Admin_Column_Email)),
                        phoneNo = cursor.getString(cursor.getColumnIndexOrThrow(Admin_Column_PhoneNo)),
                        userName = cursor.getString(cursor.getColumnIndexOrThrow(Admin_Column_UserName)),
                        hashPwd = cursor.getString(cursor.getColumnIndexOrThrow(Admin_Column_Password)),
                        status = cursor.getInt(cursor.getColumnIndexOrThrow(Admin_Column_IsActive))
                    )
                    adminList.add(admin)
                } while (cursor.moveToNext())
            }
        } catch (e: Exception) {
            cursor.close()
            db.close()
            print(e.stackTraceToString())
             //array not found or empty cells
        }
        cursor.close()
        db.close()

        return adminList
    }
    /**
     * Retrieves Product Table as an arrayList<Admin>
     * @return ArrayList<Product>?
     */
    fun getAllProducts(): ArrayList<Product> {
        val productList = ArrayList<Product>()
        val db: SQLiteDatabase = this.readableDatabase
        var product: Product
        val sqlStatement = "SELECT * FROM $ProductTableName"

        val cursor: Cursor = db.rawQuery(sqlStatement, null)
        try {
            if (cursor.moveToFirst()) {
                do {
                    product = Product(
                        id = cursor.getInt(cursor.getColumnIndexOrThrow(Product_Column_ID)),
                        name = cursor.getString(cursor.getColumnIndexOrThrow(Product_Column_Name)),
                        image = Blob(cursor.getBlob(cursor.getColumnIndexOrThrow(Product_Column_Image))),
                        price = cursor.getDouble(cursor.getColumnIndexOrThrow(Product_Column_Price)),
                        status = cursor.getInt(cursor.getColumnIndexOrThrow(Product_Column_IsAvailable))
                    )
                    productList.add(product)
                } while (cursor.moveToNext())
            }
        } catch (e: Exception) {
            cursor.close()
            db.close()
            print(e.stackTraceToString()) //array not found or empty cells
        }

        cursor.close()
        db.close()

        return productList
    }

    /**
     * Retrieves OrderDetails Table as arrayList<OrderDetails>
     * @return ArrayList<OrderDetails>?
     */
    fun getAllOrderDetails(): ArrayList<OrderDetails> {
        val orderDetailsList = ArrayList<OrderDetails>()
        val db: SQLiteDatabase = this.readableDatabase
        var orderDetails: OrderDetails
        val sqlStatement = "SELECT * FROM $OrderDetailsTableName"

        val cursor: Cursor = db.rawQuery(sqlStatement, null)
        try {
            if (cursor.moveToFirst()) {
                do {
                    orderDetails = OrderDetails(
                        id = cursor.getInt(cursor.getColumnIndexOrThrow(OrderDetails_Column_ID)),
                        orderId = cursor.getInt(cursor.getColumnIndexOrThrow(OrderDetails_Column_OrderID)),
                        productId = cursor.getInt(cursor.getColumnIndexOrThrow(OrderDetails_Column_ProductID))
                    )
                    orderDetailsList.add(orderDetails)
                } while (cursor.moveToNext())
            }
        } catch (e: Exception) {
            cursor.close()
            db.close()
            print(e.stackTraceToString()) //array not found or empty cells
        }

        cursor.close()
        db.close()

        return orderDetailsList
    }

    /**
     * Retrieves A Specific Customer By their ID
     * @param id: Int
     * @return CustomerDTO?
     */
    fun getCustomerById(id: Int): CustomerDTO { //Returns all customer information
        val db:SQLiteDatabase = this.readableDatabase
        lateinit var customer:CustomerDTO
        val cursor = db.rawQuery("SELECT * FROM $CustomerTableName WHERE $Customer_Column_ID = ?", arrayOf(id.toString()))
        try {
            if (cursor.moveToFirst()) {
                customer = CustomerDTO(
                    fullName = cursor.getString(cursor.getColumnIndexOrThrow(Customer_Column_FullName)),
                    email = cursor.getString(cursor.getColumnIndexOrThrow(Customer_Column_Email)),
                    phoneNo = cursor.getString(cursor.getColumnIndexOrThrow(Customer_Column_PhoneNo)),
                    userName = cursor.getString(cursor.getColumnIndexOrThrow(Customer_Column_UserName)),
                    hashPwd = cursor.getString(cursor.getColumnIndexOrThrow(Customer_Column_Password)),
                    status = cursor.getInt(cursor.getColumnIndexOrThrow(Customer_Column_IsActive))
                )
            } else {
                cursor.close()
                db.close() //no customer found
            }
        } catch (e: java.lang.Exception) {
            println(e.stackTrace)
        }
        cursor.close()
        db.close()
        return customer
    }
    /**
     * Retrieves A Specific Customer By their username
     * @param username: String
     * @return Customer?
     */
    fun getCustomerByUsername(username: String): Customer? {
        val db:SQLiteDatabase = this.readableDatabase
        var customer: Customer?
        val cursor = db.rawQuery("SELECT * FROM $CustomerTableName WHERE $Customer_Column_UserName = ?", arrayOf(username))
        try {
            if (cursor.moveToFirst()) {
                customer = Customer(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(Customer_Column_ID)),
                    fullName = cursor.getString(cursor.getColumnIndexOrThrow(Customer_Column_FullName)),
                    email = cursor.getString(cursor.getColumnIndexOrThrow(Customer_Column_Email)),
                    phoneNo = cursor.getString(cursor.getColumnIndexOrThrow(Customer_Column_PhoneNo)),
                    userName = cursor.getString(cursor.getColumnIndexOrThrow(Customer_Column_UserName)),
                    hashPwd = cursor.getString(cursor.getColumnIndexOrThrow(Customer_Column_Password)),
                    status = cursor.getInt(cursor.getColumnIndexOrThrow(Customer_Column_IsActive))
                )
            } else {
                cursor.close()
                db.close()
                return null //no customer found
            }
        } catch (e: java.lang.Exception) {
            println(e.stackTrace)
            return null
        }
        cursor.close()
        db.close()
        return customer
    }
    /**
     * Retrieves A Specific Admin By their ID
     * @param id: Int
     * @return AdminDTO?
     */
    fun getAdminById(id: Int): AdminDTO { //Returns all customer information
        val db:SQLiteDatabase = this.readableDatabase
        lateinit var admin:AdminDTO
        val cursor = db.rawQuery("SELECT * FROM $AdminTableName WHERE $Admin_Column_ID = ?", arrayOf(id.toString()))
        try {
            if (cursor.moveToFirst()) {
               admin = AdminDTO(
                    fullName = cursor.getString(cursor.getColumnIndexOrThrow(Admin_Column_FullName)),
                    email = cursor.getString(cursor.getColumnIndexOrThrow(Admin_Column_Email)),
                    phoneNo = cursor.getString(cursor.getColumnIndexOrThrow(Admin_Column_PhoneNo)),
                    userName = cursor.getString(cursor.getColumnIndexOrThrow(Admin_Column_UserName)),
                    hashPwd = cursor.getString(cursor.getColumnIndexOrThrow(Admin_Column_Password)),
                    status = cursor.getInt(cursor.getColumnIndexOrThrow(Admin_Column_IsActive))

                )
            } else {
                cursor.close()
                db.close()
                 //no customer found
            }
        } catch (e: java.lang.Exception) {
            println(e.stackTrace)
        }
        cursor.close()
        db.close()
        return admin
    }
    /**
     * Retrieves A Specific Admin By their username
     * @param username: String
     * @return Admin?
     */
    fun getAdminByUsername(username: String): Admin {
        val db:SQLiteDatabase = this.readableDatabase
        lateinit var admin:Admin
        val cursor = db.rawQuery("SELECT * FROM $AdminTableName WHERE $Admin_Column_UserName = ?", arrayOf(username))
        try {
            if (cursor.moveToFirst()) {
                admin = Admin(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(Admin_Column_ID)),
                    fullName = cursor.getString(cursor.getColumnIndexOrThrow(Admin_Column_FullName)),
                    email = cursor.getString(cursor.getColumnIndexOrThrow(Admin_Column_Email)),
                    phoneNo = cursor.getString(cursor.getColumnIndexOrThrow(Admin_Column_PhoneNo)),
                    userName = cursor.getString(cursor.getColumnIndexOrThrow(Admin_Column_UserName)),
                    hashPwd = cursor.getString(cursor.getColumnIndexOrThrow(Admin_Column_Password)),
                    status = cursor.getInt(cursor.getColumnIndexOrThrow(Admin_Column_IsActive))
                )
            } else {
                cursor.close()
                db.close()//no customer found
            }
        } catch (e: java.lang.Exception) {
            println(e.stackTrace)
        }
        cursor.close()
        db.close()
        return admin
    }

    /**
     * Retrieves a specific order by its customer ID
     * @param cusId
     * @return OrderDTO?
     */
    fun getOrderByCusId(cusId: Int): OrderDTO {
        val db:SQLiteDatabase = this.readableDatabase
        lateinit var order: OrderDTO
        val cursor = db.rawQuery("SELECT * FROM $OrderTableName WHERE $Order_Column_CusId = ?", arrayOf(cusId.toString()))
        try {
            if (cursor.moveToFirst()) {
                order = OrderDTO(
                    cusId = cursor.getInt(cursor.getColumnIndexOrThrow(Order_Column_CusId)),
                    date = cursor.getString(cursor.getColumnIndexOrThrow(Order_Column_OrderDate)),
                    time = cursor.getString(cursor.getColumnIndexOrThrow(Order_Column_OrderTime)),
                    isAvailable = cursor.getInt(cursor.getColumnIndexOrThrow(Order_Column_OrderStatus))
                )
            } else {
                cursor.close()
                db.close() //no order found
            }
        } catch (e: java.lang.Exception) {
            println(e.stackTrace)
        }
        cursor.close()
        db.close()
        return order
    }
    /**
     * Retrieves a specific order by its order ID
     * @param orderId: Int
     * @return OrderDTO
     */
    fun getOrderById(orderId: Int): OrderDTO {
        val db:SQLiteDatabase = this.readableDatabase
        lateinit var order: OrderDTO
        val cursor = db.rawQuery("SELECT * FROM $OrderTableName WHERE $Order_Column_CusId = ?", arrayOf(orderId.toString()))
        try {
            if (cursor.moveToFirst()) {
                order = OrderDTO(
                    cusId = cursor.getInt(cursor.getColumnIndexOrThrow(Order_Column_CusId)),
                    date = cursor.getString(cursor.getColumnIndexOrThrow(Order_Column_OrderDate)),
                    time = cursor.getString(cursor.getColumnIndexOrThrow(Order_Column_OrderTime)),
                    isAvailable = cursor.getInt(cursor.getColumnIndexOrThrow(Order_Column_OrderStatus))
                )
            } else {
                cursor.close()
                db.close()
                 //no order found
            }
        } catch (e: java.lang.Exception) {
            println(e.stackTrace)
        }
        cursor.close()
        db.close()
        return order
    }
    fun getProductById(id: Int): ProductDTO { //Returns all customer information
        val db:SQLiteDatabase = this.readableDatabase
        lateinit var product:ProductDTO
        val cursor = db.rawQuery("SELECT * FROM $ProductTableName WHERE $Product_Column_ID = ?", arrayOf(id.toString()))
        try {
            if (cursor.moveToFirst()) {
                product = ProductDTO(
                    name = cursor.getString(cursor.getColumnIndexOrThrow(Product_Column_Name)),
                    image = Blob(cursor.getBlob(cursor.getColumnIndexOrThrow(Product_Column_Image))),
                    price = cursor.getDouble(cursor.getColumnIndexOrThrow(Product_Column_Price)),
                    status = cursor.getInt(cursor.getColumnIndexOrThrow(Product_Column_IsAvailable))
                )
            } else {
                cursor.close()
                db.close()
                 //no customer found
            }
        } catch (e: java.lang.Exception) {
            println(e.stackTrace)
        }
        cursor.close()
        db.close()
        return product
    }
    fun deleteRecord(id:Int,idCol: String, table:String ): Boolean {
        val db:SQLiteDatabase = this.writableDatabase
        val query = "DELETE FROM $table WHERE $idCol = ? "

        try {
            db.execSQL(query, arrayOf(id.toString()))
        } catch (e: Exception) {
            db.close()
            return false //failed
        }
        db.close()
        return true
    }
    fun updateCustomer(id:Int, customer:Customer): Boolean {
        val db:SQLiteDatabase = this.writableDatabase
        val query = ("UPDATE $CustomerTableName SET " +
                "$Customer_Column_FullName = ${customer.fullName}, " +
                "$Customer_Column_Email = ${customer.email}, " +
                "$Customer_Column_PhoneNo = ${customer.phoneNo}, " +
                "$Customer_Column_UserName = ${customer.userName}, " +
                "$Customer_Column_Password = ${customer.hashPwd}, " +
                "$Customer_Column_IsActive = ${customer.status} " +
                "WHERE $Customer_Column_ID = ?")

        try {
            db.execSQL(query, arrayOf(id.toString()))
        } catch(e:Exception){
            db.close()
            return false
        }
        db.close()
        return true
    }
    fun updateAdmin(id:Int, admin:Admin): Boolean {
        val db:SQLiteDatabase = this.writableDatabase
        val query = ("UPDATE $AdminTableName SET " +
                "$Admin_Column_FullName = ${admin.fullName}, " +
                "$Admin_Column_Email = ${admin.email}, " +
                "$Admin_Column_PhoneNo = ${admin.phoneNo}, " +
                "$Admin_Column_UserName = ${admin.userName}, " +
                "$Admin_Column_Password = ${admin.hashPwd}, " +
                "$Admin_Column_IsActive = ${admin.status} " +
                "WHERE $Admin_Column_ID = ?")

        try {
            db.execSQL(query, arrayOf(id.toString()))
        } catch(e:Exception){
            db.close()
            return false
        }
        db.close()
        return true
    }
    fun updateProduct(id: Int, product:Product): Boolean {
        val db:SQLiteDatabase = this.writableDatabase
        val query = ("UPDATE $ProductTableName SET " +
                "$Product_Column_Name = ${product.name}, " +
                "$Product_Column_Image = ${product.image}, " +
                "$Product_Column_Price = ${product.price}, " +
                "$Product_Column_IsAvailable = ${product.status} " +
                "WHERE $Product_Column_ID = ?")

        try {
            db.execSQL(query, arrayOf(id.toString()))
        } catch(e:Exception){
            db.close()
            return false
        }
        db.close()
        return true
    }
}