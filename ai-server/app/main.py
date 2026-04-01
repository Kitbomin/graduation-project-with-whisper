from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from app.api import ai

app = FastAPI()

# CORS (Spring 연동용)
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_methods=["*"],
    allow_headers=["*"],
)

app.include_router(ai.router)

@app.get("/")
def health_check():
    return {"status": "AI server running"}