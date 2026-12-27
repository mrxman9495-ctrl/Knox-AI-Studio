class OpenSourceProvider:
    name = "self-hosted-open-source"

    async def generate(self, payload: dict) -> dict:
        # TODO: Send a job to a GPU worker running Wan, LTX-Video, or another model.
        # A normal Android phone is not expected to run these video models locally.
        raise RuntimeError("Open-source GPU worker is not configured yet")
