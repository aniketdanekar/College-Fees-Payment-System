# College Fee Payment App

An Android application that allows students to pay their college fees securely using the Razorpay payment gateway. The app collects basic student details, calculates the total fee amount, and redirects the user to Razorpay’s checkout for payment processing. [web:21][web:37]

## Features

- Student details form (name, roll number, contact, email). [web:21]
- Fee calculation based on entered data or preset structure. [web:21]
- Razorpay payment gateway integration using Checkout SDK. [web:21]
- Success and failure callbacks handled via `PaymentResultListener`. [web:21]
- Basic validation and error handling for inputs and payments. [web:39]

## Tech Stack

- **Platform:** Android (Java). [web:37]
- **Min SDK:** 21 (adjust if different in your Gradle config). [web:21]
- **Build System:** Gradle. [web:21]
- **UI:** XML layouts, AppCompat / Material Components. [web:37]
- **Payment Gateway:** Razorpay Android SDK. [web:21]

## Project Structure

- `app/src/main/java/.../MainActivity.java`
    - Entry screen, navigation to payment screen.
- `app/src/main/java/.../PaymentActivity.java`
    - Collects user data, prepares Razorpay checkout options, initiates payment. [web:21]
- `app/src/main/res/layout/`
    - XML layout files for activities and UI components. [web:37]
- `app/build.gradle`
    - Android configuration, dependencies, and `BuildConfig` field for Razorpay key. [web:20]

## Razorpay Integration & API Key Handling

For security reasons, the Razorpay API key must not be hardcoded in the source code or committed to version control. [web:8][web:10]

This project uses a Gradle property and a `BuildConfig` field:

1. In the root `gradle.properties` (not committed to Git):  
   RAZORPAY_API_KEY=rzp_test_xxxxxxxxx
2. In `app/build.gradle`, inside `android { defaultConfig { ... } }`, expose it as:
   buildConfigField "String", "RAZORPAY_API_KEY", ""${keystoreProperties['RAZORPAY_API_KEY']}""

where `keystoreProperties` is loaded from `gradle.properties`. [web:20]
3. In `PaymentActivity.java`, use:
   checkout.setKeyID(BuildConfig.RAZORPAY_API_KEY);
so that the key never appears directly in the Java file. [web:21]

When publishing this repository, ensure that:

- `gradle.properties` is excluded from version control (for example via `.gitignore`). [web:19]
- Only the test key is used during development; production keys should be configured separately on a secure build system or backend. [web:7][web:10]

## How to Run the Project

1. **Clone the repository:**
   git clone https://github.com/<your-username>/<your-repo-name>.git
   cd <your-repo-name>

2. **Open in Android Studio:**
- Open the project folder in Android Studio.
- Allow Gradle sync to complete. [web:37]

3. **Configure Razorpay key locally:**
- Create or edit `gradle.properties` in the project root.
- Add your test key:
  ```
  RAZORPAY_API_KEY=rzp_test_xxxxxxxxx
  ```

4. **Run the app:**
- Connect a device or start an emulator.
- Click **Run** in Android Studio.
- Enter student details and initiate payment. [web:21][web:37]

## Environment & Build Notes

- Use test-mode keys for development so that payments are not actually captured. [web:8]
- Ensure the device has an active internet connection for Razorpay checkout. [web:21]
- For production, update the key and backend configuration according to your deployment plan and Razorpay documentation. [web:21]

## Security Notes

- API keys and other secrets must be stored in environment-specific files (like `gradle.properties` or CI secrets) and never pushed to a public repository. [web:7][web:16]
- If a key was ever committed by mistake, rotate it from the Razorpay dashboard and clean your git history if necessary. [web:8][web:16]

## Screenshots

_Add screenshots here after taking them from the app (optional):_

- `screenshots/home_screen.png`
- `screenshots/payment_form.png`
- `screenshots/razorpay_checkout.png`

## Future Improvements

- Add validation and detailed error messages for payment failures. [web:39]
- Store successful transaction details in a backend or database. [web:33]
- Add an admin/college-side panel to view all payments. [web:33]
- Support multiple fee types such as tuition, exam, and hostel fees. [web:21]

## License

_Add your chosen license here (for example, MIT, Apache 2.0, or “for academic use only”)._  

