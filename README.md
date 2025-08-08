# 🚀 Coding Profile Dashboard

A unified dashboard to view your **coding journey** & **competitive programming stats** from **LeetCode**, **Codeforces**, and **CodeChef** — all in one place.

> Built with **Java**, **Spring Boot**, and **Thymeleaf**.

---

## 🌟 Features

- 📊 **Multi-platform stats**: Fetches live stats from LeetCode, Codeforces, and CodeChef in one place.
- ⚠️ **Error handling**: Gracefully handles invalid usernames, empty handles, or network issues — no crashes.
- 💻 **Modern UI**: Responsive dashboard with clean tables and user feedback.
- 🔧 **Extensible**: Architecture is ready for future platforms or additional analytics features.

---

## 🚀 Quick Start

### 1. Clone the Repository

```bash
git clone https://github.com/HarshPandey111/Coding-Profile-Dashboard.git
cd Coding-Profile-Dashboard
```

### 2. Install Dependencies

Using **Maven**:

```bash
mvn clean install
```

### 3. Run the Project

```bash
mvn spring-boot:run
```

Or run `ProfileApplication.java` directly from your IDE.

### 4. Access the App

Visit:

```
http://localhost:8080/
```

---

## 🏗️ Project Structure

```
src/main/java/com/coding/profile/
    controller/
        DashboardController.java
    service/
        LeetCodeService.java
        CodeforcesService.java
        CodeChefService.java

src/main/resources/templates/
    dashboard.html

src/main/resources/static/
    (static files like CSS/JS/images)
```

---

## 💡 How It Works

1. User inputs their **LeetCode**, **Codeforces**, and **CodeChef** usernames.
2. The backend controller receives the request and calls the appropriate services:
   - `LeetCodeService` – Fetches basic profile and submission stats via API.
   - `CodeforcesService` – Fetches rating, rank, and contest info.
   - `CodeChefService` – Fetches or scrapes user rating and star info.
3. If a handle is invalid or unavailable, a user-friendly error message is displayed.
4. Data is rendered using **Thymeleaf templates** in a clean, responsive format.

---

## 🛠️ Tech Stack

- **Java 21+**
- **Spring Boot 3**
- **Spring MVC**
- **Thymeleaf** (HTML templates)
- **RestTemplate** (API calls)
- **org.json** (JSON parsing)
- **JSoup** (for CodeChef scraping if needed)
- **Maven** (project build)

---

## 🧩 Key Files

- `DashboardController.java` – Handles routing and main dashboard logic.
- `LeetCodeService.java` – Integrates with LeetCode (API).
- `CodeforcesService.java` – Fetches stats from Codeforces REST API.
- `CodeChefService.java` – Gets data from CodeChef using HTTP or scraping.
- `dashboard.html` – The main Thymeleaf template for displaying data.

---

## 📝 Notes

- LeetCode API is **unofficial**; structure may change in the future.
- Some features like **topic-wise analytics** are planned but **not yet implemented**.
- Supports only **public profiles** on all platforms.
- Friendly error messages prevent broken UI.

---

## 📚 References

- [LeetCode GraphQL API (Unofficial)](https://leetcode.com/graphql)
- [Codeforces API Docs](https://codeforces.com/apiHelp)
- [CodeChef Profile Pages](https://www.codechef.com/users/)
- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [Thymeleaf Docs](https://www.thymeleaf.org/)

---

## 👨‍💻 Contributor

- **Harsh Pandey**  
  [harshpandey70523@gmail.com](mailto:harshpandey70523@gmail.com)

> ⭐ Star the repo if you like it! Feel free to contribute or fork for your own use.

