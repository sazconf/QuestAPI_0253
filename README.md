# MyDataSiswa2

MyDataSiswa2 is an Android application built using Jetpack Compose that connects to a local XAMPP MySQL database using Retrofit. It supports full CRUD operations: viewing the list of students (Siswa), viewing student details, adding new students, editing existing students, and deleting student records.

## Screenshots & Features

### 1. Read & Create (Home & Entry)
Automatically sends a `GET` request to `bacaTeman.php` on launch and displays all students in a scrollable `LazyColumn`. Tapping the `+` Floating Action Button opens **Tambah Siswa**, validates all fields, sends a `POST` request to `insertTM.php`, and returns to a refreshed Home Screen.

| Home Screen (Data List) | Entry Screen (Add Data) | Updated Home Screen |
| :---: | :---: | :---: |
| <img width="260" alt="Home Screen" src="https://github.com/user-attachments/assets/cbdef070-6433-42a6-bfc8-e351cd9384b1" /> | <img width="260" alt="Entry Screen" src="https://github.com/user-attachments/assets/5d526808-b984-467d-b3fa-ee8f287f0daa" /> | <img width="260" alt="Updated Home Screen" src="https://github.com/user-attachments/assets/08d01b50-6029-4e1a-ad93-d428b88ea301" /> |

### 2. Detail & Update (View & Edit)
Tapping any student card opens **Detail Siswa** (`GET baca1Teman.php?id={id}`). Tapping the **Edit** Floating Action Button opens **Edit Siswa** pre-populated with the student's current data; tapping **Submit** sends a `PUT` request to `editTM.php?id={id}` and refreshes the Home Screen (e.g., `"Ahmad"` → `"Ahmad Edited"`).

| Detail Screen (`Detail Siswa`) | Edit Screen (`Edit Siswa`) | Home Screen After Edit |
| :---: | :---: | :---: |
| <img width="260" alt="Detail Siswa" src="screenshots/detail_siswa.png" /> | <img width="260" alt="Edit Siswa" src="screenshots/edit_siswa.png" /> | <img width="260" alt="Home Screen After Edit" src="screenshots/after_edit.png" /> |

### 3. Delete Operation
From **Detail Siswa**, tapping **Hapus** opens the confirmation dialog (`Perhatian !`). Confirming with **Ya** sends a `DELETE` request to `deleteTM.php?id={id}` and navigates back to the refreshed Home Screen with the record removed.

| Delete Confirmation Dialog | Home Screen After Delete |
| :---: | :---: |
| <img width="260" alt="Delete Confirmation Dialog" src="screenshots/delete_dialog.png" /> | <img width="260" alt="Home Screen After Delete" src="screenshots/after_delete.png" /> |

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
