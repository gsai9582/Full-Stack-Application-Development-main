# AI-Assisted DevOps Workflow

A practical workflow for generating CI/CD + IaC safely.

```mermaid
flowchart TD
  A[Prompt: IaC/CI requirements] --> B[AI generates Terraform/Docker/K8s/Workflow]
  B --> C[Static checks (format, schemas)]
  C --> D[Security checks (secrets, ports, IAM least privilege)]
  D --> E[Run unit/integration tests]
  E --> F[Deploy to staging]
  F --> G[Collect feedback & refine]
```

## Safety guardrails to enforce
- No plaintext secrets
- IAM least privilege
- Inputs validated (schema)
- Use version pinning for dependencies
- Add health checks and readiness/liveness probes

