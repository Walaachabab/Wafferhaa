# Wafferha — Walaa's Modules

> From WhatsApp sign-up to your income league, then the points you earn and spend.

## Overview

Wafferha is a gamified-savings feature for a Saudi bank app (a Capstone 3 project). Users link their bank via Tarabut Open Banking, get AI-generated saving tasks, earn points, set savings goals, and compete on a FAIRNESS leaderboard ranked on the percentage of their own income they save (capped at 40%) — never absolute wealth. The system is Shariah-compliant with zero randomness.

## My area: Onboarding, League & the Points Economy

This subsystem is the user's on-ramp into Wafferha and the economy that keeps them playing. It owns sign-up and registration with a **WhatsApp OTP**, **bank linking via Tarabut** Open Banking, deterministic **income detection** that feeds **league placement** into one of 7 income leagues, and the competitive-eligibility (integrity) checks that keep the leaderboard fair. On the economy side it owns the **shop and items** plus a **dual points economy**: a normal yearly wallet and a per-season seasonal wallet, each with its own ledger, the rewards users own, and the idempotent yearly and seasonal point resets. Every balance change is written to a ledger, so points are always traceable.

## System class diagram

This diagram describes the **whole Wafferha system** and is shared across the team; the modules documented in this README are Walaa's slice of it.

```mermaid
classDiagram
    class User {
        Integer id
        String name
        String phoneNumber
        String email
        Integer paydayDay
        Integer monthlyIncome
        boolean competitiveOptIn
        boolean phoneVerified
        boolean bankVerified
        String integrityStatus
        League league
    }
    class Admin {
        Integer id
        String name
        String email
    }
    class League {
        Integer id
        String segmentType
        String name
        String displayName
        Set~User~ users
    }
    class Season {
        Integer id
        String seasonType
        String name
        String theme
        Integer year
        String status
        Set~Item~ items
        Set~Challenge~ challenges
    }
    class Wallet {
        Integer id
        Integer userId
        int year
        int pointsBalance
        int earnedThisYear
        int spentThisYear
        int expiredPoints
        String status
    }
    class SeasonalWallet {
        Integer id
        Integer userId
        Integer seasonId
        int seasonalPointsBalance
        int earnedDuringSeason
        int spentDuringSeason
        int expiredPoints
        String status
    }
    class PointsLedger {
        Integer id
        Integer userId
        Integer walletId
        int year
        int amount
        String reason
        Integer refId
    }
    class SeasonalPointsLedger {
        Integer id
        Integer userId
        Integer seasonId
        Integer seasonalWalletId
        int amount
        String reason
        Integer refId
    }
    class BehaviorSource {
        Integer id
        Integer userId
        String type
        boolean primary
        boolean salaryDetected
    }
    class BehaviorEvent {
        Integer id
        Integer sourceId
        Integer userId
        BigDecimal value
        String category
        String direction
    }
    class BaselineIncome {
        Integer id
        Integer userId
        int windowDays
        BigDecimal baselineIncomeValue
        BigDecimal floorValue
    }
    class Score {
        Integer id
        Integer userId
        String period
        BigDecimal rateSubscore
        BigDecimal consistencySubscore
        BigDecimal improvementSubscore
        BigDecimal compositeScore
        BigDecimal percentileInLeague
    }
    class FinancialProgress {
        Integer id
        Integer userId
        BigDecimal totalSaved
        LocalDate projectedGoalDate
        BigDecimal emergencyFundPct
    }
    class Insight {
        Integer id
        Integer userId
        String message
        String type
    }
    class DailyQuestion {
        Integer id
        Integer userId
        String question
        String options
        String correctAnswer
        String explanation
        int rewardPoints
        LocalDate questionDate
        boolean answered
        boolean answeredCorrectly
    }
    class SavingsGoal {
        Integer id
        Integer userId
        String name
        Double targetAmount
        Double bufferedTarget
        String bufferRationale
        Double perPeriodAmount
        String cadence
        LocalDate targetDate
        Double savedAmount
        String status
    }
    class PersonalizedGoal {
        Integer id
        String period
        String status
        Double suggestedTarget
        String rationale
        String modelVersion
        User user
    }
    class PendingGoalAdjustment {
        Integer id
        Integer userId
        Integer savingsGoalId
        String phoneNumber
        boolean resolved
    }
    class Challenge {
        Integer id
        String title
        String cadence
        String type
        Double targetValue
        Integer rewardPoints
        String rewardCurrencyType
        Season season
        Item rewardItem
        Set~UserChallenge~ userChallenges
    }
    class UserChallenge {
        Integer id
        Double progress
        String status
        LocalDateTime completedAt
        User user
        Challenge challenge
    }
    class Item {
        Integer id
        String name
        String type
        Integer cost
        String currencyType
        String rarity
        Boolean isSeasonExclusive
        Boolean awardOnly
        String unlockCondition
        String couponCode
        String couponDescription
        Season season
        Set~UserReward~ userRewards
    }
    class UserReward {
        Integer id
        String sourceType
        String purchaseCurrency
        Boolean equipped
        Boolean redeemed
        User user
        Item item
        Season season
    }
    class IntegrityFlag {
        Integer id
        Boolean salaryVerified
        String anomalyFlags
        Boolean competitiveEligible
        LocalDate eligibleSince
        User user
    }
    class LeaderBoard {
        Integer id
        String period
        LocalDateTime snapshotAt
        League league
        Set~LeaderBoardEntry~ entries
    }
    class LeaderBoardEntry {
        Integer id
        Integer rank
        Double score
        User user
        LeaderBoard leaderboard
    }
    class EconomicContext {
        Integer id
        Double inflationRatePct
        Double policyRatePct
        String seasonLevel
        String savingClimate
        String source
    }
    class VerificationCode {
        Integer id
        Integer userId
        String code
        LocalDateTime expiresAt
        boolean used
    }
    User --> League : league
    League --> User : users
    Season --> Item : items
    Season --> Challenge : challenges
    Challenge --> Season : season
    Challenge --> Item : rewardItem
    Challenge --> UserChallenge : userChallenges
    UserChallenge --> User : user
    UserChallenge --> Challenge : challenge
    Item --> Season : season
    Item --> UserReward : userRewards
    UserReward --> User : user
    UserReward --> Item : item
    UserReward --> Season : season
    IntegrityFlag --> User : user
    PersonalizedGoal --> User : user
    LeaderBoard --> League : league
    LeaderBoard --> LeaderBoardEntry : entries
    LeaderBoardEntry --> User : user
    LeaderBoardEntry --> LeaderBoard : leaderboard
    Wallet ..> User : userId
    SeasonalWallet ..> User : userId
    SeasonalWallet ..> Season : seasonId
    PointsLedger ..> User : userId
    PointsLedger ..> Wallet : walletId
    SeasonalPointsLedger ..> User : userId
    SeasonalPointsLedger ..> Season : seasonId
    SeasonalPointsLedger ..> SeasonalWallet : seasonalWalletId
    BehaviorSource ..> User : userId
    BehaviorEvent ..> User : userId
    BehaviorEvent ..> BehaviorSource : sourceId
    BaselineIncome ..> User : userId
    Score ..> User : userId
    FinancialProgress ..> User : userId
    Insight ..> User : userId
    DailyQuestion ..> User : userId
    SavingsGoal ..> User : userId
    PendingGoalAdjustment ..> User : userId
    PendingGoalAdjustment ..> SavingsGoal : savingsGoalId
    VerificationCode ..> User : userId
```

## AI in Wafferha

Wafferha uses **OpenAI (gpt-5.5)** through the Responses API with strict JSON-schema structured output. The AI:
- generates **personalised saving tasks** from the user's real spending,
- writes the **daily 60-second financial-literacy questions** (with the correct answer + explanation),
- produces behaviour-based **saving nudges (insights)**,
- phrases the **AI 40%-goal rationale** and the **behind-on-goal** WhatsApp nudge,
- recommends a **cashback card** from the user's real spending — it first categorises the raw bank transactions, then explains how much they would have saved.

Points are always awarded by **our** code, never by the model. Every AI feature has a **deterministic fallback**, so the app keeps working — and stays Shariah-compliant, plain-language and jargon-free — even when the model is off.

### Measured AI accuracy — 50 live runs (gpt-5.5)

We fed **50 varied spending datasets** (different incomes and spending categories) to the saving-task generator and checked every output programmatically:

| Metric | Result |
|---|---|
| Valid, in-spec task | **50 / 50 (100%)** |
| Plain language — no jargon / riba | **50 / 50 (100%)** |
| Sensible target (≤ 50% of income) | **50 / 50 (100%)** |
| Genuine AI answer (not a fallback) | **49 / 50 (98%)** |
| Consistent "save"-type task | **49 / 50 (98%)** |

Reproduce it: `mvn test -Dtest=AiAccuracyTest -Dai.accuracy=true -Dopenai.enabled=true` (see `src/test/java/com/wafferha/AiAccuracyTest.java`).

## My endpoints

All paths are under the API base `http://localhost:8080`.

### Sign-up & WhatsApp OTP — `/api/v1/auth/otp`

| Method | Path | What it does |
| --- | --- | --- |
| POST | `/api/v1/auth/otp/register` | Create a user (or reuse one with the same phone) and send a WhatsApp OTP. |
| POST | `/api/v1/auth/otp/send/{userId}` | Resend the OTP. |
| POST | `/api/v1/auth/otp/verify/{userId}` | Verify the OTP code (body `{code}`) → `phoneVerified`. |

### Users & onboarding — `/api/v1/users`

| Method | Path | What it does |
| --- | --- | --- |
| POST | `/api/v1/users` | Create a user. |
| GET | `/api/v1/users` | List users. |
| GET | `/api/v1/users/{id}` | Get one user. |
| GET | `/api/v1/users/league/{leagueId}` | Users in a league. |
| POST | `/api/v1/users/{userId}/onboard` | Set income → assign league → recompute baseline. |
| PUT | `/api/v1/users/{userId}/opt-in` | Opt in/out of competing. |

### Open Banking (Tarabut) — `/api/v1/open-banking`

| Method | Path | What it does |
| --- | --- | --- |
| POST | `/api/v1/open-banking/link/{userId}` | Tarabut OAuth + Connect consent URL. |
| POST | `/api/v1/open-banking/import/{userId}` | Import AIS transactions (deterministic sample fallback). |

### Income recompute — `/api/v1/behavior`

| Method | Path | What it does |
| --- | --- | --- |
| POST | `/api/v1/behavior/recompute/{userId}` | Recompute the user's `BaselineIncome` from transactions (deterministic). |

### Eligibility / integrity — `/api/v1/integrity-flag`

| Method | Path | What it does |
| --- | --- | --- |
| GET | `/api/v1/integrity-flag/get` | All flags. |
| GET | `/api/v1/integrity-flag/user/{userId}` | A user's flag. |
| GET | `/api/v1/integrity-flag/filter` | Filter by eligibility. |
| POST | `/api/v1/integrity-flag/{userId}/evaluate` | Evaluate competitive eligibility. |
| POST | `/api/v1/integrity-flag/add/{userId}` | Create a flag. |

### League assignment — `/api/v1/leagues`

| Method | Path | What it does |
| --- | --- | --- |
| POST | `/api/v1/leagues/assign/{userId}` | Map monthly income → one of 7 income leagues. |

### Leagues — `/api/v1/league`

| Method | Path | What it does |
| --- | --- | --- |
| GET | `/api/v1/league/get` | All leagues. |
| POST | `/api/v1/league/add/{adminId}` | Create a league (admin-gated). |

### Items — `/api/v1/item`

| Method | Path | What it does |
| --- | --- | --- |
| GET | `/api/v1/item/get` | All items. |
| GET | `/api/v1/item/season/{seasonId}` | Items in a season. |
| GET | `/api/v1/item/filter` | Filter items. |
| POST | `/api/v1/item/add/{seasonId}/{adminId}` | Add an item to a season (admin-gated). |

### Shop — `/api/v1/shop`

| Method | Path | What it does |
| --- | --- | --- |
| POST | `/api/v1/shop/{userId}/buy/{itemId}` | Spend points → create a `UserReward`. |
| GET | `/api/v1/shop/{userId}/catalog` | The buyable catalog (excludes owned + award-only). |

### Wallet (normal yearly points) — `/api/v1/wallets`

| Method | Path | What it does |
| --- | --- | --- |
| GET | `/api/v1/wallets` | All. |
| GET | `/api/v1/wallets/{id}` | One. |
| GET | `/api/v1/wallets/user/{userId}` | A user's this-year wallet. |
| GET | `/api/v1/wallets/user/{userId}/summary` | Combined normal + seasonal points. |

### Points ledger — `/api/v1/points-ledger`

| Method | Path | What it does |
| --- | --- | --- |
| GET | `/api/v1/points-ledger` | All. |
| GET | `/api/v1/points-ledger/{id}` | One. |
| GET | `/api/v1/points-ledger/user/{userId}` | A user's ledger. |
| GET | `/api/v1/points-ledger/user/{userId}/filter` | Filtered. |

### Seasonal wallet — `/api/v1/seasonal-wallets`

| Method | Path | What it does |
| --- | --- | --- |
| GET | `/api/v1/seasonal-wallets` | All. |
| GET | `/api/v1/seasonal-wallets/{id}` | One. |
| GET | `/api/v1/seasonal-wallets/user/{userId}` | A user's seasonal wallet(s). |
| GET | `/api/v1/seasonal-wallets/season/{seasonId}` | By season. |

### Seasonal points ledger — `/api/v1/seasonal-points-ledger`

| Method | Path | What it does |
| --- | --- | --- |
| GET | `/api/v1/seasonal-points-ledger` | All. |
| GET | `/api/v1/seasonal-points-ledger/{id}` | One. |
| GET | `/api/v1/seasonal-points-ledger/user/{userId}` | A user's seasonal ledger. |
| GET | `/api/v1/seasonal-points-ledger/season/{seasonId}` | By season. |

### User rewards — `/api/v1/user-reward`

| Method | Path | What it does |
| --- | --- | --- |
| GET | `/api/v1/user-reward/get` | All. |
| GET | `/api/v1/user-reward/user/{userId}` | A user's rewards. |
| GET | `/api/v1/user-reward/user/{userId}/filter` | Filtered. |
| PUT | `/api/v1/user-reward/{rewardId}/equip` | Activate a reward (coupon → WhatsApp code). |
| PUT | `/api/v1/user-reward/user/{userId}/item/{itemId}/equip` | Activate a user's reward by item. |
| GET | `/api/v1/user-reward/season/{seasonId}` | Rewards for a season. |
| POST | `/api/v1/user-reward/add/{userId}/{itemId}/{seasonId}` | Grant a reward. |

### Admin point resets — `/api/v1/admin/reset`

| Method | Path | What it does |
| --- | --- | --- |
| POST | `/api/v1/admin/reset/yearly` | Idempotent yearly normal-point expiry. |
| POST | `/api/v1/admin/reset/seasonal` | Idempotent seasonal-point expiry. |



### AI — cashback card recommendation (my AI method) — `/api/v1/cards`

After the user connects their bank, this recommends the cashback card they'd benefit from and explains why. It uses **two genuine AI steps** — first the AI **categorises** the raw bank transactions (e.g. "Carrefour Supermarket" → Groceries, "Petrol Station" → Fuel), then the AI **explains** the recommendation — both via OpenAI (gpt-5.5, strict JSON) with deterministic fallbacks. The cashback amounts are always computed by our code.

| Method | Path | What it does |
| --- | --- | --- |
| GET | `/api/v1/cards/get` | The cashback-card catalogue (each card's category + cashback rate). |
| POST | `/api/v1/cards/recommend/{userId}` | AI recommends the card that would have saved the user the most and explains why (e.g. "you spent 9,769 SAR on groceries; with the Grocery Card you would have saved 195 SAR"). |

## Tech stack

Java 17 · Spring Boot 3.5.14 · Spring Web · Spring Data JPA (Hibernate) · MySQL (only DB, no H2) · Lombok · Maven · OpenAI · Tarabut Gateway · Twilio · Mailtrap

## Run it

```bash
# Smoke test - boots the full Spring context (needs a local MySQL running)
mvn -B clean test

# Run the app (needs MySQL on localhost:3306, db `wafferha`, user `root`)
mvn spring-boot:run
```

Base URL: `http://localhost:8080`

A ready-to-run Postman collection is available at `postman/Wafferha-Demo-Journey.postman_collection.json`.

## Team

Capstone 3:

- Anas Alsubaie
- Walaa Alrashidi
- Bayan Alkayyal

The modules documented in this README belong to **Walaa Alrashidi**.
