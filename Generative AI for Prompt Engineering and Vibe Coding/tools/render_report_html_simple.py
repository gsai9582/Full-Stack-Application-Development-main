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


def main():
    if len(sys.argv) < 3:
        print("Usage: python tools/render_report_html_simple.py <report.json> <out.html>")
        sys.exit(2)

    report_path = sys.argv[1]
    out_path = sys.argv[2]

    report = load_json(report_path)
    results = report.get("results", [])

    rows_html = "\n".join(
        [
            "<tr>"
            f"<td>{escape_html(r.get('provider',''))}</td>"
            f"<td>{escape_html(r.get('language',''))}</td>"
            f"<td>{float(r.get('total_score',0.0)):.3f}</td>"
            "</tr>"
            for r in results
        ]
    )

    report_json = escape_html(json.dumps(report, indent=2))

    html = f"""<!doctype html>
<html lang=\"en\">
<head>
  <meta charset=\"utf-8\" />
  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\" />
  <title>Evaluation Report</title>
  <style>
    body {{ font-family: Arial, sans-serif; margin: 24px; }}
    table {{ width: 100%; border-collapse: collapse; }}
    th, td {{ padding: 8px; border-bottom: 1px solid #eee; text-align: left; }}
    code {{ background: #f6f6f6; padding: 2px 6px; border-radius: 6px; }}
    pre {{ white-space: pre-wrap; word-wrap: break-word; background: #0b1020; color: #e5e7eb; padding: 14px; border-radius: 12px; overflow:auto; }}
  </style>
</head>
<body>
  <h1>Generative AI Evaluation Report</h1>
  <div><b>Generated:</b> <code>{escape_html(report.get('generated_at',''))}</code></div>
  <div><b>Plan:</b> <code>{escape_html(report.get('plan_file',''))}</code></div>
  <div><b>Artifact:</b> <code>{escape_html(report.get('evaluated_artifact',''))}</code></div>

  <h2>Scores</h2>
  <table>
    <thead>
      <tr><th>Provider</th><th>Language</th><th>Total score</th></tr>
    </thead>
    <tbody>
      {rows_html}
    </tbody>
  </table>

  <h2>Raw JSON</h2>
  <pre>{report_json}</pre>

  <p>Open this file via browser (file://) or serve it locally.</p>
</body>
</html>
"""

    out_dir = os.path.dirname(out_path)
    if out_dir:
        os.makedirs(out_dir, exist_ok=True)

    with open(out_path, "w", encoding="utf-8") as f:
        f.write(html)

    print(f"HTML report written: {out_path}")


if __name__ == "__main__":
    main()

