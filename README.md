# FieldVision

Android için gerçek zamanlı nesne ve araç sınıflandırma uygulaması. Kamera görüntüsünde araç ve kişileri tespit eder, etiket ve güven skoruyla kutu çizer. İnternet gerektirmez, model cihaz üzerinde çalışır.

## Özellikler
- CameraX ile canlı kamera akışı
- TensorFlow Lite (EfficientDet-Lite0, COCO etiketleri) ile cihaz içi nesne tespiti
- Tespit kutuları ve güven skoru
- "Sadece araç ve kişi" filtresi (car, motorcycle, bus, truck, bicycle, person)
- Düşük ışık iyileştirme: kontrast germe + gama düzeltmesi (açma/kapama düğmesi)
- FPS ve çıkarım süresi göstergesi

## Kullanılan teknolojiler
Kotlin, Android Studio, CameraX 1.3.4, TensorFlow Lite Task Vision 0.4.4

## Nasıl çalışır
Kamera karesi → (isteğe bağlı) düşük ışık iyileştirme → TFLite model → etiket + skor → ekranda kutu çizimi

Düşük ışık iyileştirme yalnızca modele giden görüntüye uygulanır, ekrandaki önizleme değişmez.

## Test cihazı
OPPO A16 (4 GB RAM, Android 11)

## Ölçüm sonuçları
Ölçümler eklenecek.

| Ortam | İyileştirme | FPS | Tespit notları |
|-------|-------------|-----|----------------|
| Gün ışığı | Kapalı | - | - |
| Gün ışığı | Açık | - | - |
| Loş | Kapalı | - | - |
| Loş | Açık | - | - |

## Kurulum
Projeyi Android Studio ile aç, Gradle senkronizasyonunu bekle, telefonu bağlayıp çalıştır.