package com.lujurnaght.fractionalcmo

/** Track: Channels & demand. Where buyers come from — now and after AI. */
val CHANNELS = Track("channels", "Channels & demand", "Channel fit, demand creation, paid, content, outbound, partners, AI search, experiments.", listOf(

    Lesson("ch1", "Channel-market fit", 7, """
Brian Balfour's four fits: product–market, product–channel, channel–model and model–market. A channel works only if it fits how the product is bought and what the business can afford to pay per customer.

Deal size decides most of it. A $500-a-year product can't pay for field sales or events. A $200k contract won't close from a social ad — it needs relationships, account-based work and a sales team. Between those extremes, inbound, outbound, partners and product-led motions each fit a band.

Channels also fit buyers' behaviour: do they search for a solution (search, review sites), ask peers (communities, referrals), follow experts (content, podcasts), or buy through someone they already use (partners, marketplaces)?

Most companies that grow well win with one or two core channels, not eight mediocre ones. Traction's Bullseye method (Weinberg & Mares): brainstorm across all channels, test the three most promising cheaply, then focus on the one that works until it saturates.

Channels decay. Costs rise as competitors arrive; formats fatigue. Always keep a small experiment running on the next channel before the current one saturates.

Your job is often to stop the company doing too many things badly.
""".trim(),
        listOf(
            "Check deal size against channel cost before approving any channel.",
            "Ask how buyers in the ICP actually find solutions.",
            "Test three, scale one, keep one experiment running.",
        ),
        listOf(
            QA("A \$4,000-a-year product with a field sales team is losing money on every deal. Which of Balfour's four fits is broken?", "Channel–model fit (the channel's cost doesn't fit the price). The four: product–market, product–channel, channel–model, model–market."),
            QA("Two companies in the same industry: one sells \$500/year, one \$150k/year. Why can't they use the same channels?", "Deal size and how the buyer buys decide which channels are viable — the first needs self-serve and low-cost channels, the second can afford sales and ABM."),
            QA("The CEO wants to try eight channels at once. What does the Bullseye method suggest?", "Brainstorm all channels, test the top three cheaply, then focus on the one that works."),
            QA("A \$3,000-a-year product with 70% gross margin has CAC of \$9,000 through inside sales. The CEO wants to hire two more reps. What do you say?", "Contribution is about \$2,100 a year, so a \$9,000 CAC takes over four years to pay back — the channel doesn't fit the model. Before adding reps, move small deals to self-serve, partners or marketplaces and keep sales for the larger accounts that can pay for it."),
        ),
        example = """
ShiftWell ($7,560 ACV, clinics with an office manager):
Field sales — too expensive. Paid social — clinic managers aren't browsing for software there.
Search — yes, but only high-intent terms ("room scheduling for clinics").
Partners — practice-management vendors already sell to the ICP and lack scheduling: strongest fit.
Decision: partners as the core channel, high-intent search as support, everything else stopped.

Elsewhere — Northline (DTC): channel fit tested by contribution margin, not ROAS. Paid social: fit for prospecting, but 70% dependence was a risk. Search: strong for branded and specific product terms. Retail partners: a two-store test with an outdoor retailer reached a new segment at a lower blended CAC. Decision: paid social as core, retail partnership as the second channel, affiliate coupon sites cut.
""".trim(),
        exercise = Exercise(
            "For a company in your niche, evaluate five channels against deal size and buyer behaviour, pick the core channel and one support channel, and say what you'd stop.",
            listOf("Uses deal-size logic", "Grounded in buyer behaviour", "Clear focus", "Credible stop list"),
        ),
        sources = listOf("Brian Balfour — 'Four Fits' essays (Reforge)", "Gabriel Weinberg & Justin Mares — Traction"),
        withAi = """
AI is changing channels themselves: search shifts toward AI answers, outbound inboxes fill with machine-written messages, and buyers' agents start shortlisting vendors. Re-test channel fit more often than before — a channel that worked last year may have been reshaped. Use agents to monitor channel economics weekly and flag saturation early.
""".trim(),
        deeper = """
Running a channel review for a client.

1. List every channel currently used and every plausible one (Weinberg and Mares list nineteen traction channels; for B2B add partner ecosystems, marketplaces, communities and AI search).
2. For current channels, build the economics: spend, pipeline, won revenue, CAC, payback, and trend over four quarters. Note what's measured badly.
3. Score each plausible channel on the four fits: does it reach the ICP (product–channel), can its cost fit the price and margin (channel–model), does it suit how buyers buy (deal size, buying committee, urgency), and can the company execute it with its team and budget?
4. Pick the top three for cheap tests: a defined budget, time box (four to eight weeks for fast channels, longer for slow ones like SEO or partnerships), a success threshold set in advance, and a clear owner.
5. Concentrate on the winner. Put most effort into making one or two channels work well before adding more.

Recognising channel saturation. Signs: rising CPCs or CPMs at flat volume, falling conversion as you widen targeting, more of the same buyers seeing you repeatedly, and diminishing returns on each extra dollar. When a core channel saturates, the next growth comes from a new channel, a new segment, or demand creation to grow the pool — not from more budget in the same place.

Channel concentration risk. If one channel delivers more than about 60–70% of pipeline, the company is exposed to algorithm changes, price rises or policy shifts. Build a second channel before you need it.

Matching channels to growth stage: early companies win with founder-led sales, outbound and one strong inbound channel; growth-stage companies add partners, paid and content at scale; mature companies add brand, events and multiple segment-specific motions.

Common mistakes: testing too many channels at once with too little budget each; judging slow channels on fast timelines; copying a competitor's channels without their economics; and abandoning a working channel because it's 'boring'.
""".trim(),
        breaks = """
The 'one or two core channels' rule is for companies finding traction. Larger companies with proven economics often run many channels well, because each segment buys differently. Concentration is a stage, not a permanent law.

Bullseye testing assumes tests are cheap and fast. Some channels — SEO, community, partnerships — take months to show signal; a 'cheap test' will wrongly kill them. Match the test length to how the channel works.

And channel–market fit can change suddenly: a platform algorithm, a privacy change, a competitor flooding the auction. Keep monitoring the economics of the core channel, not just its volume.
""".trim(),
    ),

    Lesson("ch2", "Creating demand vs capturing it", 7, """
Capturing demand harvests intent that already exists: search, review sites, comparison pages, retargeting. It's efficient but capped by how many buyers are in-market. The B2B Institute's widely cited 95:5 rule (from John Dawes's research) estimates that only around 5% of B2B buyers are in-market in a given quarter, because most companies replace a supplier every few years.

Creating demand builds memory and preference among the other 95%: content, community, podcasts, events, brand campaigns, founder-led social. It pays later — and it's what makes capture cheaper, because buyers already know you when they start searching.

Companies that only capture flatten out when they've harvested the available intent. Companies that only create run out of cash before it pays back. The balance depends on stage and runway: early and cash-tight, lean on capture and direct outreach; with more runway, invest steadily in creation.

Measure them differently. Capture shows in last-click attribution. Creation mostly doesn't — measure it with self-reported attribution ("how did you hear about us?"), branded search growth, direct traffic, share of voice, and how often prospects mention your content.

The common mistake is cutting creation because "it doesn't show in attribution" — then wondering why capture costs rise six months later.
""".trim(),
        listOf(
            "Diagnose whether the client is capture-heavy or creation-heavy.",
            "Measure creation with self-reported attribution and branded search.",
            "Never cut creation only because last-click can't see it.",
        ),
        listOf(
            QA("Only a handful of target accounts are buying this quarter. What does the 95:5 rule say about the rest?", "About 95% are future buyers — reach them now so you're on the shortlist when they enter the market."),
            QA("The CFO says demand creation 'can't be measured'. What signals do you show?", "Self-reported attribution, branded search, direct traffic, share of voice and prospects mentioning your content."),
            QA("A company spends everything on search and retargeting; CPCs are up 30% in a year and volume is flat. The CFO calls it 'efficient'. What's actually happening?", "They've harvested the in-market demand that exists and are bidding against competitors for the same few buyers. Without creating demand among future buyers, capture costs keep rising. Move a share into reach and memory, and judge it on branded search and 'heard of us' within two quarters."),
            QA("The CFO wants to cut all spend that doesn't show in last-click attribution. What happens six months later?", "Capture costs rise and volume flattens as fewer future buyers know the brand — the demand creation that fed search is gone."),
        ),
        example = """
A client's dashboard says LinkedIn content "generates 2% of leads". The demo form's "how did you hear about us?" field says 31% mention the founder's posts. Branded search is up 60% since the posts started.
Decision: keep the content, add self-reported attribution to every form, and report both views to the board.

Elsewhere — Northline (DTC): paid social prospecting was creation; branded search and retargeting were capture. When prospecting was cut for a quarter to 'improve ROAS', branded search volume fell 22% two months later and blended CAC rose. The split was restored, with a geo holdout to measure prospecting's real effect.
""".trim(),
        exercise = Exercise(
            "For a company in your niche, propose a creation/capture split with reasons, and three ways you'd measure the creation side.",
            listOf("Split fits stage and runway", "Clear reasoning", "Good creation metrics", "Board-ready explanation"),
        ),
        sources = listOf("The B2B Institute (LinkedIn) — 95:5 rule research", "Les Binet & Peter Field — The Long and the Short of It"),
        withAi = """
As AI floods feeds and inboxes with generic content, demand creation that's distinctive — a real point of view, original data, recognisable people — becomes rarer and more valuable. Use agents to scale distribution and repurposing; keep the ideas and the voice human. Capture is increasingly mediated by AI assistants, so make sure they find accurate facts about you.
""".trim(),
        checked = "2026-12-12",
        deeper = """
Designing a balanced demand programme.

Demand creation reaches future buyers with things worth remembering: points of view, education, original data, stories, entertainment, presence in communities. Demand capture converts people already looking: search, review sites, comparison pages, retargeting, demo offers, outbound to accounts showing intent.

Setting the split. There's no universal number. Start from the situation: if capture channels are saturated and costs rising, shift toward creation; if runway is short, keep capture strong and creation lean but consistent. Many B2B companies under-invest in creation (often under 20% of spend); moving toward a more balanced split, like the roughly 50/50 brand/activation balance in the Brand track, usually pays off over 12–24 months.

What good creation looks like in B2B:
- Ungated, genuinely useful content distributed where buyers spend time (LinkedIn, podcasts, newsletters, communities), not only on your blog.
- A consistent point of view on the buyer's problem, repeated for months.
- Founders and experts as voices — people follow people more than logos.
- Original data (benchmarks, surveys) that others cite.

Measuring it without fooling yourself: self-reported attribution ('how did you hear about us?') on forms and in discovery; branded search and direct traffic trends; share of prospects who've heard of you; engagement from target accounts; and pipeline velocity and win rates for engaged accounts. Look at quarters, not weeks.

Connecting creation to capture. Creation should feed capture: retarget engaged audiences, offer the next step to people who engage repeatedly, and pass account-level signals to sales. The two halves work as a system.

Common mistakes: gating everything (fewer people see it); measuring creation with last-click attribution and then cutting it; creating content for marketers rather than buyers; and inconsistency — a burst of content then months of silence.
""".trim(),
        breaks = """
For a company with less than a year of runway, demand creation that pays back in 12–18 months may be a luxury. Capture and direct outreach come first; creation can be a small, consistent presence until cash allows more.

The 95:5 rule is a useful average for considered B2B purchases. In categories with frequent or urgent purchases, a much larger share of buyers can be in market at any time, and capture gets a larger role.

And 'creation' isn't automatically valuable. Content nobody in the ICP reads, or brand campaigns to the wrong audience, don't create demand — they create invoices. Measure creation with the signals in this lesson and cut what doesn't move them.
""".trim(),
    ),

    Lesson("ch4", "Paid acquisition without burning cash", 8, """
Paid channels are the fastest way to buy growth — and the fastest way to burn money. Run them like an investor.

Start from economics: the most you can pay per customer comes from gross margin and payback targets, not from the platform's suggested bids. Then carry that number down the funnel. Platforms report cost per lead or per demo, not per customer, so multiply your maximum CAC by the conversion from that step to a closed deal: that's the most a lead or demo is worth. Skip this step and you will happily scale "cheap" leads that never become profitable customers.

Test properly: a clear hypothesis, one variable at a time where possible, enough budget to reach meaningful numbers, and kill criteria set in advance ("if cost per qualified demo is above $240 once an angle has 20 demos, we stop"). Size tests by outcomes, not dollars: an angle needs roughly 20–30 qualified conversions before its cost is readable. A budget too small for that can only show direction — say so rather than declaring a winner.

On modern platforms, creative is the targeting. Algorithms find audiences; your job is to feed them many distinct creative angles grounded in customer research — pains, outcomes, objections — and to refresh before fatigue.

Measure honestly. Platform-reported conversions over-count. Track to qualified pipeline and revenue in the CRM, and run incrementality tests (geo holdouts, on/off periods) for big budgets.

For e-commerce, watch contribution margin, not ROAS alone: break-even ROAS is 1 ÷ contribution margin, so at a 30% margin a ROAS of 3 loses money — and more so if many buyers were existing customers.

New paid surfaces. ChatGPT started selling ads in the US in February 2026, opened a self-serve Ads Manager in May and reached 89 countries by October. Google is putting ads and shopping inside AI Mode. Treat assistant ads like any new channel: a small, capped test, judged on qualified pipeline or contribution with a holdout where possible — not on the platform's own conversion count. And platforms increasingly generate creative for you; keep a human approving anything that carries claims, prices or the brand.

Scale gradually; most platforms punish sudden big jumps in budget. And keep paid as one part of the mix — a company entirely dependent on one ad platform is one policy change from a crisis.
""".trim(),
        listOf(
            "Set the maximum CAC from margin and payback, then carry it down the funnel to a max cost per lead or demo.",
            "Write kill criteria before every test.",
            "Track paid to CRM pipeline, not platform conversions.",
        ),
        listOf(
            QA("ARPA \$630, 80% margin, 12-month payback target. Sales costs \$2,400 per won deal. The agency says max CAC is \$6,048 and bids to it. What's wrong?", "\$6,048 is the fully loaded ceiling. Paid media can only use what's left after sales costs — about \$3,650 per customer. Bidding to \$6,048 on media alone overshoots payback by two-thirds."),
            QA("Your targeting options shrink on every ad platform. What drives who sees your ads now?", "The creative: algorithms find audiences, and distinct creative angles tell them whom to find."),
            QA("Meta reports ROAS of 3.0 on a 30%-margin product. Making money?", "No. Break-even ROAS is 1 ÷ 0.30 ≈ 3.33, so every attributed order loses money before returns — and if some buyers were existing customers, the true return is lower still."),
            QA("Max CAC is \$6,000; 5% of demos become customers. An angle costs \$350 per demo. Keep it?", "No: \$350 ÷ 0.05 = \$7,000 implied CAC, above the \$6,000 limit. Max cost per demo is \$6,000 × 0.05 = \$300."),
            QA("Platform-reported ROAS is 4.0; a geo holdout shows almost no drop in revenue when ads pause. What's going on?", "The platform is claiming sales that would have happened anyway — mostly existing customers or brand searchers. Incrementality, not attribution, is the truth."),
        ),
        example = """
ShiftWell max CAC for 12-month payback: $504 × 12 = $6,048, fully loaded. Sales time, SDR and tools cost about $2,400 per won clinic, so the media ceiling is about $3,650 per customer.
Carry it down the funnel: qualified demo → opportunity 30%, opportunity → won 22%, so 6.6% of qualified demos become customers. Max media cost per qualified demo = $3,650 × 0.066 ≈ $240.
Test: high-intent search, 3 angles (double bookings / room utilisation / insurance rejections), sized for about 30 qualified demos per angle — roughly $22,000 over eight weeks. A smaller budget can only show direction (click-through, demo rate), and should be read that way.
Kill criteria: cost per qualified demo above $240 once an angle has 20 demos.
Result: "double bookings" angle at $205 per qualified demo (implied media CAC ≈ $3,100, inside the limit); the other two above $500 — killed. Scale the winner by ~20% a week, and re-check the implied CAC as volume grows, because the next demos usually cost more.

Elsewhere — Northline (DTC): max CAC came from 12-month contribution, not one order. First order $55.70 plus a 31% chance of a second ($17.27) ≈ $73 of contribution before ad cost — the break-even ceiling. With a safety margin for discounting and uncertainty in the repeat rate (the 58% is already after returns and fees), the working max CAC was set at $60. Past buyers were excluded from prospecting audiences, and creative angles came straight from switch interviews (broken zips, wet trails, five-winter jackets).
""".trim(),
        exercise = Exercise(
            "Design a paid test for a company in your niche: max CAC and the max cost per lead or demo it implies (show the math), hypothesis, three creative angles from customer pains, budget and kill criteria.",
            listOf("Correct economics", "Clear hypothesis", "Angles from real pains", "Firm kill criteria"),
        ),
        sources = listOf("Gabriel Weinberg & Justin Mares — Traction", "Common Thread Collective — paid social and contribution margin writing"),
        withAi = """
Ad platforms increasingly automate targeting, bidding and even creative generation. That leaves three levers in your hands: the economics you feed them (the conversion events and values you send back), the creative strategy and brand control, and the measurement that keeps them honest. Use agents to produce and test variants within your brand rules; review what goes live.
""".trim(),
        checked = "2026-12-12",
        deeper = """
Running paid acquisition as a system.

Economics first: calculate max CAC from margin and payback, then carry it down to max cost per lead, demo or opportunity using your funnel rates (as in the worked example). Set kill and scale criteria before spending.

Account structure: keep it simple. Separate campaigns by intent (brand, competitor, category, problem), by audience (prospecting vs retargeting) and by offer. Exclude existing customers and open opportunities from prospecting. Over-segmented accounts starve algorithms of data.

Feed the platforms real outcomes. Send qualified-lead, opportunity and closed-won events back to Google, Meta and LinkedIn (RevOps track) so bidding optimises for buyers, not form-fillers.

Creative system: develop angles from customer research (pushes, pulls, anxieties), produce several variants per angle, test in structured batches, retire fatigued creative on a schedule, and keep a library of what worked. On social platforms, creative is now the main lever for reaching the right people.

Measurement: platform reporting overstates impact. Check with CRM pipeline by source, self-reported attribution, and incrementality tests (geo or audience holdouts) for large budgets. Report cost per qualified opportunity and payback, not CTR or platform ROAS.

Scaling: increase budgets gradually (often 15–25% a week) while watching marginal cost per opportunity. When marginal cost passes your maximum, stop scaling — the next dollar is unprofitable even if the average looks fine.

Working with agencies: brief on outcomes and economics (Leading the machine track), insist on account ownership in the client's name, review search terms and placements yourself monthly, and compare agency claims against the CRM.

Common mistakes: optimising for cheap leads; ignoring marginal cost; letting retargeting and brand search inflate results; no exclusions; and judging new channels after two weeks.
""".trim(),
        breaks = """
Kill criteria based on cost per lead or demo assume the funnel rates downstream stay constant. A new channel or audience can produce cheaper leads that convert worse. Check the implied CAC from real downstream conversions after a few weeks, not just the front-end cost.

Scaling gradually is good practice on auction platforms, but in seasonal businesses (DTC before holidays, B2B before budget deadlines) waiting can miss the window. Plan scaling into the calendar.

And paid acquisition can be the wrong tool entirely when the category isn't searched and buyers don't respond to ads — common in niche B2B. Then partners, outbound and community usually beat any amount of bid optimisation.
""".trim(),
    ),

    Lesson("ch5", "Content and SEO that compounds", 8, """
Content compounds when it's built around what buyers actually search for and ask — and when it serves sales, not just traffic.

Prioritise by intent, bottom of the funnel first:
1. Comparison and alternative pages ("X vs Y", "alternatives to X").
2. Use-case and problem pages ("scheduling for clinics with shared rooms").
3. Pricing, integration and "how it works" pages.
4. Only then broad educational content.

Bottom-funnel pages have small volumes and high conversion; they pay back first.

Make content genuinely better: original data, real examples, expert opinions, clear answers. Thin content written for keywords increasingly loses — to better content and to AI answers that summarise it.

Every piece should have a job in the sales process: answering an objection, supporting a demo follow-up, giving salespeople something to send.

Distribution matters as much as creation: repurpose into posts, emails, sales enablement and partner materials.

Measure what matters: conversions and pipeline from organic, rankings for high-intent terms, and how often your content is cited in AI answers — not raw traffic.
""".trim(),
        listOf(
            "Start with comparison, use-case and pricing pages.",
            "Give every piece a job in the sales process.",
            "Measure organic pipeline and AI citations, not traffic.",
        ),
        listOf(
            QA("A client's blog has 80 'ultimate guides' and no comparison pages; leads from organic are poor. What do you build next, and why?", "Comparison and alternatives pages, then use-case and pricing/integration pages. Buyers near a decision search those, and assistants cite them; broad guides mostly feed AI summaries now."),
            QA("A CEO prefers big-volume keywords. Why start with bottom-funnel topics?", "Small volumes but high conversion and the fastest payback."),
            QA("The SEO agency reports 'traffic up 40%'. What should it report instead?", "Organic pipeline, rankings on high-intent terms, and AI citations."),
            QA("Organic traffic is down 25% year on year, but demos from organic are up. Problem?", "Probably not: AI answers and summaries absorb low-intent clicks while high-intent pages still convert. Report pipeline from organic, not traffic."),
        ),
        example = """
ShiftWell content plan, first 90 days:
"ShiftWell vs BigScheduler", "BigScheduler alternatives for multi-practitioner clinics", "How to stop double-booking treatment rooms", "Scheduling with insurance-aware booking", a pricing explainer.
Each page ends with a demo CTA and is linked in sales follow-up emails. Result tracked as demos and pipeline from organic.

Elsewhere — Crewline: the comparison page "Crewline vs [big platform] for commercial HVAC" became the single highest-converting page on the site. It admitted where the platform was stronger (residential jobs), which buyers said made the rest believable. Self-reported source showed 18% of deals mentioned it.
""".trim(),
        exercise = Exercise(
            "Write a first-90-days content plan for a company in your niche: five pages by intent, the job each does in sales, and how you'll measure them.",
            listOf("Prioritised by intent", "Clear sales job per piece", "Specific to niche", "Right metrics"),
        ),
        sources = listOf("Ross Simmonds — Create Once, Distribute Forever"),
        withAi = """
Agents can draft and refresh comparison, use-case and pricing pages, and keep them accurate when the product changes — the dull maintenance that used to let pages rot. What they can't supply is the reason to cite you: original data, a real customer example, an expert's judgment. Budget human time for those, and have an agent check monthly which of your pages assistants quote.
""".trim(),
        checked = "2026-12-12",
        deeper = """
Building content that sells, step by step.

1. Map buyer questions from sales calls, switch interviews, support tickets and search data. Group them by stage: comparing options, solving a specific problem, checking pricing and integrations, learning the basics.
2. Prioritise by intent and value: comparison and alternatives pages, use-case and problem pages for the ICP's top pains, pricing and integration pages, then education.
3. Write each page to win the buyer's decision: answer the question directly at the top, be honest about trade-offs, include proof (numbers, quotes, screenshots), and make the next step obvious.
4. Distribute: share key pieces through LinkedIn, newsletters, communities and sales; repurpose into short posts, videos and sales enablement.
5. Maintain: update high-value pages quarterly; prune or merge thin content.

Writing for humans, search and AI assistants at once: clear headings that mirror questions; a direct answer in the first paragraph; specific facts and numbers; structured comparisons (tables); consistent naming of your category and audience; author expertise visible. These help buyers skim, search engines understand and AI assistants cite.

Original data as a content moat. A yearly benchmark or survey in your niche earns links, citations, media coverage and sales conversations for months. It's the content competitors can't copy.

Content and sales. Ask sales which questions stall deals and build content that answers them; give reps a library organised by objection and stage; track which pieces appear in won deals.

Measuring: pipeline influenced and sourced by organic, conversion rate of high-intent pages, rankings for priority terms, citations in AI answers, and content use by sales. Traffic is a diagnostic, not a goal.

Common mistakes: publishing volume over quality; AI-generated generic content; topics chosen by keyword volume alone; no distribution; and never updating pages after publishing.
""".trim(),
        breaks = """
Bottom-funnel first works when buyers already search for the category and alternatives. In a new category or an unaware market, there may be almost no bottom-funnel searches; education content and distribution come first.

Comparison pages can attract legal threats or misrepresent competitors. Keep claims factual, dated and fair, and update them when the competitor changes.

And SEO is changing fast as AI assistants answer more questions directly. Treat this lesson's priority order as durable logic (intent first, usefulness, sales jobs) and the tactics as hypotheses to re-test each year.
""".trim(),
    ),

    Lesson("ch6", "Outbound and account-based for clients", 8, """
For higher-value deals, waiting for inbound is too slow. Outbound and account-based marketing (ABM) go to the best accounts directly.

Outbound done well is research-led and targeted: a tight account list from the ICP, triggers, personalised first lines, multi-touch sequences across channels, and a clear handoff to sales. AI makes research and personalisation cheap — which means generic volume has become worthless and relevance is the only edge.

ABM concentrates marketing and sales on a defined list of accounts:
- One-to-one: a handful of very high-value accounts with fully tailored programmes.
- One-to-few: clusters of similar accounts (same industry or problem) with tailored messaging.
- One-to-many: hundreds of accounts with light personalisation and targeted ads.

Make it a joint motion: marketing warms accounts (ads, content, events), sales and SDRs reach out, and both track account engagement — not just leads.

Measure accounts: coverage (contacts reached per account), engagement, meetings, pipeline and win rate on target accounts versus the rest.

Protect deliverability and reputation. The rules are concrete now: Gmail and Yahoo (since 2024) and Microsoft's Outlook.com (since May 2025) require bulk senders to authenticate with SPF, DKIM and aligned DMARC, offer one-click unsubscribe, and keep user-reported spam below 0.3% — aim for under 0.1%. Gmail moved from warnings to outright rejections in November 2025. Strictly these rules cover mail to personal mailboxes, but business mail filters apply the same signals. Send outbound from a separate, warmed-up domain, keep daily volume per inbox modest, verify lists, and stop any sequence whose complaint or bounce rate spikes. One spam-flagged domain can damage the company's email for months.
""".trim(),
        listOf(
            "Build outbound on a tight list, triggers and research.",
            "Choose 1:1, 1:few or 1:many ABM by deal size.",
            "Measure target accounts, not leads.",
        ),
        listOf(
            QA("You have 5 dream accounts worth \$300k a year each, 40 similar mid-market accounts and 500 smaller ones — and budget for one ABM programme. Where does it go?", "One-to-one on the 5 (each justifies dedicated research and plays), one-to-few on the 40 (clustered by industry and trigger), and the 500 through one-to-many programmatic and content. If budget allows only one, start with the 40: enough value per account, enough volume to learn."),
            QA("Every competitor now sends AI-personalised emails. What's your edge?", "Relevance — a true observation and a real hypothesis for this account — because personalisation is cheap now."),
            QA("The CEO asks if ABM is working after one quarter. What do you show?", "Coverage of target accounts and buying committees, engagement, meetings, pipeline and win rate on target accounts."),
            QA("An SDR team sends 2,000 AI-personalised emails a week with a 0.3% reply rate. Fix?", "Shrink the list to the ICP with real triggers, raise relevance (a true observation and hypothesis), and protect deliverability — volume without relevance is now worthless."),
        ),
        example = """
One-to-few cluster: 40 physiotherapy groups with 3–6 locations (about 20–30 practitioners each), buying the Group tier at roughly $15–20k a year — the only ShiftWell segment where account-based economics work.
Marketing: a benchmark report on room utilisation across multi-site physio groups, LinkedIn ads to their operations leads.
Sales: personalised outreach referencing the report and each group's growth (new locations).
Target: meetings with 12 of 40 accounts this quarter.

Elsewhere — Crewline (PE): one-to-few ABM for 120 commercial contractors with 50+ technicians. Asset: an annual benchmark of missed maintenance visits by trade. Plays: LinkedIn to operations directors, a roundtable for 12 operations leaders at an industry event, and SDR outreach referencing each contractor's recent contract wins. Pipeline from the cluster: about $650k in two quarters (27 opportunities).
""".trim(),
        exercise = Exercise(
            "Design a one-to-few ABM play for a company in your niche: the account cluster, the marketing asset, the outreach angle, and the targets.",
            listOf("Tight, sensible cluster", "Valuable asset", "Relevant outreach angle", "Measurable targets"),
        ),
        sources = listOf("Aaron Ross — Predictable Revenue", "Sangram Vajre — Account-Based Marketing for Dummies"),
        withAi = """
For ABM, agents make deep account research cheap: a brief per account with triggers, buying-committee names and a hypothesis, refreshed weekly. That means every competitor's outreach now looks researched too. The edge moves to the hypothesis — a true, specific reading of the account's problem — and to verifying every fact before it's sent.
""".trim(),
        checked = "2026-12-12",
        deeper = """
Running ABM and outbound that work in 2026.

Account selection: start from the ICP and the scoring model (RevOps track). For one-to-one, choose accounts where a win would be strategically important and you can genuinely tailor the approach (often 5–20). For one-to-few, cluster 20–100 accounts with a shared situation (same industry, trigger or tech stack). For one-to-many, use programmatic targeting of a few hundred to a few thousand accounts.

Research the buying committee: the economic buyer, champion candidates, users and technical evaluators. Map existing relationships (customers, investors, partners who know them).

Plays by tier:
- One-to-one: tailored point of view or mini-diagnostic, executive outreach, custom content, invitations to small events, and coordinated sales and marketing touches.
- One-to-few: a cluster-specific asset (benchmark for their industry, a playbook for their situation), targeted ads, roundtables, sequences referencing the shared situation.
- One-to-many: targeted ads, relevant content, and intent-triggered outreach.

Outbound that gets replies: a list built on fit plus triggers, research that produces a true observation and a hypothesis, short messages with an interest-based ask, multi-threading across the committee, and follow-ups that add value. AI is useful for research and drafting; humans should check facts and judge relevance.

Deliverability is infrastructure: separate sending domains, authentication, warm-up, low daily volumes per inbox, list hygiene, and easy opt-out. Poor deliverability silently kills outbound.

Measurement: account coverage (contacts per role), engagement by account, meetings with target accounts, pipeline and win rate in target accounts vs others, and cycle length. Report at the account level, not by lead counts.

Common mistakes: ABM lists too long to personalise; ads-only ABM with no sales coordination; ignoring the buying committee; high-volume generic sequences; and measuring ABM by MQLs.
""".trim(),
        breaks = """
ABM needs a defined list of accounts worth the effort. For low-ACV products with thousands of possible buyers, ABM economics rarely work; programmatic demand generation does better.

Outbound regulation varies: in parts of Europe, cold email to individuals needs care with consent and legitimate interest; some countries restrict cold calling. Check the rules for each market before scaling sequences.

And outbound can damage the brand. Aggressive multi-channel sequences to the same few hundred accounts burn the market you'll need for years. Measure unsubscribe and complaint rates, not just meetings.
""".trim(),
    ),

    Lesson("ch7", "Partners, communities and events", 7, """
Some of the best channels borrow trust that already exists.

Partners: companies that serve the same customers with a complementary product or service — software vendors, agencies, consultants, marketplaces. Types: referral partners (send leads), integration partners (your products work together), resellers. Good partnerships have a clear value for the partner (revenue share, a better product for their customers, retention), simple enablement, and one owner on each side.

Communities: where your buyers already gather — professional associations, Slack groups, forums, LinkedIn groups. Contribute before promoting. Building your own community works only with a strong reason to gather and someone who'll run it for years.

Events: expensive and slow to measure, but powerful for high-value deals. Small, curated dinners or roundtables for 10–15 target buyers often beat big trade-show booths. Go to industry events with a meeting plan, not a booth plan.

All three create relationships that attribution struggles to see. Track sourced and influenced pipeline, and ask new customers where they first heard of you.
""".trim(),
        listOf(
            "Find partners who serve the ICP with a complementary offer.",
            "Contribute to communities before promoting in them.",
            "Prefer curated dinners and meeting plans over booths.",
        ),
        listOf(
            QA("A practice-management vendor wants an integration, an agency wants referral fees, and a distributor wants to resell. You can staff one partnership this quarter. Which, and why?", "Usually the integration with the vendor your ICP already uses: it improves the product, gives a reason for both sales teams to talk, and reaches customers at the moment they buy. Referral and resale come later, once there's proof."),
            QA("You have \$30k for events targeting \$100k+ deals. Booth or something else?", "Small curated dinners or roundtables for target buyers usually beat a booth."),
            QA("45% of partner-sourced pipeline comes from one vendor, which has just launched a module that competes with your client. What do you do?", "Treat it as a concentration risk now: keep the relationship professional, but start two or three partners in adjacent categories, move the shared customers onto direct relationships (lifecycle, success, community), and cap any single partner at about a third of pipeline. Don't wait for the leads to dry up."),
            QA("A partnership signed six months ago has produced nothing — but the partner's CEO says they're 'fully committed'. What do you check, and what do you change?", "Whether their reps gain anything from introducing you, whether enablement is simple enough to use on a call, and whether each side has one named owner with a target. Set a 60-day plan with joint targets and a review; if nothing moves, stop investing in it."),
        ),
        example = """
ShiftWell partner deal with a practice-management software vendor: an integration (appointments sync), a 20% referral fee on first-year revenue, co-written guide for multi-practitioner clinics, and joint webinar for the vendor's customers. One partner manager owns it on each side. Target: 25% of new pipeline from the partner within two quarters.

Elsewhere — Northline (DTC): the partner channel was a retailer and a trail-running community. The community partnership worked because Northline gave first: gear for volunteer trail crews and a repair clinic at races. Members became the most loyal customer segment, with a 52% repeat rate.
""".trim(),
        exercise = Exercise(
            "Name the best partner type for a company in your niche, design the deal (value for them, enablement, owners), and set a target.",
            listOf("Right partner choice", "Real value for partner", "Practical enablement", "Measurable target"),
        ),
        sources = listOf("Jay McBain — partnership ecosystem research", "Gabriel Weinberg & Justin Mares — Traction"),
        withAi = """
Partner and community channels resist AI noise because trust travels person to person. Use agents for the admin that kills partnerships: tracking referrals, preparing co-marketing material, reminding both sides of commitments, and summarising what each partner's customers ask. Keep the relationship-building — joint calls, dinners, showing up — in human hands.
""".trim(),
        deeper = """
Building a partner channel step by step.

1. Find partners who already serve your ICP and gain from your success: software your customers use (integration partners), agencies and consultants who advise them (referral partners), distributors or resellers in markets you can't reach directly, associations and communities.
2. Define the value for them clearly: revenue share or referral fees, better outcomes for their clients, a stronger product through integration, content and leads for them.
3. Start small with a few committed partners. Agree a joint plan: target accounts or segments, co-marketing, referral process, and a quarterly review.
4. Enable them: a short partner kit (positioning, ideal customer, how to introduce you, a demo or explainer, materials), a simple referral process, fast responses to their leads, and visible credit.
5. Measure: partner-sourced and partner-influenced pipeline, win rates and cycle times for partner deals, and partner engagement.

Community done right. If you build one, give it a clear purpose that members value without your product (learning, peer support, career growth), consistent programming, and member leaders. If you join existing communities, contribute generously and visibly before ever selling.

Events that produce pipeline. For high-value deals: small curated dinners or roundtables with target buyers and happy customers. For larger conferences: decide in advance which accounts you'll meet, book meetings before the event, run something memorable at the event (a talk, a side event), and follow up within days. Track pipeline per event, not leads scanned.

Partner channel economics. Referral fees or reseller margins are a CAC — compare partner CAC and payback with other channels. Partner deals often close faster and retain better because trust transfers.

Common mistakes: signing many partners and enabling none; partnership agreements with no owner; one-sided value; events chosen by habit rather than evidence; and no follow-up after events.
""".trim(),
        breaks = """
Partner channels give you less control: the partner decides how hard to push, and your pipeline depends on their priorities. Don't let a partner become more than a third of pipeline without a contingency.

Communities are slow and fragile. Building your own only works with a strong reason to gather and long-term ownership; for most companies, contributing to existing communities is the better bet.

And events vary hugely by industry. In some trades and regulated professions, one annual conference is where most relationships and deals start; there, a strong booth presence can be right. Decide from where your buyers actually gather.
""".trim(),
    ),

    Lesson("ch3", "Search after AI", 8, """
More and more buyers ask an AI assistant instead of searching, and AI summaries appear above search results. Being recommended there — sometimes called generative engine optimization (GEO) or AI search optimization — depends on how clearly and consistently the company is described across the web.

What helps:
- Answer-shaped pages: specific, factual pages answering real buyer questions — who it's for, how it compares, pricing, use cases.
- Third-party mentions: reviews, comparison sites, communities, press, partner pages, and analysts. Models lean heavily on what others say about you.
- Consistent facts: the same category, audience and differentiators described the same way everywhere.
- Being part of the conversation: original data and research that others cite.
- Being reachable: check robots.txt, CDN and bot-protection settings — Cloudflare has blocked known AI crawlers by default on new sites since mid-2025 — and make sure key pages render without JavaScript. An assistant can't recommend what its crawler can't read.
- For e-commerce, product feeds: assistants now show and sell products from structured catalogues (Shopify's Catalog and Agentic plan, Google's Universal Commerce Protocol, OpenAI's Agentic Commerce Protocol). Complete, accurate feeds are the new product page.

Paid placement now exists too: ChatGPT ads (self-serve since May 2026) and ads in Google's AI Mode. Being in the answer is partly a media decision — but paid placement doesn't fix an inaccurate organic description.

How to measure: regularly ask several AI assistants the category's key questions ("best scheduling software for clinics with shared rooms") and track whether and how you're mentioned; ask every new lead "how did you hear about us?" — analytics won't see the conversation that sent them.

Expect some traffic to fall as answers are given directly, while the visitors who do arrive are better informed and convert better. Shift reporting from traffic to pipeline.

This changes fast. Treat specifics as hypotheses to test, not rules — and keep checking what the assistants actually say.
""".trim(),
        listOf(
            "Ask three AI assistants the category's key questions in week one.",
            "Fix inconsistent descriptions of the company across the web.",
            "Add 'how did you hear about us?' to every form.",
        ),
        listOf(
            QA("An assistant describes your client with last year's pricing and a product line it dropped. Where do you look first?", "At what the assistant is reading: outdated third-party pages (directories, review profiles, partner listings), the client's own old pages still indexed, and whether its crawler can reach the current site at all. Fix the sources and the crawl access, then re-check monthly."),
            QA("The CEO asks if you're showing up in AI search. How do you measure it?", "Track mentions in AI answers to a fixed set of category questions, plus self-reported attribution."),
            QA("Organic traffic fell 20% after AI summaries rolled out, and the CEO wants to cut the content budget. What do you check before agreeing?", "Organic pipeline and conversion by page type. If high-intent pages still convert, the lost traffic was low-intent reading answered in the summary. Cut the generic posts, keep and fund the comparison, use-case and pricing pages, and track AI citations."),
            QA("Three AI assistants describe your client as 'a general scheduling tool'. What's the fix?", "Consistent descriptions of category, audience and differentiators across your site, partners, reviews and profiles; answer-shaped pages; and citable original data — then re-check monthly."),
        ),
        example = """
Week-one check for ShiftWell: three assistants, logged out, each asked "best scheduling software for physiotherapy clinics with shared rooms" five times (answers vary run to run). ShiftWell appeared in 4 of 15 answers, usually described as a "general scheduling tool". Re-run the same set monthly and track share of answers, not a single yes or no.
Actions: comparison and use-case pages; push for reviews on two software review sites; consistent "scheduling for multi-practitioner clinics" description on partner pages and profiles; publish a room-utilisation benchmark others can cite.

Elsewhere — Northline (DTC): asked "most durable rain jacket for long hikes", assistants mentioned two big brands and not Northline. Fixes: independent reviews on outdoor review sites, a published zip-durability test others could cite, and consistent product descriptions across retailers. Four months later, Northline appeared in two of three assistants' answers for that question.
""".trim(),
        exercise = Exercise(
            "For a company in your niche, write the five questions buyers would ask an AI assistant, and a 30-day plan to be recommended in the answers.",
            listOf("Realistic buyer questions", "Covers pages, mentions and consistency", "Measurable", "Practical in 30 days"),
        ),
        sources = listOf("Princeton/Georgia Tech et al. — 'GEO: Generative Engine Optimization' paper (2023)"),
        withAi = """
This is the channel agents themselves create. Run the monitoring as an agent job — a fixed set of buyer questions asked across assistants each month, logged out, several runs each, with mentions and descriptions recorded. And treat assistant ads (ChatGPT, Google AI Mode) as a separate decision from organic presence: paid placement can't fix an inaccurate description.
""".trim(),
        checked = "2026-12-12",
        deeper = """
Working on AI search visibility, step by step.

1. Build a question set: 20–40 questions buyers ask when researching your category (from sales calls and search data), including comparison questions ('best X for Y', 'X vs Y', 'alternatives to Z').
2. Baseline: ask several major AI assistants each question monthly; record whether your client is mentioned, how it's described, which sources are cited, and which competitors appear.
3. Diagnose: where you're absent or misdescribed, look at the cited sources. Assistants mostly reflect what's on the web — your site, review sites, partner pages, articles, forums and directories.
4. Fix the sources:
- Your site: clear pages on what you do, for whom, how you compare, pricing and integrations — consistent wording everywhere.
- Third parties: review sites, partner directories, industry publications, analyst and comparison articles. Make sure facts about you are accurate and current.
- Original data and expert content that others cite.
- Structured, answer-shaped content with direct answers and tables.
5. Re-measure monthly and track changes alongside self-reported attribution ('found you through ChatGPT' answers).

What this means for planning: AI assistants are becoming a research layer between buyers and websites. Fewer, better-informed visitors arrive; the brand and third-party reputation matter more; and content that simply repeats common knowledge loses value. Budget for third-party presence (reviews, partners, PR) as part of search work.

Tools and services for tracking AI visibility now exist; they're useful for scale, but a manual monthly check on a fixed question set is enough to start and avoids paying for dashboards before you know what matters.

Common mistakes: chasing tricks rather than fixing the facts; ignoring third-party sources; measuring traffic instead of mentions and pipeline; and inconsistent descriptions of the company across its own pages.
""".trim(),
        breaks = """
This field changes month to month — how assistants choose sources, how they cite, how much traffic they send. Treat every tactic here as a hypothesis, keep testing, and don't sell clients certainty.

Some categories barely appear in AI answers because buyers don't ask assistants about them (heavily relationship-driven or regulated purchases). Check how your buyers actually research before investing.

And chasing AI visibility can pull effort from fundamentals. Assistants mostly reflect what the rest of the web says about a company; strong positioning, reviews, partners and genuinely useful content remain the base.
""".trim(),
    ),

    Lesson("ch8", "Experiments that teach", 7, """
A testing culture is how a fractional CMO learns fast without wasting budget. Most "tests" teach nothing because they aren't designed.

Every experiment needs:
- A hypothesis: "If we [change], then [metric] will [move], because [reason from research]."
- One primary metric, decided in advance, as close to revenue as you can measure.
- A minimum size or duration: enough traffic or conversions to tell signal from noise. Small B2B volumes often mean testing bigger changes rather than small tweaks.
- Kill and scale criteria, set before launch.
- An owner and a review date.

Prioritise with a simple score — impact, confidence, ease (ICE) — and keep a backlog.

Run few tests at once if volume is low; they interfere with each other.

Write down results, including failures, in a shared log: what you tested, what happened, what you learned, what you'll do. A company's learning compounds only if it's recorded.

Beware vanity wins: a higher click-through rate that brings worse leads is a loss.
""".trim(),
        listOf(
            "Write hypothesis, metric, size, and kill criteria before launching.",
            "Prioritise the backlog with ICE.",
            "Log every result, including failures.",
        ),
        listOf(
            QA("A teammate says 'let's try a new headline'. What do you ask for before it runs?", "A hypothesis with a reason and a measure: 'If we lead with double bookings, demo conversion will rise from 2% to 3%, because interviews show it's the top pain' — plus the sample size, duration and kill rule, set in advance."),
            QA("Twelve test ideas, capacity for three. The CEO's favourite is a button-colour test. How do you choose?", "Score each on impact, confidence and ease (ICE) — and weight impact toward the riskiest strategic assumption. A button colour rarely tests anything that matters; run the three that would change a decision."),
            QA("A B2B site gets 40 demo requests a month. How should that change your testing?", "Test bigger changes and fewer at once — small tweaks will never reach significance."),
            QA("A landing-page test shows +40% conversion after three days and 60 conversions. Ship it?", "Not yet: the sample is too small and the window too short — novelty and noise. Run to the pre-set size or duration, and check lead quality downstream."),
        ),
        example = """
Hypothesis: for clinics with 5+ practitioners, a sales call within 10 minutes of the demo request will raise demo-to-opportunity rate from 30% to 40%, because interviews show speed matters to office managers.
Design: only 5+ demos are in the test, alternating weeks between 10-minute and next-day follow-up — so a change in mix can't fake the result.
Metric: demo → opportunity rate. Duration: 8 weeks (~300 demos). Kill: below 33% in the fast weeks at week 8. Owner: Sara. Review: 15 March.

Elsewhere — Northline (DTC): high volume allowed proper A/B tests on product pages — the 5-year zip guarantee badge lifted add-to-cart 7% across 40,000 sessions. But the most valuable experiment was a geo holdout on paid social prospecting, which showed only about half of platform-reported conversions were incremental.
""".trim(),
        exercise = Exercise(
            "Write a complete experiment for a company in your niche: hypothesis, metric, size/duration, kill and scale criteria, owner, review date.",
            listOf("Hypothesis grounded in research", "Metric near revenue", "Realistic size", "Clear decision rules"),
        ),
        sources = listOf("Sean Ellis & Morgan Brown — Hacking Growth", "Ronny Kohavi et al. — Trustworthy Online Controlled Experiments"),
        withAi = """
AI makes generating test ideas and variants nearly free, so the constraint becomes traffic, measurement quality and judgment about what's worth testing. Prioritise tests on the riskiest strategic assumptions, use agents to set up and analyse them, and guard against running many trivial tests just because you can.
""".trim(),
        deeper = """
Running experiments that teach you something.

The experiment brief: hypothesis (if/then/because), metric and how it's measured, audience and sample size or duration, the minimum effect worth detecting, success and failure criteria, owner, and dates. Write it before launch; it prevents moving the goalposts later.

Prioritising: score ideas with ICE or a similar method, but weight heavily toward experiments that test the riskiest assumptions in your strategy. A test that could change a big decision is worth more than one that tweaks a button.

Sample size and duration. Use a calculator to estimate how many conversions you need to detect the effect you care about. If the volume is too low, test bigger changes, combine pages, or extend the duration — or accept a directional result and say so.

Kinds of experiments beyond A/B tests:
- Holdouts: exclude a random group from a programme (email, ads) to measure its real effect.
- Geo tests: run or pause a channel in some regions and compare.
- Before/after with controls: compare a change against a similar segment that didn't get it.
- Painted-door tests: offer something before building it to measure interest.
- Pricing tests on new customers, carefully, with sales input.

The experiment log: every test, its hypothesis, result, decision and learning. Review it monthly. Over time it becomes a strategic asset — the company's own evidence base.

Culture: celebrate well-designed experiments whatever the result; share learnings with sales and product; and stop experiments that have answered the question rather than letting them run indefinitely.

Common mistakes: peeking and stopping early when results look good; testing trivial changes; running many overlapping tests that interfere; measuring only the immediate conversion and not downstream quality; and not recording failures.
""".trim(),
        breaks = """
Many B2B companies don't have the volume for statistically clean A/B tests. Run bigger, bolder changes; use before/after comparisons with care; and accept decisions on directional evidence when waiting for significance would take a year.

Testing can become a way to avoid decisions. Some choices — positioning, pricing for enterprise, which segment to serve — can't be A/B tested well and need judgment informed by research.

And a testing culture needs psychological safety. If failed tests get people blamed, teams test only safe things. Celebrate well-designed failures in the log.
""".trim(),
    ),

    Lesson("ch9", "Owned channels and marketplaces for DTC brands", 8, """
For direct-to-consumer brands, the channels that decide profit are often not the ones that get the attention. Paid social buys the first order; owned channels and marketplaces decide whether the business makes money.

Owned audiences — email, SMS, the app, the community — are the cheapest repeat-revenue channels a DTC brand has. They work when:
- Capture happens early and honestly: a reason to sign up (fit guide, care tips, early access) on the site and in the parcel, with clear consent for SMS.
- Flows do the work: welcome, browse and cart abandonment, post-purchase care, replenishment where it fits, win-back (see the lifecycle lesson).
- Frequency is earned: send campaigns people want, measure revenue and unsubscribes per recipient against a holdout, and don't train customers to wait for discounts.
- Deliverability is protected: the Gmail, Yahoo and Outlook sender rules (authentication, one-click unsubscribe, complaints under 0.3%) apply fully to consumer email.

Marketplaces — Amazon above all, plus retailers' own marketplaces — are where many buyers start a product search. They bring demand you can't get elsewhere and take a large share in return: referral fees, fulfilment fees and, increasingly, advertising to be seen at all. Decide deliberately:
- Which products: often the hero products and accessories that win on search, not the whole range.
- Which role: a profitable channel in its own right, or a discovery channel that you accept at thin margin. Know which, by product.
- Price and brand control: one price across channels, a complete and accurate listing (brand store, specs, images, reviews), and a plan for unauthorised resellers.
- Contribution after all marketplace fees and advertising, per unit — not revenue.

Retail media — ads sold by retailers and marketplaces on their own sites and apps — has become one of the largest ad channels. It's close to the purchase and measurable, but it's activation, and platforms grade their own homework. Hold it to the same standards as paid social: contribution per order and incrementality tests where you can.

Wholesale and physical retail can build reach no online channel matches, at the cost of margin and control. For most DTC brands, the question isn't "direct or not" but which mix of direct, marketplace and wholesale gives the best contribution and the most new customers.

The trap to avoid: a growing share of revenue from one platform you don't control. If Amazon or one retailer is more than a third of revenue, a change in their fees or algorithm becomes your crisis.
""".trim(),
        listOf(
            "Build owned audiences early and measure them per recipient against a holdout.",
            "Choose marketplace products and their role deliberately; judge them on contribution after fees and ads.",
            "Keep any single platform below about a third of revenue.",
        ),
        listOf(
            QA("Northline's email list is 60,000 but email brings only 6% of revenue. Where do you look first?", "At the flows and capture: welcome, post-purchase and win-back flows likely missing or weak, and sign-up asked for too late. Fix the flows before adding campaigns; measure revenue per recipient against a holdout."),
            QA("Amazon sales of Northline's best jacket grow 40%, but contribution per unit after referral, fulfilment and ad fees is $4. Keep going?", "Only if it's a deliberate discovery channel bringing new customers who later buy direct — check with post-purchase surveys and brand-search trends. Otherwise raise the price, cut ad spend there, or list only accessories and let the hero sell direct."),
            QA("The retail media account manager reports a 6× ROAS on sponsored listings. What do you ask for?", "Contribution per order after all fees, the share of sales from people already searching for Northline by name, and a test that pauses some campaigns to measure what's truly incremental."),
            QA("45% of a DTC client's revenue now comes through one marketplace. What do you tell the CEO?", "That a fee or algorithm change there is now a company-level risk. Build owned audiences and direct demand, add a second channel, and set a target to bring any single platform below about a third over the next year."),
        ),
        example = """
Northline, channel review:
- Owned: 58,000 email subscribers, 9,000 SMS. Email at 7% of revenue, mostly discount campaigns. Rebuilt flows (welcome with fit guide, care guide on day 3, review request on day 21, win-back at 120 days); campaigns cut from three a week to one; discounts limited to win-back. Twelve months later email is 18% of revenue at a higher margin, with a 10% holdout confirming the lift.
- Marketplace: only the two best-selling jackets and accessories listed; price matched to the site; brand store with full specs and the 5-year zip guarantee. Contribution after fees and ads: $11 per jacket — accepted as a discovery channel because a third of post-purchase survey respondents who bought direct later said they first saw Northline on Amazon.
- Retail media: sponsored listings on branded searches cut by half after a two-week pause showed most of those sales came anyway.
- Concentration: no platform above 25% of revenue.
""".trim(),
        exercise = Exercise(
            "For a DTC brand in your niche, review owned channels, marketplaces, retail media and wholesale: what each contributes per order after fees, the role each should play, the concentration risk, and the three changes you'd make first.",
            listOf("Contribution-based view of each channel", "Deliberate role for marketplaces", "Owned audiences measured properly", "Concentration risk addressed"),
        ),
        sources = listOf("Klaviyo — email and SMS benchmarks", "Amazon Seller Central — fee schedules", "Les Binet & Peter Field — The Long and the Short of It (activation vs brand)"),
        withAi = """
Marketplaces and retailers are adding AI shopping assistants that answer product questions from listings, reviews and Q&A — so a complete, accurate listing is now what the assistant reads, not just what the shopper sees. Use agents to audit listings across channels for missing specs and inconsistent claims monthly, and to draft flow variants for your owned channels; test both against holdouts.
""".trim(),
        checked = "2026-12-12",
        breaks = """
For some products — commodities, replenishables, low-price items — the marketplace is the market, and selling direct is the expensive niche channel. There, the job is to win on the marketplace profitably, not to pull customers away from it.

SMS consent rules are strict in many countries (in the US, the TCPA and state laws; in the EU and UK, prior consent). A consent shortcut can cost more than the channel earns.

And owned channels can be over-mined. Sending more often lifts revenue for a few weeks and then raises unsubscribes and complaints. Measure per recipient over months, not per send.
""".trim(),
    ),
))
