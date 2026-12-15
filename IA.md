# Utilisation de l'IA dans le TP 3

Assistant utilisé : Claude (Anthropic). Les pages de correction du TP (classe de ressource, configuration, interface, LlmClient) étaient inaccessibles (erreur 403 sur free.fr). Le code ci-dessous a été adapté d'après l'énoncé et ma classe LlmClient du TP 2. Il n'est pas copié de la correction.

## Utilisation : Interface GuideTouristique et classe LlmClient (appel du LLM)

**Problème rencontré :** Je devais faire appeler Gemini par la classe de ressource, comme dans le TP 2, avec un seul rôle système (guide touristique) et une réponse au format JSON imposé.

**Raison de l'utilisation de l'IA :** Les pages de correction du professeur étaient inaccessibles et je voulais adapter correctement ma classe LlmClient du TP 2.

**Prompt utilisé :**

> Aide-moi à comprendre comment résoudre ce problème.

> (Puis j'ai collé le pom.xml, Assistant.java et LlmClient.java de mon TP 2.)

**Réponse de l'IA :**

> Ajout des dépendances langchain4j 1.24.1 et langchain4j-google-genai 1.24.1-beta34 au pom.xml, une interface GuideTouristique avec @SystemMessage en français, une classe LlmClient sans setter de rôle ni mémoire, avec .responseFormat(ResponseFormat.JSON), et une classe de ressource qui injecte LlmClient. Test : HTTP 200 avec un JSON pour la ville de Nice.

**Ce que j'ai appris :** Une interface Java peut être implémentée par LangChain4j (AiServices). @SystemMessage fixe le rôle du LLM. La clé de l'API est lue dans une variable d'environnement, et Payara doit être redémarré pour la voir. Avec responseFormat JSON, Gemini répond en JSON sans Markdown.