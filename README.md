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
> (Describe exactly where you are, which parts of the code are completed and ready for testing, and what is still in progress.)  

---

## **2. Working Features and Issues**
✅ **What works** :
- (List of completed and fully functional features.)  

❌ **What is not working yet** :
- (List of features still under development or facing issues.)  

💡 **Challenges and Possible Solutions** :
- (Briefly describe the difficulties encountered and potential solutions.)  

---

## **3. How to Start the Project**
### **Prerequisites**
- **Java 17**, **Maven**, **MySQL**.
- **Required tools** : Web browser, VSCode, PhpMyAdmin  

### **Installation and Execution**
#### **1️⃣ Clone the project**
```sh
git clone https://gitlab2.istic.univ-rennes1.fr/ragbaholou/tpjpa2024.git
cd tpjpa2024
```

#### **2️⃣ Start the database (JDBC/MySQL)**
- JDBC
##### The database server
```sh
sudo ./run-hsqldb-server.sh
```

##### The database viewer
```sh
sudo ./show-hsqldb.sh
```

- MySQL
##### The database server
- Open PhpMyAdmin (after starting it in Xampp for eg) in the browser on the default port 3306 (or change the port number in the persistence.xml file)
- Create the db "base_hbah"
- Edit the persistence.xml to match with yout PhpMyAdmin's credentials

#### **3️⃣ Run the backend**
```sh
mvn clean install
mvn jetty:run
```
Run the RestServer java file.

#### **4️⃣ Access the API**
- **URL** : http://localhost:8080/api/...
- **API Documentation** : ([Swagger](http://localhost:8080/api/))

## **4. Next Steps**

📝 **Upcoming Tasks** :
- Fix identified bugs
- Complete API endpoints
- Unit and integration testing
- Documentation and performance improvements

📌 **Additional Information**

👥 **Team Members** : [AGBAHOLOU Romaric Armel], [BAH Hadja Sory Binta]  
👨‍🏫 **Project Supervisor** : [Aymeric Blot]  
📂 **Git Repository URL** : [https://gitlab2.istic.univ-rennes1.fr/ragbaholou/tpjpa2024]