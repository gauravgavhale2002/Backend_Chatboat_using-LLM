# Backend Chatbot using LLM

## Project Overview
This is a Spring Boot 3.2.1 backend project for a chatbot using a Local Large Language Model (LLM).  
The backend handles:

- Receiving user messages via REST API
- Forwarding messages to the LLM server (`llama3`)
- Storing chat history in H2 in-memory database
- Returning bot replies to frontend (React or any HTTP client)

**GitHub Repository:** [Backend Chatbot using LLM](https://github.com/gauravgavhale2002/Backend_Chatboat_using-LLM)

---

## Features
- REST API for chatbot communication
- H2 in-memory database for chat history
- Configurable LLM model and server URL
- CORS enabled for frontend integration

---

## Prerequisites
- Java 17
- Maven
- LLM server running locally (e.g., `http://localhost:11434`)
- Git
- Postman (or any HTTP client for testing)

---

## Project Setup

1. **Clone the repository**
```bash
git clone https://github.com/gauravgavhale2002/Backend_Chatboat_using-LLM.git
cd Backend_Chatboat_using-LLM/chatbot-backend
