# #0003 GET /api/v1/ai/model without question returns HTTP 500 because MissingServletRequestParameterException reaches the global handler. Browser request with question returns the OpenAI reply.

- 2026-12-08T12:49:41Z `issue`: GET /api/v1/ai/model without question returns HTTP 500 because MissingServletRequestParameterException reaches the global handler. Browser request with question returns the OpenAI reply. [src/main/java/se/lexicon/g62springailecture/controller/OpenAIController.java:25]
