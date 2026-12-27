# Knox AI Studio (Hybrid MVP)

Starter monorepo: Android (Kotlin + Jetpack Compose) + FastAPI backend.

## What works in this first scaffold
- Android app shell with prompt input, image-to-video placeholder, job status screen.
- Backend health endpoint, job submission/status endpoints.
- Hybrid engine router: tries configured provider adapters in order; safe mock adapter is enabled by default.
- Provider adapters are intentionally stubs until you add valid provider credentials and implement their current APIs.

## Run backend
```bash
cd backend
python -m venv .venv
source .venv/bin/activate  # Windows: .venv\\Scripts\\activate
pip install -r requirements.txt
uvicorn app.main:app --reload
```
Open http://127.0.0.1:8000/docs

## Android
Open `android/` in Android Studio on a computer. Set `BASE_URL` in
`android/app/src/main/java/com/knox/aistudio/data/ApiClient.kt`.
For Android emulator use `http://10.0.2.2:8000/`; for a physical phone use your
computer's LAN IP and keep both devices on the same network.

## Hybrid engine
Set `ENGINE_MODE=hybrid` in `backend/.env` (see `.env.example`).
The scaffold uses a mock provider so the end-to-end flow can be tested without
spending money. Add real providers only after checking their current API terms,
pricing, and limits. Hybrid does not mean unlimited free generation.
