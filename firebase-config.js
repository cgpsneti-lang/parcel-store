// Copy your Firebase Web App config from Firebase Console into this file.
// Do not put Firebase service-account keys or private server credentials here.
export const firebaseConfig = {
  apiKey: "PASTE_FIREBASE_WEB_API_KEY",
  authDomain: "YOUR_PROJECT.firebaseapp.com",
  projectId: "YOUR_PROJECT_ID",
  storageBucket: "YOUR_PROJECT.firebasestorage.app",
  messagingSenderId: "YOUR_SENDER_ID",
  appId: "YOUR_APP_ID"
};
export const isFirebaseConfigured = !Object.values(firebaseConfig).some(v => String(v).startsWith("PASTE_") || String(v).startsWith("YOUR_"));