# Cấu trúc MVVM cho Màn hình Đăng nhập - RecloopMart

## Tổng quan Mô hình MVVM

Dự án này được xây dựng theo mô hình **MVVM (Model-View-ViewModel)** để đảm bảo code dễ bảo trì, test và mở rộng.

```
┌─────────────┐         ┌──────────────┐         ┌─────────────┐
│    View     │ ◄─────► │  ViewModel   │ ◄─────► │    Model    │
│  (Activity) │ observe │  (Business   │  uses   │    (Data)   │
│             │         │   Logic)     │         │             │
└─────────────┘         └──────────────┘         └─────────────┘
```

## Cấu trúc Thư mục

```
app/src/main/java/com/example/recloopmart/
│
├── MainActivity.kt                    # View - UI Controller
│
├── viewmodel/
│   └── LoginViewModel.kt             # ViewModel - Business Logic
│
├── data/
│   ├── LoginRequest.kt               # Model - Data structure
│   ├── LoginResult.kt                # Model - Result state
│   └── LoginValidation.kt            # Model - Validation state
│
└── res/
    └── layout/
        └── activity_main.xml         # View - UI Layout
```

## Chi tiết các thành phần

### 1. Model (Data Layer)

Chứa các data class và business model:

#### `LoginRequest.kt`
- Data class đại diện cho request đăng nhập
- Chứa email/username và password

#### `LoginResult.kt`
- Sealed class định nghĩa các trạng thái kết quả:
  - `Idle`: Trạng thái khởi tạo
  - `Loading`: Đang xử lý đăng nhập
  - `Success`: Đăng nhập thành công
  - `Error`: Đăng nhập thất bại

#### `LoginValidation.kt`
- Data class chứa validation errors
- Giúp hiển thị lỗi cho từng field

### 2. ViewModel (Business Logic Layer)

#### `LoginViewModel.kt`
Chịu trách nhiệm:
- ✅ Validate input (email/password)
- ✅ Xử lý logic đăng nhập
- ✅ Quản lý state (Loading, Success, Error)
- ✅ Expose LiveData cho View observe
- ✅ Sử dụng Coroutines cho async operations

**LiveData được expose:**
- `loginResult: LiveData<LoginResult>` - Kết quả đăng nhập
- `validationState: LiveData<LoginValidation>` - Validation errors

**Public methods:**
- `login(email, password)` - Thực hiện đăng nhập
- `validateInput(email, password)` - Validate input
- `resetLoginState()` - Reset về Idle
- `clearValidationErrors()` - Xóa validation errors

### 3. View (Presentation Layer)

#### `MainActivity.kt`
Chịu trách nhiệm:
- ✅ Inflate layout với ViewBinding
- ✅ Setup UI components và event listeners
- ✅ Observe ViewModel's LiveData
- ✅ Update UI dựa trên state changes
- ✅ KHÔNG chứa business logic

**Các phương thức chính:**
- `setupUI()` - Thiết lập UI và listeners
- `observeViewModel()` - Observe LiveData từ ViewModel
- `handleLogin()` - Gọi ViewModel khi user click login
- `showLoading(Boolean)` - Hiển thị/ẩn loading
- `showMessage(String)` - Hiển thị Toast message

#### `activity_main.xml`
- Layout XML cho giao diện đăng nhập
- Material Design components
- Responsive và đẹp mắt

## Luồng hoạt động (Flow)

### Khi user click "Đăng nhập":

1. **View** (MainActivity)
   ```kotlin
   binding.btnLogin.setOnClickListener {
       handleLogin()
   }
   ```

2. **View → ViewModel**: Gọi method login
   ```kotlin
   viewModel.login(email, password)
   ```

3. **ViewModel**: Xử lý business logic
   ```kotlin
   fun login(email: String, password: String) {
       if (!validateInput(email, password)) return
       _loginResult.value = LoginResult.Loading
       viewModelScope.launch {
           // API call hoặc business logic
           _loginResult.value = LoginResult.Success(...)
       }
   }
   ```

4. **ViewModel → View**: Emit state qua LiveData
   ```kotlin
   _loginResult.value = LoginResult.Success("Đăng nhập thành công!")
   ```

5. **View**: Observe và update UI
   ```kotlin
   viewModel.loginResult.observe(this) { result ->
       when (result) {
           is LoginResult.Success -> {
               showLoading(false)
               showMessage(result.message)
           }
           // ...
       }
   }
   ```

## Ưu điểm của MVVM

✅ **Separation of Concerns**: Tách biệt rõ ràng giữa UI và Business Logic

✅ **Testability**: Có thể test ViewModel độc lập mà không cần UI

✅ **Lifecycle Aware**: ViewModel survive configuration changes (screen rotation)

✅ **Reactive UI**: UI tự động cập nhật khi data thay đổi (LiveData)

✅ **Maintainability**: Code dễ đọc, dễ bảo trì và mở rộng

## Technologies sử dụng

- **Kotlin**: Ngôn ngữ lập trình
- **ViewBinding**: Type-safe view access
- **ViewModel**: Lifecycle-aware business logic holder
- **LiveData**: Observable data holder
- **Coroutines**: Async/await operations
- **Material Design Components**: UI components

## Cách chạy ứng dụng

1. Mở project trong Android Studio
2. Sync Gradle files
3. Run app trên emulator hoặc thiết bị thật
4. Thử đăng nhập với bất kỳ email và password (>= 6 ký tự)

## Mở rộng tương lai

📌 Tích hợp với API backend thật
📌 Thêm Repository layer cho data management
📌 Thêm UseCase layer (Clean Architecture)
📌 Tích hợp Hilt/Dagger cho Dependency Injection
📌 Thêm Unit Tests và UI Tests
📌 Lưu trữ token với DataStore/SharedPreferences
📌 Thêm màn hình đăng ký, quên mật khẩu
📌 Thêm biometric authentication

---

**Tác giả**: GreenMart Development Team
**Ngày tạo**: 2025
**Mô hình**: MVVM (Model-View-ViewModel)

