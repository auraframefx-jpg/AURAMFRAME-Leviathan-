import pathlib
import subprocess
import sys
import tempfile
import unittest

VERIFIER = pathlib.Path(__file__).resolve().parents[1] / "verify-crucible-results.py"
MODULES = ("kernel-core", "language-core", "desktop-bridge")

class CrucibleXmlVerifierTests(unittest.TestCase):
    def setUp(self):
        self.tmp = tempfile.TemporaryDirectory()
        self.root = pathlib.Path(self.tmp.name)
        for module in MODULES:
            report_dir = self.root / module / "build" / "test-results" / "test"
            report_dir.mkdir(parents=True)

    def tearDown(self):
        self.tmp.cleanup()

    def write_report(self, module, xml, task="test"):
        report = self.root / module / "build" / "test-results" / task / "TEST-sample.xml"
        report.parent.mkdir(parents=True, exist_ok=True)
        report.write_text(xml, encoding="utf-8")

    def run_verifier(self):
        return subprocess.run(
            [sys.executable, str(VERIFIER), *MODULES],
            cwd=self.root, text=True, capture_output=True, check=False,
        )

    def test_clean_reports_pass(self):
        for module in MODULES:
            self.write_report(module, '<testsuite tests="2" failures="0" errors="0" skipped="0"/>')
        result = self.run_verifier()
        self.assertEqual(result.returncode, 0, result.stdout + result.stderr)
        self.assertIn("CRUCIBLE_RESULT=PASS", result.stdout)

    def test_reports_from_multiple_test_tasks_are_counted(self):
        for module in MODULES:
            self.write_report(module, '<testsuite tests="2"/>')
        self.write_report("kernel-core", '<testsuite tests="3"/>', task="jvmTest")
        result = self.run_verifier()
        self.assertEqual(result.returncode, 0, result.stdout + result.stderr)
        self.assertIn("kernel-core: reports=2 suites=2 tests=5", result.stdout)
        self.assertIn("TOTAL: tests=9 failures=0 errors=0 skipped=0", result.stdout)

    def test_missing_module_report_holds(self):
        self.write_report("kernel-core", '<testsuite tests="1"/>')
        self.write_report("language-core", '<testsuite tests="1"/>')
        result = self.run_verifier()
        self.assertEqual(result.returncode, 1)
        self.assertIn("no JUnit XML reports found for desktop-bridge", result.stdout)
        self.assertIn("CRUCIBLE_RESULT=HOLD", result.stdout)

    def test_skipped_tests_hold(self):
        for module in MODULES:
            self.write_report(module, '<testsuite tests="2" failures="0" errors="0" skipped="1"/>')
        result = self.run_verifier()
        self.assertEqual(result.returncode, 1)
        self.assertIn("skipped=3", result.stdout)
        self.assertIn("CRUCIBLE_RESULT=HOLD", result.stdout)

    def test_malformed_report_holds(self):
        for module in MODULES:
            self.write_report(module, "<testsuite")
        result = self.run_verifier()
        self.assertEqual(result.returncode, 1)
        self.assertIn("invalid/unreadable JUnit XML", result.stdout)
        self.assertIn("CRUCIBLE_RESULT=HOLD", result.stdout)

if __name__ == "__main__":
    unittest.main()
