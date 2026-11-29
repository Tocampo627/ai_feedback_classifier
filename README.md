
### **AI Feedback Classifier**

---

This project is a Spring Boot API that uses artificial intelligence to categorize customer feedback into several predefined categories.

I developed this project to gain practical experience integrating an AI model into a Java Spring Boot backend. 
The idea was that when a customer submits a comment, the API then sends it to an OpenAI model, and the application returns a category that other systems can use to organize or route the feedback.

The project is intentionally MVP. Instead of developing a comprehensive customer support platform, I concentrated on essential aspects of integrating an external AI service into an API: ensuring predictable responses, validating requests, managing failures, and testing Java code independently of live model calls.



### **System Functionality**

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