#!/usr/bin/env python3
"""Fail-closed reconciliation of Gradle JUnit XML reports for selected modules."""
from __future__ import annotations
import argparse
import glob
import sys
import xml.etree.ElementTree as ET

def local_name(tag: str) -> str:
    return tag.rsplit("}", 1)[-1]

def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("modules", nargs="+", help="Gradle module directories")
    args = parser.parse_args()
    total = {"tests": 0, "failures": 0, "errors": 0, "skipped": 0}
    valid = True

    for module in args.modules:
        pattern = f"{module}/build/test-results/*/*.xml"
        reports = sorted(glob.glob(pattern))
        if not reports:
            print(f"HOLD: no JUnit XML reports found for {module} ({pattern})")
            valid = False
            continue
        module_counts = {key: 0 for key in total}
        parsed = 0
        for report in reports:
            try:
                root = ET.parse(report).getroot()
            except (ET.ParseError, OSError) as exc:
                print(f"HOLD: invalid/unreadable JUnit XML: {report}: {exc}")
                valid = False
                continue
            suites = [root] if local_name(root.tag) == "testsuite" else [
                node for node in root.iter() if local_name(node.tag) == "testsuite"
            ]
            for suite in suites:
                for key in module_counts:
                    module_counts[key] += int(suite.attrib.get(key, "0"))
                parsed += 1
        if parsed == 0:
            print(f"HOLD: reports contained no parseable testsuite entries for {module}")
            valid = False
        if module_counts["tests"] == 0:
            print(f"HOLD: zero tests discovered in {module}")
            valid = False
        for key, value in module_counts.items():
            total[key] += value
        print(f"{module}: reports={len(reports)} suites={parsed} "
              f"tests={module_counts['tests']} failures={module_counts['failures']} "
              f"errors={module_counts['errors']} skipped={module_counts['skipped']}")
    
    print(f"TOTAL: tests={total['tests']} failures={total['failures']} "
          f"errors={total['errors']} skipped={total['skipped']}")
    if any(total[key] != 0 for key in ("failures", "errors", "skipped")):
        print("HOLD: failures, errors, or skipped tests prevent a clean Crucible receipt.")
        valid = False
    if not valid:
        print("CRUCIBLE_RESULT=HOLD")
        return 1
    print("CRUCIBLE_RESULT=PASS (XML reconciled; Gradle exit code must also be zero)")
    return 0

if __name__ == "__main__":
    sys.exit(main())
