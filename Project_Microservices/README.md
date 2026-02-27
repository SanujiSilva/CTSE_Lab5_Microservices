# Microservices-Architectural-Patterns
Microservices Architectural Patterns

Client (Postman / Browser) 
↓  HTTP Requests 
┌─────────────────────────────┐ 
│   API Gateway  :8080       │ 
│  /items  /orders  /payments│ 
└──────┬──────────┬──────────┘ 
↓               ↓               ↓ 
Item :8081    Order :8082   Payment :8083 
