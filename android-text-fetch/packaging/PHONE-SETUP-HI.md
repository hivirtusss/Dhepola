# Phone setup — app background mein zyada der chale

## Ye zip kya hai?

- `app-debug.apk` — tumhara app (andar **Foreground Service** already hai)
- Ye guide — OEM settings (Xiaomi, Samsung, etc.)

**Alag “keepalive.zip / Magisk” ki zaroorat nahi** — chhupi service wale zip illegal/malware style hote hain.

## Install

1. APK install karo (`app-debug.apk`)
2. App kholo → **“Haan, chalu rakho”** dabao
3. Notification allow karo
4. Battery **Unrestricted** / **No restrictions** set karo

## Brand-wise (zaroori)

| Brand | Kahan |
|--------|--------|
| Xiaomi / Redmi / POCO | Settings → Apps → tumhara app → **Autostart ON**, Battery → **No restrictions** |
| Samsung | Settings → Battery → Background usage limits → app ko **Never sleeping** |
| Vivo / Oppo | App info → **Allow auto-start**, Battery → allow background |
| Realme | App management → auto-launch ON |

## 24x7 realistically?

- **Haan, zyada stable** — notification ke sath background process zinda rehta hai
- **100% guarantee nahi** — OEM kabhi-kabhi phir bhi kill karta hai; upar wali settings must hain
- User notification hata sakta hai sirf service band karke — ye sahi UX hai

## Apna package name change

`app/build.gradle.kts` → `applicationId = "com.tumhara.package"`