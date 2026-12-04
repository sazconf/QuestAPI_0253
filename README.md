# MyDataSiswa2

MyDataSiswa2 is an Android application built using Jetpack Compose that connects to a local XAMPP MySQL database using Retrofit. It supports full CRUD operations: viewing the list of students (Siswa), viewing student details, adding new students, editing existing students, and deleting student records.

## Screenshots

| 1. Home Screen (Data List) | 2. Entry Screen (Add Data) | 3. Updated Home Screen |
| :---: | :---: | :---: |
| <img width="260" alt="Home Screen" src="https://github.com/user-attachments/assets/cbdef070-6433-42a6-bfc8-e351cd9384b1" /> | <img width="260" alt="Entry Screen" src="https://github.com/user-attachments/assets/5d526808-b984-467d-b3fa-ee8f287f0daa" /> | <img width="260" alt="Updated Home Screen" src="https://github.com/user-attachments/assets/08d01b50-6029-4e1a-ad93-d428b88ea301" /> |

## Features

* **Home Screen (Data List):** Automatically sends a `GET` request to `bacaTeman.php` on launch and displays all students in a scrollable `LazyColumn`. Tapping any student card opens its Detail screen.
* **Entry Screen (Add Data):** Tapping the `+` Floating Action Button opens "Tambah Siswa". The Submit button stays disabled until name, address, and phone number are filled, then sends a `POST` request to `insertTM.php` and returns to a refreshed Home Screen.
* **Detail Screen & Delete Confirmation:** Opens "Detail Siswa" via `GET baca1Teman.php?id={id}`. From here, tap the **Edit** FAB to modify the record, or tap **Hapus** to confirm deletion (`DELETE deleteTM.php?id={id}`) and return to the refreshed Home Screen.
* **Edit Screen (Update Data):** Pre-populates the student form from `baca1Teman.php?id={id}`. After validation, tapping **Submit** sends a `PUT` request to `editTM.php?id={id}` and refreshes the Home Screen.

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
