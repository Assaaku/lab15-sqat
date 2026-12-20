# Лаборатори 15 — Git workflow, PR review ба CI

**Оюутан:** Батбилэг Тэмүүлэн  
**Код:** B232270042  
**Орчин:** Fedora Linux  
**Гүйцэтгэл:** Ганцаарчилсан

## Ашигласан хэрэгслүүд

```text
openjdk version "21.0.13.1" 2026-11-17
OpenJDK Runtime Environment (Red_Hat-21.0.13.1.2-1) (build 21.0.13.1+2)
OpenJDK 64-Bit Server VM (Red_Hat-21.0.13.1.2-1) (build 21.0.13.1+2, mixed mode, sharing)
Apache Maven 3.9.11 (Red Hat 3.9.11-5)
Maven home: /usr/share/maven
Java version: 21.0.8, vendor: JetBrains s.r.o., runtime: /home/asaku/android-studio/jbr
Default locale: en_US, platform encoding: UTF-8
OS name: "linux", version: "7.3.6-100.fc43.x86_64", arch: "amd64", family: "unix"
```

## 1. Main branch protection

Тусдаа public GitHub репозитор үүсгэж, main branch-д
шууд push хийх боломжийг хязгаарласан.

- Require a pull request before merging
- Required status check: build
- Branch protection: Active

Шууд push хийх оролдлого GitHub дээр GH013 алдаагаар
татгалзсан.

[Нотолгоо](results/direct-push-rejected.txt)

## 2. PR #1 — Multiply болон divide

[Pull Request #1](https://github.com/Assaaku/lab15-sqat/pull/1)

Calculator класст үржүүлэх болон бүхэл тоогоор хуваах
үйлдэл нэмсэн. Хуваарь 0 үед IllegalArgumentException
шиддэг болгож, эерэг, сөрөг болон заагийн утгуудыг шалгасан.

| Шалгалт | Тестийн тоо | Үр дүн |
|---|---:|---|
| Starter | 4 | PASS |
| Multiply, divide | 10 | PASS |
| Review-ийн дараах тест | 11 | PASS |

PR #1 нь CI шалгалтыг амжилттай давж main branch-д
нэгтгэгдсэн.

[GitHub Actions](https://github.com/Assaaku/lab15-sqat/actions/runs/50622856805)

## 3. Code review

AI-ийн тусламжтайгаар код болон тестүүдэд review хийсэн.

| Олдвор | Чиглэл | Шийдвэр |
|---|---|---|
| Exception-ийн мессеж шалгаагүй | Tests | Assertion нэмсэн |
| Хүртвэр 0 байх тест дутуу | Correctness / Tests | Нэмэлт тест бичсэн |
| Integer overflow | Correctness | Одоогийн шаардлагын хүрээнд өөрчлөөгүй |

AI-ийн саналын дагуу тестүүдийг сайжруулсан боловч
GitHub дээрх inline review болон нэг цагийн завсарлагын
шаардлага бүрэн хангагдаагүй.

[AI review](review-ai.md)

## 4. PR #2 — CI чанарын хаалгууд

[Pull Request #2](https://github.com/Assaaku/lab15-sqat/pull/2)

percentOf методыг нэмэхдээ хэв маяг болон хамралтын
алдааг зориудаар үүсгэж, дараалсан commit-уудаар зассан.

| Commit | Checkstyle | JUnit | JaCoCo | CI |
|---|---|---|---|---|
| 44ffd47 | 6 зөрчил | Ажиллаагүй | Ажиллаагүй | FAIL |
| b718d05 | PASS | 11/11 | 70% / 80% | FAIL |
| c2ef4be | PASS | 14/14 | PASS | PASS |

### Checkstyle

Методын нэршил, if блокийн хаалт болон операторын
зайтай холбоотой зургаан зөрчил илэрсэн.

```text
You have 6 Checkstyle violations.
BUILD FAILURE
```

[Локал үр дүн](results/pr2-1-checkstyle.txt) |
[GitHub Actions](https://github.com/Assaaku/lab15-sqat/actions/runs/50622995835)

### JaCoCo

Хэв маягийг зассан боловч шинэ метод тестгүй байсан
тул хамралтын босгыг хангаагүй.

```text
lines covered ratio is 0.70, but expected minimum is 0.80
BUILD FAILURE
```

[Локал үр дүн](results/pr2-2-coverage.txt) |
[GitHub Actions](https://github.com/Assaaku/lab15-sqat/actions/runs/50623019437)

### Эцсийн үр дүн

percentOf методын энгийн тооцоолол, хүртвэр 0 болон
хуваарь 0 байх нөхцөлүүдэд тест нэмсэн.

```text
You have 0 Checkstyle violations.
Tests run: 14, Failures: 0, Errors: 0, Skipped: 0
All coverage checks have been met.
BUILD SUCCESS
```

[Локал үр дүн](results/pr2-3-green.txt) |
[GitHub Actions](https://github.com/Assaaku/lab15-sqat/actions/runs/50623123464)

PR #2 амжилттай main branch-д нэгтгэгдсэн.

## 5. Maven lifecycle

Checkstyle нь validate шатанд ажилладаг учраас хэв
маягийн алдаа илэрвэл дараагийн тестүүд ажиллахгүй.
Хэв маягийг зассаны дараа Surefire тестүүдийг ажиллуулж,
verify шатанд JaCoCo хамралтыг шалгасан.

Энэ дараалал нь алдааг аль болох эрт илрүүлж,
шаардлага хангаагүй кодыг main branch-д орохоос сэргийлдэг.

## Дүгнэлт

Энэ лабораториор feature branch, pull request болон CI
шалгалтаар дамжуулан main branch-д өөрчлөлт нэгтгэх
процессыг туршсан.
Branch protection нь үндсэн branch-д шууд өөрчлөлт
оруулахыг хориглож байгааг шалгасан.
Checkstyle нь хэв маягийн алдааг тест ажиллахаас өмнө илрүүлсэн.
JaCoCo нь бүх тест амжилттай байсан ч хамралт хангалтгүй
байж болохыг харуулсан.
AI review нь нэмэлт тест тодорхойлоход хэрэгтэй байсан.
Локал build болон GitHub Actions-ийн үр дүн ижил гарсан нь
чанарын шалгалтыг автоматаар гүйцэтгэхийн давуу талыг харуулсан.
Цаашид жижиг PR болон CI/CD процессыг курсын төсөл,
ажлын орчинд ашиглах боломжтой гэж үзсэн.
