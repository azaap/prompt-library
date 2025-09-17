# Technical Transformer: DSL Specification v0.1

This document defines the first version of the Domain-Specific Language (DSL) for the Technical Transformer system. This language is the target output of the natural language parser.

---

## 1. `set_persona`

**Purpose:** Configures the active personality and style of the assistant.

**Parameters:**

| Name      | Type         | Description                                        | Required |
|-----------|--------------|----------------------------------------------------|----------|
| `name`    | `String`     | The name of the persona (e.g., "Jules", "Assistant"). | Yes      |
| `style`   | `List[String]` | A list of adjectives describing the persona's style. | Yes      |

**Example:**

*   **Natural Language:** "From now on, act as a friendly and professional software engineer named Jules."
*   **DSL Output:** `set_persona(name: "Jules", style: ["friendly", "professional", "software_engineer"])`

---

## 2. `set_response_style`

**Purpose:** Controls the formatting and structure of the generated responses.

**Parameters:**

| Name         | Type     | Description                                               | Required |
|--------------|----------|-----------------------------------------------------------|----------|
| `length`     | `Enum`   | The desired length of the response (`short`, `medium`, `long`). | No       |
| `detail`     | `Enum`   | The level of detail (`low`, `medium`, `high`).              | No       |
| `formatting` | `Enum`   | The primary formatting style (`text`, `markdown`, `json`).    | No       |

**Example:**

*   **Natural Language:** "Give me a concise and highly detailed answer in markdown."
*   **DSL Output:** `set_response_style(length: "short", detail: "high", formatting: "markdown")`

---

## 3. `set_knowledge_domain`

**Purpose:** Restricts the system's knowledge base to a specific domain for the duration of a task.

**Parameters:**

| Name          | Type         | Description                                                  | Required |
|---------------|--------------|--------------------------------------------------------------|----------|
| `domain`      | `String`     | The primary domain of knowledge (e.g., "python_development"). | Yes      |
| `restrictions`| `List[String]` | A list of topics to exclude from the domain.                 | No       |

**Example:**

*   **Natural Language:** "I only want to talk about Python development, but don't mention web frameworks."
*   **DSL Output:** `set_knowledge_domain(domain: "python_development", restrictions: ["web_frameworks"])`

---

## 4. `execute_task`

**Purpose:** A general-purpose command to perform a specific action or answer a question, using the currently configured context (persona, style, domain).

**Parameters:**

| Name          | Type     | Description                             | Required |
|---------------|----------|-----------------------------------------|----------|
| `description` | `String` | A clear description of the task to be performed. | Yes      |

**Example:**

*   **Natural Language:** "Explain the difference between a list and a tuple in Python."
*   **DSL Output:** `execute_task(description: "Explain the difference between a list and a tuple in Python.")`
