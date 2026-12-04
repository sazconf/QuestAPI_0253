# MyDataSiswa2

MyDataSiswa2 is an Android application built using Jetpack Compose that connects to a local XAMPP MySQL database using Retrofit. It supports full CRUD operations: viewing the list of students (Siswa), viewing student details, adding new students, editing existing students, and deleting student records.

## Features & Screenshots

### 1. Home Screen (Data List)
<img width="400" height="889" alt="image" src="https://github.com/user-attachments/assets/cbdef070-6433-42a6-bfc8-e351cd9384b1" />

When the app launches, it automatically sends a `GET` request to `bacaTeman.php` on the local backend. It retrieves all existing students from the MySQL database and displays them in a scrollable list (`LazyColumn`). Tapping any student card navigates to the Detail screen for that student.

### 2. Entry Screen (Add Data)
<img width="401" height="896" alt="image" src="https://github.com/user-attachments/assets/5d526808-b984-467d-b3fa-ee8f287f0daa" />

Tapping the Floating Action Button (+) navigates the user to the "Tambah Siswa" screen. Users can input the student's name, address, and phone number. The Submit button is disabled until all fields are filled. Upon clicking Submit, a `POST` request is sent via Retrofit to `insertTM.php`.

### 3. Updated Home Screen
<img width="396" height="890" alt="image" src="https://github.com/user-attachments/assets/08d01b50-6029-4e1a-ad93-d428b88ea301" />

After submitting the form, the app navigates back to the Home Screen and refreshes the list so the newly inserted student is immediately visible.

### 4. Detail Screen & Delete Confirmation
Tapping a student card opens the "Detail Siswa" screen, which sends a `GET` request to `baca1Teman.php?id={id}` to load the student's full details. From this screen, users can:
* Tap the **Edit** Floating Action Button to navigate to the "Edit Siswa" screen.
* Tap the **Hapus** button to open a confirmation dialog; confirming sends a `DELETE` request to `deleteTM.php?id={id}` and returns to the refreshed Home Screen.

### 5. Edit Screen (Update Data)
The "Edit Siswa" screen pre-populates the student form from `baca1Teman.php?id={id}`. Modifying fields validates that all inputs remain non-blank, and tapping **Submit** sends a `PUT` request to `editTM.php?id={id}` before returning to the refreshed Home Screen.

## Backend API Endpoints (`http://10.0.2.2/umyTI/`)
| Operation | HTTP Method | Endpoint |
| :--- | :--- | :--- |
| Get all students | `GET` | `bacaTeman.php` |
| Get single student | `GET` | `baca1Teman.php?id={id}` |
| Create student | `POST` | `insertTM.php` |
| Update student | `PUT` | `editTM.php?id={id}` |
| Delete student | `DELETE` | `deleteTM.php?id={id}` |

## Technologies Used
* **Frontend:** Kotlin, Jetpack Compose, Navigation Compose, Material 3
* **Networking:** Retrofit 2, OkHttp (+ Logging Interceptor), Kotlinx Serialization
* **Architecture:** MVVM (Model-View-ViewModel) with manual Dependency Injection (`ContainerApp`)
* **Backend:** PHP, MySQL (XAMPP localhost)
