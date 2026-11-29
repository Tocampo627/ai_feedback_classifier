
## **AI Feedback Classifier**

---

This project is a Spring Boot API that uses artificial intelligence to categorize customer feedback into several predefined categories.

I developed this project to gain practical experience integrating an AI model into a Java Spring Boot backend. 
The idea was that when a customer submits a comment, the API then sends it to an OpenAI model, and the application returns a category that other systems can use to organize or route the feedback.

The project is intentionally MVP. Instead of developing a comprehensive customer support platform, I concentrated on essential aspects of integrating an external AI service into an API: ensuring predictable responses, validating requests, managing failures, and testing Java code independently of live model calls.



## **System Functionality**

---

The API receives a message and classifies it into one of four categories:

* `BILLING`: payments, charges, or refunds
* `DELIVERY`: shipping or delivery issues
* `PRODUCT`: feedback regarding the product itself
* `OTHER`: any feedback that does not fit the other categories

Each request is processed by the controller and service layers before reaching the Spring AI integration. The model is instructed to return only a category name. The application subsequently trims whitespace, disregards capitalization differences, and converts the result into a Java enumeration.

If the model returns an unsupported value, the application rejects it instead of defaulting to `OTHER`. The `OTHER` category is a valid classification and not a fallback for failed AI responses.

---
**Model evaluation:** I tested the classifier using typical customer reviews, ambiguous complaints, and invalid inputs. Simple feedback was categorized as expected. When reviews included multiple issues, results sometimes varied but remained reasonable. This highlights the importance of clear category definitions and prioritization rules.

## Running the Application Locally

---

The application consists of a **Java Spring Boot backend** and a **React + TypeScript frontend**. Both run locally, with the frontend communicating with the backend through a REST API.

You'll need to run both applications to use the customer feedback interface.

### Prerequisites

Before getting started, make sure you have the following installed:

- Java 21
- Node.js and npm (versions compatible with Vite 8)
- Git
- An OpenAI API key with available API credits

Maven does not need to be installed separately because the project includes the Maven Wrapper.

### 1. Clone the Repository

Clone the project and navigate to its root directory:

```bash
git clone https://github.com/Tocampo627/ai_feedback_classifier.git
cd ai_feedback_classifier
```

The Spring Boot application is located in `src/`, while the React application is in `frontend/`.

### 2. Configure the OpenAI API Key

The backend uses Spring AI to communicate with OpenAI. Before starting the application, you'll need to provide your own API key.

You can create a key through the [OpenAI Platform](https://platform.openai.com/api-keys).

The application reads the key from the `OPENAI_API_KEY` environment variable, so there is no need to add it directly to `application.properties`.

### 3. Start the Backend

From the repository root, run:

```bash
./mvnw spring-boot:run
```

Make sure you launch the backend from the same terminal session where you configured the API key.

By default, the Spring Boot API runs at:

`http://localhost:8080`

The API exposes a POST endpoint at `/api/classify`, which accepts customer feedback and returns a classification.

### 4. Start the Frontend

Open a second terminal and navigate to the frontend directory:

```bash
cd ai_feedback_classifier/frontend
npm install
npm run dev
```

If your second terminal is already at the repository root, simply use `cd frontend` instead.

Vite will display the local development URL, typically:

`http://localhost:5173`

Open that address in your browser to access the customer feedback form.

The frontend is configured to forward requests beginning with `/api` to Spring Boot on port `8080`. If you're running the backend on another port, update the proxy target in `frontend/vite.config.ts` and restart Vite.

### 5. Try It Out

Once both applications are running, enter a customer review in the text area and click **Submit review**.

For example:

> I was charged twice for my order and would like a refund.

The frontend sends the message to Spring Boot, which uses Spring AI and the OpenAI model to classify the feedback.

The response will appear directly below the form:

```json
{
  "category": "BILLING"
}
```

You can also try feedback about shipping delays, damaged products, or general customer experiences to explore the other categories.

### Running the Automated Tests

The backend includes tests for request validation, classification mapping, exception handling, and HTTP responses.

To execute the tests, run the following command from the repository root:

```bash
./mvnw clean test
```

These tests use mocks to simulate the AI integration, so they do not require live OpenAI requests or consume API credits.

### Notes

- Both the backend and frontend must be running for the local interface to work.
- Live classifications require a valid OpenAI API key and may incur API usage charges.
- The frontend uses a Vite development proxy, so no separate frontend API key is required.
- The OpenAI API key is used only by the backend and should never be exposed in frontend code.