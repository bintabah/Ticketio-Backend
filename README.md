# **Progress Report - [Ticketio]**

## **1. Current Progress**
📌 **Current Status** :
- [ ] Project initialization  
- [ ] Environment setup  
- [ ] Database connection  
- [ ] Development of initial features  
- [ ] Testing and validation  
- [ ] Deployment  

📢 **Progress Details** :  
> We worked on **TP 2 to 5**, and the project is **ready for testing**.  

### ✅ **Completed and Ready for Testing:**  
- **Business Model Completed:**  
  - All **JPA entities** are created with proper relationships.  
  - Inheritance is implemented for **tickets**.  
  - Named queries and **Criteria Queries** are integrated.  
- **Database Connection:**  
  - The application is successfully connected to a **local MySQL database**.  
  - Queries on the database are executing correctly.  
  - A **service class** is implemented to populate the database.  
- **Servlets Integration:**  
  - Servlets are successfully integrated and allow **data insertion and retrieval** through **DAO**.  

### ⏳ **Next Steps (TP 5 in Progress):**  
- Implement **a REST architecture with JAX-RS** and expose services via endpoints.  
- Test these REST services using **Postman/Insomnia** to ensure proper interaction with the database.  
- Integrate **Swagger/OpenAPI** to automatically generate API documentation.  
---

## **2. Working Features and Issues**
✅ **What works** :
- **JPA & Database Management:**  
  - All **JPA entities** and their relationships are correctly set up.  
  - The **MySQL database** is successfully connected and operational.  
  - A **service class** is implemented to initialize and populate the database.  
- **Queries & Transactions:**  
  - Successful execution of **JPA queries** (CRUD, named queries, Criteria Queries).  
  - **Inheritance management** is implemented for tickets with different strategies tested.  
- **Servlets Integration:**  
  - **Functional servlets** allow inserting and retrieving data via **DAO**.  
  - **HTML forms** are connected to servlets, enabling data submission and display.  
  - **Jetty server** is configured and running correctly.   

❌ **What is not working yet** :
- **API REST not implemented yet:**  
  - No **exposed JPA services via REST** at this stage.  
  - Endpoints **have not been tested with Postman/Insomnia** yet.  
- **API documentation missing:**  
  - **Swagger/OpenAPI** has not been integrated yet.  
- **Performance optimization pending:**  
  - **Potential lazy loading issues** have not been tested yet. 

### 💡 **Challenges and Possible Solutions**  

During the development process, we mainly encountered configuration-related issues rather than implementation problems. The main challenges were:  

- **Machine configuration issues** 🖥️  
  - We faced some difficulties setting up our development environments due to system-specific configurations.  
  - **Solution:** We resolved these issues by carefully checking dependencies, ensuring proper Java and Maven installations, and aligning our database configurations.
  - Perspective: We're thinking to setup our dev environment into a Docker Container to simplify the portability and the executability  

- **Unavailable university database link** ❌  
  - The provided link (`http://anteros.istic.univ-rennes1.fr`) was not accessible, preventing us from connecting to the university’s MySQL database.  
  - **Solution:** As a workaround, we decided to set up a **local MySQL database** to proceed with the project.  

Apart from these configuration-related difficulties, the overall implementation of JPA, Servlets, and database interactions went smoothly. Now, the next step is to finalize the REST API integration and ensure proper documentation with OpenAPI. 🚀  


---

## **3. How to Start the Project**
### **⚠️ Prerequisites**
- **Java 17**, **Maven**, **MySQL (If prefered as DBSM)**.
- **Required tools** : **Web browser**, **VSCode** (or another editor), **PhpMyAdmin** (if you prefer MySQL DBMS) 

### **Installation and Execution**
#### **1️⃣ Clone the project**
```sh
git clone https://gitlab2.istic.univ-rennes1.fr/ragbaholou/tpjpa2024.git
cd tpjpa2024
```

#### **2️⃣ Start the database (JDBC/MySQL)**
##### 🔘 JDBC
###### The database server
```sh
sudo ./run-hsqldb-server.sh
```

###### The database viewer
```sh
sudo ./show-hsqldb.sh
```

##### 🔘 MySQL
- **Open PhpMyAdmin** (after starting it in Xampp for eg) in the browser on the default port 3306 (or change the port number in the persistence.xml file)
- Create the db "**base_hbah**"
- **Edit the persistence.xml** to match with your PhpMyAdmin's credentials

#### **3️⃣ Run the backend**
```sh
# Clean and install dependencies written in the pom.xml
mvn clean install

# Then, run the RestServer.java file located in the project

# To access the project in your browser
mvn jetty:run
```

#### **4️⃣ Access the API**
- **API Documentation** : http://localhost:8080/api/

## **4. Next Steps**

📝 **Upcoming Tasks** :
- Fix identified bugs
- Complete API endpoints
- Unit and integration testing
- Documentation and performance improvements

📌 **Additional Information**

👥 **Team Members** : [AGBAHOLOU Romaric Armel](https://gitlab2.istic.univ-rennes1.fr/ragbaholou), [BAH Hadja Sory Binta](https://gitlab2.istic.univ-rennes1.fr/hbah)  
👨‍🏫 **Project Supervisor** : [Aymeric Blot](https://gitlab2.istic.univ-rennes1.fr/ayblot)
📂 **Git Repository URL** : https://gitlab2.istic.univ-rennes1.fr/ragbaholou/tpjpa2024