# Parcel Store — native Android APK

This repository builds a native Android app using source code and GitHub Actions only. It does not use Firebase, AppDeploy, Wix, a website, or an app-builder service.

## Build the APK

1. Open the **Actions** tab in this repository.
2. Select **Build Parcel Store APK**.
3. Choose **Run workflow**.
4. When the run succeeds, open the run and download the **Parcel-Store-debug-apk** artifact.
5. Extract the ZIP and install `app-debug.apk` on an Android phone. If Android asks, allow installation from that source.

The workflow also runs automatically when Android source or Gradle build files change.

## Current prototype

- Native Android interface with Customer and Delivery desk views.
- Sample catalogue and ability to add catalogue items.
- Customer can submit an order with name, phone number, and delivery address.
- Delivery desk can approve, reject, mark delivered, and mark review-received orders as Verified Delivered.
- Orders and catalogue are saved locally on the same phone.
- No payments, login, Firebase, or third-party backend.

## Important limitation

This version is an offline, single-device prototype. GitHub stores the source and builds the APK; GitHub does not act as a live database or messaging server. With the strict requirement of no backend/service at all, two different phones cannot share orders, messages, status updates, or reviews. A later cross-phone version would need a server that we write ourselves and host somewhere; it would not need Firebase or an app-builder platform.
