from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, Field
from uuid import uuid4
from datetime import datetime, timezone
from app.engine.router import generate_with_hybrid

app = FastAPI(title="Knox AI Studio API", version="0.1.0")
JOBS: dict[str, dict] = {}

class GenerateRequest(BaseModel):
    prompt: str = Field(min_length=3, max_length=2000)
    duration_seconds: int = Field(default=5, ge=2, le=10)
    aspect_ratio: str = Field(default="16:9")
    image_url: str | None = None

@app.get("/health")
def health():
    return {"status": "ok", "service": "knox-ai-studio-api"}

@app.post("/v1/generations", status_code=202)
async def create_generation(req: GenerateRequest):
    job_id = str(uuid4())
    JOBS[job_id] = {
        "id": job_id, "status": "queued", "prompt": req.prompt,
        "created_at": datetime.now(timezone.utc).isoformat(),
        "result_url": None, "provider": None
    }
    try:
        result = await generate_with_hybrid(req.model_dump())
        JOBS[job_id].update({
            "status": result["status"],
            "provider": result["provider"],
            "result_url": result.get("result_url"),
            "message": result.get("message")
        })
    except Exception as exc:
        JOBS[job_id].update({"status": "failed", "message": str(exc)})
    return JOBS[job_id]

@app.get("/v1/generations/{job_id}")
def get_generation(job_id: str):
    job = JOBS.get(job_id)
    if not job:
        raise HTTPException(status_code=404, detail="Generation job not found")
    return job
