# Parcel Store

A simple, free delivery app that works across phones.

## What it does

- Customers browse items, add them to a cart and place free orders.
- The delivery person sees incoming orders and customer contact/address details.
- The delivery person updates the status and arrival estimate.
- Customers confirm handover and leave a rating.
- No payment gateway or customer account form is needed.

## One-time owner setup

The app needs one shared online database so different phones see the same catalogue and orders. Firebase's free tier can provide this. This is a one-time owner setup, not something customers need to do.

1. Open [Firebase Console](https://console.firebase.google.com/) and create a project.
2. In Project settings → Your apps, add a Web app. Copy its Firebase config into `firebase-config.js` in this repository and commit the file.
3. In Authentication → Sign-in method, enable **Anonymous** and **Email/Password**.
4. Create a **Cloud Firestore** database.
5. In Firestore → Rules, publish the contents of `firestore.rules`.
6. In Storage, get started and publish the contents of `storage.rules`.
7. In Authentication → Users, add the delivery person's email and password. Copy that user's UID.
8. In Firestore, create a collection named `roles`. Add a document whose ID is that UID, with a string field `role` set to `delivery`.
9. In this GitHub repository, open Settings → Pages. Select **Deploy from a branch**, branch **main**, folder **/(root)**, then Save.

After GitHub Pages finishes publishing, open:

https://cgpsneti-lang.github.io/parcel-store/

Customers can open the same link on any phone. The delivery person uses **Delivery mode** and their delivery login.

## Android install

Open the published link in Chrome on Android → ⋮ → **Install app** (or **Add to Home screen**).

## Important

- The app does not collect money. Any item price is informational; orders are not paid in-app.
- Delivery status and arrival estimates are updated manually by the delivery person.
- In-app live updates work while the app is connected. Browser notifications require permission and the app to be open; this version does not send background push notifications after the app is closed.
- Do not put Firebase service-account credentials or delivery passwords in this public repository.
- The Firebase web config is designed to be public; security is enforced by the Firestore and Storage rules.
- This is a PWA now. An APK can be packaged after the website is published and tested.
