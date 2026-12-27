import asyncio

class MockProvider:
    name = "mock-demo"

    async def generate(self, payload: dict) -> dict:
        # Simulates a completed job. Replace with a real provider for actual video.
        await asyncio.sleep(0.2)
        return {
            "status": "demo",
            "provider": self.name,
            "result_url": None,
            "message": "Demo response only; no video was generated."
        }
