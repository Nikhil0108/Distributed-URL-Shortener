🔗 URL Shortener (Spring Boot Project)
A simple and user-friendly **URL Shortener Web Application** built using **Spring Boot, MySQL, and REST APIs**.
This project allows users to convert long URLs into short, manageable links and track basic analytics.

## 🚀 Features
* 🔗 Convert long URLs into short URLs
* 🌐 Redirect short URL to original URL
* 📊 Track click count (analytics)
* 💻 Simple and clean UI for easy use
* ⚡ Fast and lightweight backend using Spring Boot

## 🛠️ Tech Stack
* **Backend:** Java, Spring Boot
* **Database:** MySQL
* **Frontend:** HTML, CSS (Basic UI)
* **Tools:** Maven, Git, GitHub

## 📂 Project Structure
urlshortener/
│── src/main/java/com/example/urlshortener
│   ├── controller
│   │   ├── UrlController.java
│   │   ├── RedirectController.java
│   │   └── HomeController.java
│   ├── service
│   │   └── UrlService.java
│   ├── repository
│   │   └── UrlRepository.java
│   ├── model
│   │   └── Url.java
│
│── src/main/resources
│   ├── static
│   │   └── index.html
│   └── application.properties
│
│── pom.xml

## ⚙️ Setup & Installation
### 1️⃣ Clone the repository
git clone https://github.com/RiyaTechWorks/url-shortener.git
cd url-shortener
### 2️⃣ Configure MySQL Database
Update `application.properties`:
spring.datasource.url=jdbc:mysql://localhost:3306/urlshortener
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
### 3️⃣ Run the application
Using Maven:
mvn spring-boot:run
OR run `UrlshortenerApplication.java` from IntelliJ
### 4️⃣ Open in Browser
http://localhost:8080

## 📌 API Endpoints
### 🔹 Create Short URL
POST /api/shorten
Body:
https://www.google.com
### 🔹 Redirect to Original URL
GET /{shortCode}
Example:
http://localhost:8080/Ab12Cd
### 🔹 Get Analytics
GET /api/analytics/{shortCode}
## 🧪 Example
Input:
https://www.google.com
Output:
http://localhost:8080/XyZ123

## 💡 Future Improvements
* User authentication (login/signup)
* Custom short URLs
* Expiry time for links
* Advanced analytics dashboard
* Deploy on cloud (AWS / Render)

## 🤝 Contributing
Contributions are welcome!
Feel free to fork this repo and submit a pull request.

## 📜 License
This project is open-source and available under the MIT License.

## 👩‍💻 Author
**RiyaTechWorks**
⭐ If you like this project, give it a star on GitHub!
