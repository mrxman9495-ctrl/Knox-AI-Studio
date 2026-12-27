class ApiProvider:
    name = "external-api"

    async def generate(self, payload: dict) -> dict:
        # TODO: Implement a provider's official API after selecting a provider.
        # Store API credentials in backend environment variables only.
        raise RuntimeError("API provider is not configured yet")
