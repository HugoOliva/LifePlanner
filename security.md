# Security Policy

LifePlanner is a university course project with one maintainer. It runs locally: the console app and the HTML page make no network requests, and there are no accounts or passwords.

## Supported versions

There are no numbered releases. Only the latest code on the `main` branch receives security fixes.

## Reporting a vulnerability

**Please do not describe a vulnerability in a public issue.** Report it privately on GitHub:

1. Open the **Security** tab of this repository.
2. Click **Report a vulnerability**.
3. Describe the problem and include:
   - the affected file or feature
   - the steps to reproduce it, with a sample CSV if one is needed
   - what an attacker could do with it
   - your Java version, or your browser for the HTML page

If that button is not available, open an issue that only asks for a private contact, without any details of the problem.

Please use made-up data in your report, not your real `workouts.csv`.

There are no guaranteed response times. Reports are handled as the maintainer's time allows.

## Your data

- Data stays on your device until you share it, for example by importing the CSV into Google Sheets.
- `workouts.csv` is plain, unencrypted text. Anyone who can read the file can read your data.
- `workouts.csv` is listed in `.gitignore` so that it is not committed by accident. Copies with another name are not covered.

## Known limitations

- **Spreadsheet formulas:** the CSV export does not neutralize text that starts with `=`, `+`, `-` or `@`. A spreadsheet may run such text as a formula, so check any CSV you got from someone else before importing it.
