# Vibe Coding Workflow

Vibe coding is most effective when prompts are:
- short but specific
- iterative with feedback
- aligned to testable output

### Suggested cadence
1. Generate a first working version
2. Run tests and capture failures
3. Ask AI to patch only the failing parts
4. Repeat until green

---

## Mermaid workflow

```mermaid
sequenceDiagram
  participant Dev
  participant AI
  Dev->>AI: Prompt v1 (scope + format + constraints)
  AI-->>Dev: Code/config draft
  Dev->>Dev: Run tests/lint
  Dev-->>AI: Paste error logs + request targeted patch
  AI-->>Dev: Updated patch
  Dev->>Dev: Re-run tests
```

