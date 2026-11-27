# MyDataSiswa2

MyDataSiswa2 is an Android application built using Jetpack Compose that connects to a local XAMPP MySQL database using Retrofit. It allows users to view a list of students (Siswa) and add new student data directly into the database.

## Features & Screenshots

### 1. Home Screen (Data List)
![Home Screen](https://raw.githubusercontent.com/sazconf/QuestAPI_0253/main/assets/screen1.png)
When the app launches, it automatically sends a `GET` request to `bacaTeman.php` on the local backend. It retrieves all existing students from the MySQL database and displays them in a scrollable list (LazyColumn). 

### 2. Entry Screen (Add Data)
![Entry Screen](https://raw.githubusercontent.com/sazconf/QuestAPI_0253/main/assets/screen2.png)
Tapping the Floating Action Button (+) navigates the user to the "Tambah Siswa" screen. Users can input the student's name, address, and phone number. The Submit button is disabled until all fields are filled. Upon clicking Submit, a `POST` request is sent via Retrofit to `insertTM.php`.

### 3. Updated Home Screen
![Updated Home Screen](https://raw.githubusercontent.com/sazconf/QuestAPI_0253/main/assets/screen3.png)
After submitting the form, the app navigates back to the Home Screen. The app refreshes the data, and the newly inserted student ("Hussain" in this case) is immediately visible in the list.

## Technologies Used
* **Frontend:** Kotlin, Jetpack Compose, Navigation Compose
* **Networking:** Retrofit 2, OkHttp, Kotlinx Serialization
* **Architecture:** MVVM (Model-View-ViewModel) with standard Dependency Injection
* **Backend:** PHP, MySQL (XAMPP localhost)
