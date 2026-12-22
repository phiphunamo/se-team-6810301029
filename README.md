[README.md](https://github.com/user-attachments/files/36728558/README.md)
# ร้านค้าออนไลน์สำหรับร้านเล็ก (se-team-6810301029)

[![ci](https://github.com/phiphunamo/se-team-6810301029/actions/workflows/ci.yml/badge.svg)](https://github.com/phiphunamo/se-team-6810301029/actions/workflows/ci.yml)

โครงงานวิชา 310-2205 วิศวกรรมซอฟต์แวร์ ภาคการศึกษา 2/2569

## Vision

| คำสำคัญ | ของเรา |
|---|---|
| For | เจ้าของร้านเล็กที่ขายผ่านแชต |
| Who | เจอปัญหาออเดอร์หาย นับสต็อกผิด และต้องเช็กสลิปโอนเงินเองทีละใบ |
| The, Is | ร้านค้าออนไลน์สำหรับร้านเดียว |
| That | รวมออเดอร์ที่จ่ายเงินแล้วไว้ในรายการเดียว ของที่ต้องส่งจึงไม่ตกหล่น |
| Unlike | การขายผ่านแชต |
| Our product | ให้ลูกค้าเห็นราคาและจำนวนที่เหลือ จ่ายด้วย PromptPay QR และเช็กได้ว่าของถึงไหนแล้ว |

สถานะ: ร่าง รอ customer proxy ยืนยัน

## Backlog

[Board ของทีม](https://github.com/users/phiphunamo/projects/2) · [Issues](https://github.com/phiphunamo/se-team-6810301029/issues)

| ลำดับ | Story | ผู้ใช้ | Points |
|---|---|---|---|
| 1 | S1 Browse products | ลูกค้า | 2 |
| 2 | S2 Add to cart | ลูกค้า | 2 |
| 3 | S3 Pay with PromptPay QR | ลูกค้า | 3 |
| 4 | S5 See orders and mark shipped | เจ้าของร้าน | 2 |
| 5 | S4 Add and edit products | เจ้าของร้าน | 3 |
| 6 | S6 Check my order | ลูกค้า | 2 |

รวม 14 points ยังไม่มี velocity เพราะเริ่มวัดเมื่อถึง Iteration 1

## ตารางความเสี่ยง

| ความเสี่ยง | โอกาส | ผลกระทบ | ป้องกัน (mitigation) | เฝ้าดู (monitoring) | แผนสำรอง (contingency) |
|---|---|---|---|---|---|
| ลูกค้าสองคนจ่ายเงินซื้อชิ้นสุดท้ายพร้อมกัน | สูง | กลาง | ตกลงกับ customer proxy ว่าตัดหรือจองสต็อกตอนไหน | มีออเดอร์ที่จ่ายแล้วแต่ของหมด | เจ้าของร้านติดต่อลูกค้าเพื่อคืนเงินหรือรอของ |
| บริการ PromptPay ช้าหรือล่ม | กลาง | สูง | ออเดอร์คงสถานะ Unpaid จนกว่าจะได้รับการยืนยัน | จำนวนออเดอร์ที่ค้าง Unpaid | ให้ลูกค้าลองจ่ายใหม่ |
| ชื่อ เบอร์โทร หรือที่อยู่ลูกค้ารั่ว | ต่ำ | สูง | เก็บเฉพาะข้อมูลที่ใช้ส่งของ และไม่ใส่ข้อมูลจริงใน repo หรือ prompt | ตรวจทุก pull request ว่าไม่มีข้อมูลจริง | ลบข้อมูล แจ้งผู้สอนและผู้ที่ได้รับผลกระทบ |
| สมาชิกหายกลางภาค | กลาง | กลาง | ให้คนอื่นใน repo review pull request และสลับคู่ทุก iteration | story ค้างที่ Started นานผิดปกติ | ลดขอบเขตและแจ้งผู้สอน |

## วิธี build

ต้องใช้ JDK 25 (ตรวจด้วย `java -version`)

```bash
./mvnw -B verify      # macOS / Linux
mvnw.cmd -B verify    # Windows
```

## เอกสาร

- [Intent](docs/intent/product.md)
- [ร่าง backlog](docs/ai/backlog-draft.md) และ [ผลตรวจของทีม](docs/ai/backlog-review.md)
- Storyboard: [Add to cart](https://github.com/thanapol-sc/rottenpotatoes-pair-6810301026A-6810301010B/blob/main/docs/lofi/story-2-add-to-cart.jpg), [Pay with PromptPay QR](https://github.com/thanapol-sc/rottenpotatoes-pair-6810301026A-6810301010B/blob/main/docs/lofi/story-3-pay-promptpay.jpg) และ [See orders and mark shipped](docs/story-5-mark-shipped.jpg)

## AI used for

- Backlog: Claude Opus 5.5 ร่าง ทีมตรวจทีละ story ดู [docs/ai/backlog-review.md](docs/ai/backlog-review.md)
- README นี้: Claude จัดโครงและร่างตารางความเสี่ยง และร่าง Vision จาก docs/intent/product.md phiphunamo ให้ระดับโอกาส ส่วนระดับผลกระทบ Claude เสนอและ phiphunamo ตรวจ
- Feature 3 เรื่อง (ตะกร้า จ่ายเงิน ส่งของ): Claude เขียน feature โค้ด และ step definitions ทีมตรวจใน pull request #7 ดู [docs/ai/features.md](docs/ai/features.md)

## สรุปงาน Iteration 0

เขียน intent ก่อน แล้วใช้ AI ร่าง backlog ทีมตรวจจนเหลือ 6 story รวม 14 points
story ที่มี storyboard และ feature แล้วคือ S2, S3 และ S5 รันผ่านใน GitHub Actions
ยังไม่ได้ทำ: คำยืนยันจาก customer proxy, หน้าเว็บ, ฐานข้อมูล และการต่อ PromptPay จริง

## อ้างอิง

1. Cucumber, "Gherkin Reference", https://cucumber.io/docs/gherkin/reference/ (รูปแบบไฟล์ feature)
2. GitHub Docs, "Planning and tracking with Projects", https://docs.github.com/en/issues/planning-and-tracking-with-projects (บอร์ด)
