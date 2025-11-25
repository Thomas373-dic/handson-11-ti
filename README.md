## Thomas (2481011) 
## Teknik Informatika 

Pada versi BAD, PaymentService secara langsung bergantung pada concrete classes
seperti CardValidator, FraudDetector, dan lainnya. Hal ini membuat sistem menjadi
hard to test, hard to maintain, dan tightly coupled.

Pada versi GOOD, dependensi tersebut dipisahkan menggunakan interfaces sebagai
abstraksi, lalu low-level modules mengimplementasikan interface-interface tersebut.
Dependensi disuntikkan melalui constructor
(Dependency Injection) sehingga sistem menjadi fleksibel dan mudah dikembangkan.