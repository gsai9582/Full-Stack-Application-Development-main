import json
import os
import re
import sys
from dataclasses import dataclass
from datetime import datetime


@dataclass
class CheckResult:
    id: str
    matched: bool


def load_json(path: str):
    with open(path, "r", encoding="utf-8") as f:
        return json.load(f)


def score_text(text: str, rubric: dict):
    details = {}

    for metric in rubric["metrics"]:
        name = metric["name"]
        weight = metric["weight"]
        metric_score = 0.0
        checks = metric.get("checks", [])

        matched_count = 0
        total = len(checks) if checks else 1

        check_results = []
        for check in checks:
            check_id = check.get("id", "unknown")
            pattern = check.get("pattern", "")
            try:
                found = re.search(pattern, text, flags=re.IGNORECASE | re.MULTILINE) is not None
            except re.error:
                found = False
            check_results.append(CheckResult(check_id, found))
            if found:
                matched_count += 1

        # simple proportional scoring per metric
        metric_score = matched_count / total
        details[name] = {
            "weight": weight,
            "score": metric_score,
            "checks": [{"id": c.id, "matched": c.matched} for c in check_results],
            "matched": matched_count,
            "total": total,
        }

    total_score = sum(m["weight"] * m["score"] for m in details.values())
    return total_score, details


def main():
    # Usage:
    # python -m tools.evaluate <plan_file> <sample_outputs_json> <out_dir>
    if len(sys.argv) < 4:
        print("Usage: python -m tools.evaluate <plan_file> <sample_outputs_json> <out_dir>")
        sys.exit(2)

    plan_file = sys.argv[1]
    outputs_json = sys.argv[2]
    out_dir = sys.argv[3]

    rubric_path = os.path.join(os.path.dirname(__file__), "..", "evaluation", "rubric.json")
    rubric = load_json(rubric_path)
    outputs = load_json(outputs_json)

    report = {
        "generated_at": datetime.utcnow().isoformat() + "Z",
        "plan_file": plan_file,
        "evaluated_artifact": outputs.get("artifact_name"),
        "results": [],
    }

    for item in outputs.get("outputs", []):
        provider = item.get("provider")
        language = item.get("language")
        text = item.get("text", "")
        total_score, details = score_text(text, rubric)
        report["results"].append({
            "provider": provider,
            "language": language,
            "total_score": total_score,
            "metric_breakdown": details,
        })

    os.makedirs(out_dir, exist_ok=True)
    out_path = os.path.join(out_dir, "report.json")
    with open(out_path, "w", encoding="utf-8") as f:
        json.dump(report, f, indent=2)

    print(f"Report written: {out_path}")


if __name__ == "__main__":
    main()

