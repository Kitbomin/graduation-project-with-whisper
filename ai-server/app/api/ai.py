from fastapi import APIRouter, UploadFile, File
from app.service.ai_service import process_audio

router = APIRouter(prefix="/ai")

@router.post("/process")
async def process(file: UploadFile = File(...)):
    print("받은 파일:", file.filename)

    result = await process_audio(file)
    return result