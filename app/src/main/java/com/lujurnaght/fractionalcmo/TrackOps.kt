package com.lujurnaght.fractionalcmo

/** Track: RevOps & the marketing stack. The plumbing every plan depends on, and that's broken in almost every diagnostic. */
val OPS = Track("ops", "RevOps & the stack", "One revenue model, the CRM as truth, routing, scoring, tracking and consent, and the stack audit.", listOf(

    Lesson("ops1", "RevOps: one revenue engine, one set of numbers", 7, """
Revenue operations (RevOps) is the discipline of running marketing, sales and customer success as one system: shared definitions, shared data, shared processes and tools. Without it, each team optimises its own numbers and the CEO gets three versions of the truth.

You'll recognise the symptoms in almost every diagnostic:
- Marketing reports a big number of "MQLs"; sales says almost none are real.
- Nobody can say where last quarter's closed deals came from.
- The CRM's stages mean different things to different reps.
- Marketing automation and the CRM disagree about who is a customer.
- Forecasts are gut feel, and every board meeting starts with an argument about numbers.

Start with a shared model of the customer journey. For recurring-revenue businesses, Winning by Design's bowtie is useful: the left side is winning the customer (awareness, education, selection), the knot is the commitment, and the right side is the recurring part (onboarding, impact, expansion). The point is that the funnel doesn't end at the signature — retention and expansion are part of the same system, measured with the same rigour.

Then four foundations, in this order:
1. Definitions. Every stage — lead, qualified lead, opportunity, customer, churned — defined in writing, with entry and exit criteria, agreed by marketing, sales and success.
2. Data. One system of record (usually the CRM) for accounts, contacts, opportunities and their sources. Everything else syncs to it.
3. Process. Routing, handoffs, follow-up rules, renewals — each with an owner and a service level.
4. Reporting. One funnel report everyone uses, from first touch to expansion, with conversion rates and velocity at each step.

Who owns it? In companies under roughly $10M ARR there's rarely a RevOps person. Often a sales-ops admin, a marketing-ops freelancer, or nobody. A fractional CMO should own the definitions and the funnel report even without the title, and decide when the company needs a dedicated RevOps hire (usually when the sales team passes about five reps, or when systems complexity starts costing deals).

The payoff is unglamorous but huge: every later decision in your plan — budget shifts, channel bets, forecasts — rests on numbers people believe.
""".trim(),
        listOf(
            "Write stage definitions with entry and exit criteria, signed off by marketing, sales and success.",
            "Make one system the record for accounts, contacts, opportunities and sources.",
            "Own one funnel report from first touch to expansion.",
        ),
        listOf(
            QA("Marketing reports 180 MQLs; sales says 40 are real. What's the root problem?", "No shared definitions and no agreed qualification — a RevOps problem, not a lead problem. Fix definitions and the handoff first."),
            QA("The CEO's funnel dashboard stops at 'closed won'. Customer success has its own spreadsheet. What view are you missing, and why does it matter?", "The bowtie: the right-hand side — onboarding, impact, expansion — after the commitment. In recurring revenue most value is earned after the sale; a funnel that stops at won hides churn and expansion levers."),
            QA("You're asked to 'fix the dashboards' at a client whose stage definitions differ between marketing and sales. Where do you start?", "With definitions, then data, then process, then reporting — in that order. Dashboards built on disputed definitions just automate the argument."),
            QA("A 3-rep company asks whether to hire a full-time RevOps manager. What do you advise?", "Usually not yet: fix definitions and the CRM with a part-time specialist or yourself. A dedicated hire makes sense around five or more reps, or when systems complexity is visibly costing deals."),
        ),
        example = """
ShiftWell, week one. Findings:
- "Lead" means a form fill to marketing, a booked demo to sales, and a trial signup to product.
- 31% of opportunities have no source; the remaining sources are mostly "Website".
- Stage dates aren't recorded, so nobody knows the cycle length by stage.
- Marketing automation and the CRM sync one way only; customers keep receiving "book a demo" emails.

Two-week fix plan: one-page stage definitions signed by the CEO, head of sales and you; source fields required at opportunity creation; stage-change dates captured automatically; two-way sync with customer status; one funnel report reviewed every Monday. Owner: you, with a freelance CRM admin for 10 hours a week.
""".trim(),
        exercise = Exercise(
            "For a company in your niche, list the five RevOps symptoms you'd expect to find in week one, then write the stage definitions (lead to churned) with entry and exit criteria, and who owns each foundation.",
            listOf("Realistic symptoms", "Definitions with clear entry/exit criteria", "Covers the full bowtie, not just acquisition", "Clear ownership"),
        ),
        template = "revopsaudit",
        sources = listOf("Jacco van der Kooij — Revenue Architecture (Winning by Design bowtie)", "Jacco van der Kooij — Blueprints for a SaaS Sales Organization"),
        withAi = """
Agent workflows depend on RevOps foundations: clean definitions, one system of record and connected data. In 2026 the main constraint on agentic marketing is data access and governance, not model quality — which makes RevOps one of the highest-leverage things a fractional CMO can fix.
""".trim(),
        checked = "2026-12-12",
        breaks = """
Very early companies — a founder selling, a handful of customers — don't need RevOps; they need a spreadsheet and discipline. Building elaborate stages and automation before there's a repeatable process freezes the wrong process in software.

The bowtie is built for recurring revenue. For one-off purchases, projects, or DTC without subscription, the right side looks different (repeat purchase, referrals), and forcing subscription vocabulary onto it confuses the team.

And RevOps can become an end in itself: endless field cleanups, dashboard rebuilds, tool migrations. If a RevOps project won't change a decision or a conversion rate within a quarter, question it.
""".trim(),
    ),

    Lesson("ops2", "The CRM as the source of truth", 7, """
Every number you'll ever present — pipeline by source, win rate, cycle length, CAC payback — comes out of the CRM. If the CRM is wrong, your plan is wrong, and you won't know it.

The core objects and what must be true about each:
- Accounts (companies): one record per company, no duplicates, with fit data (size, industry, segment).
- Contacts (people): linked to the right account, with role and lifecycle stage.
- Opportunities (deals): linked to an account, with amount, stage, close date, owner, and source.
- Activities: meetings, calls and emails logged automatically, not by memory.

Stages with exit criteria. Each opportunity stage should describe what the buyer has done, not what the rep hopes: "Discovery complete: pain, budget owner and timeline confirmed" rather than "Interested". Exit criteria make stages comparable across reps and make stage-weighted forecasts meaningful. Record the date of every stage change automatically — that's how you get velocity by stage.

Source tracking that tells the truth. Use several fields, because no single one captures reality:
- Original source: how the contact or account first entered the system (captured automatically from UTMs and referrers).
- Opportunity source: the motion that created the deal (inbound, outbound, partner, referral, expansion).
- Self-reported source: what the buyer says ("how did you hear about us?"), captured on forms and in discovery.
Compare them. Where they disagree is where attribution is lying — usually under-crediting word of mouth, content, podcasts, communities and AI assistants.

Required fields at the right moment. Don't make reps fill twenty fields at creation; require the few that matter at each stage change (source and amount at creation; decision-maker and close date at discovery; competitor and reason at close won or lost).

Closed-lost reasons, from a short fixed list (no decision, price, competitor — which one, timing, fit, product gap). This is gold for positioning and qualification, if it's filled honestly.

Hygiene as a habit: a weekly report of opportunities with past close dates, missing amounts or no activity for 30 days, reviewed in the pipeline meeting. Quarterly deduplication. One owner for the CRM's structure — every field added must have a purpose.
""".trim(),
        listOf(
            "Define stages by buyer actions with exit criteria; capture stage-change dates automatically.",
            "Track original, opportunity and self-reported source — and compare them.",
            "Require a few fields at each stage change, plus honest closed-lost reasons.",
        ),
        listOf(
            QA("Your forecast weights by stage, but reps move deals to 'Proposal' at the first friendly call. What's broken?", "Stages lack exit criteria based on buyer actions, so stage-weighted forecasts are fiction. Define criteria and enforce them at stage change."),
            QA("The CRM has one 'Lead source' field that reps overwrite. Partner deals show as 'Website'. What do you set up?", "Three fields: original source (automatic, locked), opportunity source (the motion that created the deal) and self-reported source (the buyer's own answer). Then partners and referrals stop disappearing into 'Website'."),
            QA("Original source says 'Paid search'; the buyer says 'my VC recommended you'. What do you learn?", "Last-touch tracking credits the capture channel; the real creator was a referral. Self-reported source reveals demand creation."),
            QA("Why a short fixed list of closed-lost reasons?", "Comparable data for positioning and qualification decisions; free text is rarely analysed."),
            QA("Pipeline review takes an hour because half the deals have past close dates and no amounts. What do you install?", "A weekly hygiene report to each rep and manager — past close dates, missing amounts, no activity in 30 days — reviewed before the pipeline meeting, with stage-exit rules enforced in the CRM."),
        ),
        example = """
ShiftWell CRM rebuild (6 weeks, freelance admin + you):
- Stages rewritten: Discovery (pain, owner, timeline confirmed) → Evaluation (demo done, practitioners and rooms counted) → Proposal (pricing sent and walked through live) → Commit (verbal yes, contract out) → Won/Lost.
- Source: original source automatic; opportunity source required at creation; "how did you hear about us?" on the demo form and asked in discovery.
- Closed-lost reasons: no decision, price, BigScheduler, other competitor, timing, too small, product gap.
Results: opportunities without source 31% → 4%. First honest finding: self-reported source shows 24% of new deals mention the practice-management partner — attribution had credited most of them to "Direct" or "Paid search".
""".trim(),
        exercise = Exercise(
            "Write the opportunity stages for a company in your niche with buyer-action exit criteria, the required fields at each stage change, the source fields, and the closed-lost reason list.",
            listOf("Stages defined by buyer actions", "Minimal, well-timed required fields", "Multi-field source tracking", "Useful closed-lost list"),
        ),
        template = "revopsaudit",
        sources = listOf("Jacco van der Kooij — Blueprints for a SaaS Sales Organization", "Chris Walker / Refine Labs — self-reported attribution writing"),
        withAi = """
Agents can keep the CRM clean — deduplicating, enriching, filling missing fields, logging calls — and send the weekly hygiene report. Set them up with write access only to fields you name, log every change, and never let one change stage or amount on an opportunity: those are judgments sales owns.
""".trim(),
        breaks = """
A CRM is only as good as the habits around it. If the sales leader doesn't run the pipeline meeting from the CRM, no field design will save it. Fix the meeting before the fields.

Self-reported attribution has its own biases: buyers remember the last memorable touch, not the first, and some answer whatever's quickest. Treat it as one view among three, not the new truth.

For very small sales teams (one or two reps), heavy required fields and stage gates slow selling without adding much insight. Keep it light: source, amount, stage with criteria, close reason.

And don't migrate CRMs as a fix for bad data. A migration moves the mess and costs months. Clean definitions and habits first; migrate only if the tool genuinely can't do the job.
""".trim(),
    ),

    Lesson("ops3", "Lead routing and speed to lead", 6, """
Between a buyer raising their hand and a salesperson responding, demand leaks out — quietly, every day. In many companies it's the cheapest growth fix available.

The evidence is old but consistent. A 2011 Harvard Business Review study (Oldroyd, McElheran and Elkington), based on over a million leads, found firms that tried to contact leads within an hour were nearly seven times as likely to qualify them as firms that waited even an hour longer, and far more likely than those that waited a day. Buyers have only become less patient since.

Routing: getting the right lead to the right person, instantly.
- Match leads to accounts. If the company is already a customer or an open opportunity, the lead goes to the account owner, not into the general pool.
- Enrich and qualify automatically: company size, industry, location — from the form and an enrichment tool — so routing rules can use fit, and the form can stay short.
- Route by rules that mirror your segments and territories: fit level, region, segment, product. Round robin within a team, with availability (holidays, capacity) respected.
- Send poor-fit leads somewhere useful rather than to sales: self-serve, a nurture track, or a polite resource.

AI assistants on inbound. An AI assistant can answer, qualify and book within seconds, around the clock — the cheapest way for a small team to hit a 15-minute SLA. Two rules. It must say it's an AI: in the EU, Article 50 of the AI Act has required people to be told when they're interacting with an AI system since 2 August 2026, and California's bot-disclosure law covers bots used to drive sales. And it hands off to a person the moment the buyer asks, a deal looks qualified, or the conversation leaves its script.

Instant booking. For qualified demo requests, let the buyer book a meeting on the form's thank-you page, routed to the right rep's calendar. It removes the email back-and-forth entirely — and a meeting booked in the moment shows up far more reliably than one arranged two days later.

Service levels and measurement:
- An SLA for first response by fit level (for example, top-fit within 15 minutes in working hours).
- Measure median and 90th-percentile response time, not the average, and show it weekly by rep.
- Track demo-request-to-meeting-held rate. This is the number speed actually moves.

Out of hours and peaks: use auto-booking, a clear expectation ("we'll call you at 9:00"), or a shared on-call rotation. A lead that arrives Friday at 17:30 shouldn't wait until Tuesday.

Marketing should own the routing design with sales and ops, because it decides whether the pipeline marketing paid for ever becomes pipeline.
""".trim(),
        listOf(
            "Match leads to existing accounts before routing to the pool.",
            "Offer instant booking on the thank-you page for qualified demo requests.",
            "Report median and 90th-percentile response time weekly, by rep.",
        ),
        listOf(
            QA("Demo requests are up 30%, meetings held are flat. What do you check first?", "Response time (median and 90th percentile) and demo-request-to-meeting-held rate — leads are probably leaking between form and first contact."),
            QA("Sales says response time 'doesn't matter for considered purchases like ours'. What evidence do you bring, and what do you test?", "The 2011 HBR study of over a million leads: contacting within an hour made qualification about seven times as likely as waiting longer. Test it on the client's own data — alternate weeks of 10-minute and next-day follow-up for top-fit demo requests — and measure meetings held."),
            QA("An existing customer's office manager fills in the demo form and gets a cold call from a new SDR. What's missing?", "Lead-to-account matching before routing: leads from customers or open deals go to the account owner, not the general pool."),
            QA("Why measure the 90th percentile, not the average?", "The slow tail — leads left for days — is where demand dies; averages hide it."),
            QA("Sales complains about 'junk' small-clinic leads clogging the queue. What do you change?", "Route poor-fit leads elsewhere automatically — self-serve signup, a nurture track or a useful resource — so sales only sees leads that fit. Don't just filter them out; they can still become customers cheaply."),
        ),
        example = """
ShiftWell routing redesign:
Form asks: email, clinic name, number of practitioners. Enrichment fills location and specialty.
- 5+ practitioners: instant booking on the thank-you page with the next available rep (round robin, holidays respected); if not booked, call within 15 minutes.
- Under 5: straight into the self-serve trial (Product marketing & GTM track) with an onboarding email.
- Existing customer domain: routed to the account manager, tagged "expansion".
Results over 8 weeks: median response 47 minutes (after the sales SLA in Leading the machine) → 12 minutes; 90th percentile 9 hours → 3 hours; 38% of qualified requests book on the spot; demo request → meeting held 54% → 79%.
""".trim(),
        exercise = Exercise(
            "Design the lead routing for a company in your niche: form fields, enrichment, account matching, routing rules by fit, instant booking, SLA, out-of-hours handling, and the three numbers you'd report weekly.",
            listOf("Account matching included", "Rules mirror segments and fit", "Instant booking and SLA", "Right metrics (median, 90th percentile, meeting-held rate)"),
        ),
        sources = listOf("James Oldroyd, Kristina McElheran & David Elkington — 'The Short Life of Online Sales Leads' (Harvard Business Review, 2011)", "Jacco van der Kooij — Blueprints for a SaaS Sales Organization", "European Commission — Guidelines on the transparency obligations of Article 50 of the AI Act (July 2026)"),
        checked = "2026-12-12",
        withAi = """
AI assistants can answer and qualify inbound requests in seconds and book meetings directly, which makes very fast response achievable for small teams. Keep the routing rules and handoff to a human clear, and tell buyers when they're talking to an assistant.
""".trim(),
        breaks = """
Speed matters most for inbound, high-intent requests. For content downloads or webinar sign-ups, an instant sales call often feels intrusive and can damage trust; nurture and wait for intent instead.

In enterprise and highly considered purchases, a thoughtful, well-researched first response within a few hours can beat a fast generic one. The rule is "don't let intent cool", not "call within 60 seconds whatever it takes".

Instant booking can flood reps' calendars with poorly qualified meetings if the fit rules are loose. Watch meeting-to-opportunity rate after launching it, and tighten the criteria if it falls.

And the HBR figures are from 2011, measured across many industries. Use them to make the case; use your own response-time-vs-conversion data to set the target.
""".trim(),
    ),

    Lesson("ops4", "Lead scoring sales actually trusts", 6, """
Most lead scoring fails the same way: points for opening emails and visiting pages pile up into "MQLs" that sales learns to ignore. Scoring that works separates two questions and builds both from real outcomes.

Two axes:
- Fit: should we want this account? Company size, industry, region, tech stack, role of the person — the ICP made measurable.
- Intent: are they likely to buy soon? Demo or pricing requests, repeated visits to pricing or comparison pages, product usage (for PLG), multiple people from one account engaging, and — with care — third-party intent signals.

Combine them in a grid rather than one number: fit A–D by intent 1–3. A1 (perfect fit, high intent) goes to sales now; A3 (perfect fit, low intent) goes to account-based marketing and nurture; D1 (poor fit, high intent) goes to self-serve or a polite redirect. One combined score hides the difference between a great account browsing and a poor fit begging for a demo.

Build it from closed-won data, not opinion:
1. Pull 12–24 months of won and lost deals.
2. Compare the fit attributes and pre-opportunity behaviours of won vs lost and no-decision.
3. Weight the attributes that separate them; add negative points for anti-ICP traits (competitors, students, tiny companies, free email domains where that matters).
4. Validate: what share of closed-won came from the top cells? If the top cells don't hold most of the revenue, the model is wrong.

Make it account-based in B2B. Buying committees mean one engaged person isn't a buying signal; three people from the same account in a week might be. Score accounts as well as people.

Decay. Intent fades. Behaviour points should expire over weeks, so last spring's webinar attendee isn't scored as hot today.

Agree it with sales. The thresholds, what each cell triggers, and the SLA should be in the marketing–sales agreement (Leading the machine track). Review quarterly: are top-cell leads converting? Are reps accepting them?

The MQL as a target is the trap. Once marketing is measured on MQL volume, scoring inflates. Measure marketing on qualified pipeline and revenue; use scores to route and prioritise, not to celebrate.
""".trim(),
        listOf(
            "Score fit and intent separately and act on the grid cell.",
            "Build weights from 12–24 months of won vs lost deals, including negative scores.",
            "Score accounts, add decay, and never make MQL volume a target.",
        ),
        listOf(
            QA("A perfect-fit account browses the blog; a 2-person company requests a demo. What does a single combined score get wrong?", "It can rank them equally. A fit × intent grid sends the first to ABM/nurture and the second to self-serve, each correctly."),
            QA("The client's lead score was set by marketing's gut three years ago. How do you rebuild it?", "From 12–24 months of won and lost deals: find the fit attributes and behaviours that separate them, weight them, add negatives (wrong size, competitors), decay behaviour points, and validate against revenue."),
            QA("You've built a new fit × intent model. How do you know it works before rolling it out?", "Back-test it: what share of closed-won revenue came from the top cells? If the top fifth of leads doesn't hold most of the won revenue, rebuild before launch."),
            QA("Why score accounts as well as people in B2B?", "Buying committees: several people engaging from one account is a stronger signal than one person's activity."),
            QA("The board target for marketing is 'MQLs per month'. Scores are creeping up and sales accepts fewer leads. What do you change?", "Move the target to qualified pipeline and revenue. An MQL target rewards inflating scores; measuring what sales accepts and wins removes the incentive."),
        ),
        example = """
ShiftWell scoring from 18 months of deals (212 won, about 950 lost or no decision):
Fit: 5–30 practitioners (+30), multi-discipline or physio (+15), office manager or owner role (+10), uses one of the two partner practice-management systems (+15); under 5 practitioners (−40), competitor domain (−100).
Intent: demo request (+40), pricing page twice in 7 days (+20), comparison page (+15), 3+ people from one clinic in 14 days (+25); behaviour points decay 50% every 21 days.
Grid: A1/A2 = 18% of new leads, 71% of closed-won revenue in back-testing. Sales SLA: A1 within 15 minutes; A2 same day; A3 to ABM; D-anything to self-serve.
""".trim(),
        exercise = Exercise(
            "Design the fit × intent model for a company in your niche: fit attributes with weights (including negatives), intent signals with decay, the grid and what each cell triggers, and how you'd validate it against closed-won data.",
            listOf("Fit and intent separated", "Weights grounded in won/lost reasoning", "Negatives and decay included", "Validation against revenue"),
        ),
        template = "revopsaudit",
        sources = listOf("Jacco van der Kooij — Blueprints for a SaaS Sales Organization", "Aaron Ross — Predictable Revenue", "Kyle Poyar / ChartMogul — The Conversion Report (2026) (product usage as intent)"),
        withAi = """
AI models can score leads using far more signals than a points system — but they need the same discipline: built from won/lost data, checked against revenue, explainable to sales and reviewed for bias toward the past. Product usage and AI-assistant referrals are new intent signals worth adding.
""".trim(),
        breaks = """
With little history — fewer than about 50 won deals — data-built weights are noise. Start with a simple, explicit fit rule from the ICP and one or two intent triggers, and revisit when the data exists.

Third-party intent data (topics companies are researching across the web) is uneven: useful as a prioritisation hint for ABM, unreliable as a trigger for outreach on its own. Check its hit rate against your own pipeline before trusting it.

If sales capacity exceeds lead volume, heavy scoring adds friction for little gain — reps can talk to everyone who fits. Scoring earns its keep when there are more leads than time.

And a model trained on past wins reproduces past strategy. If you're moving upmarket or into a new segment, the old winners will under-score the new targets. Override with the new ICP deliberately.
""".trim(),
    ),

    Lesson("ops5", "Tracking and data you can trust", 7, """
Ad platforms optimise toward whatever you tell them is a conversion. Dashboards report whatever your tracking captured. If tracking is wrong or shallow, both are confidently wrong.

A tracking plan comes first: a short document listing every event that matters (demo requested, trial started, activated, opportunity created, won), where it's captured, its properties, and who owns it. Without one, tracking grows by accident and nobody trusts it.

UTM governance. Campaign tags (source, medium, campaign) decide how every visit is attributed. Agree a naming convention, keep one shared sheet or builder, and audit monthly. Inconsistent tags ("LinkedIn", "linkedin", "li") silently split your data.

Capture source at the first touch and keep it. Store UTMs and referrer on the first visit and pass them through to the form and into the CRM, so the original source survives the days or weeks before someone converts.

Feed revenue back to the ad platforms. This is the single biggest upgrade for paid B2B: instead of optimising for form fills, send downstream events — qualified lead, opportunity created, closed won, with value — from the CRM back to Google, Meta and LinkedIn (offline conversion imports, enhanced conversions for leads, conversion APIs). The algorithms then look for people like your buyers, not people who fill forms.

Consent and privacy are part of the design, not legal's afterthought:
- In the EU and EEA, consent is required for most tracking and all ad personalisation. Since March 2024, Google has required advertisers serving ads to EEA users to pass consent signals (Consent Mode v2), usually through a consent management platform; uploaded customer data needs consent too.
- In the UK, the Data (Use and Access) Act changed the cookie rules from 5 February 2026: analytics used only by the site owner to improve the site, plus some functional and security cookies, no longer need prior consent (people must still be able to object). Advertising and cross-site tracking still need consent, and PECR fines now reach UK GDPR levels. Third-party analytics that reuse your data for their own purposes don't qualify.
- In the US, about 20 states now have comprehensive privacy laws. Several require honouring the Global Privacy Control browser signal as an opt-out of "sale" or "sharing". The biggest practical risk is litigation: class actions over tracking pixels and session replay under wiretap laws (such as California's CIPA) and the Video Privacy Protection Act. Audit which pixels fire where — especially on health, finance or video pages.
- Server-side tracking can improve data quality and control, but it doesn't remove the need for consent.
A fractional CMO isn't the company's lawyer — but should make sure the client has a consent setup, a privacy policy that matches reality, and a clear rule for what customer data goes into which tools (including AI tools).

Expect gaps. Privacy changes, ad blockers and cross-device journeys mean tracking will always miss part of reality. That's why the measurement stack (Leading the machine track) combines tracked data, self-reported attribution and incrementality tests. Your job is to make the tracked part accurate and to be honest about the rest.
""".trim(),
        listOf(
            "Write a tracking plan and a UTM convention; audit them monthly.",
            "Send qualified-lead, opportunity and won events back to the ad platforms.",
            "Check consent setup and data rules before scaling any tracking or ads.",
        ),
        listOf(
            QA("Google Ads reports a cost per conversion of $90, but pipeline from search is poor. What's likely wrong?", "It's optimising for form fills. Import downstream events (qualified lead, opportunity, won with value) so bidding targets buyers, not form-fillers."),
            QA("Six months in, nobody trusts the 'demo requested' number because three tools count it differently. What should have existed first?", "A tracking plan: each important event, where it's captured, its properties and its owner — with one system as the source of truth."),
            QA("Most demos come a week after the first visit, and the CRM shows them all as 'Direct'. What's the fix?", "Capture UTMs and referrer on the first visit, store them in a first-party cookie or the form, and pass them to the CRM with the conversion — so the original source survives the gap."),
            QA("A client runs Google Ads to EEA and UK visitors with no consent banner. What do you tell them?", "In the EEA, Google requires consent signals (Consent Mode v2) for ad personalisation and measurement, and uploaded customer data needs consent — without it, the campaigns lose data and the client carries legal risk. In the UK, analytics-only cookies may now be exempt, but advertising cookies still need consent."),
            QA("The developer suggests moving tracking server-side 'so we don't need consent'. Your answer?", "No — server-side tracking improves data quality and control, but consent rules still apply to what's collected and shared."),
        ),
        example = """
ShiftWell tracking fix:
- Tracking plan of nine events from first visit to won; UTM builder shared with the agency; monthly audit.
- First-touch UTMs stored in a cookie (after consent) and written to hidden form fields → CRM original source.
- Offline conversions: "qualified demo" (5+ practitioners) and "opportunity created" sent from the CRM to Google Ads daily; bidding switched from form fills to "qualified demo" with conversion values (search produces too few opportunities a month for the algorithm to learn from), with opportunity and won imported as secondary conversions for measurement.
- Consent: certified consent platform for EU visitors (some clinics in Ireland); privacy policy rewritten to match the tools actually used.
Result after 10 weeks at the same spend: share of search-sourced leads from 5+ practitioner clinics 52% → 74%; opportunities from search +31%.
""".trim(),
        exercise = Exercise(
            "For a company in your niche, write the tracking plan (events, properties, owner), the UTM convention, the downstream events you'd send back to each ad platform, and the consent and data rules you'd check before scaling.",
            listOf("Complete, owned tracking plan", "Consistent UTM convention", "Downstream conversion feedback designed", "Consent and data rules addressed"),
        ),
        template = "revopsaudit",
        sources = listOf("Google Ads Help — consent mode and EU user consent policy", "Ronny Kohavi et al. — Trustworthy Online Controlled Experiments", "Les Binet & Peter Field — The Long and the Short of It (on attribution's limits)"),
        withAi = """
Agents now read and act on your data, so tracking and consent rules matter more: what data may flow into which AI tools, and on what legal basis. Add AI tools to the tracking plan and data rules, and check vendors' data terms.
""".trim(),
        checked = "2026-12-12",
        breaks = """
Offline conversion imports need volume. If a company creates five opportunities a month from search, the algorithm can't learn from that alone; optimise for a higher-volume event that correlates with pipeline (a qualified demo) and keep checking the downstream results yourself.

Privacy law varies by country and changes often. The lesson gives the shape of the obligations, not legal advice; for any client handling sensitive data (health, finance, children) or operating across many regions, insist they get proper legal review.

Perfect tracking is not the goal. Spending months on attribution precision for a company with small budgets is waste; get the important events right, add self-reported attribution, and move on to decisions.

And be careful what you send to platforms. Uploading customer lists or sensitive attributes (health conditions, for example) can breach both law and platform policy. Send only what's needed, with consent.
""".trim(),
    ),

    Lesson("ops6", "The marketing stack: audit, cut, build", 6, """
Most companies a fractional CMO walks into have too many tools, used too little, connected badly, and owned by people who've left. The stack audit is one of the fastest ways to save money and fix data at the same time.

The layers of a typical B2B stack:
- System of record: the CRM.
- Marketing automation: email, forms, lifecycle, scoring.
- Website and CMS, with forms and scheduling.
- Analytics: web and product analytics.
- Data: enrichment, a data warehouse or customer data platform for larger companies, and the integrations between tools.
- Advertising platforms and their conversion connections.
- Sales tools: sequencing, call recording and conversation intelligence, intent data.
- Content, design and AI tools.

The audit, tool by tool:
1. What it does and which layer it serves.
2. Monthly cost and contract terms (renewal date, notice period).
3. Who owns it and who actually uses it (log-in data, not opinions).
4. Overlap: which other tool does the same thing?
5. Integration: what data flows in and out, and does it work?
6. Ownership of the account: is it in the company's name, with company credentials — or in an ex-employee's or an agency's?

Then decide: keep, consolidate, cut, or fix. Typical findings: two or three tools doing email, an enrichment tool nobody uses, a chat widget no one answers, ad accounts owned by a former agency, renewals on autopilot.

Build principles:
- Fewer, well-integrated tools beat many best-of-breed tools nobody connects. For companies under about $10M ARR, a CRM plus its own marketing automation often covers most needs.
- Every tool needs an owner, a purpose tied to the plan, and a renewal review.
- Integration before features: a tool that doesn't sync cleanly with the CRM creates more work than it saves.
- Keep everything in the client's name: domains, ad accounts, analytics, CRM, design files. Switching agencies or people should never mean losing data.
- AI tools: decide which client data may go into which tools, and document it.

Present it to the CEO as a one-page decision: cost before and after, what it fixes, risks, and the migration plan with dates. It's often your first visible win — money saved in month one.
""".trim(),
        listOf(
            "Audit every tool: purpose, cost, owner, real usage, overlap, integration, account ownership.",
            "Decide keep, consolidate, cut or fix — and check renewal dates.",
            "Keep every account and asset in the client's name.",
        ),
        listOf(
            QA("The paid agency owns the client's Google Ads account. Why does it matter?", "If the agency leaves, the history, audiences and conversion data can leave with it. Move ownership to the client, with the agency given access."),
            QA("You're auditing a stack of 23 tools. What do you check for each one?", "Purpose, cost and terms (renewal dates), owner and real usage, overlap with other tools, integration with the CRM, and who owns the account. Usage and overlap usually find the savings."),
            QA("Best-of-breed tools or an integrated suite for a $5M company?", "Usually fewer, well-integrated tools — often the CRM's own marketing automation — because unconnected tools create manual work and bad data."),
            QA("Your stack audit found \$48k of savings and three integration gaps. How do you present it to the CEO?", "One page: cost before and after, what it fixes (in pipeline or hours), risks, and a migration plan with dates. Not a tool-by-tool tour."),
        ),
        example = """
ShiftWell stack audit: 14 tools, $6,900 a month.
Findings: two email tools (one used only for a newsletter); an enrichment tool with 3 log-ins in 90 days; a chat widget answered by nobody (median reply 19 hours); a webinar platform for a webinar series that was stopped; Google Ads account owned by the previous agency; analytics property owned by a former employee's personal account; three renewals due within 60 days.
Decision: consolidate email into the CRM's automation; cut enrichment, webinar platform and chat widget (replaced by instant booking); keep call recording; transfer ad and analytics ownership.
After: 9 tools, $3,800 a month — $37,200 a year saved, two data-ownership risks closed, one sync fewer to break.
""".trim(),
        exercise = Exercise(
            "Audit the stack of a company in your niche (real or typical): list the tools by layer, the findings for each on the six checks, your keep/consolidate/cut/fix decisions, the cost before and after, and the migration steps.",
            listOf("All six checks applied", "Sound consolidation decisions", "Account ownership addressed", "Correct cost arithmetic and clear plan"),
        ),
        template = "revopsaudit",
        sources = listOf("Scott Brinker — chiefmartec (marketing technology landscape writing)", "Jacco van der Kooij — Revenue Architecture"),
        withAi = """
A large share of martech products now claim agentic features. Audit them by outcome, not by label: does the feature replace work, improve results, and integrate with your system of record? Avoid buying several overlapping AI tools that don't share data.
""".trim(),
        checked = "2026-12-12",
        breaks = """
Cutting tools mid-campaign or right before a launch can break more than it saves. Time consolidations for quiet periods, and run old and new in parallel for critical flows like lead routing.

Sometimes the expensive specialist tool is worth it: a sales team that lives in conversation intelligence, or a PLG company that needs serious product analytics. Judge by usage and outcomes, not price alone.

Larger companies (above roughly $20–30M ARR, multiple products or regions) often do need a data warehouse and more specialised tools. The "fewer tools" rule is for the stage most fractional clients are in, not a universal law.

And a stack audit can become the whole engagement if you let it. It's a month-one win, not a strategy; keep it short and get back to the bets that grow revenue.
""".trim(),
    ),
))
