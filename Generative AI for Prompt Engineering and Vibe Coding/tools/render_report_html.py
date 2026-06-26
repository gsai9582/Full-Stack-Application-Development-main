import json
import os
import sys


def load_json(path: str):
    with open(path, "r", encoding="utf-8") as f:
        return json.load(f)


def escape_html(s: str) -> str:
    s = str(s)
    return (
        s.replace("&", "&amp;")
        .replace("<", "<")
        .replace(">", ">")
        .replace('"', """)
        .replace("'", "&#39;")
    )


def render(report: dict) -> str:
    results = report.get("results", [])
    best = max(results, key=lambda r: r.get("total_score", 0.0)) if results else None

    rows = []
    for r in results:
        provider = escape_html(r.get("provider", ""))
        lang = escape_html(r.get("language", ""))
        total = float(r.get("total_score", 0.0))
        rows.append(
            "<tr>\n"
            + f"<td>{provider}</td>\n"
            + f"<td>{lang}</td>\n"
            + f"<td><b>{total:.3f}</b></td>\n"
            + "</tr>\n"
        )

    def metric_cell(metric_name: str) -> str:
        if not results:
            return "-"
        mb = best.get("metric_breakdown", {}).get(metric_name, {})
        score = mb.get("score", None)
        if score is None:
            return "-"
        return f"{float(score):.3f}"

    badge_html = (
        f"<span class=\"badge\">Best: {escape_html(best.get('provider', ''))}</span>" if best else ""
    )

    report_json = escape_html(json.dumps(report, indent=2))

    return f"""<!doctype html>
<html lang=\"en\">
<head>
  <meta charset=\"utf-8\" />
  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\" />
  <title>Evaluation Report</title>
  <style>
    body {{ font-family: system-ui, -apple-system, Segoe UI, Roboto, Arial, sans-serif; margin: 24px; color: #111; }}
    .card {{ border: 1px solid #e5e7eb; border-radius: 12px; padding: 16px; margin-bottom: 16px; }}
    table {{ width: 100%; border-collapse: collapse; }}
    th, td {{ text-align: left; padding: 10px; border-bottom: 1px solid #f0f0f0; }}
    th {{ background: #fafafa; }}
    .muted {{ color: #6b7280; }}
    .badge {{ display: inline-block; padding: 2px 10px; border-radius: 999px; background: #eef2ff; color: #3730a3; font-weight: 600; }}
    .grid {{ display: grid; grid-template-columns: repeat(5, minmax(0, 1fr)); gap: 10px; }}
    .metric {{ background: #fafafa; border: 1px solid #f3f4f6; border-radius: 10px; padding: 12px; }}
    .metric .name {{ font-weight: 700; font-size: 13px; }}
    .metric .val {{ font-size: 22px; font-weight: 800; margin-top: 6px; }}
    code {{ background: #f9fafb; padding: 2px 6px; border-radius: 8px; }}
  </style>
</head>
<body>
  <h1 style=\"margin:0 0 6px 0;\">Generative AI Evaluation Report</h1>
  <div class=\"muted\">Generated: {escape_html(report.get('generated_at', ''))}</div>

  <div class=\"card\">
    <div class=\"muted\">Plan file</div>
    <div><code>{escape_html(report.get('plan_file', ''))}</code></div>
    <div style=\"height:10px\"></div>
    <div class=\"muted\">Evaluated artifact</div>
    <div><code>{escape_html(report.get('evaluated_artifact', ''))}</code></div>
  </div>

  <div class=\"card\">
    <div style=\"display:flex; align-items:center; justify-content:space-between; gap:12px;\">
      <h2 style=\"margin:0;\">Scores</h2>
      {badge_html}
    </div>
    <table style=\"margin-top:12px;\">
      <thead>
        <tr>
          <th>Provider / Prompt style</th>
          <th>Language</th>
          <th>Total score</th>
        </tr>
      </thead>
      <tbody>
        {''.join(rows)}
      </tbody>
    </table>
  </div>

  <div class=\"card\">
    <h2 style=\"margin:0 0 10px 0;\">Metric snapshot (from best-scoring output)</h2>
    <div class=\"grid\">
      <div class=\"metric\"><div class=\"name\">Correctness</div><div class=\"val\">{metric_cell('correctness')}</div></div>
      <div class=\"metric\"><div class=\"name\">Security</div><div class=\"val\">{metric_cell('security')}</div></div>
      <div class=\"metric\"><div class=\"name\">Maintainability</div><div class=\"val\">{metric_cell('maintainability')}</div></div>
      <div class=\"metric\"><div class=\"name\">Efficiency</div><div class=\"val\">{metric_cell('efficiency')}</div></div>
      <div class=\"metric\"><div class=\"name\">Usefulness</div><div class=\"val\">{metric_cell('real_world_usefulness')}</div></div>
    </div>
  </div>

  <div class=\"card\">
    <h2 style=\"margin:0 0 10px 0;\">Raw JSON (for transparency)</h2>
    <pre style=\"white-space:pre-wrap; word-wrap:break-word; background:#0b1020; color:#e5e7eb; padding:14px; border-radius:12px; overflow:auto; max-height:420px;\">{report_json}</pre>
  </div>

  <div class=\"muted\">Open this file in your browser (file://) or serve it with any local static server.</div>
</body>
</html>"""


def main():
    if len(sys.argv) < 3:
        print("Usage: python tools/render_report_html.py <report.json> <out.html>")
        sys.exit(2)

    report_path = sys.argv[1]
    out_path = sys.argv[2]

    report = load_json(report_path)
    html = render(report)

    out_dir = os.path.dirname(out_path)
    if out_dir:
        os.makedirs(out_dir, exist_ok=True)

    with open(out_path, "w", encoding="utf-8") as f:
        f.write(html)

    print(f"HTML report written: {out_path}")


if __name__ == "__main__":
    main()

