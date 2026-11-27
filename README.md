# MyDataSiswa2

MyDataSiswa2 is an Android application built using Jetpack Compose that connects to a local XAMPP MySQL database using Retrofit. It allows users to view a list of students (Siswa) and add new student data directly into the database.

## Features & Screenshots

### 1. Home Screen (Data List)
<img width="400" height="889" alt="image" src="https://github.com/user-attachments/assets/cbdef070-6433-42a6-bfc8-e351cd9384b1" />

When the app launches, it automatically sends a `GET` request to `bacaTeman.php` on the local backend. It retrieves all existing students from the MySQL database and displays them in a scrollable list (LazyColumn). 

### 2. Entry Screen (Add Data)
<img width="401" height="896" alt="image" src="https://github.com/user-attachments/assets/5d526808-b984-467d-b3fa-ee8f287f0daa" />

Tapping the Floating Action Button (+) navigates the user to the "Tambah Siswa" screen. Users can input the student's name, address, and phone number. The Submit button is disabled until all fields are filled. Upon clicking Submit, a `POST` request is sent via Retrofit to `insertTM.php`.

### 3. Updated Home Screen
<img width="396" height="890" alt="image" src="https://github.com/user-attachments/assets/08d01b50-6029-4e1a-ad93-d428b88ea301" />

After submitting the form, the app navigates back to the Home Screen. The app refreshes the data, and the newly inserted student ("Hussain" in this case) is immediately visible in the list.

## Technologies Used
* **Frontend:** Kotlin, Jetpack Compose, Navigation Compose
* **Networking:** Retrofit 2, OkHttp, Kotlinx Serialization
* **Architecture:** MVVM (Model-View-ViewModel) with standard Dependency Injection
* **Backend:** PHP, MySQL (XAMPP localhost)
