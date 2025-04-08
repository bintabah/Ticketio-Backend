# **Progress Report - [Ticketio]**

## **1. Current Progress ⏳**
📌 **Current Status** :
- [x] Project initialization  
- [x] Environment setup  
- [x] Database connection  
- [x] JPA & Servlets implementation  
- [x] REST API development  
- [x] Testing and validation  
- [ ] Deployment  


📢 **Progress Details** :    
> We have completed the foundational setup, including database integration, JPA configuration, and servlet-based data handling. We've just finished to restructure our project to run exclusively with Docker containers, and have built the REST API of the project (including the use of DTOs). Currently, we're writing some tests about our API. The next major milestones will be the development of the frontend of the app.
> ***Updated : 15/03/2025 (4:36PM)***
---

## **2. Working Features and Issues ⚙️**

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

- **API documentation:**  
  - **Swagger/OpenAPI** has been integrated successfully (http://0.0.0.0:8081/openapi.json).   

- **REST API is implemented:**
  - JPA services are exposes via REST with JaxR-RS
  - Endpoints **have been tested with Insomnia**. 
  - Endpoints have also been tested with unit tests.

❌ **What is not working yet** :
- **Performance optimization pending:**  
- **Potential lazy loading issues** have not been tested yet.  

### 💡 **Challenges and Possible Solutions**  

During the development process, we mainly encountered configuration-related issues rather than implementation problems. The main challenges were:  

- **Machine configuration issues** 🖥️  
  - We faced some difficulties setting up our development environments due to system-specific configurations.  
  - **Solution:** We resolved these issues by rebasing completeley our app on Docker logic. The process to launch the project is now easier. Now, you don't need to  check dependencies, ensuring proper Java and Maven installations, and aligning our database configurations.
  - Perspective: We're thinking to improve performance of our app by inspecting the port forwarding logic, and the docker containers

- **Unavailable university database link** ❌  
  - The provided link (`http://anteros.istic.univ-rennes1.fr`) was not accessible, preventing us from connecting to the university’s MySQL database.  
  - **Solution:** As a workaround, we decided to set up a **local MySQL database** to proceed with the project.

Apart from these configuration-related difficulties, the overall implementation of JPA, Servlets, and database interactions went smoothly. With as much difficulty as it takes to learn, we correctly finalized the REST API part of the project (OpenAPI documentation included), with the addition of DTO, without forgetting of course to test. The next step is to build the front part of the project and ensure proper documentation.  


---

## **3. How to Start the Project 🚀**
#### **⚠️ Prerequisites**
a) **Docker Engine 🐳**
> We use it to install and start **PhpMyAdmin**, **Java 17**, **Maven**, and **MySQL**.

b) **Required tools** : Web browser & VSCode (or another editor)

### **Installation and Execution**
### **1️⃣ Clone the project and go inside its folder**
```sh
git clone https://gitlab2.istic.univ-rennes1.fr/ragbaholou/ticketio_back.git

cd ticketio_back
```

### **2️⃣ Setup the environment**
> ⚠️ : These configs are better if you use VSCode

Open the project in your VSCode
***(Process 1 or 2 ; not the both)***

### **Process 1 (RECOMMENDED)**

> ⚠️ For this process, you have to add firstly the [DevContainer extension](https://marketplace.visualstudio.com/items?itemName=ms-vscode-remote.remote-containers) to your VSCode

```sh
# Reopen the project in the container
  - Always in VSCode, make 'Ctrl + Shift + P'
  - Type "Rebuild and open in Container" and select the option
  - Wait until the end of the auto-installation of the dependencies added in the pom.xml (you can see the progress in terminal)
  # The project is now opened in the container and you can code directly inside this container
```

### **Process 2**
> (SKIP THIS IF PROCESS 1 ALREADY DONE)

Open a terminal
```sh
# Go into the folder .devcontainter with terminal
cd .devcontainer

# It creates the containers and, at the same time, our database and start them.
docker compose up --build

# Check the name of your container(probably devcontainer-workspace-1)
docker ps

# Go inside your container
docker exec -it [container_id_or_name] bash(or sh)
# eg: docker exec -it devcontainer-workspace-1 bash

# Clean the project, install the dependencies and launch tests
mvn clean install
```
###  - - - - - - - INFOS
> ℹ️ : At this step :
- Java and Maven have been incorporated to the project
- MySQL and PhpMyAdmin have been added too. You can view the db (mydatabase) here : http://0.0.0.0:8082 (username: root | password: root)
- 💡 You can run the file **JpaTest.java** to insert data in the db. It is our main WS Rest.
- Tests have been executed and their are all successful.

### **3️⃣ Start the backend** 

Execute this cmd into your project terminal:
```sh
mvn jetty:run
# It starts the jetty server. 
```
Now, the API endpoints are exposed through http://0.0.0.0:8081 .

### **4️⃣ Access the API**
- **API Documentation** : http://0.0.0.0:8081/api/

## **4. Next Steps**

📝 **Upcoming Tasks** :
- Fix identified bugs
- Documentation and performance improvements
- Frontend part

📌 **Additional Information**

👥 **Team Members** : [AGBAHOLOU Romaric Armel](https://gitlab2.istic.univ-rennes1.fr/ragbaholou), [BAH Hadja Sory Binta](https://gitlab2.istic.univ-rennes1.fr/hbah)  
👨‍🏫 **Project Supervisor** : [Aymeric Blot](https://gitlab2.istic.univ-rennes1.fr/ayblot)    
📂 **Git Repository URL** : https://gitlab2.istic.univ-rennes1.fr/ragbaholou/tpjpa2024  