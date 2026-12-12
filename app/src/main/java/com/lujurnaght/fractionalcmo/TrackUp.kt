package com.lujurnaght.fractionalcmo

/** Track: Upmarket & new markets. Bigger customers, buying committees, new countries, new categories. */
val UPMARKET = Track("upmarket", "Upmarket & new markets", "Moving upmarket, enterprise buying committees, entering a new country, and category creation.", listOf(

    Lesson("up1", "Moving upmarket without breaking the company", 7, """
"We need to go upmarket" is one of the most common things a fractional CMO hears — and one of the most commonly botched moves. Bigger customers mean bigger contracts and often better retention. They also mean a different product, a different sales motion, a different marketing model and a much longer cycle.

What changes when you go upmarket:
- The buyer: from one decision-maker to a buying committee (next lesson), with procurement, security and finance involved.
- The product requirements: security certifications and questionnaires, single sign-on, permissions and admin controls, audit logs, integrations with enterprise systems, service levels, data residency.
- The sales cycle: often several times longer, with pilots, legal review and procurement.
- The economics: higher contract values, higher CAC, longer payback — but usually higher retention and expansion.
- The marketing model: from many leads to a few named accounts (account-based), from self-serve content to executive events, references, analyst and peer validation.
- The proof: logos and references in the target tier matter enormously; buyers want to see companies like themselves.

Signs a company is ready:
- Some larger customers already buy and succeed — the product works at that scale.
- Those customers retain and expand better than the core.
- The product team can commit to the enterprise requirements on a realistic roadmap.
- The company can fund the longer cycle (runway and patience).

How to do it without breaking the core:
1. Define the new tier precisely (size, complexity, buying process) — a new ICP layer, not a vague "bigger companies".
2. Start with the customers you already have in that tier: interview them, learn why they bought, make them references.
3. Build the minimum enterprise readiness: the security pack, the top two integrations, a standard enterprise contract.
4. Run an account-based motion on a short list of named accounts (one-to-one or one-to-few ABM from the Channels track), with a seasoned enterprise seller.
5. Price and package it: a tier or platform fee that reflects the value and the cost to serve.
6. Protect the core: keep the existing motion running and funded. Many companies starve their current engine to fund the new one, then fail at both.

Set expectations with the board: the first year of an upmarket move produces pipeline and a few lighthouse customers, not a revenue step change. Show leading indicators: target accounts engaged, meetings with buying-committee members, pilots, pipeline value.
""".trim(),
        listOf(
            "Define the new tier precisely and start with the customers you already have there.",
            "Build minimum enterprise readiness before selling hard: security pack, key integrations, contract.",
            "Run upmarket as a separate, funded motion — and protect the core engine.",
        ),
        listOf(
            QA("The CEO wants to go upmarket because 'bigger deals'. What do you check first?", "Whether larger customers already succeed and retain better, whether the product can meet enterprise requirements, and whether the company can fund a much longer cycle."),
            QA("The CEO plans to sell enterprise deals with the current team, website and contracts. What will change that they haven't planned for?", "The buyer (a committee, with procurement and security), product requirements (SSO, permissions, SLAs), a much longer cycle, different economics, an ABM marketing model, and heavier proof (references, security documents)."),
            QA("To fund the enterprise push, the CEO wants to move the two best mid-market reps and half the marketing budget. What's the risk?", "The classic failure: starving the motion that pays the bills to fund one that won't pay for a year, then failing at both. Ring-fence the core motion's budget and team; fund the new one separately with milestones."),
            QA("What should the board expect in year one of an upmarket move?", "Pipeline, engaged target accounts, pilots and a few lighthouse customers — not a revenue step change."),
        ),
        example = """
ShiftWell considers physio and rehab groups with 20+ sites. Evidence: three such groups are already customers (bought one site at a time), retain at 100% and run at 160% net revenue retention.

Requirements from interviews: single sign-on, group-level reporting, an integration with the main clinical record system, a security questionnaire answered in writing, and one contract for all sites.
Plan: Group Enterprise tier (platform fee plus per-practitioner pricing), average contract about $90k a year (vs $7,560 in the core); security pack and SSO in two quarters; one enterprise seller hired; one-to-one ABM on the 10 largest named groups and one-to-few on 30 more; the three existing group customers as references.
Year one: 22 of 40 groups engaged, 9 pilots, 4 signed ($360k ARR). Core motion kept fully funded and still grew 24%.
""".trim(),
        exercise = Exercise(
            "For a company in your niche, write the upmarket plan: the new tier defined precisely, the evidence it's ready, the enterprise requirements, the ABM motion, pricing, how you'll protect the core, and the year-one indicators you'd show the board.",
            listOf("Precise new tier", "Evidence-based readiness", "Concrete enterprise requirements and motion", "Core protected; realistic board expectations"),
        ),
        sources = listOf("Geoffrey Moore — Crossing the Chasm", "Jacco van der Kooij — Blueprints for a SaaS Sales Organization", "Sangram Vajre — Account-Based Marketing for Dummies"),
        withAi = """
Enterprise buyers increasingly run vendors' security questionnaires, contracts and claims through AI reviews early in the cycle. Have complete, current, downloadable security and compliance documents ready before you go upmarket — gaps that a human reviewer might wave through, an automated review flags.
""".trim(),
        breaks = """
Sometimes "upmarket" is an escape from a weak core: the founder is bored with small customers, or the core has a retention problem nobody wants to face. Fix the core before adding a harder motion on top.

Some products genuinely don't scale up: built for small teams, priced for small budgets, with an architecture that can't meet enterprise needs without a rebuild. In that case, the better strategy may be to own the small and mid-market segment completely.

And moving down-market (smaller customers, self-serve) has its own traps: lower prices need much lower acquisition and service costs. The Product marketing & GTM track's self-serve economics apply.
""".trim(),
    ),

    Lesson("up2", "Selling to enterprise buying committees", 7, """
In complex B2B purchases, nobody buys alone. Forrester's 2026 State of Business Buying (nearly 18,000 buyers) found buying groups growing: when a purchase includes generative AI features, the group doubles, from seven people to fourteen, and procurement is a decision-maker in 53% of purchases. Nearly all buyers (94%) use AI during the process. Gartner's May 2026 survey found 69% of B2B buyers turn to sales reps to check what AI has told them — reps matter most at the moments of doubt. And Gartner's older finding still holds in spirit: buyers spend only a small part of the journey with suppliers (around 17% of their time in its 2019 research, shared across every supplier). Most of the decision happens when you're not in the room.

Map the buying committee for every target account:
- Economic buyer: owns the budget and the final decision (often a COO, CFO or CEO).
- Champion: wants the change and will sell internally — your most important person.
- Users: the people whose daily work changes.
- Technical and security evaluators: IT, security, data, integration.
- Finance and procurement: price, terms, risk, vendor approval.
- Blockers: people who lose something if you win (an incumbent vendor's sponsor, a team whose role changes).

Each has a different question: Is it worth it? Will it work here? Is it safe? Is it affordable and contractible? What happens to me?

Marketing's job in enterprise is buyer enablement — helping the committee reach a decision when you're absent:
- Champion kits: a short business case template with their numbers, an executive summary they can forward, answers to the hard questions they'll get internally.
- Role-specific content: the ROI model for finance, the security pack and architecture overview for IT, the rollout plan and training for operations, user stories for the teams affected.
- Peer proof: references in the same tier and industry, case studies with numbers, review-site and analyst presence.
- Executive engagement: small roundtables, peer dinners, executive briefings — where senior buyers meet peers who've already bought.

Mutual action plan: a shared document with the champion listing every step to a decision — evaluations, security review, legal, procurement, budget approval — with owners and dates on both sides. It exposes hidden steps early and keeps momentum.

Multi-threading: relationships with several members of the committee, not just the champion. Deals with one contact die when that person leaves, changes role, or loses the internal argument.

Measure at the account level: committee coverage (how many roles engaged), meetings with the economic buyer, stage progression, and the time each stage takes.
""".trim(),
        listOf(
            "Map every target account's committee: economic buyer, champion, users, technical, finance/procurement, blockers.",
            "Give champions a kit: business case, forwardable summary, answers to internal objections.",
            "Run a mutual action plan and multi-thread every deal.",
        ),
        listOf(
            QA("Your champion loves you but the deal stalls in procurement. What was missing?", "A mutual action plan mapping procurement, security and legal steps early, and relationships beyond the champion (multi-threading)."),
            QA("Procurement joins at week ten of a deal and asks for things nobody prepared for. You had mapped four people. What went wrong, and what do you change?", "The buying group was under-mapped — Forrester finds groups of seven to fourteen, with procurement a decision-maker in about half of purchases. Map procurement, security and legal at the start, put their steps in a mutual action plan, and multi-thread beyond the champion."),
            QA("You know the champion and the economic buyer. Who else do you need to map before the proposal?", "Users, technical and security reviewers, finance or procurement, and likely blockers — each has different concerns, and any of them can stop the deal late."),
            QA("The champion says 'send me something I can share internally'. What do you send?", "Buyer enablement: a short business case in their numbers, role-specific one-pagers (security, finance, users) and peer proof — material that lets the champion win the argument when you're not in the room."),
            QA("Your champion has just been moved to another division mid-deal. What should you have done earlier?", "Multi-threaded: built relationships with the economic buyer, users and procurement so the deal didn't live in one person. Now, ask the champion for introductions before they leave the role."),
        ),
        example = """
Target: a 30-site rehab group. Committee:
- COO (economic buyer): "Will this raise room utilisation and cut admin cost?" → ROI model with their site data.
- Head of clinical operations (champion): needs to win the internal argument → champion kit: one-page business case, executive summary, rollout plan.
- IT and security: SSO, data protection, clinical-record integration → security pack, architecture overview, call with ShiftWell's CTO.
- Finance and procurement: three-year cost, terms → standard enterprise contract, pricing by phase.
- Site managers (users): fear of disruption → two-site pilot with their own staff, user stories from a similar group.
- Blocker: the regional manager who championed the old system → invited to define pilot success criteria.
Mutual action plan: 11 steps over 14 weeks, owners on both sides. Signed in week 15.
""".trim(),
        exercise = Exercise(
            "Pick a target account typical of the upper tier in your niche. Map the buying committee (role, question, content or action for each), write the champion kit contents, and draft the mutual action plan with steps, owners and dates.",
            listOf("Complete committee map with real concerns", "Useful champion kit", "Realistic mutual action plan", "Multi-threading built in"),
        ),
        template = "discovery",
        sources = listOf("Forrester — The State of Business Buying, 2026", "Gartner — B2B buyer survey (May 2026) and research on the B2B buying journey", "Brent Adamson, Matthew Dixon & others — The Challenger Customer", "Jacco van der Kooij — Blueprints for a SaaS Sales Organization"),
        withAi = """
Buying groups now use AI to research vendors, summarise proposals and prepare procurement — and Gartner finds most buyers then turn to a sales rep to check what the AI told them. Make the champion kit easy to summarise accurately, and be the person who helps the committee verify claims, not just the one who makes them.
""".trim(),
        checked = "2026-12-12",
        breaks = """
Not every deal needs the full committee treatment. In mid-market companies, two or three people often decide; over-engineering the process slows down deals that could close quickly. Match the effort to the actual buying process you discover.

The famous statistics are averages from specific studies and years; your buyers may differ. Use them to make the point, then map the real process in your accounts — that's what counts.

And no amount of buyer enablement fixes a weak value case. If the economic buyer doesn't believe the outcome is worth it, champion kits won't change the answer.
""".trim(),
    ),

    Lesson("up3", "Entering a new country", 7, """
International expansion looks like a growth shortcut on a board slide. In practice it's a new market entry with a new set of buyers, competitors, rules and costs — and a classic way for growing companies to spread themselves too thin.

Choose the market with evidence:
- Demand: inbound signups, traffic and organic interest from the country already; partners or customers asking.
- Similarity: language, buying behaviour, regulation and the way the problem shows up — the closer to your home market, the cheaper the entry.
- Competition: who already owns the segment there, and is there a gap your positioning fits?
- Size and economics: enough target accounts, at prices that support your CAC.
- Requirements: legal entity, tax, invoicing, data protection and data residency, industry regulation, language and support hours.

Test before committing:
- Run demand tests: localised landing page and search campaigns, a waitlist, outreach to a list of target accounts, partner conversations.
- Sell the first customers remotely or through a partner, with founders or senior sellers, before hiring locally.
- Learn the local objections and proof needs; adjust positioning (the alternatives buyers consider may be different).

Localise what matters, in order:
1. Positioning and proof: local competitors, local customer references, local language in messaging.
2. Commercial basics: local currency pricing, payment methods, contracts and tax.
3. Product and support: language, regulation-driven features, support hours.
4. Brand: names, assets and claims that work in the new language and culture.

Go-to-market sequencing: often partners and channels first (local resellers, associations, integration partners who already serve the market), then targeted marketing, then local hires once there's traction. A first local hire is usually a senior seller or country lead who can sell and build, not a large team.

Define success and kill criteria up front: target accounts engaged, pipeline, first customers, CAC and payback compared with the home market, by a date. If the test misses, stop or redesign — don't let a market linger half-entered.

And protect the home market. International expansion consumes leadership attention more than money; the core must keep its owner and its budget.
""".trim(),
        listOf(
            "Choose markets on evidence: existing demand, similarity, competition, size, requirements.",
            "Test demand and sell first customers remotely or via partners before hiring locally.",
            "Set success and kill criteria with a date — and protect the home market.",
        ),
        listOf(
            QA("The board wants to open three countries this year. Your advice?", "Pick one on evidence, test demand and sell first customers via partners or remotely, with clear success and kill criteria — three at once spreads attention too thin."),
            QA("The board suggests Germany because 'it's the biggest market in Europe'. What else do you weigh?", "Existing demand (any organic signups or customers?), similarity to home markets, local competition, economics, and requirements — language, data hosting, and Germany's consent rules for B2B email. Size alone is a poor reason."),
            QA("You're entering a new country on a small budget. What do you localise first?", "Positioning and proof: local alternatives, local references and language. Then commercial basics (currency, tax, contracts), then product and support, and the brand last."),
            QA("The board wants to open a 10-person office in the new country. What do you propose instead?", "One senior seller or country lead who can sell and build, supported remotely and through partners, with success and kill criteria. Scale the team after the first customers prove demand."),
        ),
        example = """
Crewline considers Canada (the PE plan's "next chapter").
Evidence: 4% of trial signups already from Canada with no marketing; CoolBook (acquired HVAC tool) has 40 Canadian customers; trades and buying behaviour similar; two local competitors, neither strong in commercial HVAC; requirements — CAD pricing, provincial sales taxes, French for Quebec (Bill 96 tightened French-language rules for commerce and contracts), Canada's anti-spam law (CASL) for any email outreach, and customer questions about data storage.
Decision: start with English-speaking provinces; Quebec later with French product and support.
Test (two quarters): CAD pricing page, localised search campaigns, partnership with a national HVAC contractors' association, and outreach to 150 target contractors by a US-based senior seller — CASL-compliant (implied consent from published business contacts, relevance to their role, dated records, unsubscribe in every message).
Success criteria: 15 new logos (not counting CoolBook's 40 migrating accounts), CAC within 20% of the US figure. Kill criteria: fewer than 8 new logos or CAC above 1.5× the US by the end of Q2 — stop and keep serving existing Canadian customers from the US.
Result: 18 new logos plus 36 of the 40 CoolBook accounts migrated; CAC 12% higher than the US. Next: a Toronto-based country lead and data hosting in Canada.
""".trim(),
        exercise = Exercise(
            "For a company in your niche, choose the next country with evidence on the five factors, design a two-quarter entry test (demand tests, partners, first sales), what you'd localise first, and the success and kill criteria.",
            listOf("Evidence-based choice", "Low-cost test before commitment", "Sensible localisation order", "Clear success and kill criteria"),
        ),
        template = "launch",
        sources = listOf("Pankaj Ghemawat — Redefining Global Strategy (CAGE distance framework)", "Gabriel Weinberg & Justin Mares — Traction"),
        withAi = """
AI translation has cut the cost of testing a market, but not of getting it right. In Quebec, French-language rules (tightened by Bill 96) cover commercial content and contracts, and regulated claims need professional review in every language. Machine-translate drafts; have a local professional approve anything customers or regulators will read.
""".trim(),
        breaks = """
For some businesses, international is the only path: a home market too small to sustain growth, or customers who are themselves global and expect global coverage. Then the question isn't whether but how fast — the testing logic still applies, but the timeline compresses.

Digital self-serve products often go international by default: customers arrive from everywhere. There, "entering" a country means deciding where to invest in localisation and marketing, not opening an office.

And regulation can override everything else. In healthcare, finance, education or government markets, local legal and data requirements may make a country far more expensive than its size suggests. Find out early, with local advice.
""".trim(),
    ),

    Lesson("up4", "Category creation — and when not to", 6, """
Every so often a founder decides the company is "creating a new category". Sometimes that's exactly right: the company sees a problem in a new way, and owning the category name and point of view lets it dominate as the market forms. Much more often, it's an expensive way to confuse buyers.

The case for category creation (popularised by Play Bigger, by Al Ramadan and colleagues): markets organise around categories; the company that defines a category's problem and becomes its reference point tends to capture a disproportionate share of its value. The work is "category design": naming the problem, teaching the market why the old way fails, and positioning the company as the obvious answer — a point of view, not just a product.

What it takes:
- A genuinely new problem framing that buyers recognise once explained — not just a new feature.
- A market large enough to be worth educating.
- Time and money: years of education, content, events, PR, analyst relations and sales effort before demand arrives on its own.
- Timing: the market must be ready to accept the new framing (often because of a technology shift, regulation or a change in how buyers work).
- A leadership team willing to say the same thing, consistently, for years.

The risks: buyers don't search for a category that doesn't exist, budgets don't have a line for it, analysts and peers don't recognise it, and sales cycles stretch while prospects work out what you are. Small companies can run out of runway educating a market a better-funded competitor later harvests.

The usual better answer, especially at fractional clients' stage: April Dunford's "big fish, small pond" — position as a distinctive subsegment of an existing category buyers already understand ("scheduling for multi-practitioner clinics"), or as a clear alternative within a known budget line. You get the clarity of a known category and the differentiation of a specific position.

If you do pursue a new category: write the point of view (the problem, why now, the new approach), test it with buyers until they repeat it back, use it everywhere consistently, recruit allies (partners, analysts, customers who'll champion the new way), and measure category adoption — search interest in the category term, analysts and press using it, competitors adopting your language.
""".trim(),
        listOf(
            "Default to a subsegment of a known category; create a category only with strong reasons.",
            "If creating one: a point of view on the problem, tested until buyers repeat it.",
            "Measure category adoption: search interest, analysts, press and competitors using the term.",
        ),
        listOf(
            QA("A seed-stage founder with 14 months of runway wants to 'create a category'. Your view?", "Risky: category education takes years and money. Position as a distinctive subsegment of a known category, unless the problem framing is genuinely new and buyers already pull for it."),
            QA("A founder is convinced they've created a new category. What must be true for that to be worth it?", "A genuinely new problem framing buyers recognise, a market big enough to pay for education, money and years to teach it, timing that buyers are ready for, and consistent leadership. Missing any one, a subsegment of a known category is safer."),
            QA("The founder's category launch got press, but pipeline is flat and competitors are now using the term. What happened?", "Buyers don't search or budget for the new category yet, so demand stays slow — and better-funded competitors can harvest what you educated. Anchor sales in a known budget line while the category story builds."),
            QA("Two years into a category push, the board asks if it's working. What do you show?", "Search interest in the category term, analysts and press using it, competitors adopting the language — and pipeline from buyers who use the term unprompted."),
        ),
        example = """
Ledgerly (fintech for agencies, bootstrapped and profitable, $2.5M ARR — it can fund one major bet a year) wants to launch the category "Agency Finance OS".
Test: 12 agency founders shown the category name — 2 understood it; asked what it replaces, most said "our accountant and spreadsheets". Search interest in the term: none. Budget line: "accounting software".
Decision: position as "cash-flow forecasting for agencies" — a clear subsegment of finance software buyers already budget for — with a sharp point of view: "Agencies don't go broke from lack of profit; they go broke waiting to get paid."
Six months later: demo-to-opportunity rate 24% → 36%; sales cycle 52 → 38 days. Point of view used in content and the pitch; the "OS" story saved for later, when the product covers more of the finance workflow and the company can afford to teach it.
""".trim(),
        exercise = Exercise(
            "For a company in your niche (or one you know) that talks about creating a category, test the case against the five requirements, then write the alternative 'big fish, small pond' positioning and the point of view you'd use either way.",
            listOf("Honest test against requirements", "Clear subsegment alternative", "Sharp point of view on the problem", "Measurement of adoption considered"),
        ),
        template = "positioning",
        sources = listOf("Al Ramadan, Dave Peterson, Christopher Lochhead & Kevin Maney — Play Bigger", "April Dunford — Obviously Awesome (big fish, small pond)", "Geoffrey Moore — Crossing the Chasm"),
        withAi = """
AI shifts are creating new categories (and killing old ones) faster than usual. That raises the value of a clear point of view on the problem — and of naming it so AI assistants repeat it. Category creation still needs the same patience and funding.
""".trim(),
        breaks = """
When a genuine technology or regulatory shift makes the old categories inadequate, sticking to an existing category label can make a company look like a lesser version of incumbents. If buyers already pull for something new — asking for it in their own words — category design can be the right bet.

Well-funded companies with long horizons can afford to educate a market; their calculus differs from a bootstrapped company's. Advice depends on runway and funding, not only on the idea.

And "subsegment" positioning still needs a point of view. A company that hides in an existing category without a sharp story about the problem simply becomes another vendor in the list.
""".trim(),
    ),
))
