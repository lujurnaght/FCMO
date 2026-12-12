package com.lujurnaght.fractionalcmo

/** Track: PE, boards & value creation. Where the best-paid fractional work is, and how to speak its language. */
val PE_TRACK = Track("pe", "PE, boards & value creation", "How PE thinks, marketing in EBITDA, the PE 100 days, pricing, buy-and-build, and the exit story.", listOf(

    Lesson("pe1", "How private equity thinks", 7, """
Private-equity-backed companies are some of the best fractional clients: they have money, urgency, clear targets and an operating partner who knows exactly what they want. They are also unforgiving of marketing that can't show its effect on value.

The model in one paragraph: a PE fund buys a company with a mix of its investors' equity and debt, works to increase its value over several years, and sells it to another buyer. Returns come from three sources — growing EBITDA (earnings before interest, taxes, depreciation and amortisation), selling at a higher multiple of EBITDA than the purchase price, and paying down the debt from cash flow.

What's changed matters for you. Bain's 2026 Global Private Equity Report describes how, in the low-interest-rate decade, rising multiples did much of the work. That tailwind has gone: funds now need far stronger EBITDA growth from their companies to hit target returns, and they're holding companies longer (the average holding period at exit is now around seven years). Translation: operating improvement — revenue growth, margin, pricing, efficiency — is the main game. That's where a CMO either earns a seat or loses it.

The value creation plan (VCP). After the deal, the fund and management agree a plan of initiatives, each with an owner, a timeline and a dollar impact on EBITDA or revenue. Typical commercial initiatives: pricing and discount discipline, sales effectiveness, upsell to the installed base, entering an adjacent segment, cutting wasted spend, and add-on acquisitions. Marketing's work should map directly to VCP lines.

The people:
- The operating partner: often a former executive, numbers-first, impatient with jargon, responsible for making the VCP happen across several companies.
- The deal partner: owns the investment and the board.
- Management: the CEO and CFO, who report monthly KPIs and present to the board quarterly.

What they want from you: a clear diagnosis of where commercial value is being lost; a plan in dollars, with timing; fast, visible early wins; a dashboard that ties marketing activity to pipeline, revenue and margin; and no surprises. What they don't want: brand awareness talk without commercial links, long-term bets without milestones, or a plan that adds cost before proving return.

Price yourself accordingly. PE work is often interim or near full-time in the first 100 days, then a retainer. The value you create is measured in multiples of EBITDA — a few hundred thousand dollars of extra EBITDA is worth millions at exit.
""".trim(),
        listOf(
            "Map every marketing initiative to a line in the value creation plan, in dollars.",
            "Speak EBITDA, cash and timing with the operating partner — never awareness first.",
            "Use exit value to justify a premium; structure the fee as a retainer or day rate, with any upside tied to EBITDA milestones or a small equity stake.",
        ),
        listOf(
            QA("A fund bought at 10× EBITDA and plans to sell at 10×. The operating partner asks where marketing's contribution shows up. What do you say?", "With no multiple expansion, returns come from EBITDA growth and debt paydown — so marketing's job is EBITDA: profitable revenue growth, price realisation, and cutting unproductive spend. Every initiative gets a dollar figure on the bridge."),
            QA("Why does operating improvement matter more for PE now than in the 2010s?", "Rising multiples did much of the work in the low-rate era; that tailwind is gone, so funds need stronger EBITDA growth and are holding longer."),
            QA("You join a PE-backed company and nobody can show you the value creation plan. What do you ask for, and why?", "The VCP: the agreed initiatives, each with an owner, timeline and dollar impact. Your plan has to map onto it; marketing work that isn't on the VCP won't get attention or budget."),
            QA("The operating partner asks what marketing will add. How do you answer?", "In VCP terms: initiatives with dollar impact on revenue, margin or EBITDA, timing, and the early wins — not activities."),
            QA("$300k of extra EBITDA at a 12× exit multiple is worth what?", "About $3.6M of enterprise value."),
        ),
        example = """
Crewline (our third running case): B2B field-service software for trades contractors. $22M revenue, growing 12%, 18% EBITDA margin. Just acquired by a mid-market PE fund. Thesis: growth to 25% and EBITDA margin to 25% within three years. Marketing spend $2.4M a year across nine channels; nobody can say which work. 40% of new revenue comes from upsells to existing customers. Trade shows cost $600k a year.

Rachel, the operating partner, asks for your first-100-days plan "and how it shows up in EBITDA". Your opening frame: "Three VCP lines where marketing moves value: cut spend that doesn't produce pipeline, make the installed-base upsell a real programme, and fix price leakage with finance. I'll put a dollar estimate on each by day 30 and show progress monthly."
""".trim(),
        exercise = Exercise(
            "A PE fund has just bought a company in your niche (invent realistic numbers). Write the three value creation plan lines marketing would own or support, each with an owner, timing and an estimated dollar impact on revenue or EBITDA.",
            listOf("Initiatives tied to EBITDA or revenue in dollars", "Realistic timing and ownership", "Commercial, not marketing-jargon", "Credible to an operating partner"),
        ),
        sources = listOf("Bain & Company — Global Private Equity Report 2026", "Bain & Company — writing on full-potential plans in private equity", "Robert Kaplan & David Norton — The Strategy-Focused Organization (initiatives tied to value)"),
        withAi = """
PE funds are pushing AI across portfolios to raise margins: support, back-office, content and analysis with fewer people. Expect value creation plans to include AI-driven cost lines, and be ready to show how marketing gets more output per dollar with agents while protecting growth.
""".trim(),
        checked = "2026-12-12",
        breaks = """
Not all PE is the same. Growth-equity investors with minority stakes behave more like venture investors (growth first, efficiency second); large-cap buyouts can be heavily cost-focused. Ask early what the thesis is and what the fund has promised its investors — that tells you what will be valued.

Some PE plans are mainly cost-cutting and financial engineering, with little appetite for growth investment. A CMO who pushes a brand programme into a cost-out thesis will lose; find the commercial wins that also reduce cost (wasted spend, pricing, upsell) and lead with those.

And don't overclaim. Operating partners have heard every marketing promise. A smaller dollar figure with a clear method beats a big one with hand-waving — the first missed number costs you the room.
""".trim(),
    ),

    Lesson("pe2", "Marketing in EBITDA language", 7, """
Boards and investors don't think in leads; they think in revenue, margin, cash and value. A CMO who can translate marketing into an EBITDA bridge is treated as an executive. One who can't is treated as a cost centre.

The EBITDA bridge: show how this year's EBITDA becomes next year's, line by line — revenue growth from new customers, from upsell, from price; changes in gross margin; changes in operating costs (including marketing). Each marketing initiative should appear somewhere on that bridge with a number.

Four ways marketing moves EBITDA:
1. Revenue growth at acceptable cost. New customers and expansion, at a CAC and payback that fit the plan. Extra revenue at high gross margin flows largely to EBITDA once fixed costs are covered.
2. Price. The strongest lever. In McKinsey's classic analysis (Marn and Rosiello, Harvard Business Review, 1992), a 1% price improvement with no volume loss raised the average company's operating profit by about 11% — far more than a 1% volume increase (about 3%). Later McKinsey work on S&P companies put it closer to 8%. Either way, price and discount discipline usually beat volume.
3. Efficiency. Cutting spend that doesn't produce pipeline is an immediate EBITDA gain. In PE companies, the first audit often finds a meaningful share of marketing budget with no measurable return.
4. Retention. Churn reduced is revenue that doesn't need replacing; in subscription businesses it compounds every year of the hold.

Contribution by channel: for each channel, show spend, pipeline, revenue won, gross margin on that revenue, and payback. That turns "nine channels nobody understands" into a ranked list of what to cut and what to scale.

Talk about timing. EBITDA this year and next matters, and so does cash. A brand or content investment that pays back in 18–24 months must be justified against the hold period and the plan, not by "it's best practice".

Valuation link: in a PE context, show the enterprise value effect at the expected exit multiple. That's the language deal partners use, and it reframes marketing from cost to value creation.

Watch the definitions: some companies capitalise certain costs or report "adjusted EBITDA" with add-backs. Agree with the CFO how marketing costs and savings are treated before you put numbers in front of the board.
""".trim(),
        listOf(
            "Put every marketing initiative on the EBITDA bridge with a number.",
            "Rank channels by contribution and payback, not by leads.",
            "Show the enterprise value effect at the exit multiple — after agreeing definitions with the CFO.",
        ),
        listOf(
            QA("Sales wants a 6% list-price cut to win volume. Variable costs are 30% of price. How much more volume is needed just to stand still on profit?", "Contribution per unit falls from 70% of the old price to 64%, so volume must rise about 9.4% to break even. Check win/loss first: if price isn't why deals are lost, the cut gives margin away for nothing."),
            QA("The operating partner asks which marketing levers will move EBITDA this year. Rank them for a company with ungoverned discounting and \$700k of untracked spend.", "Price realisation first (fast, near-pure margin), then cutting unproductive spend, then retention and expansion, then new revenue growth at acceptable payback. Growth matters, but the first two show up in months."),
            QA("The board asks why marketing spend should rise 20%. What do you show?", "The EBITDA bridge and channel contribution: which channels get the money, their payback, and the EBITDA and value effect over the hold period."),
            QA("Why agree definitions with the CFO first?", "Adjusted EBITDA, add-backs and capitalised costs vary; numbers presented differently from finance destroy credibility."),
        ),
        example = """
Crewline, year-one marketing contribution to the EBITDA bridge (CFO-agreed definitions):
- Trade shows from $600k to $250k (two of five shows produced 85% of show-sourced pipeline): +$350k EBITDA.
- Price discipline on new bookings and renewal uplifts (with finance and sales — see the pricing lesson): planned conservatively at 3% better price realisation on a $22M base ≈ +$660k, nearly all to EBITDA.
- Installed-base upsell programme: +$1.1M revenue at about 75% gross margin ≈ +$825k EBITDA. Its cost is already inside the trade-show line: of the $760k cut across channels, $410k was reallocated to partners, paid search and this programme (see the first-100-days lesson), so the trade-show line is shown net.
Total ≈ +$1.8M EBITDA — on an EBITDA base of about $4M (18% of $22M), that's a 45% increase from marketing-led lines alone.
At a 12× exit multiple, +$1.8M EBITDA ≈ +$22M of enterprise value — identified, not yet delivered; operating partners discount plans until the run-rate shows up.
""".trim(),
        exercise = Exercise(
            "For a company in your niche (invented but realistic numbers), build marketing's contribution to next year's EBITDA bridge: at least three lines (growth, price, efficiency or retention), each with the math, then the enterprise value effect at a stated multiple.",
            listOf("Correct arithmetic", "Realistic margins and flow-through", "All lines tied to specific initiatives", "Valuation link stated with assumptions"),
        ),
        template = "board",
        sources = listOf("Michael Marn & Robert Rosiello — 'Managing Price, Gaining Profit' (Harvard Business Review, 1992)", "Michael Marn, Eric Roegner & Craig Zawada — The Price Advantage", "Bain & Company — Global Private Equity Report 2026"),
        withAi = """
AI-driven efficiency shows up on the EBITDA bridge as lower production and agency costs. Put it there explicitly — 'agent workflows replaced ${"$"}X of agency production' — next to growth and pricing lines, and show that quality and pipeline held.
""".trim(),
        breaks = """
The 1%-price-equals-11%-profit figure is an average for large companies with typical cost structures and an assumption of no volume loss. In a fiercely price-competitive market, a price rise can cost volume and wipe out the gain. Test, segment and watch win rates.

Not every valuable marketing investment shows up in this year's EBITDA. Cutting all demand creation to flatter the bridge can hollow out the pipeline for years two and three of the hold. Show the board both the near-term bridge and the leading indicators of future growth.

Enterprise value at an exit multiple is an estimate, not a promise; multiples change with the market and the buyer. Present it as an order of magnitude to frame value, not as a figure to be held to.
""".trim(),
    ),

    Lesson("pe3", "The first 100 days in a PE-backed company", 7, """
PE moves on a clock. The first 100 days after a deal are when the plan is set, budgets are reset and people decide whether marketing is a lever or a line to cut. Run them deliberately.

Days 1–30: baseline and channel P&L.
- Get the numbers fast: spend by channel for the last 12–24 months, pipeline and revenue by source, CAC and payback by channel, win rates by segment, retention and expansion, pricing and discount data.
- Build a channel P&L: spend, pipeline, revenue, gross margin, payback for each channel. With nine channels, this alone usually reveals two or three that don't pay.
- Interview: CEO, CFO, sales leaders individually, a handful of customers (wins, losses, churned), and the operating partner on the thesis and what the fund has promised.
- Find the quick wins: spend with no measurable return, obvious funnel leaks (speed to lead, form qualification), discount leakage.

Days 31–60: decide and win early.
- A one-page marketing plan mapped to VCP lines with dollar impact and timing.
- Execute the quick wins: cut the losing spend, fix the leaks. Report the saving or gain in dollars, not activity.
- Agree definitions and the dashboard with the CFO and the operating partner.

Days 61–100: install the machine.
- Team and agency decisions: who stays, what's outsourced, what's hired, what's automated.
- The monthly KPI pack for the board: pipeline and revenue by source vs plan, CAC payback, channel contribution, price realisation, gross revenue retention (GRR) and NRR — with commentary written by you. Lenders and buyers read GRR first, because expansion can hide churn.
- The growth bets for the next 12 months, each with a milestone the board can check.

Working with the operating partner:
- A short weekly or biweekly update: progress on VCP lines, numbers, risks, decisions needed.
- Bring options with a recommendation and the dollar consequence of each.
- Escalate early. A missed milestone you warned about is forgivable; a surprise is not.

Common traps: launching a rebrand in month two (the fund may plan add-on acquisitions that change brand architecture); adding headcount before proving where money works; and treating the PE plan as the management team's problem rather than yours.
""".trim(),
        listOf(
            "Build a channel P&L in the first 30 days.",
            "Deliver quick wins in dollars by day 60, mapped to VCP lines.",
            "Install a monthly KPI pack and agreed definitions by day 100.",
        ),
        listOf(
            QA("Day 20 in a newly acquired company. The operating partner asks for your view. What should you be able to put on the table?", "A channel P&L — spend, pipeline, revenue, margin and payback by channel — reconciled with finance, plus a quantified list of quick wins. Opinions without it won't be heard."),
            QA("Why not launch a rebrand in the first 100 days of a PE deal?", "Add-on acquisitions may change brand architecture, and the board wants proven commercial wins before new spend."),
            QA("The board's monthly marketing pack is 25 slides of campaigns. What do you replace it with?", "A KPI pack: pipeline and revenue by source vs plan, CAC payback, channel contribution, price realisation, gross revenue retention and NRR — with your written commentary on what changed and what you're doing about it."),
            QA("How do you report quick wins to an operating partner?", "In dollars of saving or gain against VCP lines, not activities."),
        ),
        example = """
Crewline, day 25 channel P&L (last 12 months, $2.4M spend):
- Paid search $520k → pipeline $4.1M, payback 11 months. Scale carefully.
- Trade shows $600k → two shows produce 85% of show pipeline; three produce almost none. Cut three.
- Content and SEO $240k → strong on comparison pages; self-reported source 18% of deals. Keep.
- Partner programme $90k → highest win rate (34%), under-funded. Scale.
- Display, sponsored newsletters, a podcast sponsorship, two review-site packages $410k → no measurable pipeline. Cut or test with holdouts.
- LinkedIn and paid social $300k → pipeline cost three times paid search's per opportunity; keep a small retargeting line, cut the rest.
- Agency retainers and martech $240k → two overlapping tools and an agency billing for reporting. Consolidate.
- Upsell email to customers $0 → 40% of new revenue arrives untracked from the base. Build a programme.
Day 60: $760k of spend cut, $410k of it reallocated to partners, paid search and the upsell programme — a net EBITDA saving of $350k; upsell programme live; speed-to-lead fix in sales. Day 100: monthly KPI pack agreed with Rachel and the CFO.
""".trim(),
        exercise = Exercise(
            "Write your first-100-days plan for a newly PE-acquired company in your niche: what you'll have at day 30 (including a channel P&L with invented numbers), the quick wins by day 60 in dollars, and what's installed by day 100.",
            listOf("Channel P&L with sound logic", "Quick wins quantified in dollars", "Clear cadence with the operating partner", "Avoids the classic traps"),
        ),
        template = "plan90",
        sources = listOf("Michael Watkins — The First 90 Days", "Bain & Company — Global Private Equity Report 2026"),
        withAi = """
In the first 30 days, agents can draft the channel P&L, price waterfall and cohort analyses from raw exports. Before any number reaches the operating partner, reconcile it with finance — data-room exports are messy, and an agent will present a broken join as a finding. The time saved goes to interviews and the quick wins.
""".trim(),
        breaks = """
If the company has no reliable data — common in founder-owned businesses just bought by PE — your first 30 days are about building the baseline, not ranking channels precisely. Say so early, use directional estimates and self-reported attribution, and set up tracking before making irreversible cuts.

Some spend that looks unproductive is doing something the data can't see (a sponsorship that keeps the brand present with a key segment, a review site buyers check before every deal). Use holdouts or reduce rather than kill when the evidence is thin.

And the 100-day plan is a management plan, not just a marketing plan. If sales execution, product gaps or pricing are the bigger value levers, say so — operating partners respect a CMO who points at the real problem, even outside marketing.
""".trim(),
    ),

    Lesson("pe4", "Pricing as a value-creation lever", 7, """
Pricing is the commercial lever PE funds love most, because it's fast, cheap to execute and flows almost entirely to EBITDA. Most companies leave money on the table — not in list prices, but in how prices are actually realised.

The price waterfall (from Marn and Rosiello's work): start at list price, then subtract every concession on the way to what the company actually pockets — negotiated discounts, volume rebates, free months, payment terms, free services and implementation, special deals at renewal. The gap between list and pocket price is usually far bigger than management thinks, and it varies enormously between customers and reps for no good reason.

Where the money leaks:
- Discounting without rules: reps discount to close, the size depends on the rep, not the deal.
- Renewals with no uplift: prices frozen for years while costs and value grow.
- A value metric that's eroding: if the product is priced per user and customers' AI agents now do work that users did, seat counts fall even as the value delivered grows. Audit seat trends by cohort, and consider hybrid pricing (a platform fee plus usage, credits or outcomes) before renewals shrink.
- Free work: implementation, training and support given away.
- Legacy customers on old plans that no longer match the value delivered.

The fixes, roughly in order of speed:
1. Discount governance: approval bands (up to X% by the rep, more needs a manager, more still needs finance), a reason code for every discount, and what's traded in return (term, prepayment, case study, volume). Report average discount and its spread by rep monthly.
2. Renewal uplifts: an annual increase in contracts, communicated early and tied to value delivered.
3. Pricing and packaging: a value metric and tiers that match segments (Positioning track), with paid implementation and premium support as options.
4. List price changes for new customers, tested carefully (the CFO role-play in Spar is exactly this conversation).

Marketing's role: the value story that supports the price (proof, case studies, ROI tools); the packaging work with product and finance; the communication of changes to customers; and the sales enablement that lets reps hold price.

Measure price realisation: average pocket price as a share of list, by segment and rep, plus win rates and churn after changes. If win rates hold while discounts fall, you've found value that was being given away.

Never surprise customers. Price changes for existing customers need notice, a clear reason, and often a choice (stay on a reduced plan or move to the new one). Done badly, a price rise becomes a churn event.
""".trim(),
        listOf(
            "Build the price waterfall from list to pocket price for the main segments.",
            "Install discount approval bands with reason codes and a trade for every concession.",
            "Add renewal uplifts and track price realisation monthly by rep and segment.",
        ),
        listOf(
            QA("Average discount is 19%, but ranges from 5% to 40% by rep with similar deals. What does it tell you?", "Discounting is driven by the rep, not the deal — a governance problem. Approval bands, reason codes and trades will lift realisation."),
            QA("List price is \$30k, but average pocket price is \$21k. The CEO wants a price increase. What do you build first?", "The price waterfall — every step from list to pocket: discounts, rebates, free months, payment terms, free services. The leakage is usually worth more, and is faster to recover, than a list increase."),
            QA("You have one quarter to improve price realisation. Where do you look?", "Ungoverned discounting by rep, renewals with no uplift, free implementation and services, legacy customers on outdated plans — and, for seat-priced products, seats shrinking as customers automate."),
            QA("After a discount crackdown, realisation is up 9 points. The CEO declares victory. What else must you check?", "Win rate, deal velocity and churn at renewal. If those held, it worked; if win rate fell or renewals churned, part of the gain is borrowed from next year."),
            QA("Why trade instead of simply refusing discounts?", "Trades (term, prepayment, case study) protect value while giving sales room to close."),
        ),
        example = """
Crewline price waterfall, new bookings ($4.2M last year): list 100 → negotiated discount −19 (spread 5–40% by rep) → 81 → free first month −7 (1/12 of the discounted first year) → 74 → free implementation worth about −4 → pocket price ≈ 70% of list.

Actions with the CFO and head of sales: approval bands (rep up to 10%, manager to 20%, CFO above), a trade required for anything over 10%, implementation charged as a fixed fee, free month only against annual prepayment. Renewals: 5% annual uplift written into contracts, communicated 90 days ahead with a value summary.

Six months later: average discount 14%, free month only on prepaid deals (about a third), implementation fees collected on 70% of deals, win rate unchanged at 27%. Pocket price ≈ 82% of list on new bookings — 17% better realisation, worth about $720k a year at last year's volume — plus renewal uplifts of about $700k on the renewing base (both annualised run-rate; renewals phase in across the year). Renewal-cohort churn: 11%, against 12% the year before — the increases didn't drive customers away. Twice the conservative 3% planned in the EBITDA bridge, and most of it flows straight to EBITDA.
""".trim(),
        exercise = Exercise(
            "For a company in your niche, sketch the price waterfall from list to pocket price (invented but realistic), name the three biggest leaks, and write the fixes: approval bands, trades, renewal uplifts, and how you'll measure realisation without losing win rate.",
            listOf("Plausible waterfall", "Correct identification of leaks", "Practical governance with trades", "Measurement includes win rate and churn"),
        ),
        template = "proposal",
        sources = listOf("Michael Marn & Robert Rosiello — 'Managing Price, Gaining Profit' (Harvard Business Review, 1992)", "Michael Marn, Eric Roegner & Craig Zawada — The Price Advantage", "Madhavan Ramanujam & Georg Tacke — Monetizing Innovation"),
        withAi = """
Use agents to analyse every closed deal's discount by rep, segment and deal size and to flag exceptions weekly once approval bands exist. On seat-priced products, also have them track seat counts by cohort: if customers are automating work, seats can shrink while value rises — a pricing problem to fix before renewals do it for you.
""".trim(),
        checked = "2026-12-12",
        breaks = """
In a market where the company is genuinely weaker than competitors, discounting may be the only thing keeping deals alive. Tightening discounts without fixing the value story or the product gap will cost volume. Diagnose win/loss before cracking down.

Aggressive renewal increases can trigger churn, especially among customers who already feel under-served. Tie uplifts to delivered value, protect at-risk accounts, and watch churn by cohort after each increase.

Some industries have contractual or regulatory limits on price changes (public sector, healthcare, multi-year fixed contracts). Know the contracts before promising a pricing win.

And pricing changes run through sales and finance, not marketing alone. If the CFO and sales leader aren't co-owners, the discount policy will be ignored within a quarter.
""".trim(),
    ),

    Lesson("pe5", "Buy-and-build: acquisitions and brand architecture", 7, """
Many PE funds grow companies by acquiring smaller ones ("add-ons") and combining them — buy-and-build. Each acquisition raises marketing questions that can create or destroy value: what happens to the brands, the customers and the go-to-market?

Brand architecture options:
- Branded house: one master brand for everything (the acquired brand disappears). Simplest, concentrates spend and memory, best when the offers serve the same buyers.
- House of brands: separate brands for separate markets. Expensive to support, right when the acquired brand is strong in a segment where the parent brand would hurt or mean nothing.
- Endorsed brand: the acquired brand keeps its name with "part of [parent]" or "by [parent]". A common bridge — it borrows trust both ways and can be a step toward full migration.
- Hybrid: a mix, usually a master brand with a few strong product or segment brands.

Decide with evidence, not ego:
- Brand strength: how famous and distinctive is each brand among its buyers (Brand & creative track)? A brand with strong memory in its niche is an asset you're paying for — don't throw it away by default.
- Customer overlap: same buyers, or different?
- Positioning fit: does the combined company have one coherent story, or would one brand confuse the other's buyers?
- Cost: each brand needs its own spend to stay alive. Most mid-sized companies can afford one or two strong brands, not five weak ones.
- Exit story: what will the eventual buyer value — a platform with one brand, or a portfolio?

Migration done right: tell customers first, explain what improves for them, keep continuity (same people, same support, same pricing for a period), use an endorsed phase if trust is high, and move distinctive assets carefully rather than abandoning them overnight. Watch churn in the acquired base closely for 12 months — customers often leave quietly after acquisitions.

The commercial upside of buy-and-build is cross-sell: selling the parent's products to the acquired base and vice versa. Plan it as a programme (segments, offers, sales plays, enablement, targets), not a hope. Integration of CRMs and data is usually the hidden blocker — budget for it early.
""".trim(),
        listOf(
            "Choose brand architecture from evidence: brand strength, overlap, fit, cost, exit story.",
            "Migrate acquired customers with continuity, early communication and churn monitoring.",
            "Plan cross-sell as a programme with targets, and budget for CRM integration.",
        ),
        listOf(
            QA("The CEO wants to rename an acquired company on day one. What do you check?", "The acquired brand's strength among its buyers, customer overlap, positioning fit, cost of supporting it, and the exit story — and the churn risk of an abrupt change."),
            QA("The fund has bought three add-ons with strong local brands in different segments. The CEO wants one brand by Q2. What options do you lay out?", "Branded house, house of brands, endorsed brand or a hybrid — judged on each brand's strength with its buyers, customer overlap, cost of supporting several brands, and the exit story. Endorsement is often the safe bridge."),
            QA("When is an endorsed brand the right bridge?", "When the acquired brand has strong trust with its buyers and you want to transfer that trust while moving toward the parent brand."),
            QA("What usually blocks cross-sell after acquisitions?", "Unintegrated CRMs and data, and no planned programme with targets and enablement."),
        ),
        example = """
Crewline acquires CoolBook, a small HVAC-scheduling tool ($3M revenue) with a loyal following among HVAC contractors.
Evidence: a survey of 160 HVAC contractors — CoolBook recognised by 46%, Crewline by 14%. Customer overlap: 9%. CoolBook's orange snowflake icon is famous in the segment.
Decision: endorsed brand for 12–18 months — "CoolBook, part of Crewline" — keeping the snowflake; same support team and pricing for a year. Cross-sell: Crewline's invoicing module offered to CoolBook customers through in-app prompts and the CoolBook account team, target 15% adoption in year one.
Results at 12 months: CoolBook churn unchanged from pre-deal levels; invoicing adoption 18%; re-survey shows Crewline recognition among HVAC contractors 14% → 27%. Migration to a Crewline-branded product line decided for year two, snowflake kept as the HVAC product icon.
""".trim(),
        exercise = Exercise(
            "A company in your niche acquires a smaller competitor or adjacent product. Gather (or invent) the evidence on brand strength, overlap and fit, choose the brand architecture, and write the migration and cross-sell plan with targets and the churn watch.",
            listOf("Decision grounded in evidence", "Customer continuity protected", "Cross-sell programme with targets", "Integration and churn risks addressed"),
        ),
        template = "brandaudit",
        sources = listOf("David Aaker & Erich Joachimsthaler — Brand Leadership (brand relationship spectrum)", "Jenni Romaniuk — Building Distinctive Brand Assets", "Bain & Company — writing on buy-and-build strategies"),
        withAi = """
AI helps integrations with the grunt work: matching and merging customer records across CRMs, drafting migration emails, and testing brand-name options with buyers. The decisions — which brands stay, how customers are told, what changes for them — are trust decisions. Make them with people, and have a person review every customer-facing message.
""".trim(),
        breaks = """
When the acquired brand is weak, confusing, or carries a bad reputation, a quick migration is often right — every month you keep it costs money and splits attention. Evidence can point to speed as well as caution.

Some acquisitions are bought for technology, team or customers, not the brand. Don't spend a year agonising over a brand nobody valued.

House-of-brands strategies sound sophisticated but are expensive; mid-sized companies that keep many brands alive usually under-fund all of them. Unless the segments truly need separate identities, consolidate.

And the integration plan belongs to the whole leadership team. Marketing can design the brand and communication, but if product, support and billing integrations fail, customers will leave whatever the brand architecture.
""".trim(),
    ),

    Lesson("pe6", "The exit and fundraising story", 7, """
Every PE investment ends with a sale; every venture-backed company lives from raise to raise. In both cases, buyers and investors pay for a story backed by evidence: a large opportunity, a defensible position, a repeatable growth engine, and efficient economics. Marketing owns more of that evidence than most CMOs realise.

What buyers and investors examine (often through commercial due diligence — consultants interviewing customers and analysing the data):
- Market and position: the size of the opportunity, the company's position in its segment, why customers choose it, and how it differs from competitors.
- The growth engine: where pipeline comes from, whether it's repeatable and scalable, and how dependent it is on the founder, one channel or one partner.
- Unit economics: CAC and payback by channel and segment, sales efficiency (magic number, burn multiple for venture companies).
- Retention: cohort curves, logo churn, gross revenue retention and NRR by segment, reasons for churn. For SaaS assets, buyers also check the Rule of 40 (growth rate plus profit margin).
- Pricing power: price realisation, discount trends, past price increases and their effect.
- Customer evidence: interviews, references, reviews and case studies.
- Data quality: whether the CRM numbers reconcile with finance. Messy data lowers trust and price.

Prepare 12–18 months before the process, not during it:
- Clean CRM and source data; consistent definitions (RevOps track).
- Cohort analyses, NRR bridges and channel economics that reconcile with the finance numbers.
- A documented growth engine: how pipeline is created, by whom, with what results.
- Proof: case studies, references, review-site presence, win/loss findings.
- A credible "next chapter": the growth the next owner can capture (new segments, products, geographies, pricing) with evidence it's real, not a wish list.

For venture fundraising, the same logic in a shorter cycle: the narrative (insight, market, why now, why us), the efficiency metrics investors use (Growth economics track), and the evidence that the go-to-market works and will scale with more capital. Help the CEO build the deck's go-to-market section and prepare for the hardest questions.

The fractional CMO's honest role: make the story true before you make it pretty. A growth engine that only works when you're in the room, or numbers that don't reconcile, will be found in diligence — and the price drops.
""".trim(),
        listOf(
            "Start exit or raise preparation 12–18 months early: clean data, cohorts, channel economics.",
            "Document the growth engine so it's visibly repeatable without you.",
            "Build a 'next chapter' for the buyer backed by evidence, not a wish list.",
        ),
        listOf(
            QA("Due diligence finds CRM pipeline numbers don't reconcile with finance revenue. Effect?", "Lower trust and usually a lower price or tougher terms; it's why data cleanup must start 12–18 months before the process."),
            QA("The CEO thinks commercial due diligence is 'the bankers' job'. What will the buyer's advisers actually test?", "Market and position, whether the growth engine is repeatable, unit economics, retention cohorts, pricing power, customer evidence and data quality. Marketing owns most of the evidence — and inconsistencies get found fast."),
            QA("Sixty percent of new pipeline comes from the founder's personal network. The exit is 18 months away. What do you do?", "Build and document a growth engine that doesn't depend on him: channels with tracked economics, a partner programme, a sales process others run. Buyers pay for repeatable growth and discount founder dependence."),
            QA("What's a credible 'next chapter'?", "Growth the next owner can capture — segments, products, geographies, pricing — with evidence it's real."),
        ),
        example = """
Crewline, 18 months before the planned sale (year four of the hold):
- Data: CRM rebuilt and reconciled to finance; source fields reliable for 30 months.
- Evidence pack: cohort retention by segment (HVAC and plumbing cohorts flatten at 88% logo retention; electricians weaker at 79% — explained and improving); GRR 91% and NRR bridge 112%; CAC payback by channel; price realisation from 70% to 82% of list since the deal with no win-rate loss.
- Growth engine documented: partner programme (31% of new pipeline), comparison-page SEO, installed-base upsell with playbooks; founder now involved in under 10% of deals.
- Proof: 14 case studies by trade, 400+ reviews, a reference pool of 30 customers.
- Next chapter for the buyer: the CoolBook-led HVAC expansion into Canada (pilot: 60 customers in two quarters), a payments add-on (attach rate 22% in beta), and the electrician segment's retention fix.
""".trim(),
        exercise = Exercise(
            "For a company in your niche preparing for a sale or a raise in 18 months, write the evidence pack you'd build (data, cohorts, economics, proof), how you'd show the growth engine is repeatable, and the 'next chapter' with the evidence for each part.",
            listOf("Evidence covers what diligence examines", "Realistic preparation timeline", "Growth engine shown as repeatable", "Next chapter backed by evidence"),
        ),
        template = "board",
        sources = listOf("Bain & Company — Global Private Equity Report 2026", "Brad Feld & Jason Mendelson — Venture Deals", "David Skok — For Entrepreneurs (SaaS metrics investors use)"),
        withAi = """
Buyers now use AI in due diligence to analyse data rooms, cohorts and customer reviews quickly — inconsistencies get found faster. Clean, reconciled data matters even more. Also expect buyers to ask how AI could threaten the business; prepare a credible answer.
""".trim(),
        breaks = """
Not every company should optimise for exit metrics. A founder-owned business with no plan to sell gains little from diligence-grade data rooms; spend that effort on growth.

Pre-exit pressure can push companies to cut long-term investment (brand, content, product) to inflate EBITDA. Sophisticated buyers often spot it in falling pipeline quality and leading indicators. Protect the engine that the next owner is paying for.

And the story must match reality. Overstating market size, retention or pipeline will surface in diligence and can kill the deal or trigger price renegotiation. Your credibility — and the next client's referral — depends on numbers that hold up.
""".trim(),
    ),
))
