# 🚀 Notification Processor Service

Welcome to **[Backend Verse](https://www.youtube.com/@BackendVerse)**! 🎥

### 📦 Part of: *[Scalable Notification System using Kafka](https://www.youtube.com/playlist?list=PLdUn31k8Q723lAfT2QOWoSA4C-UFQLDGI)*

**Tech Stack:** Spring Boot | Apache Kafka | Redis | MongoDB | Docker

---

## 🧭 Overview

The **Notification Processor Service** is the **core engine** of the Scalable Notification System.
It consumes incoming events, performs data enrichment, prepares final notification payloads, and routes them to channel-specific topics.

This service ensures **idempotent processing, intelligent routing, template management, and reliable enrichment**, enabling the system to scale efficiently.

---

## ⚙️ Responsibilities

✅ **Consume from `notification.ingest` Topic**
Reads valid incoming events published by the Notification API Service.

```
notification.ingest
```

---

✅ **Enrichment Layer**
Enhances incoming events by adding:

* Template data
* User metadata
* Personalization
* Priority or scheduling flags

If enrichment fails → AUDIT.

---

✅ **Routing Logic**
Based on the enriched payload, determines the communication channel:

* Email
* SMS
* Webhook

---

✅ **Publish to Channel-Specific Topics**

```
notification.email
notification.sms
notification.webhook
```

---

✅ **Audit Enriched Events**

All enriched events are also sent to:

```
notification.audit
```

with status:

```
ENRICHED
```

---

## 🧠 Design Tips
---

💡 **Retry + DLQ Pattern**
Transient errors should be retried via:

```
notification.retry
```

Permanent failures → moved to:

```
notification.dlq
```

---

## 🏗️ High-Level Flow

```
notification.ingest
          ↓
   Enrichment Layer
          ↓
 ┌───────────────────────────────┐
 │  Routing (email/sms/webhook)  │
 └───────────────────────────────┘
     ↓           ↓           ↓
 email          sms         webhook
          ↓
   Audit Event (status = ENRICHED)
          ↓
notification.audit
```

---

## 🧩 Kafka Topics Used

| Topic Name             | Purpose                                                 |
| ---------------------- | ------------------------------------------------------- |
| `notification.ingest`  | Incoming valid requests                                 |
| `notification.email`   | Enriched notification routed to Email Worker            |
| `notification.sms`     | Enriched notification routed to SMS Worker              |
| `notification.webhook` | Enriched notification routed to Webhook Worker          |
| `notification.retry`   | Retry queue for enrichment failures                     |
| `notification.dlq`     | Dead Letter Queue after max retries                     |
| `notification.audit`   | Logs all enriched events and failures for observability |

---

## 🛠️ Key Components

| Component                | Description                                                |
| ------------------------ | ---------------------------------------------------------- |
| **KafkaConsumerService** | Consumes messages from `notification.ingest`               |
| **EnrichmentService**    | Adds template data, personalization, metadata              |
| **RoutingService**       | Decides whether payload goes to Email/SMS/Webhook          |
| **RetryHandler**         | Handles transient errors with retry topic                  |
| **DLQHandler**           | Sends permanently failed events to DLQ                     |
| **AuditProducerService** | Publishes `ENRICHED` status events to `notification.audit` |
| **TemplateRepository**   | MongoDB repository for templates & metadata                |

---

## 📊 Future Enhancements

* Template caching with Redis
* Advanced personalization engine
* Priority-based worker routing
* Machine-learning powered channel selection
* Real-time monitoring dashboards

---

## 🧩 Related Services

| Service                                                                                  | Role                                                    |
|------------------------------------------------------------------------------------------| ------------------------------------------------------- |
| **[Notification API Service](https://github.com/backendverse/notification-api-service)** | Validates and publishes events to `notification.ingest` |
| **Channel Worker Services (Email/SMS/Webhook)**                                          | Send notifications to external providers                |
| **Audit Service**                                                                        | Stores all enriched events and failures for monitoring  |

---

## 🧑‍💻 Author

🎥 YouTube: **[BackendVerse](https://www.youtube.com/@backendverse)**
💬 Learn to build real-world backend systems with Spring Boot, Kafka & System Design (in Hindi)
