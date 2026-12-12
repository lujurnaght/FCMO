package com.lujurnaght.fractionalcmo

/** Track: Leading the machine. Team, agencies, agents, measurement, cadence, alignment. */
val MACHINE = Track("machine", "Leading the machine", "Team, hiring, agencies, measurement, dashboards, cadence, sales alignment.", listOf(

    Lesson("mac1", "Team, agencies and agents", 7, """
As a fractional you are the brain, not the hands. You design the system that executes, and you lead it.

Split the work four ways:
- Strategy and decisions: you.
- Owners: in-house marketers who own channels or programmes day to day.
- Specialists: freelancers and agencies for skills the company doesn't need full time (paid media, design, video, SEO).
- Agents: AI workflows for research, first drafts, reporting, routine operations.

Design around outcomes: each bet in the plan has one owner, and every recurring task maps to one of the four.

Hire for judgment early, outsource execution. A junior generalist with good judgment and good AI workflows can now outproduce what used to need a team of several.

Avoid the classic structures that fail: a big agency with nobody in-house to brief and judge it; a team of specialists with nobody owning the number; or a fractional doing the execution themselves (it doesn't scale and it isn't what they're paid for).
""".trim(),
        listOf(
            "Map every recurring task to owner, specialist or agent.",
            "One owner per bet.",
            "Never be the one executing day to day.",
        ),
        listOf(
            QA("Map the work: positioning decisions, running paid search, writing 40 ad variants, and owning pipeline. Who does what in the four-way split?", "Strategy (you) decides positioning; owners own pipeline; specialists run paid search; agents produce variants."),
            QA("The client asks whether to hire a content writer or retain a content agency. They have no one in-house who can judge content. What do you advise?", "Neither first. Put an in-house owner in place (a strong generalist) who can judge and brief; then buy execution — a freelancer or agency — for the writing. Hire for judgment, buy execution."),
            QA("A client has an agency, two specialists and you doing their execution. Which failing structures are present?", "Agency with nobody in-house to judge it, specialists without an owner of the number, and the fractional doing execution."),
            QA("A client spends \$25k a month on a full-service agency, has no in-house marketer, and results are drifting. The CEO wants a new agency. Your view?", "Switching agencies won't fix the structure: nobody inside can brief or judge the work. Put an owner in-house first, then decide whether this agency can deliver against a proper brief."),
        ),
        example = """
ShiftWell after the redesign: you (strategy, weekly growth meeting) · Sara, marketer (owns demand gen and website) · paid search freelancer (10 h/week) · designer on retainer · agents for competitor monitoring, call-note summaries, first drafts of comparison pages, and the weekly metrics digest. The old full-service agency was ended.

Elsewhere — Northline (DTC): after the redesign — you (strategy, weekly growth meeting); a retention marketer in-house (owns flows and CRM); a paid social freelancer with a creative studio on retainer; an agent stack for review mining, creative briefs from customer quotes, and weekly contribution reporting. The full-service agency's $18k retainer was ended; total cost fell 30% while output rose.
""".trim(),
        exercise = Exercise(
            "Design the marketing team for a company in your niche at its current stage: owners, specialists, agents, and what you'd stop paying for.",
            listOf("Right-sized for stage", "Clear ownership", "Smart use of agents", "Cost-conscious"),
        ),
        sources = listOf("Andy Grove — High Output Management"),
        withAi = """
When you design the organisation, put each recurring task in a column — human owner, specialist, agent, or agent with human review — and make the reviewer a named person with time in their week for it. Organisations that add agents without reviewers end up with more output and less quality. Expect fewer production roles and more roles that brief, judge and own outcomes.
""".trim(),
        checked = "2026-12-12",
        deeper = """
Designing the marketing organisation for a client, step by step.

1. Start from the plan: which bets need to run, which channels matter, what outputs are needed weekly.
2. List the work: decisions (positioning, budget, priorities), ownership (someone accountable for each number), specialist execution (paid media, SEO, design, video, marketing ops), and production (content, variants, reporting).
3. Assign each type: you keep strategy and the number; owners in-house hold accountability (often one strong generalist at first); specialists can be freelancers or agencies; production goes to agents and freelancers with human review.
4. Check the budget: compare the design with the money available. Usually the first in-house owner plus one or two specialists plus an agent stack beats a large agency retainer for a company under $10M ARR.
5. Plan the evolution: what changes at the next stage (second in-house hire, product marketing, marketing ops) and what triggers each step.

The agent layer in practice. Common jobs: research summaries, call and review mining, first drafts of content and ads, variant production, reporting and data preparation, lead research. Each needs an owner who defines the inputs, reviews outputs and maintains the workflow. Treat it like a junior team, not magic.

Managing a blended team. A single weekly growth meeting where everyone (in-house, freelancers, agency leads) reports against the same dashboard; clear briefs with outcomes; one shared workspace and decision log; and a monthly review of each partner's value.

When to bring work in-house: when a channel becomes core and constant, when speed and context matter more than specialist depth, or when agency costs exceed the cost of a strong hire plus tools.

Common mistakes: hiring a team before the plan exists; a large agency with no in-house owner; specialists without someone who owns the number; and the fractional quietly filling every gap.
""".trim(),
        breaks = """
'Never execute' is right for a mature engagement, but in a company with nobody to execute, refusing all hands-on work can stall everything. Do the minimum execution needed to prove the plan, and make hiring or contracting the owners an early bet.

Hiring for judgment early assumes good generalists are available and affordable. In some markets they aren't; a specialist agency for the core channel plus your oversight may be the realistic first structure.

And agents are not free labour. They need good inputs, review and maintenance; a team that leans on unreviewed AI output ships errors under the company's name. Budget human review time.
""".trim(),
    ),

    Lesson("mac4", "Hiring the first marketers", 7, """
The first marketing hire often fails — not because the person is bad, but because nobody decided what they should own. Fix that first.

Decide the role from the plan: which bets need an owner, which skills those bets require, and what success looks like in six months. Write a scorecard: mission, three to five outcomes with numbers, and the competencies needed.

Generalist or specialist? Early, a strong generalist who can run the core channel and learn fast usually beats a specialist. Hire specialists when a channel is proven and worth scaling.

Assess with real work: a paid trial project or a case exercise based on the company's real situation beats interviews. Look for judgment (what would you do first and why?), clarity of writing, and evidence they've owned a number.

Seniority: a "Head of Marketing" title on someone junior creates problems later. Be honest about the level.

As a fractional, your best long-term value can be hiring and developing the person who eventually leads marketing — and then stepping back.
""".trim(),
        listOf(
            "Write a scorecard: mission, outcomes with numbers, competencies.",
            "Assess with a real work project, not just interviews.",
            "Hire a generalist first; specialists for proven channels.",
        ),
        listOf(
            QA("The job description for a first marketing hire is a list of tasks. What should the scorecard have instead?", "A mission, three to five measurable outcomes, and the competencies that predict them."),
            QA("The last two marketing hires left within a year. What do you check before writing the next job ad?", "The scorecard and the setup: was there a clear mission and measurable outcomes, who managed them, did the title match the level, and did they have budget and authority? Most early exits are role-design failures, not hiring failures."),
            QA("Three good candidates, three great interviews. How do you decide?", "A paid work project based on the company's real situation, scored against the scorecard's outcomes — plus reference calls that ask about those outcomes. Interviews measure presence; the project measures the job."),
            QA("A founder wants to hire a 'Head of Marketing' at a junior salary. What do you advise?", "Be honest about the level: hire a strong generalist with an accurate title and a growth path, or budget for real seniority. A junior with a senior title creates problems for both."),
            QA("A client has no marketer and a tight budget. What first hire gives most leverage?", "A hands-on marketing generalist (technician) employed by the client and directed by you — otherwise you end up doing the execution yourself."),
        ),
        example = """
Scorecard — Demand Generation Marketer, ShiftWell.
Mission: produce qualified demos from multi-practitioner clinics efficiently.
Outcomes (6 months): qualified demos/month 120 → 180; media cost per qualified demo ≤ $240; partner co-marketing live with 2 vendors.
Competencies: paid search, landing pages, analytics, clear writing, comfort with sales.
Trial project: "Here's last quarter's funnel data — what would you change first and why?"

Elsewhere — Crewline (PE): the scorecard was for a Product Marketing Manager, not a generalist, because the value creation plan depended on upsell to the installed base and a multi-trade launch. Trial project: "Here are 30 call recordings and the upsell data — what's the story, and what would you build first?" The hire who won wrote two pages with a customer quote in every paragraph.
""".trim(),
        exercise = Exercise(
            "Write a scorecard for the next marketing hire at a company in your niche, and the trial project you'd give candidates.",
            listOf("Outcomes are measurable", "Role fits the plan", "Trial reveals judgment", "Honest seniority"),
        ),
        sources = listOf("Geoff Smart & Randy Street — Who: The A Method for Hiring"),
        withAi = """
Hire people who can brief, review and improve AI output and who own outcomes — not people whose main value is production volume. Add an agent-workflow task to the work project: give candidates an AI-generated draft and ask them to improve it and explain what was wrong.
""".trim(),
        deeper = """
Hiring well, step by step.

1. Write the scorecard: the mission in one sentence; three to five measurable outcomes for the first year ('qualified pipeline from inbound from 30 to 60 a month by month 9'); competencies that predict those outcomes (judgment, writing, analytical skill, ownership, coachability).
2. Source beyond job boards: referrals from your network and the client's, operators in similar companies, communities. The best candidates are often not looking.
3. Screen for evidence: ask candidates to walk through a result they're proud of, step by step — what they decided, what failed, what the numbers were. Specific, honest answers beat polished stories.
4. Work project: a short, real task based on the company's situation (paid if longer than a couple of hours). Review the thinking and writing, not just the conclusion.
5. Structured interviews: the same questions for every candidate, scored against the scorecard by each interviewer independently.
6. References: ask for people they reported to and who reported to them; ask what the candidate should work on, and whether they'd hire them again.

Onboarding for success. The first 30 days: context (customers, positioning, numbers, history), relationships (sales, product, success), and one early win you've set up for them. Agree 30/60/90-day goals and meet weekly. Many marketing hires fail because they arrive into confusion.

Hiring your replacement. As a fractional, hiring the full-time leader who takes over is one of the most valuable things you do. Be honest with the CEO about the level needed, run the process, and give the new leader a handover that sets them up to succeed.

Common mistakes: titles that don't match the level; hiring specialists before an owner; interviews that test charisma rather than skill; no work project; and no onboarding plan.

When a client has no marketer at all, consider making the first hire a hands-on marketing generalist — a technician who can set up the CRM and email tools, build pages, launch campaigns, pull reports and liaise with sales and support — working under your direction. It's often the single highest-value hire for a small team, because without it you become the technician. Hire them as the client's employee, not as your subcontractor: they should build knowledge inside the company and stay when you leave. An existing employee can sometimes move into the role, but someone new often brings fresher eyes and less attachment to the old way of working.
""".trim(),
        breaks = """
Trial projects can exclude strong candidates who are employed and short of time, and unpaid trials are unfair. Keep them short, pay for longer ones, and make them representative of the real job.

'Generalist first' fits early companies. If a single channel already drives most growth and needs deep expertise (paid social for DTC, SEO for content-led SaaS), the first hire may rightly be a specialist.

And hiring is not always the answer. If the plan's bets can be run by an agency plus a part-time owner for the next six months, hiring later — with a clearer role — reduces the risk of a bad hire.
""".trim(),
    ),

    Lesson("mac5", "Briefing and managing agencies", 7, """
Agencies fail clients mostly because of bad briefs and no accountability — both your job.

A good brief: objective (business outcome), audience (ICP, in their words), message (from the hierarchy), constraints (brand, legal, budget), deliverables, success metric, deadline, and who approves.

Set expectations at the start: what results look like at 30, 60, 90 days, how often you'll review, and what happens if targets are missed.

Manage on outcomes, not activity. Agency reports full of impressions and clicks should be redirected to qualified pipeline and cost per opportunity.

Separate truth from excuses. When targets are missed, look at the evidence: did the agency change the team? Is the client's side slowing things (slow approvals, weak landing pages)? Fix your own side first — it gives you the standing to hold them accountable.

Give them what they need: access, fast feedback, customer insight. Good agencies get better with good clients.

If performance doesn't improve after a clear, fair plan, change agency. Keep the account ownership (ad accounts, data, assets) in the client's name from day one so switching is easy.
""".trim(),
        listOf(
            "Use a full brief: objective, audience, message, constraints, metric, deadline.",
            "Review agencies on pipeline, not activity.",
            "Keep ad accounts and data in the client's name.",
        ),
        listOf(
            QA("The agency says your last brief was unclear, and it was one paragraph. What does the next brief contain?", "Objective and success metric, audience, the single message, constraints (budget, brand, legal), deliverables, deadline and one approver. If it doesn't fit on a page, the thinking isn't done."),
            QA("The agency missed targets two months running. First step?", "Separate truth from excuse and fix your own side first (brief, approvals, landing pages)."),
            QA("You're onboarding a new client and find the agency owns the ad accounts and the analytics. What do you do this month?", "Move ownership to the client — accounts, pixels, analytics and creative files in the client's name, with the agency as a user. Otherwise switching agencies means losing data and history."),
            QA("The agency's monthly report is 30 pages of impressions and CTR. What do you ask for?", "One page: qualified pipeline and cost per opportunity by campaign, against the targets in the brief — activity metrics only as diagnostics."),
        ),
        example = """
Two missed months from the paid agency. Evidence: two juniors rotated onto the account; landing pages load in 5.8 seconds (client side).
Your move: fix page speed within two weeks; ask for the original senior team back; agree a 60-day plan with cost per qualified demo ≤ $500 by day 60. If missed, you move the account.

Elsewhere — Northline (DTC): the paid social agency was briefed on new-customer contribution margin, not ROAS, with past buyers excluded from prospecting. The 30/60/90 expectations were: creative testing system live (30), new-customer CAC under $60 (60), blended MER held while spend rose 20% (90). The agency hit two of three — and kept the account with a clear plan for the third.
""".trim(),
        exercise = Exercise(
            "Write a full brief for an agency working for a company in your niche, including 30/60/90-day expectations.",
            listOf("Complete brief", "Business outcome first", "Clear expectations", "Accountability built in"),
        ),
        template = "brief",
        sources = listOf("Andy Grove — High Output Management (task-relevant maturity)"),
        withAi = """
Agencies are restructuring around AI: production that took days now takes hours. Ask an agency to show how its fee splits between strategy, production and media management, and what it now automates. Pay for thinking, judgment and results; don't pay 2022 production rates for work its agents now do.
""".trim(),
        deeper = """
Managing agencies for results.

Choosing an agency: start with the outcome you need and the channel; shortlist two or three with proven results in similar companies (ask for references you can call); give each a short paid test or a strategy session on a real problem; choose based on thinking, the people who'll actually work on the account, and cultural fit — not the pitch deck.

Onboarding: share positioning, ICP, economics (max CAC, cost per opportunity targets), past results and data access. Agree the 30/60/90-day plan, the reporting format (one page on outcomes), meeting rhythm and how decisions are made.

The operating rhythm: a weekly or fortnightly check-in on the dashboard and blockers; a monthly review of results against targets and the plan for next month; a quarterly business review on strategy, team and contract.

What good client behaviour looks like: clear briefs, fast approvals, access to data and customers, honest feedback, and treating the agency as a partner. Agencies do their best work for clients who are decisive and transparent.

When results miss: separate causes (brief, client-side bottlenecks like landing pages or follow-up, agency execution, market changes). Agree a recovery plan with specific targets and dates. If the agency misses again on causes it controls, end the relationship professionally (see the Spar role-play) with a clean handover.

Contract terms that protect the client: accounts and assets in the client's name; data access; reasonable notice periods; clear scope and what costs extra; and the named senior people committed to the account.

Common mistakes: choosing on pitch quality; briefing on activities rather than outcomes; no access to raw data; tolerating team changes without notice; and blaming the agency for problems on the client's side.
""".trim(),
        breaks = """
Outcome-based agency management assumes the agency controls enough to move outcomes. If landing pages, offers, sales follow-up and pricing all sit with the client, holding the agency solely to pipeline is unfair. Split the outcomes: what the agency controls, what you control.

Changing agencies is expensive: ramp-up time, lost learning, creative restarts. Sometimes fixing the brief, the client's approvals and the agency team is better than moving.

And for small budgets, a good freelancer often beats an agency — less overhead, more senior attention. Choose the model by budget and need, not habit.
""".trim(),
    ),

    Lesson("mac2", "Honest measurement", 8, """
Perfect attribution doesn't exist. Pretending it does leads companies to cut the channels that create demand and over-fund the ones that only capture it.

Use a measurement stack:
- CRM source tracking: where each lead and opportunity came from, with clean definitions.
- Self-reported attribution: "How did you hear about us?" as an open field on forms and in sales calls. It catches word of mouth, podcasts, AI assistants and dark social.
- A simple multi-touch view to see which channels appear in journeys.
- Incrementality tests for big spend lines: switch spend off in a region or for a holdout group and compare.
- Marketing mix modelling only when spend and data are large enough.

Agree definitions with sales: what counts as a lead, a qualified lead, an opportunity, and sourced versus influenced pipeline. Most marketing–sales fights are definition fights.

Lead with leading indicators — meetings booked, pipeline created — because they let you steer. Revenue judges; it doesn't steer.

Be humble in reporting: show ranges and say what you don't know. Credibility comes from honesty, not false precision.
""".trim(),
        listOf(
            "Add self-reported attribution to every form and sales call.",
            "Run one or two incrementality tests a year on the largest spend lines; quarterly only where volume allows.",
            "Agree definitions with sales in writing.",
        ),
        listOf(
            QA("The CEO asks you to 'prove marketing works' and the agency offers a multi-touch attribution dashboard. What do you set up instead?", "A stack: CRM source for every deal, self-reported attribution on forms and calls, a simple multi-touch view, and incrementality tests on the biggest spend lines. Multi-touch alone just redistributes credit; it can't show what caused anything."),
            QA("The agency claims LinkedIn drives 40% of pipeline. You're spending \$40k a month there. How do you find out what it really drives?", "A holdout: pause or cut it in matched regions or segments for long enough to cover the sales cycle, and compare pipeline with the control. Attribution shows who touched the deal, not whether the spend caused it."),
            QA("Revenue is lagging but meetings are up 30%. How do leading and lagging indicators guide you?", "Leading indicators (meetings, pipeline) steer; lagging (revenue) judge — stay the course if leading indicators hold and the cycle explains the lag."),
            QA("Self-reported attribution says 30% of deals came from podcasts; the CRM says 2%. Which is right?", "Neither alone: they measure different things. Self-reported catches demand creation that tracking misses; tracking catches the capture touch. Use both, and test incrementally where spend is large."),
        ),
        example = """
Northline paused all paid social in two regions for ten weeks, plus four weeks after to catch lagged effects. Meta's own reporting credited paid social with 12% of revenue in those regions; revenue fell 6% versus comparable regions — so about half of what the platform claimed was incremental, matching the earlier prospecting test.
The waste concentrated in retargeting and in ads reaching past buyers. Decision: exclude past buyers from paid audiences, cut retargeting by two-thirds, keep prospecting at its current level, and run a prospecting-only holdout next quarter before touching it.

Elsewhere — Crewline (PE): honest measurement meant reconciling marketing's numbers with finance's. Pipeline by source was rebuilt so that won revenue matched the finance system to within 2% — the operating partner trusted nothing until it did. Only then did channel P&Ls drive budget decisions.
""".trim(),
        exercise = Exercise(
            "Design the measurement approach for a company in your niche: definitions to agree with sales, the attribution stack, and one incrementality test.",
            listOf("Clear definitions", "Appropriate stack for size", "Well-designed test", "Honest about limits"),
        ),
        sources = listOf("Les Binet & Peter Field — The Long and the Short of It", "Ronny Kohavi et al. — Trustworthy Online Controlled Experiments"),
        withAi = """
Self-reported attribution matters more now: buyers increasingly research in assistants that leave no trace in analytics. Add 'an AI assistant (which one?)' to the 'how did you hear about us?' options, and let an agent code the free-text answers monthly. Incrementality tests still need careful human design.
""".trim(),
        checked = "2026-12-12",
        deeper = """
Building an honest measurement system.

Layer 1 — CRM source data: original source, opportunity source and self-reported source on every opportunity (RevOps track). This is the base.

Layer 2 — Self-reported attribution: an open 'how did you hear about us?' field on demo forms and a question in discovery calls. Code the answers monthly into categories (podcast, LinkedIn post, referral, AI assistant, event). It reveals the demand creation that tracking misses.

Layer 3 — Simple multi-touch: a view of the touches before an opportunity (first touch, lead creation touch, opportunity creation touch). Useful for patterns; don't treat any model's credit split as truth.

Layer 4 — Incrementality tests: holdouts and on/off or geo tests for the biggest spend lines. Run one or two a year on the channels where decisions are largest. This is how you know what actually causes pipeline.

Layer 5 — Marketing mix modelling: only when spend is large and spread across many channels with enough history (usually larger companies). Otherwise, skip.

Reporting with humility: show pipeline and revenue by source using the CRM, add self-reported views alongside, and state what's uncertain. Make decisions on converging evidence (when several views agree) and on test results where you have them.

Leading indicators to steer between results: meetings with target accounts, opportunities created, stage conversion, share of known prospects, branded search. Agree which ones you'll watch for each bet and what level means it's on track.

Common mistakes: arguing about attribution models instead of making decisions; trusting platform-reported conversions; changing the measurement system every quarter; and having no incrementality evidence for the biggest budget line.
""".trim(),
        breaks = """
Incrementality tests need enough volume and a clean way to hold out: separate regions, audiences or time periods. Many small B2B companies can't run them cleanly; on/off tests with careful before/after comparison are the practical version — with honest caveats.

Marketing mix modelling is often sold to companies that don't have enough spend or data history. For most fractional clients, it's premature; simpler methods give better decisions.

And measurement humility can become an excuse for no accountability. 'Attribution is imperfect' is true, but you should still be able to show pipeline and revenue moving with your bets.
""".trim(),
    ),

    Lesson("mac6", "One dashboard, ten numbers", 6, """
A dashboard is a decision tool, not a data dump. If nobody changes a decision because of it, it's decoration.

Ten numbers at most, in a funnel order the CEO can read in a minute:
1–2. Demand: qualified leads or demos by source; pipeline created.
3–4. Conversion: lead → opportunity rate; win rate.
5–6. Economics: CAC payback; cost per opportunity by channel.
7–8. Velocity: sales cycle length; pipeline coverage for next quarter.
9–10. Retention: logo churn and NRR (or repeat rate for DTC).

Each number shows actual, target and trend, with one owner.

Review it weekly in the growth meeting: what moved, why, what we'll do. Thirty minutes is enough if the dashboard is clean.

Build it where the data lives (the CRM or a simple BI tool), automate the refresh, and use agents to draft the weekly commentary — but you write the conclusions.
""".trim(),
        listOf(
            "Cap the dashboard at ten numbers in funnel order.",
            "Show actual, target, trend and owner for each.",
            "Review it weekly; write the conclusions yourself.",
        ),
        listOf(
            QA("The CEO's dashboard is beautiful and has been for a year. Name one decision it changed. If you can't, what do you do?", "Rebuild it around decisions: ten numbers in funnel order, each with target, trend and owner, reviewed weekly with the decisions recorded. A dashboard that never changes a decision is decoration."),
            QA("The dashboard shows 'MQLs: 412'. The sales VP asks 'is that good?' What should have been next to it?", "The target, the trend and an owner — and ideally the downstream rate (MQL → opportunity) so nobody celebrates volume that doesn't convert."),
            QA("You can show the CEO ten numbers. Marketing wants eight of them to be channel metrics. How do you choose?", "Cover the whole engine in funnel order: demand, conversion, economics, velocity and retention — two each, at most. Channel detail lives one level down."),
            QA("The CEO's dashboard has 42 metrics and no one changes anything because of it. What do you do?", "Cut to ten numbers in funnel order, each with actual, target, trend and owner — and review them weekly with decisions recorded."),
        ),
        example = """
ShiftWell weekly dashboard (one screen): qualified demos this week 38 (target 40, ↑) · pipeline created this week $109k (↑) · demo→opp 38% (↑) · win rate 22% (→) · payback 12 mo (↓ good) · cost/opp partners $310, search $690 · cycle 41 days (↓) · coverage next quarter 3.4× (target 4×, ⚠) · churn 1.4%/mo (↓) · NRR 104% (↑ from 96%, target 105%).

Elsewhere — Northline (DTC): the ten numbers were different — new customers, new-customer CAC, first-order contribution, AOV, repeat rate (60/90-day), revenue per email recipient, return rate, MER, stock cover on top products, and NPS from post-purchase surveys.
""".trim(),
        exercise = Exercise(
            "Write the ten-number dashboard for a company in your niche with targets and an owner for each, and the one number you'd watch most closely right now.",
            listOf("Right ten numbers", "Targets and owners", "Funnel order", "Smart focus number"),
        ),
        sources = listOf("Andy Grove — High Output Management (indicators)"),
        withAi = """
Agents can maintain the dashboard and write the weekly commentary. Make sure numbers are correct at the source, and use the meeting time for decisions. Consider adding an AI-visibility number if AI assistants are now a meaningful research channel in your market.
""".trim(),
        deeper = """
Building the dashboard that runs the weekly growth meeting.

The ten numbers (adapt to the business model):
- Demand: qualified leads or demo requests; share from target accounts or ICP.
- Conversion: lead → opportunity; opportunity → won (win rate).
- Economics: cost per opportunity; CAC payback by main channel.
- Velocity: average sales cycle; pipeline created this period.
- Retention: logo churn or NRR; activation rate for new customers.
Each shows actual, target, trend (last 8–12 weeks) and an owner.

Design rules: funnel order from top to bottom; weekly for operating metrics, monthly for economics and retention; red/amber/green against targets; a short comment box for what changed. One page — if it doesn't fit, cut.

Data quality: automate from the CRM and ad platforms where possible, but check the underlying records monthly. Note any definition changes on the dashboard itself.

Running the weekly meeting with it (30–45 minutes): review the numbers (10 minutes, focus on what's off track); discuss blockers and decisions (20 minutes); confirm owners and next steps (5 minutes); record decisions in the log. The dashboard is the agenda.

The monthly and quarterly versions: monthly adds channel economics and bets' progress; quarterly adds cohort retention, efficiency trends and the board view.

Common mistakes: dashboards with dozens of metrics; no targets; vanity metrics (impressions, followers); numbers without owners; and a dashboard that's reviewed but never leads to a decision.
""".trim(),
        breaks = """
Ten numbers is a guide, not a rule. A PE board may require specific metrics; a company in crisis may need three. The test is whether each number changes decisions.

Automated dashboards can hide broken data behind clean charts. Spot-check the underlying records regularly, especially after any tool change.

And dashboards drive behaviour. A team measured only on demos will find ways to raise demos, including low-quality ones. Pair volume metrics with quality metrics.
""".trim(),
    ),

    Lesson("mac3", "Cadence", 6, """
Cadence is how a fractional CMO is present on the days they're absent.

Weekly (30–45 min): the dashboard, progress on each bet, blockers with owners and dates. Decisions recorded.

Monthly (60–90 min): results against plan, what to reallocate (money and people), experiments to start or stop.

Quarterly (half day): strategy review, the next quarter's bets, budget, and the board narrative.

Plus: a weekly CEO one-to-one, and short written updates on the days you're not there.

Keep a decision log in a shared document: what was decided, why, by whom, when to revisit. It prevents re-arguing old decisions and makes your reasoning visible.

Good cadence turns a part-time leader into a full-time influence. Without it, you're a consultant who visits.
""".trim(),
        listOf(
            "Install the weekly growth meeting in your first two weeks.",
            "Keep a shared decision log.",
            "Send a short written update on days you're not there.",
        ),
        listOf(
            QA("Every meeting covers everything. How do you split the weekly, monthly and quarterly rhythm?", "Weekly: dashboard and blockers. Monthly: results vs plan and reallocation. Quarterly: strategy, bets, budget and the board story."),
            QA("You've agreed a channel bet in the monthly review; two weeks later the same debate starts again in Slack. What do you do?", "Point to the decision log entry — what was decided, why, by whom and the revisit date — and decline to reopen it before then unless new evidence meets the criteria you set."),
            QA("You're in the client two days a week. Why does cadence matter even more for you?", "It keeps execution moving on the days you're absent."),
            QA("You're with the client one day a week and decisions stall between visits. What do you install?", "A written weekly update and a decision log, owners with authority to decide inside agreed limits, and a fixed weekly meeting even when you're remote. Cadence keeps the work moving on the days you're absent."),
            QA("The team's quarterly goals keep slipping until the last two weeks. What rhythm helps?", "Two-week sprints with a retrospective and planning session every other Friday: commit to outcomes, celebrate wins, collect problems, vote on fixes."),
        ),
        example = """
Monday growth meeting (40 min): dashboard (10) · bets: partners, search, homepage (15) · blockers (10) · decisions read back (5).
Decision log entry: "12 Feb — stop webinar series. Why: 2 deals in 4 months, ~1 day/week effort. Owner: Sara. Revisit: Q3 if partner co-webinars request it."

Elsewhere — Crewline (PE): cadence included the fund's rhythm — a monthly KPI pack to the operating partner by the 10th working day, a quarterly board meeting, and a monthly value-creation-plan review. The weekly growth meeting fed all three, so nobody built reports twice.
""".trim(),
        exercise = Exercise(
            "Design the weekly, monthly and quarterly cadence for a client in your niche, with agendas, attendees and one example decision-log entry.",
            listOf("Complete rhythm", "Focused agendas", "Right attendees", "Good decision-log entry"),
        ),
        sources = listOf("Patrick Lencioni — Death by Meeting"),
        withAi = """
Agents can draft the weekly written update and keep the decision log from meeting transcripts, so the cadence costs less to run. Check the log they write: models summarise a discussion as a decision when nobody actually decided. Read back the decisions at the end of each meeting, as before.
""".trim(),
        deeper = """
Installing the operating cadence in a client.

Weekly growth meeting (30–45 minutes): marketing owners, sales leader, sometimes the CEO. Dashboard, blockers, decisions. Ends with the decision log read back.

Monthly review (60–90 minutes) with the CEO and leadership: results against plan, what worked and didn't, budget reallocation, progress on bets, risks. Prepared as a short written memo sent a day ahead (see the executive communication lesson in Delivery).

Quarterly planning (half day): revisit the diagnosis and strategy, choose next quarter's bets, set targets and budget, review team and agencies, prepare the board story.

Annual planning: the plan and budget for the year, built from the reverse funnel and strategy.

Written over spoken where possible. A weekly three-line update per bet (progress, risk, decision needed) can replace status meetings. Written memos make thinking clearer and give absent people the same information.

The decision log: date, decision, reasoning, owner, revisit date. Keep it in a shared document; read decisions back at the end of meetings; review it monthly. It's also invaluable when you hand over.

Making cadence survive your absence: owners run the weekly meeting on days you're not there; templates and the dashboard are standard; the CEO knows where to find status without asking you.

Common mistakes: too many meetings; meetings without decisions; status updates read aloud instead of written; and cadence that collapses when the fractional is away.

Two-week sprints inside the quarter. A quarter is long enough for a team to drift. Break the quarter's goals into two-week sprints: each person commits to specific outcomes for the next two weeks, and nothing new is added mid-sprint unless something truly urgent happens. Every other Friday, run a short retrospective and planning session: each person shares a few wins (celebrate them), then what didn't go well (collect, don't solve yet), then the team proposes and votes on the few actions that would most improve the next sprint, and finally everyone sets their outcomes for the next two weeks. It builds momentum, surfaces problems early and trains people to predict their own progress.

Build the quarterly plan to about 80% yourself, then finish it with the team. Arriving with a mostly-built plan means it rests on your judgment; leaving room for the team to challenge and add means they own it. The test that it worked: wake anyone on the team at 3am and they can say exactly what they're responsible for delivering this quarter.

Work in public. Remote, part-time leaders miss the hallway. Set up the team's chat so work happens in visible channels rather than private messages: an announcements channel, a team channel, channels per project or channel (paid, SEO), channels for individual specialists so anyone can see what's been asked of them, and a live feed of new leads with their source and offer — which doubles as an early warning when tracking breaks ('no leads since 9am?'). You'll pick up context, spot problems and find campaign ideas without being in the building.
""".trim(),
        breaks = """
Cadence can turn into meeting overload, especially for a part-time leader. If a meeting doesn't produce decisions, cut it or shorten it; written updates often replace status meetings.

In very small teams (one marketer and you), a weekly 30-minute session and a shared document may be all the cadence needed. Don't import big-company rituals.

And a decision log only works if people use it. Keep it short, make it the first thing read in the monthly meeting, and record reversals as openly as decisions.
""".trim(),
    ),

    Lesson("mac7", "Aligning marketing and sales", 7, """
Most growth problems sit at the boundary between marketing and sales: leads that sales ignores, opportunities marketing never hears about, and two teams blaming each other.

Fix it with agreements, not speeches:
- Shared definitions of each stage (lead, qualified lead, opportunity), written down.
- A service-level agreement (SLA): marketing commits to a volume of qualified leads; sales commits to follow-up speed (for example, within an hour for demo requests) and to a minimum number of attempts.
- A clean handoff: what information passes, how, and who owns the lead at each moment.
- A feedback loop: sales marks why leads are disqualified, and marketing reviews the reasons weekly.
- One shared revenue goal, with pipeline targets by source.

Speed to lead is often the cheapest win in a company. Prospects who request a demo cool quickly; a reply within minutes rather than days changes conversion dramatically.

Sit in on sales calls regularly — live on video or through the recordings, which works just as well remotely. It's the fastest way to learn what customers actually say, and it builds trust with the sales team.
""".trim(),
        listOf(
            "Write shared stage definitions and an SLA with sales.",
            "Measure speed to lead and fix it first.",
            "Listen to sales calls every week.",
        ),
        listOf(
            QA("Marketing and sales blame each other for missed pipeline. What does an SLA commit each side to?", "Marketing to a volume of qualified leads; sales to follow-up speed and a number of attempts."),
            QA("Leads wait two days for a response and the CEO wants more ad spend. What's the cheaper win, and how do you prove it?", "Speed to lead: route and respond within minutes for top-fit leads. Prove it by measuring demo-request-to-meeting-held rate before and after (or in alternating weeks)."),
            QA("You need the exact words clinic managers use for their problem by Friday. What do you do?", "Sit in on five sales calls and read ten recent call transcripts. Buyers' own words are already being spoken to your client's sales team every day."),
            QA("Marketing and sales disagree on lead quality every week. What do you put in place first?", "Written stage definitions and an SLA on both sides, plus a disqualification-reason field reviewed weekly — most fights are definition fights."),
        ),
        example = """
ShiftWell SLA: marketing delivers 30 qualified demo requests/month (5+ practitioners). Sales calls each within 1 business hour, 6 attempts over 10 days, and records a disqualification reason. Weekly 15-minute review of disqualified leads.
Result after 6 weeks: median response time 2 days → 47 minutes; demo → opportunity 30% → 38%.

Elsewhere — a services firm (40-person accounting practice): 'sales' was the partners. The SLA was adapted: marketing delivers qualified enquiries from owner-managed businesses over a set size; a partner calls within one working day and records the outcome; a monthly review of lost enquiries. Partners' follow-up time went from a week to a day, and new-client wins rose 30%.
""".trim(),
        exercise = Exercise(
            "Write a marketing–sales agreement for a company in your niche: definitions, the SLA on both sides, the handoff, and the feedback loop.",
            listOf("Clear definitions", "Balanced SLA", "Practical handoff", "Real feedback loop"),
        ),
        sources = listOf("Jacco van der Kooij — Blueprints for a SaaS Sales Organization", "Aaron Ross — Predictable Revenue"),
        withAi = """
AI assistants can respond to inbound requests instantly and book meetings — the fastest fix for speed to lead. But faster handoffs don't create alignment: sales and marketing still need shared definitions and an SLA. Disclose that the assistant is automated and hand off to a person as soon as the lead is qualified.
""".trim(),
        deeper = """
Aligning marketing and sales, step by step.

1. Agree definitions: lead, qualified lead, opportunity, and what each stage means (RevOps track). Write them down and get sign-off from both leaders and the CEO.
2. Write the SLA: marketing commits to a volume of qualified leads or opportunities per month (by segment); sales commits to response time by lead type, number and pattern of follow-up attempts, and recording outcomes (accepted, rejected with reason, opportunity created).
3. Install the feedback loop: weekly review of rejected leads and reasons, monthly review of SLA performance on both sides, quarterly review of definitions.
4. Share one dashboard and one pipeline number.
5. Spend time together: marketing joins sales calls and pipeline meetings; sales joins campaign planning and reviews content.

Speed to lead in practice: route instantly (RevOps track), offer instant booking for qualified requests, alert reps in real time, and report median and 90th-percentile response times by rep weekly.

What marketing gives sales beyond leads: the pitch narrative, battlecards, objection handling, proof, sequences and content for each stage, and intelligence from campaigns (which accounts are engaging). What sales gives marketing: call insights, loss reasons, feedback on lead quality and content.

Compensation and incentives: if sales is paid only on closed revenue and marketing only on lead volume, conflict is built in. Push for shared metrics (qualified pipeline, revenue) and make lead quality part of marketing's goals.

Common mistakes: undefined stages; SLAs with no enforcement; marketing measured on volume alone; no shared meeting; and treating misalignment as a personality issue rather than a system issue.
""".trim(),
        breaks = """
SLAs need enforcement and capacity. If sales is short of reps, a one-hour SLA is fiction; fix capacity (or routing to self-serve) before promising speed.

Speed to lead matters most for inbound, high-intent requests. For webinar sign-ups or content downloads, immediate sales calls can feel intrusive and backfire.

And sitting in on calls is valuable, but don't use it to second-guess reps publicly. Share what you learn as insight for messaging, not as criticism of selling.
""".trim(),
    ),
))
