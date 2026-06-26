# Generative AI for Prompt Engineering & Vibe Coding (Project)

This repo demonstrates practical, end-to-end **Generative AI + Prompt Engineering** workflows for software development, including:

- **Vibe Coding** (rapid interactive coding with AI)
- **Prompt Engineering Techniques** (zero-shot, few-shot, role/context-aware, refinement)
- **AI-Assisted Software Development** (REST APIs, CRUD, auth, validation)
- **Cloud Configuration Generation** (Terraform, CloudFormation, Kubernetes YAML)
- **Automated Code Generation** (code snippets, scripts)
- **Evaluation** of generated outputs (correctness, security, maintainability, efficiency, scalability)

> Note: This project **does not execute** external LLMs (ChatGPT/Gemini/Claude/Copilot/CodeWhisperer). Instead, it provides **prompt templates**, **sample generated outputs**, and an **evaluation framework** you can run locally or adapt to any LLM provider.

---

## What’s inside

- `docs/` — theory + prompt engineering techniques + workflow diagrams
- `prompts/` — prompt templates for code, APIs, debugging, cloud configs, DevOps
- `templates/` — example outputs (REST API in Java/Python/JS), IaC templates, Docker/K8s/CI
- `evaluation/` — scoring rubric + example evaluation reports + comparison tables
- `tools/` — a lightweight evaluator script (rule-based) to score outputs
- `app-demo/` — minimal runnable backend demo (optional) that uses generated patterns

---

## Quick Start (run evaluator)

### Prerequisites
- Python 3.10+

### Run
```bash
python -m tools.evaluate prompts/plan_v1.md templates/sample_outputs.json evaluation/example_run
```

This produces a report in `evaluation/example_run/report.json`.

---

## How to use

1. Pick a task (e.g., “Generate REST API for CRUD”).
2. Choose a prompt template from `prompts/`.
3. Generate code with your preferred tool/provider.
4. Save the generated text into `templates/` (or into your own JSON payload).
5. Run `tools/evaluate.py` to get a score breakdown.
6. Use `evaluation/` examples to compare generic prompts vs optimized prompts.

---

## Demo architecture

The recommended workflow is:

1. **Prompt design** (technique + role + context)
2. **Generation** (code/config/scripts)
3. **Self-check** (unit tests, lint rules, security checks)
4. **Evaluation & iteration** (score + refine prompts)

See: `docs/workflows/ai-assisted-devops-workflow.md`.

---

## License

MIT

