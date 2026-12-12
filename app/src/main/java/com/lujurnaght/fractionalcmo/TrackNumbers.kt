package com.lujurnaght.fractionalcmo

/** Track: Growth economics. The math every plan has to survive. */
val NUMBERS = Track("numbers", "Growth economics", "Unit economics, funnels, retention, forecasting, efficiency and the board.", listOf(

    Lesson("num1", "Unit economics that matter", 8, """
CAC (customer acquisition cost) = total sales and marketing cost in a period, fully loaded with salaries, tools and agencies, ÷ new customers won in that period.

LTV (lifetime value) = average revenue per account × gross margin ÷ churn rate. With 2% monthly churn, the average customer lifetime is about 50 months.

LTV:CAC around 3:1 is the classic health benchmark. Much higher can mean you're under-investing in growth; below 1:1 means each customer destroys value.

CAC payback = CAC ÷ (monthly revenue per customer × gross margin). It's the number boards watch most because it's about cash: how many months until a customer has paid back what it cost to win. Under twelve months is strong for SMB-focused companies; enterprise businesses tolerate longer because customers are bigger and stickier.

Blended CAC lies. A strong referral channel can hide a paid channel that loses money on every customer. Always compute CAC and payback by channel, and by segment when possible — and separate "paid CAC" (only paid-acquired customers) from blended.

Careful with LTV for young companies: churn data is thin, so LTV is a guess. Payback is more honest.
""".trim(),
        listOf(
            "Compute CAC and payback per channel in your first audit.",
            "Lead board conversations with payback, not impressions.",
            "Distrust LTV when churn data is young; prefer payback.",
        ),
        listOf(
            QA("CAC is \$7,500, ARPA \$630/month, gross margin 80%. What's payback?", "\$7,500 ÷ (\$630 × 0.8) = about 14.9 months."),
            QA("ARPA \$630/month, 80% margin, 2.5% monthly churn. The board deck shows LTV computed at 1% churn 'because that's our best segment'. What do you put on the slide?", "Blended LTV: \$630 × 0.8 ÷ 0.025 = \$20,160 — and the segment figure separately. Using the best segment's churn for the whole base overstates LTV by 2.5×."),
            QA("LTV is \$20,160 and CAC \$7,500. The CEO calls it healthy. Is it?", "No — about 2.7:1, below the classic ~3:1. The fix is mix: per-channel CAC and churn by segment will show which channel brings short-lived customers."),
            QA("Blended CAC is \$7,500. Partners: \$3,100. Google Ads: \$14,800 — mostly small clinics churning at 5.1% a month. The CEO wants to cut partners because 'they're small'. What do you say?", "Cut the other way. Partners pay back in about six months; Google Ads' small clinics leave after about 20 months on average, before a 29-month payback. Move budget from Ads into partners, and route small clinics to self-serve."),
            QA("Blended CAC is \$7,500 and payback 15 months — 'fine', says the CFO. What's your next question, and why?", "CAC and payback by channel and segment. Blended numbers hide a money-losing channel behind a cheap one; you can't decide where to cut or scale from a blend."),
        ),
        example = """
ShiftWell: S&M cost last quarter $240,000; 32 new clinics → CAC $7,500.
Average revenue $630/month, gross margin 80% → $504/month contribution.
Payback = 7,500 ÷ 504 ≈ 15 months.
By channel: partners CAC $3,100 (payback 6 months); Google Ads CAC $14,800 (payback 29 months). Blended looked "okay". But Google Ads mostly brought small clinics, which churn at 5.1% a month — about 20 months of average life. A 29-month payback means those customers never pay back.

Elsewhere — Northline (DTC): CAC payback is measured in orders, not months. Paid CAC $62; first-order contribution $55.70 before ad cost → the first order doesn't pay back. With a 31% 12-month repeat rate, payback arrives only for repeat buyers. The unit economics question for DTC: how many customers reach their second order, and how fast?
""".trim(),
        exercise = Exercise(
            "Invent realistic numbers for a company in your niche (spend by two channels, customers from each, revenue per customer, gross margin). Compute blended CAC, CAC per channel and payback for each, and state your decision.",
            listOf("Correct arithmetic", "Realistic numbers", "Insight from channel split", "Clear decision"),
        ),
        sources = listOf("David Skok — For Entrepreneurs (SaaS metrics)", "Bessemer Venture Partners — State of the Cloud reports"),
        withAi = """
Have an agent rebuild CAC and payback by channel and segment every month from the CRM and finance exports, using the definitions you agreed with the CFO written into its instructions. The value isn't the arithmetic; it's catching the month a channel's payback drifts from 14 to 22 months while the blended number looks fine. Check one channel by hand each quarter — an agent will happily join the wrong date fields.
""".trim(),
        deeper = """
Getting CAC right in practice.

Define it explicitly with finance: which costs (paid media, marketing salaries, agencies, tools, sales salaries and commissions), which period, which customers (new logos only — exclude expansion). Calculate two versions: paid CAC (media only, by channel) for channel decisions, and fully loaded CAC (all sales and marketing costs) for company economics and the board.

Use cohorts when cycles are long. If the sales cycle is 90 days, this quarter's customers came from last quarter's spend. Compare spend in a period with customers eventually won from leads created in that period — it's more accurate than dividing this quarter's spend by this quarter's wins.

Payback by segment and channel. A blended 15-month payback can hide a 9-month referral channel and a 29-month paid channel, or small customers paying back in 30 months while mid-market pays back in 10. Always break it down before recommending budget moves.

LTV with care. The simple formula (ARPA × margin ÷ churn) overstates value when churn is low, because a 1% monthly churn implies a 100-month lifetime nobody has observed. Cap lifetime at a sensible horizon (often three to five years), use observed cohort retention where possible, and include expansion for subscription businesses. Present LTV as a range, not a single number.

Gross margin matters more than people think. A services-heavy SaaS company at 60% margin can afford far less CAC than a pure software company at 85%. For DTC, use contribution margin after shipping, fulfilment, payment fees and returns, not product gross margin.

What good looks like varies by stage and capital. Venture-funded SaaS often tolerates 12–24 months payback; bootstrapped businesses usually want well under 12; DTC often targets first-order or second-order break-even. Ask what the company's cash position and goals allow.

Common mistakes: including expansion revenue in new-customer CAC; using blended numbers for channel decisions; ignoring sales costs in 'marketing CAC'; and treating LTV as cash in the bank.
""".trim(),
        breaks = """
LTV:CAC of 3:1 is a rule of thumb from venture-backed SaaS. A bootstrapped company with tight cash may need a faster payback even at a higher ratio; a well-funded company in a winner-takes-most market may rationally accept lower ratios for a while.

Fully loaded CAC is hard to allocate fairly between channels — salaries and tools serve several at once. Be consistent and transparent about the allocation method rather than precise, and show paid-media CAC separately.

And in businesses with long sales cycles, CAC in a quarter mixes this quarter's spend with deals sourced months ago. Use cohort-based CAC (spend in a period vs customers eventually won from that period's leads) when the cycle is long.
""".trim(),
    ),

    Lesson("num2", "Reverse-planning the funnel", 8, """
Work backwards from the revenue goal:
- New revenue ÷ average deal size = deals needed.
- Deals ÷ win rate = opportunities needed.
- Opportunities ÷ (lead → opportunity rate) = qualified leads needed.
- And on up to traffic, outreach touches or event attendees.

Then add time: the sales cycle tells you when leads must exist to close in the target quarter. If the cycle is 60 days, leads for Q3 revenue must be created in Q2.

This math tells you whether a plan is realistic before anyone spends a dollar, and it turns arguments ("we need more leads!") into specific questions ("our lead-to-opportunity rate is 18% — why?").

Find the weakest conversion. Doubling a 10% step is usually cheaper than doubling volume at the top. The bottleneck is where the money is.

Split by source: inbound, outbound, partners and referrals usually have very different conversion rates and cycle lengths. One blended funnel hides them.

Build it in a sheet with assumptions in one place so you can change a rate and see the effect on everything downstream. That sheet becomes the backbone of your plan and your board updates.
""".trim(),
        listOf(
            "Put the reverse funnel in every plan you present.",
            "Shift lead creation earlier by the length of the sales cycle.",
            "Fix the worst conversion step before buying more volume.",
        ),
        listOf(
            QA("The CEO wants \$1M of new ARR next year and asks for 'more leads'. How do you answer — in numbers?", "Work backwards: \$1M ÷ ACV = deals; ÷ win rate = opportunities; ÷ lead→opp = qualified leads; and by month, one sales cycle earlier. Then show which conversion step is weakest — fixing it is usually cheaper than more leads."),
            QA("The sales cycle is 90 days and revenue is needed in Q3. When must the leads arrive?", "One cycle earlier — in Q2 — because leads become revenue a cycle later."),
            QA("Lead→opp is 12% (it was 25% a year ago), opp→win 30% (steady), visit→lead 2% (steady). Where do you invest first?", "Lead → opportunity: it halved while the other steps held, so something changed — lead quality, routing or sales follow-up. Diagnose and fix that before buying more volume."),
            QA("The reverse funnel says you need 2,400 qualified leads; you get 1,400. The CEO says 'buy more leads'. Your answer?", "First check the weakest conversion step: raising one step (e.g. lead → opportunity from 30% to 40%) can close much of the gap more cheaply than buying volume."),
        ),
        example = """
Goal: $1.2M new ARR this year at $7,560 ACV → 159 deals.
Win rate 22% → 723 opportunities. Lead → opp 30% → 2,410 qualified leads, ~200 a month.
Current: 120 qualified leads (demo requests) a month. Gap: 80/month.
Option A: +80 leads/month via ads at ~$350 each = $28k/month.
Option B: raise lead → opp from 30% to 40% by routing demos within 10 minutes → needs only ~150 leads/month. B is far cheaper — do it first, then close the remaining 30 a month with partners or ads (about $10.5k a month at $350).

Elsewhere — Crewline (PE): target +$5M new ARR next year. Expansion is 40% of new revenue → $2M from upsell, $3M from new logos. At $24k ACV, 125 new logos; win rate 25% → 500 opportunities; lead → opp 20% → 2,500 qualified leads. The installed base needs its own funnel: 1,800 customers, 12% upsell rate → about 216 upsells at $9.3k ≈ $2M. Two funnels, two owners.
""".trim(),
        exercise = Exercise(
            "Build a reverse funnel for a company in your niche from an annual new-revenue goal to monthly leads, then name the bottleneck you'd attack first and how.",
            listOf("Correct arithmetic", "Realistic rates", "Timing considered", "Smart bottleneck choice"),
        ),
        template = "plan90",
        sources = listOf("Aaron Ross — Predictable Revenue", "Jacco van der Kooij — Blueprints for a SaaS Sales Organization"),
        withAi = """
Building and re-running the reverse funnel monthly is ideal agent work: it pulls actual conversion rates, recalculates required volumes and flags the bottleneck. Keep a human check on assumptions — especially that rates hold as volume grows — and on the plan's realism given sales capacity.
""".trim(),
        deeper = """
Building a reverse funnel the CEO trusts.

1. Start from the revenue goal and split it: new logos, expansion, and price changes. Each has its own funnel and owner.
2. Use your own conversion rates from the last two or three quarters, by segment and source if possible. Benchmarks are a sanity check, not inputs.
3. Convert to deals (target ÷ average deal size), then back through each stage. Show the volume needed at each step per month.
4. Shift by the sales cycle: leads needed in month 1 produce revenue in month 4 if the cycle is 90 days. Lay it out as a monthly timeline.
5. Compare required volumes with current volumes at each stage. The biggest gap relative to what's achievable is your bottleneck.
6. Build scenarios: what if win rate rises 3 points? What if lead→opportunity improves from 30% to 38%? Show how each changes the required top-of-funnel volume and cost.

Costing the plan. For each source, use cost per qualified lead or opportunity to estimate the budget needed. If it exceeds the budget, either improve conversion, change the mix toward cheaper sources, or lower the target — and say which.

Keep capacity in view. More opportunities require more sales time. If reps can handle 30 active opportunities each, the plan may need hiring. Check sales capacity before promising pipeline.

Update monthly. Actual conversion rates will differ from the plan. Re-run the funnel each month with real rates, and show the board how the gap is closing (or not).

Common mistakes: using benchmark rates instead of your own; assuming rates hold as volume doubles; ignoring the sales cycle lag; forgetting expansion; and presenting a single-point plan without scenarios.
""".trim(),
        breaks = """
The reverse funnel assumes conversion rates hold as volume grows. They usually don't: the next 1,000 leads are often lower quality than the first 1,000, so rates fall as you scale a channel. Model a decline, not a straight line.

In enterprise or very small-volume businesses (20 deals a year), funnel rates are noisy and stages blur. Work account by account: which target accounts, which buying committees, which deals — rather than a lead-volume model.

And don't forget the right side of the bowtie. In subscription businesses, retention and expansion often contribute as much new revenue as new logos; a reverse funnel that only models acquisition plans the wrong work.
""".trim(),
    ),

    Lesson("num4", "Retention is marketing's business too", 8, """
Growth leaks out of the bottom faster than marketing can pour it in at the top. A CMO who ignores retention is filling a bucket with a hole.

Key measures:
- Logo churn: share of customers lost per month or year.
- Revenue churn: revenue lost, including downgrades.
- Net revenue retention (NRR): revenue this year from last year's customers ÷ their revenue last year. Above 100% means expansion outweighs churn; strong B2B SaaS companies often run well above that.
- Retention curves by cohort: do curves flatten (good — a loyal core) or keep falling (a product or fit problem)?

Why it's your business:
- Most churn starts at acquisition: the wrong customers, sold the wrong promise. Fixing the ICP fixes churn.
- Onboarding and activation messages are marketing.
- Expansion is a marketing motion: upgrade campaigns, new use cases, customer advocacy.
- Happy customers are your cheapest channel: referrals, reviews, case studies.

Look at churn reasons by segment. You'll often find that churned customers match the anti-ICP — proof that the targeting fix is worth more than any retention campaign.
""".trim(),
        listOf(
            "Look at cohort retention curves in every diagnostic.",
            "Check whether churned customers match the anti-ICP.",
            "Treat onboarding and expansion as marketing work.",
        ),
        listOf(
            QA("Last year's customers paid \$2M; the same customers pay \$2.3M now — NRR 115%. The CEO says retention is solved. What do you check?", "Gross revenue retention and logo churn by segment. 115% NRR can hide heavy churn among small customers behind a few large expansions — and buyers and lenders look at GRR first."),
            QA("A cohort's retention curve drops for six months, then flattens at 70%. Good or bad sign?", "Good: a loyal core of well-fit customers; the early drop is usually poor-fit acquisition."),
            QA("Churn is high in the first 90 days. Where should you look first?", "At acquisition: wrong customers sold the wrong promise — not at retention campaigns."),
            QA("NRR is 115% but logo churn is 30% a year. Healthy?", "Not necessarily: a few big customers expanding can mask many small ones leaving. Look at logo churn and NRR by segment before celebrating."),
        ),
        example = """
ShiftWell churn: 2.5%/month overall. Under-5-practitioner clinics: 5.1%/month. 5–30 practitioners: 0.9%/month.
The fix isn't a retention campaign — it's stopping acquisition of small clinics. Changing the mix pulls new-cohort churn toward ~1.3% almost immediately; blended churn gets there over two to three years as the old small-clinic cohort runs off. Average customer lifetime roughly doubles.

Elsewhere — Northline (DTC): retention is repeat purchase, not churn. Cohort curves by first product showed technical-shell buyers kept buying (46% repeat within a year) while sale-item buyers mostly didn't (19%). The fix was acquisition — whom the ads targeted — more than any retention campaign.
""".trim(),
        exercise = Exercise(
            "For a company in your niche, describe how you'd analyse churn in the diagnostic, two likely findings, and the marketing actions you'd take on acquisition, onboarding and expansion.",
            listOf("Sound analysis method", "Plausible findings", "Acquisition fix included", "Concrete expansion actions"),
        ),
        sources = listOf("Lincoln Murphy — Customer Success (Sixteen Ventures)", "David Skok — For Entrepreneurs"),
        withAi = """
Health-scoring agents now watch usage, support tickets and billing and flag at-risk accounts weekly. Two cautions for marketing: AI support deflection can hide frustration that used to show up as tickets, so look at what customers ask the bot as a churn signal too; and a model trained on last year's churners learns last year's customer mix — retrain it when you change the ICP.
""".trim(),
        deeper = """
Analysing retention properly.

Build cohort tables: rows are customers grouped by start month or quarter; columns are months since start; cells show the percentage still active (logo retention) and the percentage of starting revenue retained (revenue retention). Read them three ways:
- Down a column: are newer cohorts retaining better than older ones? That shows whether your changes are working.
- Along a row: where does the curve flatten? That's your loyal core.
- Across segments: build separate tables for segments, sources and products. The differences tell you whom to acquire.

The NRR bridge (see the Product marketing & GTM track): start with 100% of a cohort's revenue, subtract churn and contraction, add expansion. Each line has different causes and owners.

Finding the causes of churn:
- Exit interviews and cancellation reasons (short fixed list plus a free-text field).
- Usage data before churn: which behaviours drop first?
- Onboarding data: did churned customers ever activate?
- Source and segment: which acquisition channels and segments churn most?
Most churn traces back to fit (wrong customers), onboarding (never reached value) or value erosion (product gaps, service issues).

Marketing's levers on retention: targeting (acquire customers who stay), expectations (promise what the product delivers), onboarding and lifecycle communication, customer marketing (education, community, advocacy), and pricing and packaging that fit how customers grow.

Leading indicators of churn: declining usage, fewer active users, support tickets rising, a champion leaving, missed business reviews. Agree a health score with customer success and act on it before renewal.

Common mistakes: reporting only blended churn; treating all churn as a retention-team problem; looking at retention too early (cohorts need time); and ignoring the economics — reducing churn among low-value customers with heavy discounts can destroy margin.
""".trim(),
        breaks = """
In some businesses churn is mostly outside marketing's reach: product reliability, service quality, customer success staffing. Marketing can help with targeting and onboarding, but claiming ownership of churn you can't move sets you up to fail. Share the number with the owners who control the levers.

Cohort curves need time and volume. A company with 80 customers and 18 months of history will show noisy curves; don't over-read a dip.

And some churn is healthy: customers who were never a fit, leaving early. Lowering that churn by retaining poor-fit customers with discounts can make the business worse. Separate fit churn from failure churn.
""".trim(),
    ),

    Lesson("num5", "Forecasting pipeline", 8, """
Boards and CEOs want to know what's coming, not just what happened. Forecasting is how a CMO earns trust.

Sales velocity is the simplest model: (open opportunities × win rate × average deal size) ÷ sales cycle length (days) = revenue per day. Use open pipeline — the stock of live opportunities — not opportunities created per month, or you count time twice. It shows the four levers — more opportunities, higher win rate, bigger deals, shorter cycles — and lets you test which change matters most.

Pipeline coverage: compare open pipeline with the target for the period. If win rate is 25%, you need roughly 4× coverage. Low coverage two months before quarter-end is your early warning.

Stage-weighted forecasting: multiply each open opportunity by the historical close rate of its stage. It's more honest than salespeople's gut feel.

Marketing's own forecast: from planned spend and activity, predict leads → opportunities → pipeline → revenue, by source and month. Then report actuals against it.

Forecasts are always wrong; good ones are explained. Write the assumptions next to the numbers, update monthly, and explain variances. A CMO who says "we're 20% behind on pipeline because the partner launch slipped three weeks; here's the recovery plan" keeps credibility. One who surprises the board loses it.
""".trim(),
        listOf(
            "Use the sales velocity formula to compare levers.",
            "Watch pipeline coverage two months before quarter-end.",
            "Write assumptions next to every forecast and explain variances.",
        ),
        listOf(
            QA("72 open opportunities, 22% win rate, \$7,560 deals, 45-day cycle. The CEO wants to 'just shorten the cycle' to grow faster. What's the velocity, and is that the right lever?", "(72 × 0.22 × \$7,560) ÷ 45 ≈ \$2,660 a day, about \$80k of new ARR a month. A shorter cycle pulls revenue forward once; unless fewer deals go stale, steady-state bookings depend on win rate and qualified volume. Push win rate first."),
            QA("Win rate is 25% and next quarter's target is \$500k. Pipeline for next quarter stands at \$1.3M. What do you do now?", "Coverage is 2.6× against roughly 4× needed (about \$2M). Raise the gap today with the CEO and sales: which sources can add \$700k of qualified pipeline in time, and what the target looks like if they can't."),
            QA("Your last two forecasts missed by 30% and the board stopped trusting them. What changes in how you forecast?", "Write down the assumptions (conversion rates, cycle, coverage), update monthly, and explain every variance against them. A forecast people trust is one whose misses are explained, not one that's never wrong."),
            QA("Pipeline coverage for next quarter is 2.1× at a 25% win rate, eight weeks out. What do you say and do?", "Raise it now: coverage implies roughly half the target. Present the gap, the realistic recovery (which deals, which sources), and reset expectations if needed — before the quarter, not after."),
        ),
        example = """
ShiftWell: 72 open opportunities × 22% × $7,560 ÷ 45 days ≈ $2,660/day (~$80k new ARR a month — about 32 clinics a quarter, matching the CAC example).
Lever tests: win rate to 28% → +27%. Cycle from 45 to 35 days → +29% on paper, but mostly a one-time pull-forward. Deal size +10% by moving multi-location clinics to the Group tier → +10%. Open opportunities +20% via ads → +20% at a high cost.
Chosen lever: win rate (tighter qualification, the double-booking story, a clear trial plan). It lifts bookings every month; the cycle work comes second, for cash timing and fewer stale deals.

Elsewhere — Northline (DTC): no pipeline to forecast, so the forecast is built from cohorts: new customers per month from planned spend at an expected CAC, plus repeat revenue from each past cohort's curve. The variance explanation that kept credibility: "New-customer revenue missed by 12% because CPMs rose 20% in November; repeat revenue beat by 8%, so total is 4% behind."
""".trim(),
        exercise = Exercise(
            "Compute sales velocity for a company in your niche with invented but realistic numbers, then test a 20% improvement in each lever and pick the one you'd pursue, with why.",
            listOf("Correct formula and arithmetic", "Realistic inputs", "All four levers compared", "Good judgment on cost of each lever"),
        ),
        sources = listOf("Jacco van der Kooij — Blueprints for a SaaS Sales Organization"),
        withAi = """
An agent can produce the forecast pack in minutes: pipeline by stage and age, slippage, coverage and a first-draft variance note. What it can't judge is which deals are real. Use it to flag the risky ones (no activity in 21 days, close date moved twice, no economic buyer logged) and spend your forecast meeting on those.
""".trim(),
        deeper = """
Running the forecast every month.

Build it bottom-up and top-down, then reconcile:
- Bottom-up: open opportunities by stage × historical stage conversion rates, plus expected new opportunities from the funnel × time to close.
- Top-down: run rate of past quarters, adjusted for seasonality and known changes (a new channel, a price change).
If the two differ widely, find out why before presenting either.

Use ranges. Present commit (deals with buyer-confirmed next steps and timing), likely (stage-weighted) and best case. Boards trust a range with clear assumptions more than a single number.

Explain variances the same way every month: what we expected, what happened, why (volume, conversion, deal size, timing), and what we're changing. Over a few months, this builds credibility even when numbers miss.

Pipeline health checks beyond coverage:
- Age: how many opportunities are older than 1.5× the average cycle?
- Stage distribution: is pipeline stuck in early stages?
- Source mix: is coverage dependent on one channel or one big deal?
- Slippage: how many deals moved their close date this month?
These tell you whether 4× coverage is real or inflated.

Using sales velocity to choose levers. Calculate the effect of a realistic improvement in each lever: +10% opportunities, +3 points of win rate, +10% deal size, −10 days of cycle. Then estimate the cost and time of each improvement. The best lever is the cheapest improvement per dollar of velocity, not the biggest number.

Common mistakes: forecasting from reps' hopes rather than stage criteria; ignoring slippage; presenting coverage without quality; and changing the forecasting method every quarter, which makes trends meaningless.
""".trim(),
        breaks = """
Stage-weighted forecasts are only as good as stage definitions. If reps move deals forward on hope, historical close rates by stage are meaningless. Fix exit criteria (RevOps track) before trusting the forecast.

Cycle length is the most misread lever. Shortening it pulls revenue forward once and improves cash timing; it raises steady-state bookings only if fewer deals go stale or get lost while waiting. If opportunity creation stays flat, a faster cycle doesn't make the company bigger.

The velocity formula is a lever comparison tool, not a forecasting engine. The four levers aren't independent — pushing deal size up often lengthens cycles and lowers win rates. Use it to find the cheapest lever, then test.

And for young companies with few deals, any forecast is a range. Present it as one — best case, likely, worst case with the assumptions — rather than a single number you'll miss.
""".trim(),
    ),

    Lesson("num6", "Efficiency: the numbers investors use", 8, """
Investors judge growth by its efficiency. Speak their metrics.

- CAC payback (months): the cash view of acquisition.
- Magic number: net new ARR in a quarter ÷ sales and marketing spend in the previous quarter. Around 0.75 or above is often considered efficient; well below 0.5 suggests spend isn't converting.
- Burn multiple (David Sacks): net cash burn ÷ net new ARR. Under 1 is excellent, 1–1.5 good, above 2 worrying.
- Rule of 40: revenue growth rate + profit (or free cash flow) margin ≥ 40%. A shorthand for balancing growth and profitability.
- Marketing share of pipeline and cost per opportunity by source.

How to use them: in a diagnostic, compute them to show where the company stands; in the plan, show how your bets move them; in board updates, report the trend.

Context matters. Efficiency metrics move with the market — benchmarks tighten when capital is expensive — and they lag: new channels look inefficient before they mature. Always explain where a metric sits in its cycle.

A CMO fluent in these numbers is treated as an executive. One who reports only leads and traffic is treated as a cost.
""".trim(),
        listOf(
            "Compute magic number and burn multiple in every diagnostic of a funded company.",
            "Show how each bet moves an efficiency metric.",
            "Explain lagging metrics before the board asks.",
        ),
        listOf(
            QA("Net new ARR last quarter \$190k on prior-quarter S&M of \$240k. Magic number, and is it efficient?", "0.79 — above ~0.75, efficient."),
            QA("Net burn \$300k, net new ARR \$190k. Burn multiple, and verdict?", "1.58. On David Sacks's original scale (under 1 amazing, 1–1.5 great, 1.5–2 good, 2–3 suspect, above 3 bad) it's 'good' — but investors in tighter markets expect nearer 1, so show the path down."),
            QA("Growth 25%, profit margin 10% (Rule of 40: 35%). The CEO wants to cut marketing to reach 40% by margin alone. What's your view?", "Show both routes: cutting efficient spend can raise margin but slow growth by more. Cut only the channels with poor payback, keep the efficient ones, and show the board the mix that gets to 40 without stalling growth."),
            QA("Magic number is 0.4 and the board is alarmed. What context do you bring?", "Which spend is new (channels that haven't matured yet), seasonality, and the sales cycle lag — then the plan to raise it. A low magic number with a clear explanation is survivable; an unexplained one isn't."),
        ),
        example = """
ShiftWell Q2: net new ARR $190k; Q1 S&M spend $240k → magic number ≈ 0.79: spend is converting acceptably.
Net burn $300k; net new ARR $190k → burn multiple 1.6 — "good-ish, not great".
Plan: cutting losing Google Ads spend (−$45k/q) while partner pipeline grows should bring the burn multiple near 1.2 by Q4.

Elsewhere — Crewline (PE): the board watches EBITDA, not burn multiple. The efficiency metrics that mattered were CAC payback by channel, marketing as a percentage of new ARR, and EBITDA margin — marketing's job was to raise growth and margin at the same time, which made cutting non-productive spend the first move.
""".trim(),
        exercise = Exercise(
            "For a funded company in your niche, invent realistic quarterly numbers and compute magic number, burn multiple and CAC payback. Then write two sentences you'd say to the board about them.",
            listOf("Correct calculations", "Realistic inputs", "Board-ready interpretation", "Honest about context and lag"),
        ),
        sources = listOf("David Sacks — 'The Burn Multiple' (Craft Ventures)", "Bessemer Venture Partners — State of the Cloud"),
        withAi = """
AI tooling and agent costs now sit inside sales and marketing spend — seats, usage fees, data enrichment. They change the magic number and burn multiple, sometimes by a lot. Agree with the CFO how to classify them (S&M or R&D, people or software) before the board sees a trend, and show what the tools replaced so a rising cost line comes with a falling one.
""".trim(),
        deeper = """
Using efficiency metrics in board conversations.

Know which metrics this board watches. Venture boards: growth rate, net new ARR, burn multiple, magic number, CAC payback, NRR. PE boards: EBITDA, revenue growth, margins, cash conversion, the value creation plan. Bootstrapped owners: profit and cash. Prepare marketing's contribution in the board's language.

Calculate consistently. Agree definitions with the CFO (ARR vs revenue, which costs count as S&M, quarterly vs annualised) and keep them stable. Changing definitions mid-year destroys trust even when the new one is better.

Explain the drivers, not just the value. A magic number of 0.6 means little alone. Break it down: which channels and segments are efficient, which aren't, and what's changing. Show the trend over four to six quarters and your plan to move it.

Timeline effects. New spend lowers efficiency metrics before it raises them: a new channel or new hires cost money now and produce ARR one or two quarters later. Flag this in advance ('we expect the magic number to dip to 0.6 next quarter as the partner programme ramps, recovering to 0.8 by Q3'). Predicted dips are acceptable; surprises aren't.

Rule of 40 trade-offs. A company can reach 40 through growth or profit. Marketing's role differs: in growth mode, efficient acquisition; in profit mode, cutting waste and improving retention and pricing. Know which mode the board wants.

Common mistakes: quoting benchmarks without dates or stage context; mixing gross and net burn; treating these as marketing-only metrics; and optimising one metric (e.g. magic number) by cutting investments that the next year depends on.
""".trim(),
        breaks = """
Benchmarks for these metrics move with the capital market. A burn multiple that was acceptable when money was cheap may be unfundable when it's expensive. Always state the benchmark's date and context.

These are company-level metrics, influenced by sales, product and pricing as much as marketing. Use them to show where the company stands and how your bets help, not as a scorecard for marketing alone.

And for profitable or bootstrapped companies, venture metrics like burn multiple are irrelevant. Use payback, contribution margin and cash conversion instead.
""".trim(),
    ),

    Lesson("num3", "Budgets and the board", 8, """
B2B companies commonly spend somewhere around 5–10% of revenue on marketing, with fast-growing and venture-backed companies often spending more. The total matters less than how it's allocated and how fast it can move.

A practical allocation: about 70% to proven channels, 20% to promising ones, 10% to experiments. Review monthly; move money from losers to winners quickly. Remember fixed costs (people, tools) versus flexible spend (media, agencies, events).

Build the budget bottom-up from the reverse funnel: what each bet needs to produce its share of pipeline, at what cost per opportunity. Then check top-down against the percentage of revenue.

Reporting to the board, in their language:
- Pipeline created and revenue influenced, by source, against plan.
- CAC payback and efficiency trend.
- What worked, what didn't, and what you changed.
- Next quarter's bets and the budget they need.

One page, with assumptions next to the numbers. Boards forgive misses they understood in advance; they don't forgive surprises.

Prepare the CEO before the meeting. A board meeting should never be the first time the CEO hears your numbers.
""".trim(),
        listOf(
            "Allocate 70/20/10 and review monthly.",
            "Build the budget bottom-up from the reverse funnel.",
            "Brief the CEO before every board meeting.",
        ),
        listOf(
            QA("You're splitting a \$600k budget. The CEO wants all of it on the channel that worked last year. How do you allocate, and why?", "Roughly 70/20/10: \$420k on proven channels, \$120k on promising ones, \$60k on experiments. Proven channels saturate and costs rise; without a pipeline of tested channels, next year's growth has nowhere to come from."),
            QA("The board deck has nine marketing slides of activity. What do you replace them with?", "One slide: pipeline and revenue by source against plan, the efficiency trend (payback or CAC), what changed and why, and the next bets. Activity goes in an appendix, if anywhere."),
            QA("You've found a 30% pipeline miss two days before the board meeting. Who hears first?", "The CEO — never surprise the CEO in front of the board."),
            QA("A founder asks, 'What percentage of revenue should we spend on marketing?' What's your answer?", "There's no right percentage: build bottom-up from the pipeline the plan needs and the cost per opportunity by channel, then sanity-check against benchmarks for the stage and growth target."),
        ),
        example = """
Board page — Q3 marketing.
Pipeline: $1.42M vs plan $1.30M (+9%). Partners 41%, inbound 37%, outbound 22%.
CAC payback: 15 → 12 months.
Worked: ICP qualification (win rate 14% → 22%). Didn't: webinars (stopped).
Q4 bets: partner program scale-up (+$15k), pricing page test. Budget flat; $45k moved from Google Ads.

Elsewhere — Northline (DTC): the board page had different lines: new customers and blended CAC, first-order contribution, repeat rate by cohort, contribution margin after marketing (MER as a check), and inventory risk — because a marketing plan that sells out the wrong products is still a bad plan.
""".trim(),
        exercise = Exercise(
            "Write a one-page quarterly board update on marketing for a company in your niche, with invented but realistic numbers.",
            listOf("Board language, not marketing jargon", "Results against plan", "Honest about what failed", "Clear next bets and budget"),
        ),
        template = "board",
        sources = listOf("Brad Feld & Mahendra Ramsinghani — Startup Boards"),
        withAi = """
Agents can build the bottom-up budget from the funnel, maintain the board slide and draft commentary. Use them to free time for the conversations that decide budgets: with the CFO, the CEO and the board. Also budget explicitly for AI: tools, data work and review time are now real line items.
""".trim(),
        deeper = """
Building a marketing plan and budget that survives the CFO.

Structure: (1) the goal (pipeline and revenue targets from the reverse funnel); (2) the strategy (one paragraph from the one-page strategy); (3) channel plan with budget, expected pipeline and payback for each; (4) team and agencies; (5) tests (the 10%); (6) leading indicators and checkpoints; (7) risks and what you'll do if they happen.

Build the budget bottom-up: for each channel, the pipeline it needs to produce × cost per opportunity (from data or tests) = budget. Add people, agencies, tools and content production. Then compare with top-down expectations (percentage of revenue for the stage and growth target) and explain any gap.

Phasing. Budget by month or quarter, not annually: seasonality, ramp times for new channels and hiring dates matter. Hold back a reserve (often 5–10%) to reallocate mid-year toward what works.

The board slide (one page): pipeline and revenue vs plan by source; efficiency (CAC payback, cost per opportunity) trend; the two or three things that changed; the next bets and what you need. Send it to the CEO a few days before the board pack deadline.

Presenting to the board. Lead with the commercial result and your view, not the activity. Anticipate questions: Why is X behind? What would you do with 20% more budget? With 20% less? What's the biggest risk? Have one-sentence answers ready.

Reallocation discipline. Monthly, move money from what's underperforming to what's working, within agreed limits. Quarterly, review the whole plan. A plan that never changes is either perfect or ignored.

Common mistakes: budgets built from last year plus 10%; no reserve; channel budgets without expected outcomes; and presenting to the board numbers the CEO hasn't seen.
""".trim(),
        breaks = """
The 70/20/10 split assumes there's something 'proven'. In a young company or after a channel collapses, nothing is proven — you may need 40% or more in testing until something works.

A bottom-up budget built from the funnel can look precise and still be wrong if the conversion rates are guesses. Show the assumptions, the confidence in each, and what you'll learn by when.

And some boards don't want a marketing page at all — they want marketing folded into a single revenue view with sales. Adapt the format to how the board thinks; the content stays the same.
""".trim(),
    ),

    Lesson("num8", "Reading the business behind the marketing", 7, """
A CMO who can read the company's economics makes better marketing decisions than one who only reads marketing dashboards.

Know the basics:
- Gross margin: revenue minus the direct cost of delivering it. It sets how much you can afford to pay for a customer.
- Contribution margin: revenue minus all variable costs, including marketing per order (especially for e-commerce). If it's negative on the first order, you need repeat purchases to profit.
- Cash: the company's runway. Marketing plans must fit it — a plan with a 30-month payback is reckless at 12 months of runway.

For e-commerce and DTC: watch first-order contribution, repeat-purchase rate, and the share of revenue from returning customers. Paid social that only re-acquires existing customers inflates ROAS while profit falls.

For services and B2B: watch utilisation and capacity. Selling more than the delivery team can handle creates churn.

Ask for the P&L in the diagnostic. Founders sometimes hesitate; explain that you can't recommend spend without knowing margin and runway. The ones who refuse are telling you something.
""".trim(),
        listOf(
            "Ask for the P&L and runway in every diagnostic.",
            "Fit the payback of your plan inside the runway.",
            "For DTC, check first-order contribution and repeat rate.",
        ),
        listOf(
            QA("Two products: one at 80% gross margin, one at 40%. Sales wants equal ad budgets. What do you say?", "No — the 40% product supports half the CAC for the same payback. Set separate CAC ceilings from each product's margin and fund the 80% product's acquisition first."),
            QA("A DTC order of \$96 at 58% margin, with \$62 ad cost. What's its contribution after marketing?", "\$96 × 0.58 ≈ \$55.70 of contribution, minus \$62 ≈ −\$6.30 — the first order loses money."),
            QA("Your plan pays back in 18 months; runway is 12 months. What do you do?", "Change the plan: a plan's payback must fit inside the runway (unless new funding is certain)."),
            QA("A founder refuses to share the P&L during the diagnostic. What do you do?", "Explain you can't recommend spend without margin and runway; offer a confidentiality agreement or ranges. If they still refuse, it's a signal about trust and fit — consider walking away."),
        ),
        example = """
Northline (DTC apparel): AOV $96, contribution margin 58% after product cost, shipping, fulfilment, payment fees and returns → $55.70. Paid CAC $62 → first order loses $6.30.
Repeat rate within 12 months: 31%, second order margin $55.70 → expected 12-month contribution per customer ≈ $11.
ROAS of 2.2 looked fine; the business barely profits per customer. Fix: retention flows and bundles that lift AOV before scaling spend.

Elsewhere — Crewline (field-service software): gross margin was 74%, but the implementation team was overloaded. Selling more large commercial accounts would have broken onboarding and raised churn. The marketing plan was paced with services capacity: two extra implementation hires were in the plan before the partner channel was scaled.
""".trim(),
        exercise = Exercise(
            "For a company in your niche, list the five financial numbers you'd ask for in a diagnostic and explain how each would change a marketing decision.",
            listOf("Right numbers chosen", "Clear link to decisions", "Understands margin and runway", "Practical"),
        ),
        sources = listOf("Common Thread Collective — writing on DTC contribution margin"),
        withAi = """
AI features carry running costs that classic software didn't: model usage can take software gross margins from the 80s toward 50–65%. That lowers contribution per customer and therefore the CAC the company can afford. When a client adds AI features, recompute margin per segment before you set acquisition targets — and ask product what the inference cost per active customer is.
""".trim(),
        deeper = """
Reading a P&L as a CMO.

What to look for in the first week:
- Revenue by type (new, expansion, services) and its trend.
- Gross margin and what drives it (hosting, services, support, fulfilment).
- Sales and marketing as a percentage of revenue, and how it's split (people, media, agencies, tools).
- Operating margin or EBITDA, and how much room the company has to invest.
- Cash and runway: months of runway at current burn, and when the next raise or profitability target is.
Ask the CFO to walk you through it; you'll learn what they worry about.

Contribution margin by product and segment. If the company sells different products or serves different segments, margins may vary widely. Marketing should prioritise high-contribution products and segments; a channel that brings low-margin customers may look efficient on CAC but poor on contribution.

The cash conversation. Some marketing investments return cash quickly (search, partners with fast cycles, pricing work); others are slow (brand, content, community). With limited runway, sequence fast-cash investments first and fund slow ones from the results. Annual prepayment offers, shorter sales cycles and fewer discounts all improve cash — marketing can influence all of them.

Scenario planning with finance: show what happens to cash and growth if marketing spend rises or falls 20%, with payback assumptions. This turns budget debates into shared decisions instead of arguments.

Building the CFO relationship: share your numbers before meetings, use their definitions, admit uncertainty, and show you care about cash as much as growth. CFOs often become a fractional CMO's strongest ally when they see marketing treated as an investment with returns.

Common mistakes: planning without knowing runway; ignoring services and support costs in margin; treating all revenue as equal; and surprising finance with spending commitments.
""".trim(),
        breaks = """
Early-stage companies may have messy or misleading P&Ls (founders unpaid, costs capitalised, one-off grants). Read them with the CFO or founder, and adjust before drawing conclusions.

Contribution margin calculations depend on which costs are counted as variable. Agree the definition with finance; two different 'contribution margins' in one meeting destroy credibility.

And the runway rule (payback inside runway) assumes no new funding. If the company is about to raise and investors want growth, the board may rationally accept longer paybacks. Make the trade-off explicit rather than applying the rule mechanically.
""".trim(),
    ),
))
