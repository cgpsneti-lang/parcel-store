# Parcel store

A free local parcel ordering and delivery coordination PWA.

## Connect Firebase

1. Create a free Firebase project at https://console.firebase.google.com/.
2. Add a Web app and copy its config into `firebase-config.js`.
3. Enable Anonymous and Email/Password sign-in in Authentication.
4. Create Firestore and Storage.
5. Publish `firestore.rules` and `storage.rules` from this repository in their Firebase consoles.
6. Create your delivery account under Authentication → Users. Copy its UID.
7. In Firestore create `roles/{UID}` with `role` string field set to `delivery`. Do this only for your own delivery account.
8. Enable GitHub Pages in repository Settings → Pages → Deploy from branch → main → /(root).
9. Open the Pages URL on your phone. Customer access is anonymous; delivery signs in with the Firebase email/password.

The app does not collect payments, dispatch couriers or track parcels automatically. You enter arrival estimates and update order status. Customer receipt confirmation and reviews follow the handover.

Never put service-account keys or delivery passwords in this public repository. A shared code embedded in public source would not be secret, so delivery access is role-gated instead.

## Android

This is an installable PWA. In Android Chrome, open the deployed site and choose ⋮ → Install app / Add to Home screen. APK/AAB packaging is a separate step.