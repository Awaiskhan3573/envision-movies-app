# Envision Movies App

## API Used
Studio Ghibli API  
https://ghibliapi.vercel.app/films

## Architecture
MVVM with clean separation:
- data: Retrofit API, Room DB, repository implementation
- domain: Models & repository interface
- presentation: ViewModels & XML UI

## Coroutine Usage
- suspend functions in repositories
- viewModelScope for async calls
- StateFlow for UI state management

## UI State Handling
Sealed class:
- Loading
- Success
- Error (with retry)

## Favorites Persistence
Favorites are stored locally using Room database and persist across app restarts.

## How to Run
1. Clone repository
2. Open in Android Studio
3. Sync Gradle
4. Run on emulator or device

## AI Usage
AI was used for guidance and structure suggestions. Core logic and implementation were done manually.
