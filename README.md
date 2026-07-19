# 🚀 Enterprise AI Copilot

An enterprise-grade AI assistant built using **Spring Boot**, **ReactJS**, **PostgreSQL**, **Groq LLM**, and **LangChain4j**.

The application provides intelligent chat functionality with conversational memory, PDF-based Retrieval Augmented Generation (RAG), voice input, session management, and export features.

---

# ✨ Features

## 🤖 AI Chat Assistant

* Powered by Groq LLM (Llama 3.3 70B)
* Session-based conversation history
* Context-aware responses

## 📄 PDF Question Answering (RAG)

* Upload PDF documents
* Automatic document chunking
* Retrieve relevant content from uploaded files
* Ask questions directly from documents

## 🧠 Conversational Memory

* Implemented using LangChain4j
* Maintains previous chat context
* Separate memory for every chat session

## 🎤 Voice Input

* Speech-to-text integration
* Hands-free AI interaction

## 📂 Session Management

* Create new chats
* Rename chats
* Delete chats
* Pin important chats
* Search chat sessions

## 📤 Export Features

* Export conversations as TXT
* Export conversations as PDF

## 🌙 Dark Mode

* Fully responsive UI
* Mobile-friendly interface

---

# 🛠 Tech Stack

### Frontend

* ReactJS
* Axios
* React Router
* React Icons
* CSS

### Backend

* Spring Boot 3
* Spring Security
* JWT Authentication
* Spring Data JPA
* LangChain4j
* Apache PDFBox

### Database

* PostgreSQL

### AI Services

* Groq API
* LangChain4j

### Deployment

* Frontend → Vercel
* Backend → Render
* Database → Neon PostgreSQL

---

# 📸 Screenshots

## Login Page

![Login](screenshots/login.png)

## Chat Interface

![Chat](screenshots/chat.png)

## PDF Upload & RAG

![PDF](screenshots/pdf-upload.png)

## Mobile View

![Mobile](screenshots/mobile-view1.png)

![Voice](screenshots/mobile-view2.png)

---

# ⚙️ Installation

## Clone Repository

```bash
git clone https://github.com/anmolkumar1001/Enterprise-AI-Copilot.git
```

---

## Backend Setup

```bash
cd backend
```

Create `.env` or configure environment variables:

```properties
DB_URL=
DB_USERNAME=
DB_PASSWORD=

JWT_SECRET=

GROQ_API_KEY=
```

Run:

```bash
mvn spring-boot:run
```

---

## Frontend Setup

```bash
cd frontend
npm install
npm run dev
```

---

# 🔥 Major Implementations

* JWT Authentication
* LangChain4j Conversational Memory
* Retrieval Augmented Generation (RAG)
* PDF Parsing and Chunking
* Speech Recognition
* Session Management
* Responsive Design
* Export Utilities

---

# 📈 Future Enhancements

* Vector Embeddings using Ollama
* Semantic Search
* Streaming Responses
* Multi-document RAG
* Image Upload Support

---

## Live Demo

Frontend:
[https://enterprise-ai-copilot.vercel.app](https://enterprise-ai-copilot-two.vercel.app/)

Backend API:
[https://enterprise-ai-copilot.onrender.com](https://enterprise-ai-copilot-eruf.onrender.com/)
