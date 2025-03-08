# **Progress Report - [Ticketio]**

## **1. Current Progress**
📌 **Current Status** :
- [x] Project initialization  
- [x] Environment setup  
- [x] Database connection  
- [x] JPA & Servlets implementation  
- [ ] REST API development  
- [ ] Testing and validation  
- [ ] Deployment  


📢 **Progress Details** :    
> We have completed the foundational setup, including database integration, JPA configuration, and servlet-based data handling. The project is currently **in progress**, with REST API development and documentation as the next major milestones.
---

## **2. Working Features and Issues**

  ✅ **What works** :
- **JPA & Database Management:**  
  - All **JPA entities** are correctly set up with proper relationships.  
  - **Inheritance is implemented for tickets** with different strategies tested.   
  - The **MySQL database** is successfully connected and operational.  
  - A **service class** is implemented to initialize and populate the database.  

- **Queries & Transactions:**  
  - Successful execution of **CRUD operations**, **named queries**, and **Criteria Queries**.  

- **Servlets Integration:**  
  - **Functional servlets** allow **data insertion and retrieval** through **DAO**.  
  - **HTML forms** are connected to servlets, enabling data submission and display.  
  - **Jetty server** is configured and running correctly.   

❌ **What is not working yet** :
- **REST API not implemented yet:**  
  - No **JPA services are exposed via REST** at this stage.  
  - Endpoints **have not been tested with Postman/Insomnia** yet.  
- **API documentation missing:**  
  - **Swagger/OpenAPI** has not been integrated yet.  
- **Performance optimization pending:**  
  - **Potential lazy loading issues** have not been tested yet.  

  ### ⏳ **Next Steps (TP 5 in Progress):**  
- Implement **a REST architecture with JAX-RS** and expose services via endpoints.  
- Test these REST services using **Postman/Insomnia** to ensure proper interaction with the database.  
- Integrate **Swagger/OpenAPI** to automatically generate API documentation.  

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
- **Docker 🐳**
- **Required tools** : **Web browser** & **VSCode** (or another editor)

**PhpMyAdmin** (if you prefer MySQL DBMS) 

- **Java 17**, **Maven**, **MySQL (If prefered as DBSM)**.

### **Installation and Execution**
#### **1️⃣ Clone the project**
```sh
git clone https://gitlab2.istic.univ-rennes1.fr/ragbaholou/tpjpa2024.git
cd tpjpa2024
```

#### **2️⃣ Setup the environment**
> ⚠️ : These configs are better if you use VSCode

Open the project in your VSCode and open a terminal
```sh
# Go into the folder .devcontainter with terminal
cd .devcontainer

# Build the container of the project
docker compose 
```

#### Docker
###### The database server
```sh
sudo ./run-hsqldb-server.sh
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