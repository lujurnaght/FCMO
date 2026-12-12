package com.lujurnaght.fractionalcmo

/** Track: Product marketing & go-to-market. From the product to revenue: launches, PLG, activation, lifecycle, expansion, enablement. */
val GTM = Track("gtm", "Product marketing & GTM", "The PMM job, launches, product-led growth, activation, lifecycle, expansion and sales enablement.", listOf(

    Lesson("gtm1", "Product marketing: the job behind the job", 6, """
In most companies a fractional CMO is hired into, there's no product marketer. Someone has to do the work anyway — and it's usually you, at least until you hire for it.

Product marketing (PMM) connects three things: what the product does, what the market needs, and how sales and marketing talk about it. Its core outputs:

1. Positioning and messaging — the Positioning track's work, owned and kept current as the product and market move.
2. Customer and market insight — win/loss, switch interviews, competitive intelligence, and the customer's exact words, fed to product, sales and marketing.
3. Launches — taking new products, features and pricing to market so they produce revenue, not just release notes.
4. Sales enablement — the pitch, the deck, battlecards, objection handling and the proof sales needs.
5. Pricing and packaging input — with product and finance, based on willingness to pay and segment needs.
6. Adoption and expansion — making sure customers find and use what they've paid for (and what they could pay for).

The test of good PMM is downstream: does sales tell the same story? Do win rates improve against named competitors? Do launches create pipeline and adoption? Do customers use the features that justify the price?

How a fractional handles it:
- Do the foundations yourself in the first 90 days: positioning, messaging hierarchy, the pitch narrative, the first battlecards.
- Install the rhythm: a monthly win/loss review, a launch process, a competitive update.
- Then hire or develop a product marketer once there's enough recurring work — typically when the company launches regularly, has a sales team of five or more, or competes in a crowded category. Your hiring scorecard comes straight from the six outputs above.

PMM is where many marketing teams lose credibility with product and sales: "they make slides". It earns credibility the opposite way — by bringing customer evidence to product decisions and by making sales win more often.
""".trim(),
        listOf(
            "Own positioning, the pitch and battlecards yourself in the first 90 days.",
            "Install a monthly win/loss review and a launch process.",
            "Judge PMM by sales consistency, win rates, launch pipeline and adoption.",
        ),
        listOf(
            QA("A Series B client has no product marketer. Product ships monthly, sales has eight reps, and messaging differs by rep. Which product-marketing outputs do you take on first?", "Positioning and the pitch narrative, then sales enablement — that's where inconsistent messaging is costing deals now. Launch discipline comes next given monthly releases; pricing input and adoption work can wait for a hire."),
            QA("Four salespeople pitch the product four different ways. Whose job is that?", "Product marketing's: one positioning and pitch narrative, enabled and reinforced. In most fractional clients, that's you."),
            QA("A founder asks if it's time to hire a product marketer. You see quarterly launches, four reps and a quiet category. What do you say?", "Not yet — the work doesn't recur enough. Hire when launches are frequent, the sales team reaches about five or more, or the category gets crowded; until then, you cover it with a part-time contractor for enablement."),
            QA("How does PMM earn credibility with product and sales?", "By bringing customer evidence to product decisions and by measurably helping sales win."),
        ),
        example = """
ShiftWell has no product marketer. In the diagnostic, four sales calls produce four pitches: "AI scheduling", "insurance-aware booking", "cheaper than BigScheduler", and "better reminders".

First 60 days, done by you: positioning and messaging hierarchy (double bookings for multi-practitioner clinics), one pitch narrative and deck, two battlecards, a win/loss interview programme (five calls a month, run by you, then by Sara).

Day 90: all three reps pitch the same story (checked on recorded calls); win rate against BigScheduler 18% → 27% over the next two quarters. You write the scorecard for a product marketer to hire in month 9, when the multi-location product launches.
""".trim(),
        exercise = Exercise(
            "For a company in your niche without a product marketer, list which of the six PMM outputs you'd do yourself in the first 90 days, which rhythms you'd install, and the trigger for hiring a product marketer — with the three outcomes on their scorecard.",
            listOf("Prioritises foundations correctly", "Practical rhythms", "Sensible hiring trigger", "Measurable scorecard outcomes"),
        ),
        sources = listOf("April Dunford — Obviously Awesome and Sales Pitch", "Martina Lauchengco — Loved (product marketing)"),
        withAi = """
Give the competitive-monitoring and win/loss synthesis to agents: weekly digests of competitors' pricing pages, release notes, job posts and reviews, and monthly themes from call recordings. That frees product marketing for the decisions those inputs feed — what to tell product, what to change in the pitch — and for sitting with customers. Treat any claim an agent reports about a competitor as unverified until you've seen the source.
""".trim(),
        breaks = """
In a founder-led company before about $1–2M in revenue, the founder is the product marketer — they know the customers best and sell every deal. Formalising PMM too early produces documents nobody uses. Capture what the founder says on calls instead.

In a company where product changes slowly and there's one simple offer, PMM can be a few days a quarter rather than a role. Don't hire for a function because big companies have it.

And a product marketer is not a fix for a product without fit. If win/loss says the product doesn't do what the ICP needs, the PMM's job is to say so loudly to product — not to write better messaging around the gap.
""".trim(),
    ),

    Lesson("gtm2", "Launches that move numbers", 7, """
Most launches are announcements: a blog post, an email, a few social posts, and nothing changes in the numbers. A launch is a commercial event with a goal — pipeline, adoption, expansion, or a shift in how the market sees the company.

Tier every launch. Not everything deserves the same effort:
- Tier 1: changes the company's story or opens a new segment or revenue line (a new product, a new market, major pricing change). Full campaign, sales enablement, PR, customer events. A few a year at most.
- Tier 2: meaningful for a segment or a use case (a significant feature, a key integration). Targeted campaign to the relevant segment, sales briefing, customer communication.
- Tier 3: improvements and fixes. Release notes, in-app message, changelog.

Tiering protects the team's attention and the market's. If everything is a big launch, nothing is.

Start from the goal and the audience: what number should move (pipeline from a segment, upgrades among existing customers, win rate against a competitor), who it's for, and what they should do. Then the story — why this matters now, in the customer's words, tied to the positioning. A launch that contradicts the positioning confuses everyone.

Launch inside first. The most common launch failure is sales and support hearing about it at the same time as customers. Before any external announcement: sales enablement (the story, the demo, objections, pricing), support briefing, and customer success with a list of accounts to call.

Then the external sequence, roughly:
- T-6 to T-4 weeks: goal, tier, message, assets plan; beta customers lined up for proof.
- T-2 weeks: sales and support enabled; pages, demo, emails, ads ready; a few customer quotes or results.
- Launch day: announcement across owned channels, customers first, then market; PR or partner amplification for Tier 1.
- T+2 to T+8 weeks: the part everyone skips — sustained campaign, sales plays to target accounts, in-app prompts, follow-up content, and weekly tracking against the goal.

Measure against the goal you set: pipeline created, adoption or upgrade rate, win rate change, and the quality of the conversation (are prospects mentioning it?). Hold a short retro at T+8 weeks: what moved, what didn't, what we'd change next time.
""".trim(),
        listOf(
            "Tier every launch 1, 2 or 3 before planning it.",
            "Enable sales, support and success before any external announcement.",
            "Plan the eight weeks after launch day, and measure against a set goal.",
        ),
        listOf(
            QA("Product wants a big launch for a minor feature. What do you do?", "Tier it honestly (probably Tier 3 or 2) — big launches for small things waste attention and teach the market to ignore you."),
            QA("Product wants a press release, a webinar and a homepage takeover for a new reporting filter. What tier is it, and what do you do instead?", "Tier 3 — an improvement. Release notes, an in-app message to users who'd care, and a line in the next newsletter. Big launches for small things teach the market to ignore you."),
            QA("The most common launch failure?", "Sales and support learning about it at the same time as customers — launch inside first."),
            QA("Launch day went well; pipeline didn't move. What was probably missing?", "The sustained eight weeks after: sales plays, campaigns, in-app prompts and tracking against the goal."),
            QA("Eight weeks after launch, the goal was 15 upgrades and you have 9. What does the retro produce?", "Where the shortfall came from (awareness, trial, conversion, sales follow-up), what to change in the remaining motion, and one change to the launch process — written, with owners. Not a slide celebrating the launch day."),
        ),
        example = """
ShiftWell launches multi-location scheduling. Tier 1: it opens a new segment (physio groups with 3+ sites) and supports the Group plan at $65 per practitioner.

Goals at T+60 days: $250k of new pipeline from multi-site groups; 15 existing multi-site customers upgraded to Group.
T-5 weeks: three beta customers live; one has numbers (room utilisation up 14%).
T-2 weeks: sales enablement session, demo script, objection sheet ("we already use two systems"), upgrade offer for existing customers; support FAQ.
Launch: customer email and in-app first; then a benchmark report on multi-site room utilisation, LinkedIn campaign to operations leads at 120 target groups, partner announcement with the practice-management vendor.
T+8 weeks: pipeline $310k (goal $250k); upgrades 9 (goal 15). Retro: customer upgrades lagged because CSMs had no talk track and no list. Fix: account list and upgrade play for CS, second push in month three.
""".trim(),
        exercise = Exercise(
            "Plan a Tier 1 launch for a company in your niche: the goal (with numbers), the audience, the story in one sentence, the internal enablement, the external sequence from T-6 weeks to T+8 weeks, and how you'll judge it.",
            listOf("Clear, numeric goal", "Story fits the positioning", "Internal launch before external", "Sustained post-launch plan and measurement"),
        ),
        template = "launch",
        sources = listOf("Martina Lauchengco — Loved", "April Dunford — Sales Pitch", "Product Marketing Alliance — launch tiering practice"),
        withAi = """
Agents can draft the whole launch kit — pages, emails, FAQs, enablement — in a day. The new risk is claims: agent-written copy states capabilities, compatibility and results with confidence. Add a claims check (product and, where relevant, legal) before anything ships, and keep a list of approved proof points the agents must use.
""".trim(),
        breaks = """
For a very early company, every launch is effectively Tier 1 because each one is a chance to be noticed — but the budget is tiny. Concentrate on the people most likely to care (existing users, a niche community, partners) rather than mimicking big-company launch theatre.

Some launches should be quiet. A pricing change for new customers, a product that isn't ready to carry the story, or a feature that mainly fixes a weakness competitors attack — these often work better as sales plays and direct customer communication than as public announcements.

And launches don't fix the absence of a steady demand engine. A company that lives from launch spike to launch spike usually has no compounding channel underneath. The launch should feed the engine, not replace it.
""".trim(),
    ),

    Lesson("gtm3", "Product-led growth: when it fits and how", 8, """
Product-led growth (PLG) means the product itself is the main way people discover value, adopt and often buy — through a free trial, a free plan, or a reverse trial — with sales joining later, if at all. It can lower acquisition costs dramatically. It can also waste a year if the product or market doesn't fit.

When PLG fits:
- The product delivers value quickly without a long implementation.
- One person can start using it alone, then bring in others.
- Many potential buyers exist (thousands, not hundreds).
- Price points allow self-serve purchase at least for an entry tier.

When it doesn't: heavy implementation, a buyer who isn't the user, a small number of very large accounts, or a product that only shows value after weeks of data and configuration.

The three main entry models:
- Free trial: full access for a limited time (14 days is the most common length). Opt-in (no card) brings more signups; opt-out (card required) converts a much higher share of them.
- Freemium: a free plan forever, with limits; more signups, lower conversion, and a long tail of free users.
- Reverse trial: start with full premium access for a period, then drop to the free plan unless they pay — combining the urgency of a trial with the reach of freemium.

Kyle Poyar's 2026 conversion report with ChartMogul (about 200 B2B software products) found free trials far more common than freemium, a median free-to-paid conversion around 8%, and that freemium's lower conversion is largely offset by its higher signup rate per visitor. So "trial or freemium?" matters less than activation and the path to value.

The PLG funnel to manage: visitors → signups → activated users (reached the "aha" moment) → habitual users → paying accounts → expanding accounts. Each step has an owner and a number.

Product-led sales: most successful PLG companies above a certain size add sales. The handoff signal is the product-qualified lead (PQL) — an account whose usage shows both value and buying potential (for example, several active users from one company, usage hitting plan limits, a fit company size). Sales reaches out with context from usage, not cold.

Where marketing fits: acquiring the right signups (ICP-fit traffic, not volume), activation and onboarding messaging, lifecycle communication, upgrade prompts and pricing pages, and the PQL definition with sales and product.

The economics: self-serve CAC must fit self-serve revenue. A cheap tier sold with an expensive sales motion destroys value; a self-serve motion can make small customers profitable that sales never could.
""".trim(),
        listOf(
            "Check fit first: time to value, single-user start, market size, price point.",
            "Choose trial, freemium or reverse trial for the path to value, not by fashion.",
            "Define PQLs with sales and product before adding sales to a self-serve motion.",
        ),
        listOf(
            QA("A $200k-a-year enterprise platform with a 3-month implementation wants to 'go PLG'. Your view?", "Poor fit for pure PLG — long time to value, few accounts, buyer ≠ user. Consider a product tour or sandbox to support sales instead."),
            QA("Trial-to-paid is 6% and most trial users never invite colleagues. Which model would you test next, and why?", "A reverse trial: full features for 14 days, then a free plan unless they pay. Users see the team features that drive value, and those who don't convert stay as free users you can still activate."),
            QA("Sales wants every free signup routed to them. What do you propose?", "Route only product-qualified leads: accounts whose usage shows value and buying potential — several active users, plan limits hit, a fit company size. Everyone else stays self-serve with in-product nudges."),
            QA("Freemium converts a lower share of signups than a trial. Is it worse?", "Not necessarily — it usually brings more signups per visitor, which largely offsets the lower conversion. Compare paying customers per visitor."),
            QA("Why can a cheap tier destroy value?", "If it's sold through an expensive sales motion, CAC exceeds what the tier earns. Cheap tiers need self-serve acquisition."),
        ),
        example = """
ShiftWell's small clinics (under 5 practitioners) are its anti-ICP for sales: average 3 practitioners × $29 = $87 a month, 80% margin → about $70 a month contribution; churn 5.1% a month. With sales-assisted CAC of $7,500, each one destroys value.

Self-serve instead: a 14-day opt-in trial of the Essentials plan, no demo. For 12-month payback, the simple ceiling is $70 × 12 = $840 — but at 5.1% monthly churn the expected contribution in the first 12 months is only about $640, and lifetime value about $1,370. Target self-serve CAC of $450 or less (LTV:CAC about 3:1). At an 8% trial-to-paid rate, that means under about $36 per trial signup.
PQL rule: any trial account that adds 5+ practitioners or 2+ shared rooms goes to sales within an hour — that's an ICP clinic that found the product itself.

After two quarters: 60 small clinics a month self-serve at $34 per trial ($425 CAC); 7 PQLs a month routed to sales, closing at 38%. Sales stops spending time on small clinics entirely.
""".trim(),
        exercise = Exercise(
            "For a company in your niche, judge PLG fit on the four criteria, choose the entry model (trial, freemium, reverse trial or none) with reasons, write the PQL definition, and show the maximum self-serve CAC the economics allow.",
            listOf("Honest fit assessment", "Model choice tied to path to value", "Specific, usable PQL definition", "Correct self-serve economics"),
        ),
        sources = listOf("Wes Bush — Product-Led Growth", "Kyle Poyar / ChartMogul — The Conversion Report (2026)", "ProductLed — product-led growth benchmarks"),
        withAi = """
In-product AI assistants can guide self-serve users through setup and answer questions in the moment, which can lift activation. Test one like any onboarding change: against the activation metric, with a holdout, and watch for users who chat a lot but never reach the aha moment. Make docs and pricing pages clear enough that an assistant can explain them correctly.
""".trim(),
        checked = "2026-12-12",
        breaks = """
PLG isn't a marketing strategy you can bolt on. If the product needs a consultant to set up, or shows value only after weeks of data, a free trial mostly produces signups who never activate — and a false conclusion that "people don't want it".

Opt-out trials (card required) convert at much higher rates, but they cut signups and can produce unhappy accidental charges and refund requests. Choose them when the product's value is clear fast and the audience is ready to buy, not to flatter a conversion metric.

A small market breaks the volume logic. If there are 500 possible accounts, the funnel never fills enough for self-serve to carry the business; use the product to support sales (sandbox, interactive demo, pilot) instead.

And PLG doesn't mean no sales. Above a certain account size, buyers want a human for security, procurement and rollout. The mistake is either never adding sales or adding it so aggressively that self-serve users feel hunted.
""".trim(),
    ),

    Lesson("gtm4", "Activation and onboarding", 7, """
Activation is the moment a new customer or user first gets real value from the product. It's the most underrated growth lever in most software companies — and in many service and DTC businesses too. Acquisition fills the bucket; activation decides how much stays.

Define activation from data, not opinion:
1. Pick a retention outcome (paid after trial, still active at day 60, renewed).
2. Look at what retained users did early that churned users didn't: specific actions, how many, how soon.
3. Choose a definition that's simple, early and strongly linked to the outcome: "connected the calendar and booked 20 appointments within 7 days".
4. Check it: users who hit it should retain or convert at several times the rate of those who don't.

Then work the path to it. Three moments matter:
- Setup: the work before value is possible (importing data, inviting colleagues, connecting tools). Remove every step you can; do the rest for them (templates, imports, done-for-you setup).
- Aha: the first time they see the promised outcome. Make it happen as early as possible, ideally in the first session.
- Habit: repeated use until the product is part of the routine.

Onboarding is how you guide people along that path: in-product checklists and prompts, emails and messages triggered by behaviour (not by calendar), human help for high-value accounts, and sales and success teams who know each account's activation status.

Marketing's part:
- Promise what the product delivers first. Acquisition messages that set the wrong expectation produce signups who never activate.
- Write the onboarding communication: behaviour-triggered emails, in-app copy, help content, using the customer's words.
- Report activation as a core funnel metric, by channel and segment. A channel with cheap signups and low activation is expensive.

For sales-led B2B, activation still exists: it's the first value moment after signing — the first live use, the first result shown to the buyer's boss. Customers who reach it quickly renew; customers stuck in implementation churn. Onboarding programmes, time-to-first-value targets and a clear success plan are marketing's business too, because they decide the case studies and referrals you'll have next year.

For DTC, activation is often the first use and the second purchase: did the product deliver on the promise, and did the customer come back?
""".trim(),
        listOf(
            "Define activation from data: the early action most linked to retention.",
            "Remove setup steps and bring the aha into the first session.",
            "Report activation by channel and segment, not just signups.",
        ),
        listOf(
            QA("Trial signups doubled after a new ad campaign but paid conversions didn't move. First thing to check?", "Activation rate by channel: the new signups probably aren't reaching the aha moment — wrong audience or wrong promise."),
            QA("The team defines activation as 'logged in three times'. Retention doesn't improve. What's wrong?", "The metric isn't tied to retention. Compare retained and churned accounts' first weeks, find the early action most linked to staying — e.g. 'booked 20 appointments in week one' — and make that the activation target."),
            QA("Users sign up, set up their calendar, then vanish in week two. Which onboarding moment is failing, and what do you change?", "The habit moment: setup worked, aha may have, but the product isn't in their weekly routine. Add triggers tied to the work — reminders before clinic days, a team invite — not generic tips."),
            QA("Why trigger onboarding messages by behaviour, not by calendar?", "Users move at different speeds; messages tied to what they did (or didn't) are relevant and timely."),
            QA("What does activation look like in sales-led B2B?", "The first value moment after signing — first live use, first result shown — measured as time to first value."),
        ),
        example = """
ShiftWell trial data, 1,100 trials: users who imported practitioners and rooms and booked 20 appointments in the first 7 days converted at 34%; everyone else at 3%. Only 22% reached that point → blended conversion about 10%.

Where they stalled: importing practitioners by hand (median 41 minutes). Changes: one-click import from the two main practice-management systems, room templates by clinic type, and a behaviour-triggered email on day 2 for anyone who hasn't imported ("Send us your staff list, we'll set it up today").

Activation 22% → 41%. If the two conversion rates hold, blended trial-to-paid rises to about 16% (0.41 × 34% + 0.59 × 3%) — roughly 60% more customers from the same trials and the same ad spend.
""".trim(),
        exercise = Exercise(
            "For a company in your niche, propose an activation definition (and how you'd validate it), map setup → aha → habit with the friction at each step, and write three behaviour-triggered onboarding messages.",
            listOf("Data-based activation definition", "Real friction identified", "Messages triggered by behaviour", "Clear link to retention or conversion"),
        ),
        template = "lifecycle",
        sources = listOf("Wes Bush — Product-Led Growth (onboarding)", "Ramli John — Product-Led Onboarding", "Nick Mehta, Dan Steinman & Lincoln Murphy — Customer Success (time to first value)"),
        withAi = """
In-product AI assistants can personalise onboarding — doing setup steps for users, answering questions, nudging toward the aha moment. Test them against your activation metric like any onboarding change. Keep the definition of activation grounded in retention data, not in how much users chat with an assistant.
""".trim(),
        breaks = """
An activation metric found in data is a correlation, not a law. Users who book 20 appointments may convert because they were already more motivated, not because booking 20 appointments convinced them. Test changes that push people toward the metric and check that conversion actually follows — if it doesn't, the metric was a symptom, not a cause.

Forcing everyone through the same activation path can hurt. Different segments get value differently (the office manager vs the practice owner); one checklist for all may help neither. Segment onboarding when the data shows distinct paths.

And onboarding can't fix a product that doesn't deliver on its promise. If users who fully activate still churn, the problem isn't onboarding — it's product fit or positioning, and more nudges will only annoy people.
""".trim(),
    ),

    Lesson("gtm5", "Lifecycle marketing: email, in-app and the moments that matter", 7, """
Lifecycle marketing is communication triggered by where a customer or prospect is in their relationship with the company — not by the content calendar. It's usually the highest-return channel a company owns, because the audience already knows you and the cost per message is close to zero.

Map the lifecycle stages, then the moments inside them:
- Prospects: subscribed, engaged with content, visited pricing, started a demo request and didn't finish.
- New customers: onboarding and activation (previous lesson).
- Active customers: habit, education on new features, milestones, reviews and referrals.
- Expansion candidates: usage nearing limits, team growing, a feature they'd benefit from.
- At-risk: usage dropping, key user left, support complaints.
- Lapsed: churned or no purchase in a long time — win-back.

For each moment, define the trigger (an event or a condition), the goal (the one action you want), the message and channel (email, in-app, SMS, a task for a person), and the exit rule (what stops the sequence — they did the action, they bought, they unsubscribed).

B2B specifics: nurture for prospects who aren't ready (long cycles, buying committees) works best as genuinely useful content tied to their entry points, not "checking in". Account-level triggers matter: when three people from one company engage, tell sales. Customer marketing — newsletters for users, new-feature education, community invitations — reduces churn and creates expansion.

DTC specifics: the core automated flows earn far more per recipient than campaigns — in Klaviyo's benchmarks, roughly 40% of email revenue from about 5% of sends — welcome series, browse and cart abandonment, post-purchase (care, how-to, review request, cross-sell), replenishment where relevant, and win-back. Segment by behaviour (first-time vs repeat buyers, product category, spend), and protect margin: don't train customers to wait for discounts.

Rules that keep lifecycle healthy:
- Fewer, better messages. Every message should earn its send; frequency without relevance burns the list.
- Deliverability is infrastructure: authenticated domains, list hygiene (remove the long-inactive), consistent sending patterns, easy unsubscribe.
- Measure by outcome: conversions and revenue per recipient, activation and retention lifts against a holdout group — not opens, which privacy changes have made unreliable.
- One owner and one map. Lifecycle grows messy fast; keep a single diagram of every trigger, message and exit.
""".trim(),
        listOf(
            "Map every lifecycle moment: trigger, goal, message, channel, exit rule.",
            "Measure flows by revenue or retention per recipient against a holdout.",
            "Treat deliverability and list hygiene as infrastructure.",
        ),
        listOf(
            QA("A client measures email by open rate. What's wrong?", "Opens are unreliable after privacy changes and don't measure value. Use conversions, revenue or retention per recipient, ideally against a holdout."),
            QA("A new lifecycle email has no exit rule. What goes wrong, and what should every message definition include?", "Customers keep receiving it after they've done the thing — buying, upgrading — which annoys them and burns the list. Each message needs a trigger, a goal, the message and channel, and an exit rule."),
            QA("A DTC brand runs weekly discount blasts and no automated flows. Where do you start, and why?", "Welcome, cart and browse abandonment, and post-purchase flows first — they earn far more per recipient than campaigns. Then win-back. Cut the weekly discounts to specific segments, or you train customers to wait."),
            QA("Three people from one target account opened the pricing guide this week. What happens?", "An account-level trigger: alert sales with the context — that's buying-committee activity."),
            QA("How do you avoid training DTC customers to wait for discounts?", "Lead flows with value (education, social proof, new products), reserve discounts for specific segments and moments, and track margin, not just revenue."),
        ),
        example = """
Northline (DTC apparel). From the Growth economics track: first order loses $6.30 after ad cost; 12-month repeat rate 31%; second-order margin $55.70 → 12-month contribution per customer about $11.

Lifecycle build: welcome series (brand story, fit guide, the orange zip pull); post-purchase (care guide on day 3, "how it's held up" check-in and review request on day 21, matching layer on day 35); browse and cart abandonment without discount for first two touches; win-back at 120 days with a new-season edit. Holdout: 10% of new customers get only transactional emails.

After 12 months: repeat rate 36% vs 31% in the holdout. Contribution per customer: −$6.30 + 0.36 × $55.70 ≈ $13.75, up from about $11 — 25% more profit per customer without a dollar of extra ad spend.
""".trim(),
        exercise = Exercise(
            "Draw the lifecycle map for a company in your niche: six moments across the stages, each with trigger, goal, message and channel, and exit rule; then say how you'd prove its value with a holdout.",
            listOf("Moments cover the full lifecycle", "Triggers are behavioural", "Clear exit rules", "Outcome-based measurement with a holdout"),
        ),
        template = "lifecycle",
        sources = listOf("Nick Mehta, Dan Steinman & Lincoln Murphy — Customer Success", "Ronny Kohavi et al. — Trustworthy Online Controlled Experiments (holdouts)"),
        withAi = """
Agents can write and personalise lifecycle messages at a level that used to need a team, and segment by behaviour automatically. Guard against volume: more messages, even personalised ones, can burn lists. Measure by outcome per recipient with holdouts, and keep a human editor on voice and accuracy.
""".trim(),
        checked = "2026-12-12",
        breaks = """
For a B2B company with a few hundred accounts and long, relationship-driven deals, automated nurture can feel robotic and damage relationships. Use triggers to prompt a person to act (a task for the account owner) rather than to send an automated email.

Holdouts cost something: the people held out receive less help. For small lists the test may never reach a clear result. Use a holdout when the list is big enough and the stakes justify it; otherwise compare cohorts before and after and be honest about the uncertainty.

Regulated industries and regions constrain lifecycle work: consent rules for email and SMS, healthcare and financial data limits. Build consent and data handling into the design from the start.

And lifecycle can't save weak economics at acquisition. If the first order loses a lot of money and the product doesn't earn a second purchase, better emails only slow the bleeding.
""".trim(),
    ),

    Lesson("gtm6", "Expansion and customer marketing", 7, """
In subscription businesses, existing customers can be the cheapest source of growth. Net revenue retention (NRR) above 100% means the customer base grows on its own, before a single new customer is won. Strong NRR also lowers the pressure on acquisition, raises company value and makes growth more predictable.

Build NRR like a bridge. Start with 100% of last year's revenue from a cohort of customers, then show what moved it:
- minus churn (customers lost)
- minus contraction (downgrades, fewer seats)
- plus expansion (more seats or usage, upgrades, add-ons, new teams or locations)
The result is NRR. Each line has its own levers and its own owner.

Levers marketing can pull:
- Packaging and pricing: a value metric that grows with the customer (seats, practitioners, transactions) expands revenue automatically. Tiers with clear reasons to upgrade create planned expansion.
- Expansion triggers: usage near plan limits, a growing team, a new location, a feature they're working around — each a moment for an in-product prompt, a message, or a call from the account owner.
- Adoption campaigns: customers who use more features retain and expand more. Education, webinars, in-app tours and success stories for under-used features.
- Advocacy: reviews, references, case studies, referrals and communities. Happy customers are the most credible marketing a company has. Review programmes have legal edges: the US FTC's rule on consumer reviews (in force since October 2024) bans buying fake reviews and offering incentives for positive ones, EU consumer law requires honesty about how reviews are collected, and G2 and Capterra have their own incentive rules. Ask every customer, disclose any incentive, and never make it conditional on the rating.
- Account-based expansion: for larger customers, treat other teams, divisions or sites as target accounts, with the existing champion's help.

Work with customer success. Expansion and retention are joint motions: success owns the relationship and health; marketing owns the programmes, content and triggers that scale it. Agree on a health score, an expansion playbook, and who contacts whom when.

Advocacy done properly:
- Ask at moments of success, not at renewal time.
- Make it easy and give something back: early access, a speaking slot, visibility for the champion's career.
- Track the reference pool: who's willing, for what (call, case study, review, event), and how often they've been asked. Don't burn your best advocates.

The fractional CMO's role is often to show the CEO that the NRR line is a marketing line too — and that a point of churn prevented is usually cheaper than a new customer won.
""".trim(),
        listOf(
            "Build the NRR bridge: start, churn, contraction, expansion, result — each with an owner.",
            "Turn usage signals into expansion triggers and plays.",
            "Run advocacy as a programme: ask at success, track the reference pool.",
        ),
        listOf(
            QA("NRR is 96%. The CEO wants more acquisition spend. What do you show?", "The NRR bridge: the base is shrinking 4% a year before new sales. Fixing churn and adding expansion levers is often cheaper than buying more customers."),
            QA("The board deck shows NRR 102% and says 'retention is fine'. What bridge do you add, and what might it reveal?", "Start = 100, minus churn, minus contraction, plus expansion, plus gross revenue retention alongside. A 102% NRR can be 86% GRR propped up by a few expanding accounts — a very different story."),
            QA("Expansion is 4% a year and the CEO wants an upsell campaign to all customers. What do you do instead?", "Find the expansion triggers — usage near plan limits, new practitioners, a second location, a feature they work around — and fire offers at those moments. A blanket campaign hits people with no reason to buy."),
            QA("When should you ask for reviews and references?", "At moments of success — a result, a milestone — not at renewal time."),
            QA("Sales keeps asking the same three happy customers for references. Two now decline. What's missing?", "A tracked reference pool: who's willing, for what (calls, reviews, case studies), when last asked, and matching by segment. Ask at moments of success and spread the load."),
        ),
        example = """
ShiftWell NRR bridge, last year's cohort (start = 100):
Churn −11 (mostly small clinics), contraction −2, expansion +9 (practitioners added on per-practitioner plans) → NRR 96%.

Plan for next year:
- Churn −8: the existing base is what NRR measures, so the savings come from saving customers already here — onboarding fixes (activation lesson), save plays for at-risk accounts, and moving struggling small clinics to self-serve Essentials instead of losing them. Stopping anti-ICP acquisition improves future cohorts, not this one.
- Contraction −2.
- Expansion +15: practitioner growth +9 as before; Essentials → Clinic upgrades triggered in-app when claims are rejected +4; multi-location clinics moving to the Group plan +2 (about 15 clinics × 20 practitioners × $240 a year ≈ $72k).
Target NRR = 100 − 8 − 2 + 15 = 105%. Gross revenue retention (churn and contraction only) = 90%, up from 87% — the number a PE buyer or lender will look at first.

Advocacy: 25 champions recruited at go-live milestones; reference pool tracked in the CRM; quarterly customer roundtable for office managers. Review count on the two main software review sites 31 → 140 in a year — every customer invited, whatever their likely rating, with any incentive disclosed and within each site's rules.
""".trim(),
        exercise = Exercise(
            "Build an NRR bridge (realistic invented numbers) for a company in your niche, then plan next year's: the levers for churn, contraction and expansion, three expansion triggers with the play for each, and the advocacy programme.",
            listOf("Correct bridge arithmetic", "Levers tied to each line", "Concrete trigger plays", "Advocacy run as a programme"),
        ),
        template = "plan90",
        sources = listOf("Nick Mehta, Dan Steinman & Lincoln Murphy — Customer Success", "Madhavan Ramanujam & Georg Tacke — Monetizing Innovation (value metrics)", "David Skok — For Entrepreneurs (negative churn)"),
        withAi = """
Agents can watch usage, support and billing for expansion and risk signals and alert customer success with context ('3 new practitioners added, plan limit in 2 weeks'). Two limits: keep the renewal and rescue conversations human, and check that AI support deflection isn't hiding unhappy customers from your churn signals.
""".trim(),
        breaks = """
NRR can flatter. A few large customers expanding can hide high logo churn among the rest; look at logo churn and NRR by segment, not just the blended number.

In some businesses expansion barely exists — one-off purchases, fixed-scope services, or products where the customer's needs don't grow. Don't force an expansion programme; focus on retention, repeat purchase and referrals instead.

Aggressive expansion selling can damage trust and increase churn: customers feel nickel-and-dimed when every useful feature is an add-on. Expansion should follow value delivered, not precede it.

And customer marketing is useless if the product is failing customers. If health scores are red, the job is to escalate the product and service problem, not to invite unhappy customers to a webinar.
""".trim(),
    ),

    Lesson("gtm7", "Sales enablement: one story, used everywhere", 7, """
Positioning only creates revenue when it reaches the sales conversation intact. Sales enablement is how it gets there: the narrative, tools, training and feedback that help salespeople win more often with the same leads.

Start with the pitch narrative. April Dunford's Sales Pitch argues for a pitch that sets the context before the product: the insight (what's changed in the buyer's world), the alternatives buyers usually consider and their limits, what an ideal solution would need to do, then your differentiated value with proof for each point, and finally the objections and the next step. The structure makes the product's value obvious before the features appear — and it's the same story your homepage and campaigns tell.

Then the toolkit, kept small and current:
- The deck (built from the narrative — ten slides that reps can actually present).
- Discovery guide and qualification questions (the Selling & closing track's work, for the client's sales team).
- Battlecards for the main competitors and the status quo.
- An objection library: the real objections from call recordings, with the best answers reps have found.
- Proof library: case studies, numbers and references by segment and use case.
- Demo script: the three or four moments that prove the value, not a feature tour.

Training is practice, not slides. Role-play the pitch and the hardest objections; certify reps on the narrative; review recorded calls together and share the best moments. Short, frequent sessions beat one big kickoff.

Close the loop. Enablement is a two-way system:
- Marketing listens to calls every week (the fastest way to hear the market).
- Sales flags missing assets and new objections.
- Win/loss findings update the narrative and battlecards monthly.

Measure enablement by sales outcomes: win rate (overall and against named competitors), cycle length, deal size, ramp time for new reps, and actual usage of assets (what reps send and what buyers open). Assets nobody uses are a cost, not enablement.

For a fractional CMO, enablement is often the fastest visible win: within weeks, reps tell one sharper story, and the CEO hears it on calls. It's also where marketing and sales stop being two teams.
""".trim(),
        listOf(
            "Build one pitch narrative: insight, alternatives, ideal solution, value with proof, objections, next step.",
            "Keep the toolkit small and current; build the objection library from real calls.",
            "Train by role-play and call review; measure by win rate, cycle and asset usage.",
        ),
        listOf(
            QA("Sales says marketing's deck is useless and builds its own. What do you do?", "Rebuild the deck with reps from the pitch narrative, test it on real calls, and measure win rate — enablement has to be co-owned to be used."),
            QA("Reps open every call with the company's history and a feature tour. What structure do you give them?", "Dunford's: what's changed in the buyer's world, the alternatives and their limits, what an ideal solution needs, your differentiated value with proof, then objections and next step. History and features only as evidence."),
            QA("The objection library was written by marketing a year ago and reps don't use it. How do you rebuild it?", "From call recordings and the best reps' actual answers, updated monthly from win/loss — and tested on live calls. Answers reps didn't help write won't get used."),
            QA("How do you measure enablement?", "Win rate (overall and vs named competitors), cycle length, deal size, rep ramp time, and actual asset usage."),
            QA("Why does a demo script beat a feature tour?", "It shows the three or four moments that prove the value for this buyer, instead of everything the product can do."),
        ),
        example = """
ShiftWell pitch narrative:
Insight: "Clinics are adding practitioners faster than rooms — shared rooms are now the norm."
Alternatives: shared calendars plus a receptionist (breaks at about 5 practitioners); generic scheduling tools (don't understand rooms).
Ideal solution: schedules people and rooms together, knows insurance rules, live in a day.
Value with proof: zero double bookings ("9 a month to none" — 14-practitioner clinic); 6 hours of admin saved per front desk; set up in one day.
Objections: "We'll lose our history" → one-click import; "BigScheduler does it all" → landmine question on shared rooms.

Enablement: two role-play sessions, call reviews every Friday, objection library from 40 recordings. After two quarters: win rate 22% → 28%; cycle 45 → 38 days; new rep ramp from five months to three.
""".trim(),
        exercise = Exercise(
            "Write the pitch narrative for a company in your niche in Dunford's structure (one or two lines each), list the five assets you'd build first, and how you'd measure whether enablement worked after one quarter.",
            listOf("Narrative sets context before the product", "Proof for each value point", "Small, useful toolkit", "Sales-outcome measures"),
        ),
        template = "discovery",
        sources = listOf("April Dunford — Sales Pitch", "Matthew Dixon & Brent Adamson — The Challenger Sale", "Jacco van der Kooij — Blueprints for a SaaS Sales Organization"),
        withAi = """
AI call analysis can show which answers win and keep the objection library current, and reps can practise against AI role-plays like the ones in this app. Know their limits: role-play scoring rewards structure and wording, not the relationship a rep builds, and buyers in a niche can tell a scripted answer. Use it to drill, then coach on real calls.
""".trim(),
        breaks = """
If the company sells mainly through the founder, enablement is premature; capture the founder's pitch first, then turn it into a narrative when the first salespeople arrive. Formal certification for one rep is theatre.

A narrative built by marketing alone fails. If reps don't recognise the buyers in it, they won't use it. Build it from call recordings with the best reps in the room, and let it change when the field proves it wrong.

When win rates don't improve after enablement, the problem may be upstream: the wrong leads (qualification and ICP), the wrong price, or a product gap. Better slides can't fix a deal that shouldn't be in the pipeline.

And more assets aren't better. A hundred documents in a folder is the same as none; keep only what reps actually use, and retire the rest.
""".trim(),
    ),
))
