# Project Backlog & Reminders

## Security & Credentials
- [ ] **Action Required:** The GitHub Actions CI/CD workflows are currently using "dummy" values for Firebase and Slack secrets to allow the skeleton pipeline to run. 
  - **Task:** When you are ready to test the app on a real phone or distribute it to QA testers, you must go into GitHub -> Settings -> Secrets and variables -> Actions, delete the dummy values, and paste in the real Firebase `google-services.json`, App IDs, Service Accounts, and Slack Webhook URLs.
