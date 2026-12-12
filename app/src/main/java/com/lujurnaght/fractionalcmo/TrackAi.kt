package com.lujurnaght.fractionalcmo

/** Track: Irreplaceable. The edge when execution is nearly free. */
val AI_TRACK = Track("ai", "Irreplaceable", "What AI takes, what it can't, your agent stack, your moat, and judgment as practice.", listOf(

    Lesson("ai1", "What AI takes, and what it can't", 7, """
AI is collapsing the cost of execution: first drafts, research, analysis, ad variations, reporting, translation, design options. Anyone who sells production by the hour is being repriced.

What it doesn't own:
- Accountability: someone has to be responsible for the number and answer to the board.
- Judgment under ambiguity: choosing what to do with incomplete, conflicting data and real stakes.
- Taste: knowing what's good, what's on-brand, what will land with this audience.
- Trust: the CEO's confidence, built over months.
- Organisational influence: getting people to change how they work.
- Access: relationships with buyers, partners and investors.

Your value moves from producing to deciding, directing and being accountable. Say so in how you sell: you're not cheaper because AI does the work — you're more valuable because you deliver a team's output with a CMO's judgment.

Audit your own offer: list everything you do, mark what AI could do well tomorrow, and move your time and your positioning away from it.
""".trim(),
        listOf(
            "Sell decisions and accountability, not output.",
            "Audit your offer for what AI could do tomorrow.",
            "Position AI as leverage, not as a discount.",
        ),
        listOf(
            QA("A prospect asks what you do that their AI tools can't. Give a concrete answer.", "Own the number and be accountable for it, make trade-offs with real stakes and incomplete information, judge what's good, earn the CEO's trust, move the team to work differently, and open doors through relationships."),
            QA("You spend 60% of your client time producing decks and reports. Where should that time go as AI takes over production?", "To deciding, directing and being accountable: the CEO relationship, choosing among options, leading people and agents, and judging output."),
            QA("A prospect says, 'Why pay a fractional CMO when AI can write our plan?' Your answer?", "AI can draft a plan; it can't own the number, make trade-offs with real stakes, earn the CEO's trust, or get the team to change how they work. You deliver a team's output with accountable judgment."),
        ),
        example = """
Your old offer line: "Strategy, content, campaigns and reporting."
New line: "I own your pipeline number. I make the calls on positioning, channels and budget, lead your team and agents to execute, and answer for the results to you and your board."

Elsewhere — Northline (DTC): AI took over creative variant production (dozens of ad variations a week from customer quotes), product description drafts, and review mining. What stayed human: deciding which customer segment to build for, which creative was on-brand, and telling the founder that doubling spend would lose money.
""".trim(),
        exercise = Exercise(
            "List everything in your offer. Mark what AI could do well within a year, and rewrite your offer line around what it can't.",
            listOf("Honest audit", "Clear AI-proof elements", "Sharper offer line", "Still sellable"),
        ),
        sources = listOf("Ajay Agrawal, Joshua Gans & Avi Goldfarb — Prediction Machines"),
        checked = "2026-12-12",
        deeper = """
Re-auditing your offer every six months.

1. List every activity in a typical month with a client, with hours.
2. For each, ask: could an agent workflow do 80% of this well today, with my review? Be honest — research briefs, first drafts, reporting commentary, variant production and data preparation usually qualify in 2026.
3. Move that work to workflows (Run an agent stack) and reinvest the time in the parts AI doesn't own: decisions, the CEO relationship, the team, cross-functional influence, buyer and partner relationships.
4. Update how you sell: 'a CMO's judgment with a team's output', with examples of what your workflows deliver for clients.

The repricing risk. Clients increasingly know what AI can produce. If your proposals describe deliverables (a plan document, content calendars, reports), they'll be compared with what an agent can generate in an afternoon. Describe outcomes and ownership instead: the number you own, the decisions you'll make, the team you'll build.

What stays scarce. Buyers' trust in a person who's accountable; the ability to make a CEO change their mind; knowing which of ten plausible plans fits this company's people, cash and timing; and relationships with buyers, partners and investors. These become more valuable as everything else gets cheaper.

Using AI to be more of a CMO, not less: faster diagnostics (more evidence in less time), more options considered before deciding, better-prepared board meetings, and more time with customers and the team.

Common mistakes: hiding AI use from clients (be open about it and about your review); competing on production volume; and assuming your judgment can't be improved by AI-assisted research and challenge.
""".trim(),
        breaks = """
The line between what AI can and can't do moves fast. Parts of 'judgment under ambiguity' — synthesising research, generating options, stress-testing plans — are increasingly AI-assisted. Re-audit your offer every six months, not once.

Positioning yourself as 'AI-proof' can sound defensive. Clients care about outcomes; show how you use AI to deliver more, faster, rather than arguing about what it can't do.

And some clients will reasonably choose cheaper AI-heavy options for execution-heavy needs. That's not a threat to a CMO who sells decisions — but it is to one who sells production.
""".trim(),
    ),

    Lesson("ai2", "Run an agent stack", 8, """
By late 2026 the question for marketing leaders isn't whether to use AI, it's how to redesign the work around it. BCG's 2026 survey of 300 CMOs found the leaders deploying agents across whole workflows — strategy development, insights, briefing, content creation, activation and optimisation — and pairing them with human oversight rather than letting them run unattended. Salesforce's tenth State of Marketing report found most marketing organisations use AI in some form, but only a small minority run genuinely agentic workflows yet. That gap is your opportunity: a fractional CMO who can install working agent workflows delivers like a team.

What an agent workflow is: a defined job with inputs, steps, tools it can use (search, the CRM, analytics, a document store), a human review gate, and a log of what it did. It is not a chat window you type into when you remember.

Core workflows for a fractional CMO:
- Research: account and market briefs with triggers; competitor tracking from websites, pricing pages, job posts and reviews.
- Customer insight: turning call recordings, interviews and reviews into pains, quotes, objections and buying triggers, refreshed weekly.
- Content operations: drafts from your outlines and the client's voice guide; repurposing one strong asset into many formats; checking every page against the messaging hierarchy.
- Creative production: variants per angle for paid social and search, briefed from customer language.
- Reporting: pulling the ten numbers, flagging anomalies and drafting commentary for your review.
- Outreach research: first-pass account research and draft first lines — reviewed before anything is sent (see the outbound lesson).

Design principles:
- Data first. The constraint on most agent work in 2026 is access to clean, connected data, not model quality. Fix CRM fields, naming and access before automating on top of them.
- Human gates where judgment or reputation is at stake: anything customer-facing, anything with numbers going to the CEO or board, anything that commits money.
- Evaluation: keep a small set of test inputs with known good outputs for each workflow and re-run them when models or prompts change.
- Documentation: inputs, steps, tools, review checklist and owner for each workflow — so it's repeatable, teachable to the client's team, and part of your method.
- Confidentiality: agree in writing what client data may go into which tools, with data-processing terms and no-training clauses from the vendors.
- Security: agents that read web pages, emails or reviews can be hijacked by instructions hidden in that text (prompt injection). Give each agent the least access it needs, never let one send, publish or spend without a human gate, set spending caps, and keep logs of what it did.

Measure it like any investment: hours saved, cycle time (brief to live), output quality against your checklist, and — the real test — whether the bets move faster.
""".trim(),
        listOf(
            "Build, test and document one workflow a month; retire any that don't earn their upkeep.",
            "Own inputs, review outputs, verify facts.",
            "Agree with each client what data can go into which tools.",
        ),
        listOf(
            QA("Your agents produce off-brand, generic output. What's your role in fixing it?", "Own the inputs — strategy, voice, data, briefs — and review the outputs."),
            QA("You've built a great agent workflow for one client. Why write it down before moving on?", "So it's repeatable, testable when models change, teachable to the client's team, and part of your method — an undocumented workflow is a one-off."),
            QA("A client's call recordings would make your insight agent much better. What must you agree first?", "In writing: what data may go into which tools, under what vendor terms (data processing, no training), who can access the outputs, and how long data is kept."),
            QA("An agent drafts a competitor brief with a confident claim about the competitor's pricing. What do you do before using it?", "Verify against a primary source. Agents invent plausible facts; one wrong claim in front of a CEO costs more credibility than the time saved."),
        ),
        example = """
Workflow: "Call → insights". Input: sales call transcript + the messaging hierarchy. Output: pains (with exact quotes), objections, competitors mentioned, messaging gaps. Review checklist: quotes verbatim? anything misattributed? Weekly: 15 calls processed in 20 minutes instead of 5 hours — and the quotes feed the homepage and ads.

Elsewhere — a PE workflow: "channel P&L builder". Inputs: 24 months of spend exports, CRM opportunities with source, finance revenue. Steps: clean, map spend to channels, join pipeline and won revenue, compute payback. Output: a first-draft channel P&L in a day instead of a week. Review: reconcile won revenue with finance to within 2% before anyone sees it.
""".trim(),
        exercise = Exercise(
            "Design one agent workflow you'd use with clients in your niche: inputs, steps, output, review checklist, and the time it saves.",
            listOf("Valuable use case", "Clear inputs and outputs", "Real review step", "Realistic time saving"),
        ),
        template = "agentspec",
        sources = listOf("BCG — How CMOs are Moving Agentic Marketing from Illusion to Reality (2026)", "Salesforce — State of Marketing, 10th edition", "Supermetrics — 2026 Marketing Data Report"),
        checked = "2026-12-12",
        breaks = """
Client data rules can be strict: some contracts forbid any client data in third-party AI tools; regulated industries (health, finance) have specific requirements. Agree in writing what's allowed before building workflows on client data.

Agent stacks need maintenance: models change, tools change, prompts drift. Budget time to re-test workflows, or they'll quietly degrade.

And automation can remove the learning. If you never read the call transcripts yourself, you lose the feel for the customer that makes your judgment valuable. Keep some raw exposure.
""".trim(),
    ),

    Lesson("ai4", "AI in the client's marketing", 8, """
Every client will ask what to do about AI. A top CMO answers with an operating plan, not a list of tools.

Where the market is: most marketing teams now use AI somewhere; far fewer have redesigned workflows around agents, and many report that integration is unfinished. BCG's 2026 CMO research describes the shift as a reset of the marketing operating model — and expects agencies to carry less of the creative and media work as companies bring agent-assisted production in-house. Meanwhile buyers have changed how they research (AI assistants now shape B2B shortlists), so AI affects both how marketing works and how customers find you.

A practical client AI plan has five parts:
1. Use cases tied to the plan's bets. Pick two or three where speed or scale clearly helps: customer insight from calls and reviews, creative variants for the core paid channel, lifecycle and outbound research, reporting. Avoid AI projects with no link to a commercial number.
2. Data foundations. Clean CRM fields, consistent naming, connected analytics, a voice and messaging guide the tools can use. Without these, agents produce confident nonsense.
3. Governance. What data may go where; review rules for customer-facing output; disclosure where rules require it; who approves new tools. Get legal input for regulated industries.
4. People and skills. Train the team to brief, review and improve AI output; redefine roles so people own outcomes and quality rather than production volume; decide what stays in-house and what agencies still do.
5. Measurement. Output (volume, speed), quality (review pass rate, brand consistency), and outcomes (conversion, pipeline, cost per opportunity) — compared with the pre-AI baseline.

The strategic layer: how buyers in this market use AI assistants and agents to research and choose, and what that means for positioning, content, reviews and channels (see "Search after AI" and "When the buyer is an AI agent").

Risks to manage: generic content that erodes the brand; published errors; privacy breaches; over-automation of conversations buyers want with humans; and spending on tools before fixing the data and the process.
""".trim(),
        listOf(
            "Pick two or three AI use cases tied to the plan.",
            "Set quality and review rules before scaling.",
            "Address how buyers use AI to choose, not just how the team uses it.",
        ),
        listOf(
            QA("A client asks where to start with AI in marketing. What do you pick first, and how?", "Two or three use cases tied to the plan's bets — e.g. customer insight from call recordings for the positioning bet, creative variants for the paid bet — each with an owner, a review step and a measure. Not a tool-buying spree."),
            QA("The client wants to automate all content with AI. Which risk do you address first, and why?", "Usually data and readiness: spending on tools before the CRM, definitions and access are fixed. Then generic content, published errors, privacy and over-automation. A great tool on bad data produces confident nonsense."),
            QA("A client wants to publish 200 AI-written blog posts next month. Your advice?", "Don't: generic, unedited content erodes the brand and rarely ranks or gets cited. Pick a few high-intent topics, add original data and expertise, and set review rules."),
        ),
        example = """
ShiftWell AI plan: (1) call-transcript insights feeding messaging; (2) comparison and use-case page drafts, edited by Sara and checked against facts; (3) personalised first lines for partner-sourced accounts. Rules: no customer data in public tools; every published fact verified; the brand voice guide attached to every prompt.

Elsewhere — Crewline: the AI plan included a customer-facing assistant for support questions about scheduling and compliance certificates, limited to answers from the help centre with a human handoff. Deflection rose to 31% of tickets; the rule that made it safe was 'no answer without a cited help article'.
""".trim(),
        exercise = Exercise(
            "Write a one-page AI plan for a client in your niche: three use cases tied to their goals, the rules, and how you'll measure value.",
            listOf("Use cases tied to goals", "Real governance rules", "Measurable", "Balanced, not hype"),
        ),
        sources = listOf("BCG — How CMOs are Moving Agentic Marketing from Illusion to Reality (2026)", "BCG & Global Marketing and Media Alliance — CMO survey on agentic AI (2026)", "Salesforce — State of Marketing, 10th edition"),
        checked = "2026-12-12",
        breaks = """
Some clients are behind and some are ahead. A company with no data, no documented brand voice and no processes will get little from AI until those foundations exist; a technically sophisticated client may already be ahead of your advice. Calibrate to where they are.

Regulation of AI use (disclosure, data protection, sector rules) varies and is changing. Flag legal review for customer-facing uses.

And don't let AI become the strategy. 'Use AI' is a capability, not a plan; it should serve the bets, not replace them.
""".trim(),
    ),

    Lesson("ai5", "Building your moat", 7, """
When execution is cheap, your moat is what others can't easily copy.

Five sources of a durable edge:
1. A named method: your diagnostic and 90-day approach, with a name and a simple visual. Methods are teachable, sellable and memorable.
2. Proprietary data: benchmarks from every engagement in your niche (conversion rates, CAC by channel, cycle lengths), anonymised. After ten clients, you know what "normal" looks like better than anyone.
3. Proof: case studies in one niche that make you the obvious choice.
4. Relationships: founders, investors, partners and other fractionals who know and refer you.
5. Reputation: a body of public thinking — posts, talks, a newsletter — tied to your niche.

All five compound. Each engagement should add to them: a refined method, new benchmarks, a case study, new relationships, new content.

Review your moat every quarter: what did each client add? If the answer is "only revenue", you're renting your time instead of building a business.
""".trim(),
        listOf(
            "Name your method and draw it simply.",
            "Collect anonymised benchmarks from every engagement.",
            "Review what each client added to your moat every quarter.",
        ),
        listOf(
            QA("After two years, why would a client choose you over a cheaper fractional with AI tools? What should you have built?", "A named method, proprietary benchmarks, proof (case studies with numbers), relationships with referrers, and a reputation in the niche. Each engagement should add to at least two."),
            QA("A client asks why you collect anonymised numbers from every engagement. Your answer?", "So you can tell them what 'normal' looks like for companies like theirs — where they're behind and what's possible. It's the most valuable thing a niche specialist can bring, and it's permissioned and aggregated."),
            QA("After a year, every client has added revenue but nothing else to your practice. What's the risk?", "You're renting time, not building a moat: no refined method, benchmarks, case studies, relationships or reputation compounding. Make each engagement add at least two."),
        ),
        example = """
Method: "The Pipeline Reset — Diagnose (3 weeks) · Focus (30 days) · Install (60 days)".
Benchmarks after 8 SaaS clients (n=8 — shown on every slide): median demo → opportunity 31%; partner-sourced deals close 1.7× faster; speed-to-lead under 1 hour is associated with a demo → opp rate 9 points higher. Directional until the sample grows; never published as 'industry' figures.
That benchmark sheet becomes posts, a talk, and a slide in every proposal.

Elsewhere — a PE-focused moat: a named method ("Commercial 100"), benchmarks from 14 PE-backed companies (median price realisation 74% of list; median share of marketing spend with no measurable pipeline 19%), and relationships with five operating partners who refer portfolio companies.
""".trim(),
        exercise = Exercise(
            "Name your method with its phases, list five benchmarks you'll collect from every client, and describe how each engagement will add to your moat.",
            listOf("Memorable, coherent method", "Useful benchmarks", "Compounding plan", "Niche-specific"),
        ),
        sources = listOf("David C. Baker — The Business of Expertise", "Blair Enns — The Win Without Pitching Manifesto"),
        checked = "2026-12-12",
        deeper = """
Building your moat deliberately, one engagement at a time.

After every engagement (or every quarter for long ones), add to at least two of these:
- Method: refine your diagnostic and operating templates with what you learned; update the playbook.
- Data: add the client's anonymised numbers to your benchmarks (conversion rates, cost per opportunity, price realisation, payback) with consistent definitions.
- Proof: a case study, testimonial or reference.
- Relationships: the CEO, the team, the investors and partners you met — stay in touch.
- Reputation: a talk, post or article built on what you learned (anonymised).

Benchmarks as a product. With data from ten or more similar companies, you can tell a new client what 'normal' looks like at their stage — and where they're off. That's valuable in sales conversations, diagnostics and content. Keep definitions consistent, sample sizes visible, and identities protected (Scaling track: conflicts and confidentiality).

A named method. A simple, memorable name for your approach (and for your diagnostic) makes you easier to remember, refer and buy. The substance behind it must keep improving.

Why this matters more with AI: generic knowledge is available to everyone, instantly. What can't be copied is your specific evidence, your track record, your relationships and the judgment built from many similar situations.

Reviewing your moat yearly: what do clients say they hired you for? What do referrers say about you? What would a competitor need to replicate your position? Invest in the weakest part.

Common mistakes: treating each client as a one-off; not recording data consistently; case studies left unwritten; and relationships that fade after the engagement ends.
""".trim(),
        breaks = """
Benchmarks from a handful of clients can mislead — small samples, different definitions. Publish them only when you have enough companies and state the sample size and definitions.

A named method can become rigid branding that clients see through. The name helps memory; the substance must keep improving.

And moats protect a business, but they aren't the goal for everyone. A fractional who wants a calm three-client practice may need relationships and proof more than proprietary data — build the parts of the moat that serve the business you want.
""".trim(),
    ),

    Lesson("ai3", "Taste and judgment as practice", 7, """
Taste and judgment are skills, and skills are trained.

Taste is trained by exposure and critique: study great campaigns, positioning and pages in and beyond your niche; write short teardowns (what works, what doesn't, what you'd change); keep a swipe file of the best examples.

Judgment is trained by prediction and feedback. Annie Duke's idea: treat decisions as bets. Before a decision, write what you expect and how confident you are. Later, score it. Over time you learn where your intuition is reliable and where it isn't — and you separate the quality of a decision from the luck of its outcome.

Deliberate practice beats experience alone: specific exercises, immediate feedback, and pushing at the edge of your ability. That's what the sparring, daily cases and graded exercises in this app are for. Treat each one like a real client hour: decide, commit, then read the elite answer and note what you missed.

Keep a judgment journal: the decision, your reasoning, your prediction and confidence, the outcome, the lesson. Review it monthly. It's the most honest coach you'll ever have.
""".trim(),
        listOf(
            "One teardown a week.",
            "Keep a judgment journal with predictions and confidence.",
            "Treat each spar and case like a real client hour.",
        ),
        listOf(
            QA("You want sharper creative judgment, but you mostly see your own clients' work. How do you train it?", "Exposure and critique: weekly teardowns of strong and weak work in and outside your niche, a swipe file with notes on why something works, and judging work before you see the results."),
            QA("You trust your gut on channel bets. How do you find out whether it's any good?", "Write predictions with confidence levels and a measurable outcome, then score them. Over a year, see whether your 70% calls come true about 70% of the time."),
            QA("A well-reasoned bet failed. Was it a bad decision?", "Not necessarily — luck separates decision quality from outcome; judge the decision by the information and reasoning at the time."),
            QA("Your journal shows that calls you made at 80% confidence came true only 55% of the time. What do you change?", "You're overconfident. Lower your stated confidence on similar calls, look for the shared mistake in the misses (data you trusted, base rates you ignored), and make smaller, reversible bets until calibration improves."),
        ),
        example = """
Journal entry: "12 Feb — Predict: moving 40% of search budget to partners raises pipeline at least 20% within 60 days. Confidence 70%. Reasoning: partner-sourced deals close 1.7× faster in my benchmarks."
Review 12 April: pipeline +14%, partner share 33%. Correct direction, slower than expected — partner onboarding took longer. Lesson: add 3–4 weeks for partner ramp in future forecasts.

Elsewhere — a judgment journal entry from Northline: "Predict: excluding past buyers from prospecting will cut platform-reported ROAS by about 20% but raise new-customer count at similar spend. Confidence 75%." Review at 60 days: platform ROAS −24%; new customers +18%; blended contribution up. Lesson: platform ROAS is the wrong scoreboard for prospecting.
""".trim(),
        exercise = Exercise(
            "Write a teardown of one company's homepage in your niche (what works, what doesn't, what you'd change) and one judgment-journal prediction about it.",
            listOf("Sharp observations", "Actionable changes", "Clear prediction with confidence", "Taste evident"),
        ),
        sources = listOf("Annie Duke — Thinking in Bets", "Anders Ericsson & Robert Pool — Peak"),
        checked = "2026-12-12",
        deeper = """
A weekly practice routine for judgment and taste (about two hours).

1. Predictions (20 minutes): write two or three predictions about live decisions — a test result, a deal outcome, a channel's performance next month — with a confidence level and your reasoning. Review last month's predictions: were you calibrated (do your 70% predictions come true about 70% of the time)?
2. Teardowns (30 minutes): analyse one piece of marketing in your niche (a homepage, a campaign, a launch, a pricing page) against the frameworks you use. What works, what doesn't, what would you change, and why?
3. Swipe file (15 minutes): save examples that impressed you, with a note on why.
4. Case practice (30 minutes): one daily case or sparring session in this app, then compare your answer with the elite answer and note the gap.
5. Real feedback (as available): ask a client, a peer or a mentor for blunt feedback on one decision or document.

Decisions as bets. Annie Duke's idea: judge decisions by the quality of the reasoning and information at the time, not by outcomes alone. Over many decisions, good reasoning wins; in single cases, luck can mislead. Record your reasoning so you can tell the difference later.

Learning from outcomes properly: when a bet works or fails, ask what you knew, what you could have known, how you reasoned, and what luck did. Change your approach only for lessons that hold beyond this case.

Taste in a niche: study the best work in your clients' categories and in adjacent ones. Taste develops from exposure plus critique — looking closely and explaining why something works.

Common mistakes: practising only what's comfortable; never checking predictions; learning from single outcomes; and confusing confidence with calibration.
""".trim(),
        breaks = """
Prediction journals work only with honest recording before outcomes are known. Writing predictions after the fact, or vaguely ('this might help'), teaches nothing. Be specific and dated.

Taste trained on award-winning work can drift away from what your buyers respond to. Balance the swipe file with evidence of what actually worked in your niche.

And deliberate practice in an app is a simulation. The AI panel's 'elite answer' is a good model, not the truth; compare it with real outcomes and real mentors' feedback when you can.
""".trim(),
    ),

    Lesson("ai6", "AI in outbound and sales: what actually works", 8, """
Outbound is where AI promised the most and where the backlash came fastest. The first generation of autonomous "AI SDRs" multiplied volume — and buyers noticed. In an April 2026 analysis of 100,000 paired cold emails, Digital Applied — an agency that sells AI outbound services, so read it as vendor data — found positive replies of about 2.1% for human-written emails against 1.4% for AI-written ones, and AI copy flagged as spam far more often. Many teams abandoned their first AI SDR tools within months over poor results, damaged domains or compliance worries.

But the picture isn't simply "AI doesn't work". Hybrid setups — AI doing research, list-building and drafting, humans handling relevance checks and conversations — have cut the cost per qualified opportunity sharply in several datasets (the same agency's 2026 data found it roughly halved, from about $487 to about $224 — vendor figures, but the direction matches practitioners' reports). And some companies report strong results from AI agents running narrow, well-defined jobs with heavy human attention: re-engaging lapsed customers, following up inbound leads, recovering ghosted deals.

Where AI helps:
- Signals and lists: finding accounts with real triggers (hiring, funding, technology changes, engagement with your content).
- Research: account and buying-committee briefs in minutes instead of an hour.
- Drafting: first versions of notes and follow-ups for a human to sharpen.
- Inbound speed: instant, accurate responses and booking for inbound leads, with clear handoff to people.
- Re-engagement: lapsed customers, old opportunities, webinar attendees — where there's an existing relationship.
- Coaching: call analysis and feedback that makes human sellers better.

Where it backfires:
- Named-account, senior-buyer outreach: analyses consistently find AI reply rates collapse on C-level and named-account work, where relevance and credibility matter most.
- Volume for its own sake: more sends into crowded inboxes lowers reply rates for everyone and damages domains.
- Unreviewed facts: one invented detail about a prospect destroys credibility.
- Conversations: buyers increasingly detect and dislike talking to an agent posing as a person — and it's increasingly unlawful. Since 2 August 2026 the EU AI Act (Article 50) requires people to be told when they're interacting with an AI system; California's bot-disclosure law covers bots used to drive sales; and in the US, AI-generated voices count as artificial under the TCPA, so AI voice calls need prior consent. Rule: no agent ever presents as human.

A useful rule from 2026 practice: draw a "reply line". Everything before the reply — signal detection, research, list-building, drafting, scheduling — can be heavily automated with review. Everything after the reply — the conversation, discovery, negotiation — stays human.

For a fractional CMO, the job is to design the hybrid: which signals trigger outreach, what the agents research and draft, what a human checks, volume limits that protect deliverability, and the metrics that matter (positive reply rate, meetings held, pipeline and win rate — not messages sent).
""".trim(),
        listOf(
            "Automate before the reply line (signals, research, drafts); keep conversations human.",
            "Measure positive replies, meetings and pipeline — never messages sent.",
            "Keep senior and named-account outreach hand-crafted; use agents for research there.",
        ),
        listOf(
            QA("A client replaced two SDRs with an AI SDR. Volume is up 6×, meetings are down. What happened and what do you do?", "Volume without relevance: reply rates fell and domains may be damaged. Move to a hybrid — signal-based lists, AI research and drafts, human review and conversations — with volume limits."),
            QA("The SDR team wants an agent to handle prospects' replies so 'nobody waits'. Where do you draw the line?", "Before the reply, automate heavily with review: signals, research, drafts, scheduling. After a prospect replies to outbound, a person handles it. Inbound form fills can get an instant, clearly labelled automated response that hands off fast."),
            QA("The client wants AI SDRs for its 40 named enterprise accounts. Your advice?", "Not there: AI reply rates collapse on senior, named-account outreach, where relevance and credibility decide. Use agents for research and drafts; humans write and send."),
            QA("The client has 4,000 lapsed customers and old opportunities nobody touches. Is this a good agent job?", "Yes — re-engagement where a relationship exists is one of the best uses: clear signals, a known context, and low risk. Still disclose that it's automated, review the copy, and hand replies to a person."),
            QA("Which metrics judge an AI-assisted outbound programme?", "Positive reply rate, meetings held, qualified pipeline, win rate and domain health — not volume."),
        ),
        example = """
ShiftWell tried an autonomous AI SDR and let it run a full quarter before anyone reviewed it: 9,000 emails, 0.6% positive replies, two domains on blocklists, and three angry replies from clinic owners who'd received four "personalised" emails with wrong details. Stop rules set before launch — spam complaints above 0.1%, bounces above 2%, or positive replies under 1% after 1,000 sends — would have ended it in week two.

Redesign (the hybrid):
- Signals: clinics posting practitioner job ads, opening a second location, or switching practice-management software.
- Agents: research each clinic (size, rooms, specialties, software) and draft a first note and two follow-ups. Separately, an assistant that says it's automated replies within a minute to inbound demo requests (form fills) and offers booking times.
- Human: the SDR checks every fact and rewrites the hypothesis line; every reply to outbound, and every call, is handled by a person.
- Stop rules: spam complaints above 0.1% or bounces above 2% pause the sequence automatically.
- Limits: 40 new contacts a day per inbox; warm-up and authentication fixed.
Next quarter: 1,800 emails, 3.1% positive replies, 41 meetings (vs 23), cost per qualified opportunity down 38%. The instant response to inbound demo requests alone recovered 11 meetings that used to wait overnight.
""".trim(),
        exercise = Exercise(
            "Design a hybrid AI-and-human outbound programme for a company in your niche: the signals, what agents do, what humans do (where you draw the reply line), volume and deliverability rules, and the metrics you'd report.",
            listOf("Signal-based targeting", "Clear reply line and human review", "Deliverability and volume protected", "Outcome metrics, not activity"),
        ),
        sources = listOf("Outreach — 2026 sales engagement benchmarks", "Digital Applied — AI SDR statistics 2026", "SaaStr — six months of running AI SDRs (2025–26)"),
        checked = "2026-12-12",
        breaks = """
Benchmarks in this space move fast and come mostly from vendors with something to sell. Treat every number here as a direction, test in your own market, and measure your own baseline before and after.

For high-volume, low-ACV products with broad audiences, more automation can be rational: the economics may work even with low reply rates, as long as deliverability and brand risk are managed.

Some markets and regions restrict automated outreach and AI voice calls heavily. Check consent and disclosure rules before deploying agents that contact people, especially by phone or SMS.

And a great hybrid programme can't fix a weak offer or the wrong ICP. If humans can't get replies with well-researched notes, agents won't either.
""".trim(),
    ),

    Lesson("ai7", "When the buyer is an AI agent", 8, """
A growing share of buying research now happens through AI assistants, and some purchases are starting to be made by AI agents acting for people. That changes who — or what — your marketing has to convince.

Where things stand at the end of 2026:
- B2B research: in G2's March 2026 survey of 1,076 software buyers, AI chatbots were the top source shaping shortlists (54%, ahead of review sites at 43%) and 51% started research in a chatbot more often than in Google. G2's July 2026 buyer-behaviour report then found review sites (38%) narrowly back ahead of chatbots (37%) — the two now work as a pair: assistants build the list, reviews are how buyers check it. Gartner's May 2026 survey found 69% of buyers turn to sales reps to validate what AI told them.
- Agent-led buying: Forrester's 2026 B2B marketing, sales and product predictions expected a fifth of B2B sellers to face agent-led quote negotiations. Its predictions for 2027 go further: agentic buying will play a role in 75% of B2B purchases, buyers will double their human interactions to check AI recommendations, and fully autonomous buying will stay concentrated in high-volume, low-risk purchases. The vendors that lose will be those whose claims buyers can't verify.
- Consumer commerce: IBM's 2026 research found 45% of consumers already use AI for part of the buying journey, and holiday 2026 has been described as the first season where shopping agents actually pay.
- Marketer readiness: Gartner's 2026 marketing survey (reported by Digiday in November) found about a third of marketers have designed interfaces or workflows for agent transactions, and a similar share treat agents as a distinct audience.
- The commerce plumbing: Google and Shopify's Universal Commerce Protocol (January 2026) lets agents discover, cart and check out across merchants; Shopify opened its Catalog to any brand through an Agentic plan; OpenAI's Agentic Commerce Protocol connects merchants to ChatGPT, which in March 2026 pulled back from in-chat checkout toward discovery with checkout on merchant sites.

What an agent needs that a human doesn't:
- Clear, structured facts: what the product does, for whom, specifications, integrations, limits, pricing and terms — consistent across your site, feeds, marketplaces and partners.
- Machine-readable access: product feeds, structured data, clear pricing pages, APIs or agent-ready checkout for commerce; downloadable security and compliance documents for B2B.
- Trust signals it can verify: reviews on independent sites, certifications, clear policies (returns, refunds, cancellation, SLAs), third-party mentions.
- Comparability: honest comparison information. Agents compare; if you don't provide the facts, they'll use someone else's description of you.

What humans still need: agents shortlist and execute, but people usually decide what matters, approve purchases above certain values, and choose between close options. Brand memory and distinctiveness still shape the brief a person gives their agent ("find me a jacket like the Northline one").

The marketing implications:
- Positioning becomes data: your category, audience and differentiators must be stated plainly and consistently enough for machines to repeat them.
- Pricing transparency becomes a competitive factor: agents struggle with "contact us" pricing and may skip vendors that hide it.
- Third-party presence matters more: what review sites, partners, publications and forums say about you is what agents read.
- New measurement: track agent and assistant traffic and referrals, mentions in AI answers, and orders or leads arriving through agent channels.

The fractional CMO's job: run an "agent readiness" audit — what an assistant or agent would find, believe and be able to do with your client today — and fix the gaps in order of commercial impact, without over-investing before your buyers actually behave this way.
""".trim(),
        listOf(
            "Audit what assistants and agents find and believe about the client today.",
            "Make positioning, pricing, specs and policies clear, structured and consistent everywhere.",
            "Track assistant and agent referrals, AI mentions and agent-channel orders as their own channel.",
        ),
        listOf(
            QA("A client hides pricing behind 'contact sales'. Why might that cost more deals in 2026?", "Buyers' AI assistants and agents compare vendors on available facts; hidden pricing makes you hard to shortlist or skip-worthy. Publish at least starting prices or ranges."),
            QA("What does an AI agent need from your website that a human might not?", "Clear, structured, consistent facts (specs, pricing, terms), machine-readable access (feeds, structured data, documents), verifiable trust signals, and comparable information."),
            QA("G2's 2026 surveys show AI chatbots and review sites roughly tied as shortlist sources. You have \$20k for the next quarter. Where does it go?", "Into both, because they work as a pair: fix the facts assistants read (pricing, comparisons, structured pages) and build reviews on the sites assistants cite. Measure mentions in AI answers and review counts against pipeline."),
            QA("Do agents make brand irrelevant?", "No — people still set the brief and approve choices; brand memory shapes what they ask for. But agents raise the importance of clear facts and third-party trust."),
            QA("How do you measure the agent channel?", "Assistant and agent referral traffic, mentions in AI answers, and leads or orders arriving through agent paths — tracked separately."),
        ),
        example = """
Northline agent-readiness audit:
- Asked three assistants to "find a durable waterproof hiking jacket under $300 with a long warranty": Northline appeared in one; the description cited an outdated price and no warranty.
- Product feed missing warranty, weight and waterproof rating fields; returns policy buried in a PDF; reviews only on Northline's own site.
Fixes (six weeks): complete product feed with structured specs and the 5-year zip guarantee; returns and warranty as clear web pages; reviews syndicated to two independent outdoor sites; products syndicated to assistants through the store platform's agentic channel (UCP-based), with checkout either in the assistant or on Northline's site.
Result after a quarter: Northline in three of three assistants' answers for that query; agent-referred orders 3% of online revenue, with a lower return rate than paid social orders — measured from the store platform's channel reports, because agent orders often arrive with no referrer for web analytics to see.

ShiftWell (B2B): published starting prices per practitioner, a security and compliance page with downloadable documents, and a structured comparison page. Sales now hears "your pricing page was the reason we shortlisted you" on about one call in five.
""".trim(),
        exercise = Exercise(
            "Run an agent-readiness audit for a company in your niche: ask three AI assistants the questions your buyers ask, record what they say, list what an agent would need (facts, access, trust, comparability) that's missing, and prioritise five fixes by commercial impact.",
            listOf("Real audit with assistant answers", "Gaps mapped to facts, access, trust, comparability", "Prioritised by commercial impact", "Measurement plan included"),
        ),
        sources = listOf("G2 — The Answer Economy (March 2026 survey) and 2026 Buyer Behavior Report (July 2026)", "Gartner — B2B buyer survey (May 2026)", "Forrester — 2026 B2B marketing, sales and product predictions; Predictions 2027: B2B go-to-market", "IBM Institute for Business Value — agentic commerce research (2026)", "Gartner marketing survey via Digiday (November 2026)", "Google & Shopify — Universal Commerce Protocol (January 2026)"),
        checked = "2026-12-12",
        breaks = """
Agentic buying is uneven. In many B2B categories — complex, high-value, relationship-driven purchases — agents mostly research and shortlist; people still run the buying process. Don't rebuild a client's go-to-market for agents before their buyers actually behave this way; audit, fix the facts, and monitor.

Publishing pricing isn't always right: highly customised enterprise deals or regulated pricing may genuinely need a conversation. Publish what you can (starting prices, ranges, what drives the price) and explain the rest.

The infrastructure is changing fast — agent protocols, payment integrations, platform rules. Treat specific tactics as temporary and build on durable foundations: clear facts, consistent positioning, independent trust signals.

And optimising for machines can make experiences worse for humans if done crudely. The best content serves both: clear, structured, honest and useful.
""".trim(),
    ),
))
