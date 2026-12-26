"""Utilise le client Python généré par Swagger Codegen pour appeler l'API."""
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent / "python-client"))
import ml_registry_client as ml

config = ml.Configuration()
config.host = sys.argv[1] if len(sys.argv) > 1 else "http://127.0.0.1:8081"
client = ml.ApiClient(config)
client.set_default_header("Accept-Encoding", "gzip;q=1.0, deflate;q=0.5")

models = ml.ModelesApi(client)
page = models.list_models(sort="-downloads", limit=3, accept_language="fr")
print(f"{page.total} modèles, les 3 plus téléchargés :")
for m in page.data:
    print(f"- {m.name} ({m.framework}) : {m.downloads} téléchargements, publié le {m.publish_date_text}")
