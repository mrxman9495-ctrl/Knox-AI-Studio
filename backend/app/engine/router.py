import os
from app.engine.providers.mock import MockProvider
from app.engine.providers.open_source import OpenSourceProvider
from app.engine.providers.api_provider import ApiProvider

async def generate_with_hybrid(payload: dict) -> dict:
    # Priority: configured API provider -> open-source GPU -> mock fallback.
    # Real adapters are placeholders until credentials/endpoints are configured.
    providers = []
    if os.getenv("API_PROVIDER_ENABLED", "false").lower() == "true":
        providers.append(ApiProvider())
    if os.getenv("OPEN_SOURCE_PROVIDER_ENABLED", "false").lower() == "true":
        providers.append(OpenSourceProvider())
    if os.getenv("MOCK_PROVIDER_ENABLED", "true").lower() == "true":
        providers.append(MockProvider())

    errors = []
    for provider in providers:
        try:
            return await provider.generate(payload)
        except Exception as exc:
            errors.append(f"{provider.name}: {exc}")
    raise RuntimeError("No generation provider succeeded. " + "; ".join(errors))
