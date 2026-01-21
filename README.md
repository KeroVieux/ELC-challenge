# Full‑Stack Code Challenge
## Before you start
Make sure you have Node.js 24, taro 4, java 21 installed on your machine.
## How to start the backend
Enter the backend directory and run the following commands:
```bash
$ cd backend
```
```bash
$ ./gradlew bootRun
```
The backend runs at http://localhost:8080

## How to run the mini program
Enter the backend directory and run the following commands:
```bash
$ cd frontend
```
```bash
$ npm install
```
```bash
$ npm run build:weapp
```
Open WeChat Developer Tools and import the project from: `/frontend`  
(you may need to turn on the skip HTTPS check option in local settings)

## How to verify the appointment flow
1. Start backend and open the mini program in WeChat Developer Tools.
2. Login (it will enter the login page automatically if not logged in)
   - Enter any phone number (e.g. 13800138000)
   - Enter verification code: 123456
   - Submit → should store token and enter the list page
3. Create an appointment 
   - Go to create appointment page (Click the 'new' button on the list page)
   - Fill in:
     - Service name (e.g. "Dental Check")
     - Date (e.g. 2026-02-01)
     - Time slot (e.g. 10:00)

   - Submit → should succeed and enter the list page

4. View my appointments
   - Go to my appointments page (it should be the list page after creating an appointment)
   - The newly created appointment should appear immediately

5. Verify idempotency
   - Go back to create page
   - Submit exactly the same appointment again
   - No duplicate record should be created (list still shows only one)