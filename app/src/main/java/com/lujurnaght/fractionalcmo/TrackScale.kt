package com.lujurnaght.fractionalcmo

/** Track: Scaling your practice. Past the solo ceiling: leverage, products, associates, deal structures, and the ethics of a niche. */
val SCALE = Track("scale", "Scaling your practice", "Past the solo ceiling: leverage models, a productised diagnostic, associates, equity and fees, conflicts.", listOf(

    Lesson("sc1", "Past the solo ceiling: leverage models", 7, """
A solo fractional CMO hits a ceiling around three or four retainers. Past that, quality drops, prospecting stops, and income flattens. The top of the profession doesn't work more days; it changes the model.

Five ways to break the ceiling, usually combined:

1. Raise your price. The cheapest lever. With proof in a niche and a full calendar, new clients should pay more (Pipeline track: raise when you're over 80% booked or winning almost everything). Moving from $10k to $15k as each of three retainers renews or is replaced adds $15k a month within about a year, with no extra hours. Existing clients get notice and a reason — the results — at renewal.

2. Productise the diagnostic. A fixed-scope, repeatable diagnostic with templates and a clear method can be sold more often, delivered faster, and partly delegated. It's also the best feeder for retainers.

3. Add associates. Senior marketers who deliver retainers under your method and supervision, while you own the relationship, the strategy reviews and quality. You earn a margin on their time and spread your judgment across more clients.

4. Advisory tiers. Lighter engagements — a few hours a month coaching a client's own head of marketing — at a lower fee but far higher value per hour. Good for clients who've outgrown needing you weekly.

5. Assets beyond your time: workshops for VC portfolios, a paid community or cohort course for marketers in your niche, licensed templates and method. Slower to build, but they scale and they feed your reputation.

Equity and performance fees can raise income too, but they add risk and delay rather than leverage (separate lesson).

How to choose: start from the life and business you want. A practice of three premium retainers with no staff is a legitimate, high-margin choice. A firm with associates earns more in total but adds management, hiring risk and sales pressure. Decide on purpose, not by drift.

Track the right numbers once you leverage: revenue, gross margin after associate costs, your own days per week, pipeline coverage for the whole firm, and client results (your reputation now depends on other people's work).
""".trim(),
        listOf(
            "Raise price first; it's the only lever with no extra hours.",
            "Choose your model deliberately: premium solo, firm with associates, or a portfolio.",
            "Track revenue, margin, your days per week and client results across the practice.",
        ),
        listOf(
            QA("You're full with three retainers at \$10k and want more income without more hours. What's the cheapest move?", "Raise the price for the next client and at each renewal — e.g. to \$15k — with results as the reason. It adds income without adding hours or people."),
            QA("You've hit the solo ceiling. A friend says 'hire associates'. What other routes do you compare before deciding?", "Raising price, productising the diagnostic, an advisory tier, and assets beyond your time (workshops, courses, a licensed method) — each with different margin, risk and time cost. Associates add management load and quality risk."),
            QA("A founder offers equity instead of a fee increase, calling it 'leverage'. Is it?", "No — leverage lets your judgment serve more clients. Equity adds risk and delay to income. It can be a good investment, but it doesn't solve the capacity ceiling."),
            QA("Which numbers matter once you add associates?", "Revenue, gross margin after associate costs, your days per week, firm pipeline coverage, and client results."),
        ),
        example = """
Year one, solo: three retainers at $10k = $30k a month, about five days a week including your own pipeline.

Year three, leveraged:
- One retainer you lead personally at $15k (one anchor day a week, plus calls).
- Three associate-led retainers billed at $12k each; each associate costs $6,500 a month; you spend half a day a week on each (strategy reviews, monthly exec meeting). Margin: 3 × $5,500 = $16,500.
- One productised diagnostic a month at $18k; an associate does about 60% of the work for $5k. Margin $13k; about one day a week of your time.
- Four advisory clients at $3k (about half a day a week in total).
Revenue: $15k + $36k + $18k + $12k = $81k a month. Margin before overheads: $15k + $16.5k + $13k + $12k = $56.5k. Your time: about five days a week — 1 on your own client, 1.5 on associates, 1 on diagnostics, 0.5 on advisory, and 1 reserved for selling, hiring and running the firm. Without that last day the firm hits the same prospecting ceiling the solo practice did.
""".trim(),
        exercise = Exercise(
            "Design your practice for three years from now: which leverage models you'll use, the monthly revenue and margin from each (show the math), your days per week, and the one risk each model adds.",
            listOf("Deliberate choice of model", "Correct arithmetic including associate costs", "Realistic time allocation", "Honest about risks"),
        ),
        sources = listOf("David C. Baker — The Business of Expertise", "Alan Weiss — Million Dollar Consulting (the 'accelerant curve')", "David Maister — Managing the Professional Service Firm"),
        withAi = """
Agents are now a leverage model alongside associates: a practice with a strong agent stack can serve more clients with fewer people. Decide deliberately how much of your leverage comes from people and how much from agents — each has different costs, risks and quality controls.
""".trim(),
        breaks = """
Leverage multiplies whatever quality you have. If your method isn't written down and your results depend on your personal judgment in every meeting, associates will deliver a weaker version and your reputation will suffer. Codify before you scale.

Some markets won't accept associates: clients who bought you specifically, or PE operating partners who want the named person. Be transparent about who does the work, and keep personally leading the clients who expect you.

And bigger isn't automatically better. Plenty of top fractionals earn more per hour, with less stress, from three premium retainers than founders of 15-person firms. The right model is the one that fits the life you want and the value you can protect.
""".trim(),
    ),

    Lesson("sc2", "Productising the diagnostic", 6, """
Your diagnostic is the front door (The role track) and the most leverageable thing you do. Turned into a product, it sells more easily, delivers faster, partly delegates, and becomes a business asset rather than a calendar slot.

What makes a service a product:
- A name and a promise: "Pipeline Diagnostic: in three weeks, know where your next $1M of pipeline will come from."
- Fixed scope, timeline, deliverables and price — published or at least standard.
- A repeatable method: the same interview guide, data request, analysis templates, diagnosis format and presentation every time.
- Clear inputs from the client, listed up front.

Codify the method:
1. Write the playbook: steps by day, who does what, the templates (data request, interview guides, channel P&L, one-page diagnosis, 90-day plan, board slide), and quality standards.
2. Separate judgment from labour. Data collection, interview scheduling and notes, first-pass analysis and draft documents can be done by an associate or agents; the diagnosis, the bets and the presentation stay with you.
3. Build a library: anonymised past diagnoses by company type, so each new one starts from a strong draft rather than a blank page.

Price on value, not hours. As the method speeds up delivery, don't lower the price; your margin rises. Price against the cost of the problem and of a wrong hire, and raise it as proof accumulates.

Sell it as the product it is: a one-page offer, a sample deliverable (anonymised), a clear booking path. VC and PE partners can buy it for portfolio companies; offer a portfolio rate.

Make it convert. Measure diagnostic-to-retainer conversion. The diagnostic should end with a plan the client wants executed; your retainer offer belongs in the final presentation, framed as the way to run the plan (with the fee credit from the Selling & closing track).

A productised diagnostic also builds your moat: every one adds benchmarks, examples and refinements to the method.
""".trim(),
        listOf(
            "Write the diagnostic playbook: days, roles, templates, quality standards.",
            "Delegate labour, keep judgment: diagnosis, bets and presentation stay with you.",
            "Track diagnostic-to-retainer conversion and raise the price as proof grows.",
        ),
        listOf(
            QA("Your diagnostic now takes 9 days instead of 15. Do you cut the price?", "No — price is set by value, not hours; faster delivery is higher margin."),
            QA("Your 'diagnostic' is different every time and takes 10–20 days. What makes it a product?", "A name and promise, fixed scope, timeline, deliverables and price, a repeatable method, and a clear list of what the client provides."),
            QA("Which parts of a diagnostic can be delegated?", "Data collection, scheduling, interview notes, first-pass analysis and drafts; the diagnosis, bets and presentation stay with you."),
            QA("You sold 12 diagnostics last year. How do you know whether the product is working?", "Diagnostic-to-retainer conversion first (and margin per diagnostic). If few convert, either the diagnostic isn't showing a problem worth solving, or it's attracting the wrong buyers."),
        ),
        example = """
Pipeline Diagnostic, version 3:
- Promise: "In three weeks: where your pipeline really comes from, what's wasted, the three bets, and the slide your board will want."
- Price: $18k (was $6k in year one, $12k in year two).
- Playbook: 14 working days; data request sent day 0; associate runs data collection, schedules 8 interviews, drafts the channel P&L and interview synthesis by day 7; you run the CEO and sales interviews, write the diagnosis and bets, present on day 14.
- Time: your hours about 30 (was 70); associate about 50 hours.
- Library: 22 anonymised diagnoses across B2B SaaS, field-service and clinic software.
- Results: 12 diagnostics in the last year, 7 converted to retainers (58%); two bought by a VC fund for portfolio companies.
""".trim(),
        exercise = Exercise(
            "Turn your diagnostic into a product: name and promise, scope and price, the day-by-day playbook with what you delegate and what you keep, the templates, and your target diagnostic-to-retainer conversion.",
            listOf("Clear promise and fixed scope", "Playbook separates judgment from labour", "Value-based price", "Conversion built in"),
        ),
        template = "offer",
        sources = listOf("David C. Baker — The Business of Expertise", "Blair Enns — The Win Without Pitching Manifesto (diagnose before prescribing)", "Alan Weiss — Value-Based Fees"),
        withAi = """
Agents can do much of the diagnostic's labour, making a productised diagnostic faster and higher-margin. Keep the diagnosis and the presentation yours, and document which steps are agent-run and how they're checked.
""".trim(),
        breaks = """
Over-standardisation can make the diagnostic generic. Clients with unusual situations — a PE carve-out, a company in crisis — need the method adapted. Keep the skeleton fixed and allow the analysis to follow the evidence.

In very early practice, before you've done five or six diagnostics, writing a heavy playbook is premature. Do them, note what repeats, then codify.

And a diagnostic that converts too well may be underpriced or too light; one that never converts may be producing plans clients don't trust or don't need you for. Look at why, not just the rate.
""".trim(),
    ),

    Lesson("sc3", "Associates and a bench", 7, """
Associates let your method and judgment reach more clients. Done badly, they dilute your reputation faster than anything else. The difference is selection, structure and oversight.

Who to bring in: experienced marketers — former heads of marketing, VPs of demand or growth — who can run a client's weekly work with confidence, but who prefer not to sell. Look for judgment, client presence and writing, tested with a real case (the Leading the machine track's hiring method applies).

Structure the relationship:
- Contract: scope, day rate or monthly fee, confidentiality, IP (the method and materials stay yours), and a client non-solicitation clause for a period after they leave (enforceability varies by country and state — get legal advice).
- Insurance: professional liability that covers work done by your associates.
- Clear roles with clients: the client knows who does the weekly work and what you do (strategy reviews, monthly executive meeting, escalation). Never hide associates.

The economics: bill the client for the outcome and the method, pay the associate a fixed fee, keep a margin for selling, oversight, method and risk. A common shape is the associate costing roughly half to two-thirds of the client fee; your margin pays for your oversight time and the business. Check it per client: if oversight takes more time than planned, the margin disappears.

Quality control:
- The playbook and templates are mandatory, not optional.
- A weekly review with each associate: dashboard, decisions, risks.
- You attend the monthly executive meeting or quarterly review with every client.
- A client health check every quarter (green/amber/red, with the client's own score).
- Shadowing before solo: a new associate co-delivers one engagement before leading one.

A bench, not just a team: keep a small network of trusted specialists (paid media, RevOps, product marketing, analytics) you can bring into engagements. It extends what you can sell without fixed costs.

Watch for the classic failures: associates who build their own relationship with the client and leave with it; quality drifting because you stopped attending reviews; selling more than the bench can deliver; and margins eaten by unbilled oversight.
""".trim(),
        listOf(
            "Hire associates on judgment and client presence, tested with a real case.",
            "Contract for confidentiality, IP and non-solicitation; be transparent with clients.",
            "Hold weekly associate reviews and attend every client's monthly or quarterly review.",
        ),
        listOf(
            QA("A client is unhappy with an associate's work and you hadn't noticed. What failed?", "Oversight: no weekly review, no presence at the monthly exec meeting, no quarterly health check."),
            QA("Your first associate starts next month. Which contract terms must be in place?", "Confidentiality, IP (your method and materials stay yours), and client non-solicitation (subject to local law) — plus who owns the client relationship and how quality is reviewed."),
            QA("Bill $12k, associate costs $6.5k, oversight 0.5 day/week. Is it worth it?", "Margin $5.5k for about two days a month — attractive, if oversight really stays at half a day a week."),
            QA("Should clients know an associate does the weekly work?", "Yes — be transparent about who does what; hiding associates destroys trust when discovered."),
        ),
        example = """
Associate model, year two:
- Two associates (a former VP Demand Gen and a former Head of Marketing at a field-service company), each on two client retainers.
- Client fee $12k; associate fee $6.5k per client (54%); your time half a day a week per client.
- Method: playbook, templates, weekly 30-minute review per associate, you in every monthly exec meeting, quarterly client health score.
After 12 months: four associate-led clients, average health score 8.4/10; one amber client (associate struggling with a dominant CEO) — you stepped in for two months and moved the associate to a better-fit client. Margin across associate clients: $22k a month for about eight days a month of your time.
""".trim(),
        exercise = Exercise(
            "Design your associate model: the profile you'd hire and how you'd test them, the contract terms, the economics per client (fee, associate cost, oversight time, margin), and the quality system.",
            listOf("Clear profile and selection test", "Key contract protections", "Correct economics with oversight time", "Real quality control"),
        ),
        sources = listOf("David Maister — Managing the Professional Service Firm", "Geoff Smart & Randy Street — Who: The A Method for Hiring", "Alan Weiss — Million Dollar Consulting"),
        withAi = """
Associates' roles shift from production to judgment and client leadership as agents take more of the work. Hire associates who can direct agents and own client outcomes, and include agent workflows in the playbook they follow.
""".trim(),
        breaks = """
Some clients bought you, not your firm. Putting an associate on them — even a good one — can feel like a bait-and-switch. Offer associates only to clients who were sold the model from the start.

Non-solicitation and non-compete clauses are restricted or unenforceable in some places. Don't rely on contracts alone; rely on strong client relationships, your continued presence in reviews, and associates who are treated well enough not to want to leave with clients.

And associates aren't the only way to scale. If you dislike managing people, a premium solo practice plus a bench of specialists you bring in project by project may suit you better than a firm.
""".trim(),
    ),

    Lesson("sc4", "Equity, performance fees and deal structures", 9, """
Founders often offer equity instead of cash, or propose paying "on results". Both can be smart. Both can also mean working for a fraction of your value for years. Evaluate them like an investor, not a fan.

Equity basics:
- Startup equity is illiquid (you can't sell it for years), risky (many startups return nothing), and diluted (each funding round reduces your percentage).
- Advisory equity norms are small. The Founder Institute's FAST agreement — a widely used advisor template — suggests grants of a fraction of a percent, larger for earlier stages and deeper involvement, vesting over time; Carta's guidance shows most advisor grants in a similar range. A fractional CMO doing real work may negotiate more than a casual advisor, but percentages are rarely large.
- Vesting: equity should vest over the engagement (with a short cliff), so you earn it as you work.
- Form and tax: options, restricted stock or other instruments have very different tax effects depending on the country. Get tax and legal advice before signing.

A simple test: never take equity instead of the cash you need to live and run the business. Treat equity as a kicker on top of a fair cash fee, valued at a heavy discount.

Expected value, roughly: what you give up in cash is certain and now; the equity is uncertain and later. Estimate the value of your stake at a plausible exit after dilution, multiply by a realistic probability of that exit, and compare with the cash forgone. Most of the time, a cash-heavy deal with a small equity kicker is better than a big equity swap.

Performance fees can align incentives — and create disputes. If you agree to one:
- Define the metric precisely (qualified pipeline by agreed definitions, new ARR, a specific conversion rate) and how it's measured.
- Set the baseline in writing at the start.
- Choose metrics you substantially influence; exclude effects you don't control (price changes by the company, a sales team collapse, a pandemic).
- Cap and time it: a bonus pool, paid quarterly, with a ceiling.
- Keep a base fee that covers your cost. Pure success fees push risk onto you and tempt short-term tactics.

Other useful structures: prepayment discounts, a reduced fee with a case-study agreement early in your career, and the diagnostic fee credited against a retainer.
""".trim(),
        listOf(
            "Take equity only as a kicker on a fair cash fee, vesting over the engagement.",
            "Run the expected-value math: dilution, exit probability, cash forgone.",
            "For performance fees: precise metric, written baseline, controllable factors, cap, base fee.",
        ),
        listOf(
            QA("A seed startup offers $6k/month plus 0.5% instead of your $9k. How do you evaluate it?", "Cash forgone ($3k/month) is certain; the 0.5% is illiquid, diluted and risky. Estimate its value at a plausible exit after dilution times a realistic probability — usually less than the cash. Counter with more cash and a smaller kicker."),
            QA("Why should equity vest over the engagement?", "You earn it as you deliver; it protects both sides if the engagement ends early."),
            QA("A client offers a 'performance fee if things go well'. What must be written down before you agree?", "A precise metric, a written baseline, factors you actually control, a cap and timing, and a base fee that covers your costs regardless."),
            QA("A Series A founder offers you 2% as an advisor for a monthly call. Generous or a warning sign?", "Unusually large — typical advisor grants are fractions of a percent (FAST and Carta guidance). Ask why: it may signal they can't pay cash or expect much more than a monthly call. Agree the expectations in writing."),
            QA("A founder offers a performance bonus on net profit. What do you counter with, and why?", "Gross profit or qualified pipeline above the current baseline, excluding price changes, with quality gates (margin floor, CAC ceiling). Net profit depends on costs you don't control; pure revenue can be bought with discounts — the gates stop the bonus rewarding unprofitable growth."),
        ),
        example = """
Offer: $6,000 a month plus 0.5% in options vesting over 24 months, instead of $9,000 cash. Post-money valuation $12M.
Cash forgone over 24 months: $3,000 × 24 = $72,000, certain and now.
Equity: options carry a strike price set at roughly the current fair value of common stock, so their value today is close to zero — you gain only from growth above the strike. 0.5% of the company at a post-money of $12M looks like "$60,000" but isn't. Assume later rounds dilute it to about 0.25% by exit, investors' liquidation preferences (1× non-participating is common) are paid first, and exercising costs about $18,000.
- Exit at $100M: about $250,000 − $18,000 ≈ $230,000 before tax. Exit at $40M: about $80,000, less if preferences bite. Failure or small sale: zero.
If you think there's roughly a 20% chance of an exit of $40M or more, the expected value is around $20,000–50,000 — less than the $72,000 forgone, and years later.
Counter-offer: $8,000 a month plus 0.25% vesting over 24 months, with acceleration if the company is sold. Accepted at $8,000 + 0.3%.
""".trim(),
        exercise = Exercise(
            "A founder in your niche offers either your full cash fee, or a lower fee plus equity, or a lower fee plus a performance bonus. Evaluate all three with numbers (expected value, risk, timing), then write your counter-offer and the terms of any performance component.",
            listOf("Correct expected-value reasoning", "Dilution and illiquidity considered", "Performance terms precise and fair", "Counter-offer protects your cash needs"),
        ),
        sources = listOf("Founder Institute — FAST (Founder/Advisor Standard Template), version 3", "Holloway — Guide to Equity Compensation", "Brad Feld & Jason Mendelson — Venture Deals"),
        withAi = """
When equity is part of your pay, ask the AI question about the company specifically: does its revenue depend on work AI could soon do for its customers, or on data, distribution, relationships or regulation? Prefer kickers in the second kind. The first may look great today and be worth nothing at exit.
""".trim(),
        checked = "2026-12-12",
        deeper = """
Practical guardrails for upside deals.

Get the base first. Before accepting any reduced-cash deal — equity or performance pay — have a stable base of recurring income that covers your life and business (many fractionals use a rough threshold around $20k a month, adjusted to their own costs) plus about six months of savings, and a pipeline that could replace a client. Upside deals taken out of necessity are usually bad deals.

Tie performance pay to what your work moves, with quality gates. Net profit depends on costs and decisions you don't control — supply chains, salaries, how owners pay themselves. Revenue alone can be gamed by buying unprofitable growth (deep discounts, expensive acquisition) and rewards price rises you didn't make. Better: gross profit or qualified pipeline above the current baseline, excluding price changes, with gates (gross margin above an agreed floor, CAC under a ceiling). Example: '$5,000 a month plus 5% of monthly gross profit above the current baseline, excluding list-price changes, paid only while blended CAC payback stays under 15 months, capped at $8,000 a month, reviewed quarterly.' In regulated sectors — US healthcare providers, for instance — percentage-based marketing fees can breach fee-splitting or anti-kickback rules. Check before proposing one.

Structure it at the start. Upside terms are far easier to agree with a new client than to add later for the same work.

Treat private-company equity as a lottery ticket with a long draw: it can only be realised at a sale or listing, which may never happen and isn't in your control. Value it accordingly, and never let it replace the cash you need.

Keep a portfolio view. A few small, well-chosen upside bets on top of a solid cash base can build real wealth over a decade; a practice built mostly on upside usually ends with a lot of work and little money.
""".trim(),
        breaks = """
Sometimes equity is the right bet: a company in your exact niche with exceptional traction, founders you'd back with your own money, and a cash fee you can live on. Concentrated, well-chosen bets are how some fractionals build real wealth. The rule is "deliberately and on top of cash", not "never".

Performance fees can damage the relationship when results depend on things outside your control or on attribution nobody agrees on. If the client can't produce clean data, a performance fee will become an argument; use a fixed fee with clear goals instead.

Tax and law differ widely by country (and US state). The structures that work well in one place can be expensive in another. Treat this lesson as the questions to ask, not the answers — get professional advice before signing any equity or bonus agreement.
""".trim(),
    ),

    Lesson("sc5", "Conflicts and confidentiality in a niche", 6, """
Niching (the Pipeline track) makes you valuable — and puts you in the middle of competitors. Your next best client is likely to compete with your current one. Handled carelessly, that ends relationships and reputations. Handled well, it's a reason clients trust you.

Write a conflicts policy before you need it:
- Define a direct competitor narrowly and in writing: same product, same segment, competing for the same deals. Selling to the same industry isn't a conflict by itself.
- Decide your rule: one direct competitor at a time per sub-segment, or both only with informed written consent from each. Many top fractionals choose exclusivity in a sub-segment and charge for it.
- Disclose at the start: tell prospects you work in their niche, that you don't share clients' confidential information, and how you handle direct competitors.

Confidential information is the real risk, not the industry:
- Client data, plans, pricing, pipeline, customer names and results stay with that client. Never use one client's confidential numbers to advise another — including indirectly ("I know what your competitor pays for leads").
- Your knowledge and judgment are yours: patterns, methods, public information and anonymised, aggregated benchmarks.
- Benchmarks: publish only aggregated figures across enough clients that no single one can be identified (a common rule is a minimum of five companies per figure), and agree in your contracts that anonymised, aggregated data may be used.

Practical safeguards:
- Separate folders, accounts and AI workspaces per client; never paste one client's data into another's materials or into tools the client hasn't approved.
- Case studies only with permission, anonymised by default.
- Be careful in public content: a "teardown" of an anonymised company that a competitor can recognise is a breach in spirit.

Money conflicts: if you receive referral fees or commissions from agencies, tools or partners you recommend, disclose them to the client. Recommendations should be the best option for the client, and seen to be.

When you leave an engagement, return or delete client data according to the contract and say so in writing.

The upside: clients know you work with others like them. Being visibly scrupulous about confidentiality is part of why they'll pay a premium for a specialist.
""".trim(),
        listOf(
            "Write a conflicts policy: define direct competitors, choose exclusivity or consent, disclose up front.",
            "Separate client data, folders and AI workspaces; never use one client's numbers for another.",
            "Publish only aggregated benchmarks (minimum five companies) and disclose any referral fees.",
        ),
        listOf(
            QA("A prospect is a direct competitor of a current client. What do you do?", "Apply your written policy: decline, or proceed only with informed written consent from both — and keep strict information separation."),
            QA("A new client asks what you learned from their competitor last year. What's yours to share and what isn't?", "Yours: methods, judgment, patterns and public information, and anonymised aggregated benchmarks. Theirs: data, plans, pricing, pipeline, customers and results. You share patterns, never specifics."),
            QA("You want to publish your benchmark across clients. What must be true first?", "Contractual permission, anonymised and aggregated data (five or more companies per figure as a convention), stable definitions — and, for anything touching price, legal advice, because pooled pricing data between competitors can breach competition law."),
            QA("You get a 15% referral fee from an agency you recommend. What must you do?", "Disclose it to the client, and recommend only what's best for them."),
        ),
        example = """
Your conflicts policy (one page, sent with every proposal):
"I specialise in B2B software for trades and clinics. I work with one company per directly competing product and segment at a time; 'direct competitor' means a company selling a substantially similar product to the same segment and regularly competing for the same deals. I never share or use one client's confidential information for another. Benchmarks I publish are aggregated across at least five companies and never identify a client. I receive no fees from vendors I recommend; if that ever changes, I'll tell you first."

A test: a second field-service software company approaches you while you work with Crewline. Their product serves residential plumbers; Crewline serves commercial HVAC and plumbing. Overlap in deals: rare. You ask each for written consent to work with "another field-service software company in an adjacent segment" — without naming either to the other unless the relationship is already public, because the approach itself is confidential. You assign the work to a different associate, keep separate workspaces and AI tools, and never pass information between them: a consultant who carries one competitor's plans or prices to another can become the hub of an illegal information exchange.
""".trim(),
        exercise = Exercise(
            "Write your conflicts and confidentiality policy (one page): your definition of a direct competitor, your rule (exclusivity or consent), how you handle data and AI tools, benchmarks, case studies and referral fees — and apply it to one realistic conflict.",
            listOf("Clear, narrow competitor definition", "Explicit rule and disclosure", "Practical data safeguards including AI tools", "Sound application to a real case"),
        ),
        template = "conflicts",
        sources = listOf("David C. Baker — The Business of Expertise (specialisation and conflicts)", "David Maister, Charles Green & Robert Galford — The Trusted Advisor"),
        withAi = """
AI tools are a new confidentiality risk: client data pasted into the wrong tool can leak or train models. Separate AI workspaces per client, use tools with appropriate data terms, and put your AI data rules in your conflicts and confidentiality policy.
""".trim(),
        breaks = """
In very small niches, strict exclusivity can starve your practice — there may be only a dozen possible clients. There, consent-based models with strong information separation, or widening the niche slightly, may be the honest answer.

Some clients will ask for broad non-compete clauses ("you can't work for anyone in our industry for two years"). Accepting them can end your specialist practice. Negotiate narrow definitions and short periods, or price the exclusivity explicitly.

Legal obligations around confidentiality and data protection depend on your contracts and local law. This lesson gives sensible practice, not legal advice; have a lawyer review your standard contract once, and whenever a client demands unusual terms.
""".trim(),
    ),

    Lesson("sc6", "Your offer when agents do the work", 8, """
Clients now ask a new question: "If AI does most of the production, why does this cost the same?" Answer it before they ask, by changing how you price, what you promise and how you protect yourself.

Price the outcome and the accountability, not the hours. If your fee was ever justified by the volume of work you or your team produced, that justification is eroding — agents produce plans, content and analysis cheaply. What clients still pay for is the result, the judgment that chose it, and someone accountable for it. Concretely:
- Retainers framed around responsibilities and outcomes (owning the plan and the pipeline number, leading the team and agents), not days or deliverables.
- A visible agent layer as part of the offer: "you get my judgment plus an agent-run engine that would take a team of three". Share the efficiency — faster diagnosis, more frequent insight — rather than cutting price.
- Where you can measure it fairly, a performance component tied to what you move (see the upside lesson).

The answer to "your hours are cheaper now": "Yes — and you're getting more for the same fee: weekly insight instead of monthly, a diagnostic in two weeks instead of four, and the same person accountable for the number. What you pay for was never my typing."

Know the new competitors. AI-native agencies and "agentic fractional" offers sell agent-run marketing at low monthly prices. They'll beat you on output per dollar. Position against them on what they don't do: strategy grounded in a diagnosis, the CEO relationship, leading people, and owning a number. Some clients only need output — let them go. Others will hire both: an AI-native agency for production and you to direct it.

Protect yourself contractually:
- AI use: say in your agreement which AI tools you'll use on client work, what client data may go into them, and that the client consents. Many clients now require it.
- Liability: AI-assisted work can still be wrong — an invented statistic in a board deck, a non-compliant claim in an ad. Keep a liability cap, check your professional indemnity (errors and omissions) insurance covers AI-assisted work, and keep a human review step on anything external.
- IP: AI-generated material may not be protected by copyright; agree what the client owns and what remains your method.

Keep re-scoring your exposure. Use the 'Your offer vs AI' screen in Field each quarter: which of your tasks can agents already do, and are you moving your time toward the parts they can't?
""".trim(),
        listOf(
            "Price outcomes and accountability; show the agent layer as more value, not lower cost.",
            "Position against AI-native agencies on diagnosis, leadership and owning the number.",
            "Put AI use, data consent, liability and insurance in every agreement.",
        ),
        listOf(
            QA("A client says at renewal: 'You use AI for most of the work now — we'd like 30% off.' What do you say?", "Agree the work changed and show what they gained: faster diagnosis, weekly insight, a larger engine for the same fee, and the same person accountable for the number. Offer a narrower scope at a lower fee if they want it — but don't cut the price for the same responsibility."),
            QA("An AI-native agency offers your prospect 'a full marketing team of agents' for $4,000 a month. How do you position?", "Don't compete on output. Show what the agency won't do: diagnose the real problem, own the plan and the pipeline number, lead the people and hold the agency itself to account. Offer to direct them — some clients should hire both."),
            QA("Your agent-drafted board slide included a market-size figure the agent invented. The CEO used it. What should have prevented it, and what do you do now?", "A human review step on anything external, with sources checked. Now: tell the CEO immediately, correct the figure, explain the fix to your process — and check your indemnity insurance and liability cap would have covered a worse case."),
            QA("A new client's contract says nothing about AI. What do you add?", "Which AI tools you'll use, what client data may go into them (with vendor data terms), the client's consent, a human review step for external material, ownership of outputs versus your method, and your liability cap."),
        ),
        example = """
Dana's renewal conversation, month 12 at a clinic-software client:
CEO: "Half of what you deliver seems to come from your agents. Should we be paying less?"
Dana: "You're getting more, not less. Last year a diagnostic took four weeks; now it's two. You get a weekly insight report instead of a monthly one, and your marketer and agency are directed by a workflow I built and run. The price is for owning the pipeline number and the decisions — that hasn't changed. If you'd prefer, I can step back to advisory at $5k and hand the engine to your team; here's what that would look like."
The CEO renewed at the same fee, with a modest increase in scope.

Her updated contract (after taking legal advice): an AI-use schedule naming the tools and the data allowed in each; client consent; a human-review rule for anything external; liability capped at three months' fees; and confirmation that her professional indemnity policy covers AI-assisted work.
""".trim(),
        exercise = Exercise(
            "Rewrite your offer for a market where agents do most production: how you price and describe it, your answer to 'your hours are cheaper now', how you'd position against an AI-native agency, and the AI clauses you'll add to your agreement.",
            listOf("Priced on outcomes and accountability", "Credible answer to the price question", "Clear positioning against AI-native offers", "Contract protections complete"),
        ),
        template = "offer",
        sources = listOf("Ron Baker — Implementing Value Pricing", "Blair Enns — Pricing Creativity", "US Copyright Office — Copyright and Artificial Intelligence, Part 2: Copyrightability (2025)"),
        withAi = """
This lesson is the agent question applied to your own business. Run your own practice the way you advise clients to: document every agent workflow you use on client work, measure the time it saves, and decide each quarter whether to turn that time into more clients, a higher price or ownership positions — deliberately, not by drift.
""".trim(),
        checked = "2026-12-12",
        breaks = """
Some clients genuinely only need production, and an AI-native agency is the better buy for them. Say so; it earns trust and referrals.

Insurance and legal positions on AI-assisted professional work are still settling and vary by country and insurer. Ask your broker directly, in writing, whether AI-assisted work is covered, and review it each year.

And if your offer really was mostly production — reports, decks, campaigns — the honest answer to the price question may be that the old fee no longer fits. Rebuild the offer around judgment and accountability before a client does it for you.
""".trim(),
    ),
))
