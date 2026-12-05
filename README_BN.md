# AdEarn BD — মোবাইল থেকে APK Build

এই ZIP-এ Android Studio project structure এবং GitHub Actions workflow দেওয়া আছে।
ফোনে Android Studio ইনস্টল করার দরকার নেই; GitHub-এর cloud runner APK build করবে।

## ফোন দিয়ে APK বানানোর ধাপ

1. ZIP ফাইলটি ফোনে ডাউনলোড করে Files অ্যাপ দিয়ে Extract করুন।
2. GitHub-এ একটি অ্যাকাউন্ট খুলুন/লগইন করুন: https://github.com
3. `New repository` চাপুন, নাম দিন `AdEarnBD`, Public বা Private বেছে Create করুন।
4. Extract করা ফোল্ডারের ভেতরের সব ফাইল ও ফোল্ডার repository-র root-এ upload করুন।
   বিশেষ করে `.github/workflows/android-apk.yml` ফাইলটিও upload হয়েছে কি না নিশ্চিত করুন।
5. Repository-র `Actions` tab খুলুন।
6. `Build AdEarn BD APK` workflow নির্বাচন করে `Run workflow` চাপুন।
7. Build সফল হলে workflow run খুলে `Artifacts` থেকে `AdEarnBD-debug-apk` ডাউনলোড করুন।
8. ZIP artifact extract করে `app-debug.apk` ফোনে ইনস্টল করুন। Android চাইলে এই উৎস থেকে app install করার অনুমতি দিন।

GitHub Actions-এর Gradle build এবং artifact upload পদ্ধতির অফিসিয়াল নির্দেশনা:
https://docs.gradle.org/current/userguide/github-actions.html
https://docs.github.com/en/actions/tutorials/build-and-test-code/java-with-gradle

## গুরুত্বপূর্ণ সীমাবদ্ধতা

- এটি ডেমো UI ও Google-এর test rewarded ad ID ব্যবহার করে।
- ডেমোতে পয়েন্ট ফোনের অস্থায়ী UI state-এ বাড়ে; অ্যাপ বন্ধ করলে হারাবে।
- এটি বাস্তব wallet, cash-out বা production reward ledger নয়।
- AdMob rewarded ad দেখে cash, bKash/Nagad balance, gift card বা cash-convertible reward দেওয়া যাবে না। Ad Points কেবল non-cash, non-transferable in-app points হিসেবে রাখুন।
- Sponsor Cash আলাদা থাকবে; প্রকৃত sponsor funding, backend verification, admin approval এবং বৈধ payment arrangement ছাড়া নগদ ব্যালেন্স বা payout চালু করবেন না।
- Production-এর আগে Firebase Authentication, secure backend, AdMob server-side verification (SSV), Firestore security rules, fraud prevention, privacy policy ও payment compliance দরকার।
- APK-তে কোনো secret key, payment credential বা admin secret রাখবেন না।

AdMob policy:
https://support.google.com/admob/answer/7313578
