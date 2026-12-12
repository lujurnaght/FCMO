package com.lujurnaght.fractionalcmo

/** Track: The role. What a fractional CMO is bought for, and how one operates. */
val ROLE = Track("role", "The role", "What a fractional CMO is bought for, and how the best ones operate.", listOf(

    Lesson("role1", "What you actually sell", 7, """
Companies hire a fractional CMO when they need senior marketing judgment but can't justify — or can't yet attract — a full-time executive. They are not buying campaigns. They're buying three things:

1. A strategy that holds: who to sell to, why they choose you, where demand comes from, and what to spend.
2. An engine that executes it: people, agencies, tools and agents, briefed and led.
3. Accountability for a number: someone senior who owns pipeline or revenue contribution and reports on it.

Junior marketers and agencies sell output. You sell decisions and the responsibility that comes with them. That's why you can charge more than an agency while doing less "work" — and why you must never describe yourself by activities ("I do content, SEO and paid").

Your competition is rarely another fractional. It's the alternatives in the buyer's head: hiring a full-time CMO (expensive, slow, risky), handing it to an agency (execution without direction), promoting a junior (cheap, unready), or the founder keeping marketing (free, but the founder's time is the most expensive resource in the company). Every conversation you have is a comparison with those.

The best description of the job: you make the company's growth predictable. Everything else — positioning, channels, team — is a means to that.
""".trim(),
        listOf(
            "Describe your value as decisions and a number you own, never activities.",
            "Name the buyer's alternative in every sales conversation.",
            "Frame the job as making growth predictable.",
        ),
        listOf(
            QA("A CEO asks what they'd actually get from you that a strong marketing manager couldn't give them. Answer in three parts.", "A strategy that holds up under scrutiny, an engine (people, agencies, agents) that executes it, and accountability for a commercial number."),
            QA("A founder is weighing you against hiring a full-time CMO. What are the four alternatives you should be ready to compare yourself with?", "A full-time CMO, an agency, promoting a junior, or the founder keeping marketing — know the cost and risk of each for this company."),
            QA("Mid-pitch, the founder says 'so basically you do marketing?' Give the one-line job description that reframes it.", "My job is to make your growth predictable — and to own the number that proves it."),
            QA("A founder says: 'We just need someone to run our LinkedIn and ads.' Do you take it?", "Only if you can reframe it: they're describing execution. Ask what outcome they need and who owns the number — if they truly only want execution, refer a freelancer or agency."),
        ),
        example = """
Founder: "So you'd run our social and ads?"
Weak: "Yes, and content, SEO, email…"
Strong: "Your marketer and agency can run those. I'd decide which of them deserve your money, make sure every channel is aimed at the customers who actually close, and own the pipeline number with you every week. Think of it as a CMO's judgment at a fraction of the cost and with none of the hiring risk."

Elsewhere — Northline (DTC apparel): the COO asks, "Can you get our ROAS back above 3?" The strong answer refuses the narrow frame: "ROAS is one input. I'd own contribution margin per new customer and the repeat rate — that's what decides whether doubling spend makes you money." Same job, different number: in DTC, the number you own is profit per customer, not leads.
""".trim(),
        exercise = Exercise(
            "A founder asks: \"What's the difference between you and an agency?\" Write your answer in under 80 words, for your niche.",
            listOf("Sells decisions and accountability, not activity", "Names the alternative fairly", "Specific to the niche", "Concise and confident"),
        ),
        sources = listOf("David C. Baker — The Business of Expertise", "Alan Weiss — Million Dollar Consulting"),
        withAi = """
With agents producing drafts, research, variants and reports, the 'engine' you lead is part human, part software. That makes the three things you're bought for sharper, not weaker: the strategy (choosing among many plausible plans), the engine (designing and supervising agent workflows plus the people who review them), and accountability for the number — which no agent can hold. Sell exactly that: a CMO's judgment and ownership, delivered with a team's output at a fraction of a team's cost.
""".trim(),
        deeper = """
How the job shows up week to week. In a typical two-day week, a fractional CMO spends roughly a third of the time on decisions (which bets, which budget moves, what stops), a third on the engine (briefing and reviewing the people, agencies and agents doing the work, removing blockers), and a third on the number (the weekly growth meeting, the CEO one-to-one, reporting and the board). If execution creeps above about a fifth of your time, you're drifting into a senior-marketer role at a CMO's price — and the client will eventually notice.

Choosing the number you own. It should be commercial, measurable monthly, and something marketing substantially influences. For most B2B clients that's qualified pipeline (with an agreed definition), sometimes new ARR jointly with sales. For DTC it's new customers at a target contribution margin, or contribution after marketing. For PE-backed companies it's the marketing lines of the value creation plan, in dollars. Avoid owning lagging numbers you can't move (total revenue in a company with a weak sales team) or vanity numbers (MQLs, traffic).

The three ways engagements go wrong, and what they look like early:
- The strategist with no engine: beautiful plans, little change after 60 days. Early sign: the team waits for you to do things.
- The super-marketer: you're writing copy and running campaigns. Early sign: your calendar is full of production work and the CEO starts asking for more output.
- The adviser without accountability: interesting conversations, no number. Early sign: the monthly review becomes a discussion rather than a decision meeting.

The positioning sentence you can reuse. 'I make your growth predictable: I decide where the money and effort go, I build the team and partners that execute it, and I own the pipeline number with you every week.' Adapt the number to the business model, keep the structure.
""".trim(),
        breaks = """
Some clients genuinely need hands as well as a head: a company with no marketer at all and no budget for one. Refusing all execution there can leave a plan nobody runs. The fix is to scope it explicitly (a fixed share of your time on execution, with a plan to hand it off) rather than pretend you only make decisions.

"Owning a number" only works if you have the authority and resources to move it. If the CEO controls budget, hiring and pricing and won't delegate any of it, agree to a shared number and say plainly which levers you don't control.

And in some markets the buyer's real alternative isn't a CMO, agency or junior — it's a fractional CRO, a growth consultancy, or an AI-heavy agency. Find out what they're actually comparing you with before you frame the conversation.
""".trim(),
    ),

    Lesson("role4", "Who buys, and when", 8, """
Not every company needs a fractional CMO, and selling to the wrong ones wastes months. Learn the buyers and the moments.

The four main buyer types:
- Founder-led companies past product-market fit. Growth came from the founder's network and selling; it's plateauing. The CEO is the buyer.
- VC-backed companies between rounds. They need to show efficient growth before the next raise. The CEO buys, the board influences — and investors often recommend fractionals.
- PE-backed companies. The operating partner wants a value-creation plan executed fast, with clear metrics. Buyer: CEO plus operating partner; they buy for outcomes and speed.
- Profitable bootstrapped companies. Careful with money, loyal when they trust you, and often the best long-term clients.

The moments (triggers) when they buy:
- Growth stalls after founder-led sales.
- A funding round with a growth target attached.
- A CMO or head of marketing leaves.
- A first marketing hire who's struggling without direction.
- A new product, market, or price change.
- A board asking questions nobody can answer about marketing efficiency.

Who doesn't buy well: pre-revenue startups (they need customer discovery, not a CMO), companies wanting cheap execution, and organisations where nobody can give you data or authority.

Your niche should sit where one buyer type meets one or two triggers. That combination tells you exactly whom to target and when.
""".trim(),
        listOf(
            "Pick one buyer type and two triggers as your focus.",
            "Track triggers on your target list.",
            "Avoid pre-revenue and execution-only buyers.",
        ),
        listOf(
            QA("You have time for one outreach campaign this quarter. You could target 'B2B SaaS', or 'clinic-software companies at \$2–10M ARR whose growth stalled after founder-led sales'. Which, and what two triggers would you watch for?", "The second: one buyer type you can speak to precisely. Watch for a marketing leader leaving and a funding round with a growth target — both mean a real problem, budget and urgency this quarter."),
            QA("This week's news: (a) Company A hired a full-time VP Marketing; (b) B's founder posts that 'outbound stopped working'; (c) C raised a pre-revenue seed; (d) D's first marketing hire just left after nine months; (e) E announced a price change; (f) F was acquired by a PE fund last month. Which three do you contact first, and why?", "B, D and F: a stated growth problem, a gap left by a failed first hire, and a new owner with a value-creation plan and budget. A just filled the role; C is too early; E is worth watching, not chasing."),
            QA("A prospect is pre-revenue, wants 'someone to run our ads', and won't share data. How many red flags, and what do you do?", "Three — pre-revenue, execution-only, no data or authority. Decline kindly, or offer a small, fixed project if one fits."),
            QA("A pre-revenue founder with a fresh seed round asks for a CMO retainer. Good fit?", "Usually not: they need customer discovery and founder-led sales first. Offer a short, fixed go-to-market project if there's a hard launch date — or advise them to come back after their first ten customers."),
        ),
        example = """
Focus: VC-backed B2B SaaS between Seed+ and Series A, with two triggers — "first marketing hire struggling" and "board asking about CAC".
Where to find them: VC portfolio pages, job boards (a junior marketing role open for 3+ months), founders posting about growth plateaus.
Opening line that fits the moment: "Teams at your stage often hire their first marketer before deciding what that person should own."

Elsewhere — PE-backed: Crewline's trigger was the acquisition itself. The buyer was the CEO plus Rachel, the operating partner, and they bought for speed and a dollar-denominated plan. The opening line that fit the moment: "In the first 100 days after a deal, the fund wants to know which commercial levers move EBITDA. I'd have a dollar estimate on each by day 30."
""".trim(),
        exercise = Exercise(
            "Choose the buyer type and two triggers you'll focus on. For each trigger, say where you'd spot it publicly and the first line you'd send.",
            listOf("Coherent buyer focus", "Triggers are observable", "Smart places to spot them", "Opening lines fit the moment"),
        ),
        sources = listOf("David C. Baker — The Business of Expertise"),
        withAi = """
Buyers now compare you not just with a full-time CMO, an agency or a junior, but with 'our team plus AI tools'. Many companies tried that in the last two years and learned that tools without a leader produce lots of output and little pipeline. That's a trigger worth listening for: 'we bought the AI tools, but nothing really changed'.
""".trim(),
        deeper = """
Reading a buyer's situation in the first conversation. Each buyer type has a typical fear, budget source and success measure:
- Founder-led, post-fit: fears losing control of the story and wasting money on another marketer who doesn't work out. Budget from revenue. Success: a pipeline that doesn't depend on the founder.
- VC-backed between rounds: fears missing the metrics for the next raise. Budget from the last round. Success: growth plus efficiency metrics investors accept (payback, magic number).
- PE-backed: fears missing the value creation plan. Budget can come from the fund's plan. Success: EBITDA and revenue lines in dollars, on time.
- Profitable bootstrapped: fears spending profit on unproven bets. Budget from cash flow. Success: growth with payback inside a few months.
Tailor the first conversation to the fear, not just the company size.

Timing matters more than targeting. The same company can be a poor prospect in March and an ideal one in June because a trigger arrived — a new round, a departure, a missed quarter. That's why the outreach system in the Pipeline track tracks triggers, and why staying in light contact with good-fit companies for months pays off.

Who signs and who influences. In founder-led companies, the founder signs alone. In VC-backed companies, a board member often influences (and sometimes introduced you). In PE-backed companies, the CEO signs but the operating partner's view is decisive — get both in the second conversation. In larger bootstrapped businesses, the finance lead often decides whether the fee is justified. Map this early so you don't present a proposal to someone who can't say yes.

A quick qualification grid for your own pipeline: buyer type, trigger, who signs, budget source, and the measure of success. If you can't fill in three of the five after the first call, the opportunity is premature.
""".trim(),
        breaks = """
The buyer types are a starting map, not a law. Some of the best fractional clients are odd ones: a family-owned manufacturer, a professional-services partnership, a non-profit with earned revenue. If they have a real growth problem, budget and authority to act, they qualify.

Triggers can mislead. A job post for a marketer might mean the company has already decided to hire full-time and has no interest in a fractional. Use triggers to open conversations, not to assume the need.

Pre-revenue companies are usually poor fits — but a well-funded pre-launch company with an experienced founder and a hard launch date can buy a short, sharp go-to-market plan. Sell a project, not a retainer.
""".trim(),
    ),

    Lesson("role2", "The shapes of an engagement", 7, """
Four shapes, each with its own economics:

- Diagnostic: two to four weeks, fixed fee, ends in a written diagnosis, a 90-day plan and a board narrative. Your front door.
- Retainer: ongoing, a set rhythm (often one to three days a week), you own the plan and lead the people, measured on outcomes. Your core business.
- Interim: three to five days a week for a few months, usually while the company hires a permanent leader or through a crisis. Higher fee, fewer clients at once.
- Advisory: a few hours a month coaching an existing head of marketing. Low effort, lower fee, often long-lived.

Top operators lead with the diagnostic. It's easy to buy, proves your thinking on their real problem, and the roadmap it produces is what the retainer executes. The diagnostic sells the retainer.

Scope retainers by responsibilities and cadence, not hours: "own the marketing plan, lead the agency and two marketers, weekly exec sync, monthly board metrics." Hours invite haggling over hours; responsibilities invite conversations about value.

Watch for scope creep. When a client asks for something outside the scope, say yes to the outcome and talk about the trade-off: "Happy to take on the website — that would push the pricing work to next month, or we add a day." Never silently absorb it.

Mix shapes deliberately. A healthy fractional business often looks like two or three retainers, one diagnostic in progress, and one or two advisory clients.
""".trim(),
        listOf(
            "Package a fixed-fee diagnostic as your front door.",
            "Scope retainers by responsibilities and cadence.",
            "Handle scope creep as a trade-off, out loud.",
        ),
        listOf(
            QA("A founder wants you 'two days a week, starting Monday' but can't say what's wrong with growth, and won't share data until you've started. What shape do you sell, and why?", "A paid diagnostic first. Without a diagnosis you'd be committing to a retainer scope blind; the diagnostic earns access to the data, proves your thinking, and turns into a retainer scoped to the real problem."),
            QA("A prospect hesitates at a \$9k/month retainer. Why offer the diagnostic first, and what does it do for both of you?", "It's easy to buy, proves your thinking, and produces the roadmap the retainer then executes — lowering their risk and qualifying the client for you."),
            QA("Month two: the CEO asks you to also run the website rebuild. Same fee, same goals. What do you say?", "Yes to the outcome, and name the trade-off: what moves down the priority list, what timeline changes, or what the extra fee is."),
            QA("A client asks you to drop from two days a week to one 'to save money', with the same goals. What do you do?", "Treat it as a scope change: keep the fee per day, cut responsibilities or extend timelines explicitly — never the same goals for half the time."),
        ),
        example = """
Retainer scope, written well:
"I own the marketing plan and budget; lead Sara (marketer) and the paid agency; run a weekly 45-minute growth meeting; deliver the monthly board metrics page; and join quarterly planning. Target: marketing-sourced pipeline from $300k to $900k a quarter by Q4. One anchor day a week plus the weekly meeting, $9,000/month, 30 days' notice after the first three months."

Elsewhere — Northline (DTC): an interim shape fit better than a retainer. The head of marketing left two weeks before peak season, so the engagement was three days a week for four months, with a defined end: run the season, rebuild the retention flows, hire and onboard the replacement. Then a step down to advisory at $3k a month.
""".trim(),
        exercise = Exercise(
            "Write a retainer scope for a client in your niche: responsibilities, cadence, the people you lead, the target, rhythm, fee and notice.",
            listOf("Responsibilities, not hours", "Measurable target", "Clear cadence", "Realistic terms"),
        ),
        sources = listOf("Alan Weiss — Million Dollar Consulting", "Blair Enns — Pricing Creativity"),
        withAi = """
Agents shrink the time a diagnostic takes (data prep, interview synthesis, first-pass analysis) and the execution capacity a retainer needs. Don't pass all that on as lower prices: keep pricing on outcomes, deliver faster, and use the freed time for more client contact and better judgment. The engagement shapes stay the same; the leverage inside them grows.
""".trim(),
        deeper = """
Designing each shape so it works.

Diagnostic: fixed scope (typically two to four weeks), fixed price, a defined data request and interview list, and a fixed output (one-page diagnosis, three bets, a 90-day plan, a board slide). Price it so it's an easy decision but not trivial — clients value what they pay for. Always end with the retainer offer in the readout.

Retainer: scope by responsibilities and outcomes (owns the growth plan and pipeline number; runs the weekly growth meeting; manages the agencies and marketer; reports monthly to the CEO and quarterly to the board), with an agreed rhythm of days. Minimum term (often three months) because nothing meaningful happens in four weeks; monthly thereafter with notice.

Interim: closer to full-time, usually three to five days a week for three to nine months, with a defined end — typically when a permanent leader is hired. Higher fee, fewer other clients. Agree early who owns hiring the replacement (ideally you).

Advisory: a few hours a month — a monthly session with the CEO or head of marketing, review of plans and key decisions, async questions. No ownership of the number. Ideal step-down after a retainer or for companies with a capable internal leader.

Moving between shapes deliberately. The healthiest client relationships move: diagnostic → retainer → interim cover during a hire → advisory. Each move should be proposed by you, at the right moment, with a reason tied to the client's situation — not triggered by the client cutting costs.

Writing scope so it survives. List what's included, what's explicitly not (execution, copywriting, campaign management), how new requests are handled (trade-off conversation), and the review point (day 90). Scope disputes come from vagueness, not from bad clients.
""".trim(),
        breaks = """
Leading with a diagnostic can lose deals when the buyer is in a hurry and already trusts you — a warm referral, a returning client, a PE operating partner who's seen your work. Offering a diagnostic there can feel like a delay. Fold it into the first month of the retainer instead.

Scoping by responsibilities rather than hours works when trust is high. Some clients, especially larger companies with procurement departments, insist on day rates or hours. Accept the format if you must, but keep the conversation on outcomes, and price days well.

And the 'healthy mix' depends on your life and market. Some top fractionals run only interim roles, one at a time. Others run only advisory. Choose the shape that fits your strengths, not a template.
""".trim(),
    ),

    Lesson("role5", "Operating a fractional practice", 7, """
You're running a small business, not just doing marketing. The best fractionals treat their practice with the same discipline they bring to clients.

Capacity: most fractional CMOs can serve three or four retainer clients well at once, at roughly one day a week each (four or five days a month) plus meetings. More than that and quality drops — and quality is your only marketing. Price so that three clients reach your income target.

Calendar: give each client fixed days or half-days. If you work remotely, these are focus days rather than on-site days — and agree an overlap window with each client's time zone (see the remote lesson in the Delivery track). Protect one block a week for your own pipeline and one for thinking. Batch meetings so you have deep-work time.

Boundaries: agree response times ("same business day"), channels (Slack, not WhatsApp at midnight), and what counts as urgent. Clients respect clear boundaries; they resent inconsistency.

Tools: a CRM for your own pipeline (this app's Field to start), a shared document per client for decisions and plans, a dashboard per client, and your agent stack.

Admin and legal: a company or legal entity, a standard contract (scope, fees, term, notice, confidentiality, IP, liability cap), professional indemnity insurance, invoicing monthly in advance, and a buffer of savings for gaps between clients.

Two risks niche specialists meet early:
- Conflicts. Specialising in one buyer type means competitors will want to hire you. Write a conflicts policy before it happens: whether you'll serve direct competitors at the same time (most top fractionals won't, or only with both clients' informed consent), and how you keep each client's data and plans strictly separate.
- The title. Being called "CMO" can create officer-level expectations and, in some countries, officer-level liability. Avoid signing authority and spending approval beyond what the contract states, check whether the client's directors' and officers' (D&O) insurance covers you, and keep your status as an independent contractor real — your own tools, your own schedule, several clients.

Keep a weekly CEO review of your own business: pipeline, cash, client health (green/amber/red), and one improvement to your method.
""".trim(),
        listOf(
            "Cap retainers at three or four and price for that.",
            "Fix client days and protect a weekly prospecting block.",
            "Review your own pipeline, cash and client health weekly.",
        ),
        listOf(
            QA("You run three full-scope retainers at about a day a week each. A great prospect wants to start next month. Your options?", "Don't squeeze a fourth full-scope client into the same week. Start them later, sell a lighter advisory shape now, raise the price enough that you can drop a weaker client, or bring in an associate with oversight. Quality is your marketing."),
            QA("A new client starts messaging you at 22:00 and expecting a reply. What should you have agreed at kickoff?", "Boundaries: response times, which channels, and what counts as urgent (with an emergency route)."),
            QA("Your effective day rate (monthly income ÷ days actually worked) fell from \$2,200 to \$1,600 over two quarters, though fees didn't change. What happened, and what do you do?", "Scope creep or unbilled work — more days for the same fees. Find which client absorbed the time, reset the scope or the fee at the next review, and log days weekly so you catch it earlier."),
            QA("Two of your three clients say you seem less on top of their numbers than in the first months. Hours look fine. What's going on?", "You're over capacity in attention, not hours — you're holding too many companies' details. Cut a client or the lightest work, rebuild a weekly written status per client, and stop selling until quality is back."),
        ),
        example = """
A week at three clients: Monday — Client A (full day). Tuesday — Client B (morning), own pipeline (afternoon). Wednesday — Client C (full day). Thursday — Client A (morning), Client B (afternoon). Friday — thinking, writing posts, diagnostic work, weekly review.

Elsewhere — a services-firm client: a 40-person accounting firm wanted the fractional CMO on WhatsApp at all hours because "that's how the partners work". The boundary that held: one shared channel, replies within the same business day, phone only for genuine emergencies (a press issue, a client crisis). The partners respected it within two weeks — because it was consistent.
""".trim(),
        exercise = Exercise(
            "Design your ideal week with three clients, your boundaries (response time, channels, urgent), and your monthly income target with the price per client it requires.",
            listOf("Realistic capacity", "Protected prospecting and thinking time", "Clear boundaries", "Arithmetic consistent"),
        ),
        sources = listOf("Alan Weiss — Million Dollar Consulting", "David C. Baker — The Business of Expertise"),
        withAi = """
Agents can raise how many clients you serve well — but capacity is attention, not hours. The limit becomes how many companies you can understand deeply enough to make good calls. Use agents to cut admin and production per client, then decide deliberately whether to take more clients, raise prices, or spend the time on ownership positions.
""".trim(),
        deeper = """
Designing your week. A common pattern with three retainers: one anchor day per client (for example Monday, Wednesday and Thursday) plus a half-day slot for each client's meetings and urgent work, with Friday for your own business — pipeline, content, the weekly review and learning. Protect at least half a day a week for prospecting even when full; the pipeline you build now is next quarter's income.

Capacity is attention, not hours. The real limit isn't calendar time, it's how many companies you can hold in your head well enough to make good calls: their numbers, their people, their politics. When you start confusing clients' details, or a client's weekly meeting feels like a status update you haven't prepared for, you're over capacity — even if hours look fine.

Cash discipline. Invoice monthly in advance; keep three to six months of expenses as a buffer; set aside tax as you go; track your effective day rate (monthly income ÷ days actually worked, including unbilled work). A falling effective day rate is the early warning of scope creep or underpricing.

Protecting quality across clients:
- A consistent operating system: the same dashboard structure, meeting templates, decision log and planning cycle for every client.
- A short written status per client each week (three lines: progress, risk, decision needed) — it forces clarity and makes the CEO update easy.
- A quarterly self-review: for each client, would they rehire you today? If not, what would change that?

The business admin that matters most. A proper contract with liability limits, notice and IP terms; professional liability insurance where it's standard; a separate business account; and a simple CRM for your own pipeline. Set it up once, review annually.
""".trim(),
        breaks = """
Three or four retainers is a guide for full-scope CMO work at about one day a week each. A client who needs two days a week counts as two slots. Lighter advisory clients can number many more; an interim role may be your only client. Count load in days and attention, not logos.

Rigid fixed days don't suit every client. A PE-backed company in its first 100 days may need you most days for a month; a quiet client may need you only at month-end. Agree a rhythm, then flex deliberately and openly.

Contractor status is tested differently by country — the UK's off-payroll rules (IR35) and US worker-classification tests both look at control, substitution and how integrated you are. A single client who sets your hours and treats you as staff can turn you into an employee for tax purposes.

And the admin list (entity, contract, insurance) varies by country. What's standard in one place — professional liability insurance, a limited company — may be optional or structured differently elsewhere. Get local advice once and set it up properly.
""".trim(),
    ),

    Lesson("role6", "Running the diagnostic", 9, """
The diagnostic is where clients decide whether you're the real thing. Run it like a method, not a chat.

Week 1 — evidence.
- Interviews: the CEO, sales (individually, not as a group), customer success, the marketer, and five to eight customers — recent wins, a loss or two, and a churned customer if possible.
- Data: CRM pipeline by source and stage, win rates, deal sizes and cycle length; marketing spend by channel; web and conversion analytics; retention and expansion.
- Assets: homepage, pricing page, sales deck, recent campaigns, the agency's reports.

Week 2 — diagnosis. Find the few things that explain most of the problem. Typical findings: the ICP is too wide (sales chases deals that can't close); positioning describes features instead of value; one channel is quietly losing money; demo requests wait too long; nobody owns the number.

Write the diagnosis on one page: what's happening, why (with evidence), what it costs, and the three bets that fix it.

Week 3 — plan. The 90-day plan: bets, owners, budget, metrics, milestones; what stops. Plus the narrative for the board: where we are, why, what we'll do, how we'll know.

Present it live, to the CEO first, then to the team. The test of a good diagnostic: the CEO says "that's exactly it" and asks what it would take for you to run it.
""".trim(),
        listOf(
            "Interview customers individually — wins, losses and churned.",
            "Write the diagnosis on one page: what, why, cost, three bets.",
            "Present to the CEO first, then the team.",
        ),
        listOf(
            QA("Day 1 of a diagnostic: you've booked the CEO and the marketer only. Who's missing from the interview list?", "Sales individually, customer success, and 5–8 customers — including losses and churned customers."),
            QA("Your diagnostic draft is 14 slides of findings. The CEO has 20 minutes. What do you cut it to?", "One page: what's happening, why (with the evidence), what it costs, and three bets. The appendix can hold the rest; the decision needs the page."),
            QA("You present the diagnosis. The CEO nods politely and says 'very thorough, let me digest'. What does that tell you, and what do you do?", "It didn't land — no 'that's exactly it', no question about running it. Ask which finding surprised them least and which they disagree with; the real objection is usually there. Re-anchor on the cost of the problem in their numbers."),
            QA("Week two of the diagnostic: the CEO pushes you to 'just tell us the answer'. What do you say?", "Share the emerging hypotheses with their evidence, say what week three will confirm, and keep the plan for the readout. A plan built on half the evidence is the one that falls apart in month three."),
            QA("Your plan needs a weekly video series, but the client has one marketer and no video budget. What did you miss?", "The constraints: capacity, capability and cash. Redesign the bet to fit them, or make removing the biggest constraint (a hire or budget) part of the plan."),
        ),
        example = """
ShiftWell — one-page diagnosis.
What: flat ARR for three quarters; 48% of demos from clinics under 5 practitioners, which close at 4%.
Why: homepage and ads target "all clinics"; no qualification on the form; sales spends half its time on deals that can't afford the product.
Cost: ~$1M of planned growth missed; sales capacity wasted.
Bets: (1) ICP = 5–30 practitioner clinics; qualify on the form. (2) Rewrite homepage around multi-practitioner scheduling pain. (3) Move 40% of Google Ads budget to partner channel with practice-management software vendors.

Elsewhere — Northline (DTC) diagnosis: What: revenue +4% while paid social spend +38%. Why: 45% of Meta-attributed purchases were returning customers; prospecting creative fatigued; no post-purchase flows. Cost: about $410k a year of ad spend re-buying existing customers. Bets: (1) exclude past buyers from prospecting and rebuild creative from customer interviews; (2) post-purchase and win-back flows; (3) bundles to lift AOV above the CAC break-even.
""".trim(),
        exercise = Exercise(
            "For a typical company in your niche, write a one-page diagnosis: what's happening (with numbers), why (with evidence), the cost, and three bets.",
            listOf("Evidence-based, not generic", "Root causes, not symptoms", "Cost quantified", "Bets are focused and coherent"),
        ),
        template = "diagnosis",
        sources = listOf("Richard Rumelt — Good Strategy Bad Strategy (diagnosis)", "Rob Fitzpatrick — The Mom Test (customer interviews)"),
        withAi = """
An agent can turn a data export and interview transcripts into a first draft of the funnel, channel and customer views in hours. Use it — then check every number and spend your time on what it can't do: noticing contradictions between what people said and what the data shows, reading the politics, and choosing the three bets. The CEO is buying your diagnosis, not the analysis.
""".trim(),
        deeper = """
Running the three weeks well.

Before day one: send the data request (12–24 months of spend by channel, CRM export of opportunities with source and stage dates, revenue and churn by customer, pricing and discount data, current dashboard, team and agency list) and book every interview. Diagnostics stall on access, not analysis.

Interviews: the same core questions for every internal interview (what's working, what isn't, why do customers buy, why do we lose, what would you change, what's been tried) so you can compare answers. Listen for contradictions between people — they usually point at the real problem. For customers, use switch-interview questions from the Positioning track.

Analysis: build three things whatever the company — the funnel with conversion rates and velocity by stage; the channel view (spend, pipeline, revenue, payback); and the customer view (who stays, who expands, who churns, and why). Most diagnoses come from comparing these three with what people said in interviews.

The diagnosis: one page, in plain language. Lead with the single most important finding. Every claim has evidence. Quantify the cost in money where you can. Three bets, each with what it will take and how you'll know it's working.

The readout: present to the CEO first, privately, then to the leadership team if the CEO wants. Expect pushback on the uncomfortable findings and stay with the evidence. Close with the 90-day plan and the retainer offer.

Common mistakes: boiling the ocean (thirty findings, no priority); confusing symptoms with causes ('not enough leads' when the problem is conversion); recommending what you like to do rather than what the evidence says; and skipping customer interviews because the CRM data seems sufficient.

Two more lenses for the analysis.

Audit what the client already owns before planning anything new: email lists and their engagement, recorded webinars and talks, reports and guides, case studies, customer reviews, partner relationships, and projects that were started and shelved. Companies routinely sit on assets that could be relaunched in weeks for a fraction of the cost of new work. Alongside it, map what's working in the client's market right now — the offers, formats and channels that competitors and adjacent companies are getting traction with — so the plan builds on evidence, not just on what the team has done before.

Then test every bet against the three constraints that usually decide whether a marketing plan gets executed: capacity (does anyone have the hours to do this work?), capability (do they have the skill?), and cash (can the company fund the tools, people and media?). A brilliant plan that needs a video team and a $50k budget is worthless to a company with one marketer and $8k a month. Name the constraint for each bet, and make removing the biggest one — often the first hire — part of the plan.
""".trim(),
        breaks = """
Some companies can't give you the data the method assumes: no CRM history, broken analytics, a founder who won't share the P&L. Run the diagnostic anyway, but say what the evidence can and can't support, lean harder on interviews and self-reported attribution, and make 'fix the data' one of the bets.

In a crisis — cash running out, a key channel collapsing — three weeks is too long. Do a five-day version: two days of interviews and data, one of analysis, a short readout with the two moves that stop the bleeding.

And the CEO won't always say 'that's exactly it'. Sometimes the honest diagnosis is that the problem isn't marketing — it's product, price or the founder's own behaviour. A diagnostic that tells that truth is still a good diagnostic, even if it doesn't lead to a retainer.
""".trim(),
    ),

    Lesson("role3", "The first 90 days", 8, """
Days 1–30: listen and diagnose. If you ran a diagnostic, you're ahead; if not, do its work now. Record the baseline numbers on day one — you can't prove improvement without them.

Days 31–60: decide and win early. Confirm positioning, ICP, the two or three bets, budget and metrics. Ship one or two quick wins that earn trust: kill wasted spend, fix the leakiest funnel step, add qualification to the demo form, rewrite the confusing headline. Quick wins should save money or fix leaks — not add work. A clear money-saving or leak-fixing win can ship as early as week two or three if the evidence is obvious; anything that needs the full diagnosis waits for it.

Days 61–90: install the machine. Owners for every bet, a weekly growth meeting, one dashboard, a testing rhythm, and a decision log. By day 90, the plan must run on the days you're not in the room.

Throughout: manage the CEO relationship deliberately — a weekly one-to-one, no surprises, and visible progress against the baseline.

The classic failures: launching campaigns in week two before understanding why customers buy; trying to fix everything at once; and being invisible to the team (they should know what you're doing and why).

At day 90, present a short review: baseline vs now, what worked, what didn't, and the next quarter's bets. That review is what renews retainers.
""".trim(),
        listOf(
            "Record the baseline on day one.",
            "Pick quick wins that save money or fix leaks.",
            "Present a day-90 review against the baseline.",
        ),
        listOf(
            QA("Day 10: you've found that a \$6k-a-month sponsorship produced no pipeline in a year, and the CEO wants a full plan by Friday. What do you ship this week?", "The quick win — cut or pause the sponsorship and report the saving in dollars — and a date for the plan after the diagnosis. A plan on Friday skips the listening that makes it right; a clear saving buys the time."),
            QA("Two quick-win options: launch a new campaign, or cut a sponsorship with no pipeline. Which is the better quick win and why?", "Cutting the sponsorship — good quick wins save money or fix a leak rather than adding work."),
            QA("Day 85. What meeting makes the retainer renew, and what's in it?", "A day-90 review: baseline vs now, what worked and what didn't, and next quarter's bets."),
            QA("Day 20: the CEO wants a new campaign launched next week to 'show momentum'. Your diagnosis isn't done. What do you do?", "Redirect the need for momentum: ship a leak fix or saving this week and show it in money, and protect the diagnosis. Launching campaigns before you know why customers buy is the classic early failure."),
        ),
        example = """
Day-90 review for ShiftWell: qualified demos/month 120 → 165; demos from under-5-practitioner clinics 48% → 11%; win rate 14% → 22%; Google Ads spend −35% with more pipeline. What didn't work: the webinar series (2 deals, high effort) — stopped. Next quarter: partner channel scale-up and pricing page test.

Elsewhere — Crewline (PE-backed): the 90 days compressed into a 100-day plan with dollar milestones. Baseline on day one included the channel P&L and price realisation, not just funnel metrics. The quick win wasn't a fixed headline — it was cutting three trade shows that produced almost no pipeline: $350k of EBITDA, visible to the operating partner in month two.
""".trim(),
        exercise = Exercise(
            "Write a 90-day plan for a client in your niche: baseline metrics, three bets with owners, two quick wins, the cadence, and what the day-90 review will measure.",
            listOf("Baseline defined", "Focused bets with owners", "Smart quick wins", "Measurable day-90 review"),
        ),
        template = "plan90",
        sources = listOf("Michael Watkins — The First 90 Days"),
        withAi = """
In the first 90 days, install agent workflows alongside the cadence: weekly dashboard commentary, call and review mining, competitor tracking. They make the machine run on the days you're absent and give the team leverage from week one. Keep human review on anything that reaches customers or the board.
""".trim(),
        deeper = """
Days 1–30 in practice. Week one: meet everyone, get access, read everything, and record the baseline (the ten numbers from the Leading the machine track, even if some are rough). Weeks two and three: interviews and analysis if no diagnostic was done; otherwise, validate the diagnostic's findings with the team. Week four: present your read and the proposed bets to the CEO, and agree the first quick win.

Days 31–60: install the weekly growth meeting with a simple dashboard, ship the quick win and report it in money, start the first bet with a named owner and a 30-day checkpoint, and agree definitions with sales. By day 60 the team should feel that decisions get made faster than before you arrived.

Days 61–90: second and third bets underway, agency and team decisions made (who stays, what changes), the monthly CEO review established, and the first board slide drafted. Prepare the day-90 review: baseline vs now, what worked, what didn't, what you'd change, next quarter's bets.

The politics of the first 90 days. You'll meet people who feel threatened (a marketer who wanted the top job, a sales leader who blames marketing, an agency that fears replacement). Meet them early, ask for their view, give credit publicly, and make them part of the plan where you can. Many fractional engagements fail on relationships, not strategy.

What to say no to early: new campaigns before the diagnosis, rebrands, tool purchases, and big hires before the plan is clear. What to say yes to: anything that saves money, fixes a leak, or gives you better data — those build trust without locking in decisions you may regret.

The test at day 90: could the CEO explain your plan and the numbers to the board without you in the room? If yes, you've installed the machine.
""".trim(),
        breaks = """
If you ran a thorough diagnostic before the retainer, days 1–30 shouldn't repeat it. Move straight to deciding and winning early; use the first month to install cadence and ship the first bet.

Quick wins can be traps: a cut that looked wasteful may have been feeding something attribution couldn't see (a sponsorship that keeps a key segment warm). Prefer reversible quick wins, or test with a holdout.

And the 'install the machine by day 90' goal assumes a team exists. If there's nobody to own the bets, the first 90 days must include hiring or contracting the owners — otherwise the plan runs only on the days you're in the room.
""".trim(),
    ),

    Lesson("role7", "Thinking like an owner of the number", 7, """
The difference between a marketing director and a CMO is ownership. A director delivers campaigns; a CMO owns a commercial outcome and the trade-offs needed to reach it.

Speak revenue, not marketing. Founders and boards think in pipeline, revenue, margin and cash. Translate everything: not "brand awareness grew" but "we're now in 40% of shortlists in our category, up from 15%, and win rate rose with it."

Make decisions with incomplete data. You'll rarely have perfect attribution. State your assumptions, make the call, set a checkpoint, and change course when the data says so. Indecision costs more than most wrong decisions.

Be commercially honest. If marketing isn't the problem — if it's the product, the price, or sales follow-up — say so, with evidence. Fractionals who tell the CEO uncomfortable truths are the ones who get renewed and referred.

Hold the line on focus. The CEO will bring new ideas every week. Your job is to evaluate them against the plan, say yes to very few, and explain why.

Executive presence comes from preparation: knowing the numbers better than anyone in the room, having a point of view, and being calm when things go wrong.
""".trim(),
        listOf(
            "Translate every marketing result into revenue language.",
            "Decide with stated assumptions and a checkpoint.",
            "Tell the CEO uncomfortable truths, with evidence.",
        ),
        listOf(
            QA("Two candidates for the same client: one delivers great campaigns, the other changes which campaigns exist. Who's the director and who's the CMO?", "The director delivers campaigns; the CMO owns a commercial outcome and makes the trade-offs to reach it."),
            QA("You need to choose a channel bet but data is weak. How do you decide without stalling?", "State the assumptions, decide, set a checkpoint date and a kill criterion, and adjust when the data arrives."),
            QA("The night before your first board meeting with a client, you notice the pipeline number on your slide differs from finance's by 12%. What do you do?", "Reconcile it with finance before the meeting, or present finance's number and explain the gap. Executive presence comes from knowing the numbers cold — a board that catches a mismatch stops trusting everything else on the slide."),
            QA("The CEO asks for your opinion on a decision outside marketing — a sales hire. Do you give it?", "Yes, as an owner of the number would — with evidence and clearly labelled as outside your remit. Silence on things that affect pipeline isn't neutrality."),
        ),
        example = """
CEO: "Our competitor just launched a podcast. Should we?"
Owner answer: "Our plan is betting on partner channels because that's where 60% of our best customers came from. A podcast would take about a day a week of Sara's time for probably a year before it moves pipeline. I'd say not now — let's revisit at the Q3 review if partner pipeline is on track."

Elsewhere — Northline (DTC): "brand awareness grew" became "new-customer contribution margin went from about −$6 to about +$8 per first order, because AOV rose with bundles and we stopped paying to re-acquire existing customers". Same ownership principle; the revenue language in DTC is contribution per customer and repeat rate.
""".trim(),
        exercise = Exercise(
            "Your client's CEO says marketing is the problem, but your data shows sales takes two days to follow up on demo requests. Write what you'd say to the CEO.",
            listOf("Commercially honest", "Evidence-based", "Revenue language", "Keeps the relationship constructive"),
        ),
        sources = listOf("Richard Rumelt — Good Strategy Bad Strategy", "Annie Duke — Thinking in Bets"),
        withAi = """
As AI makes options and analysis abundant, the scarce part of the CMO job is deciding — with incomplete information and real stakes — and owning the result. Use agents to widen the options you consider and to stress-test your reasoning before you commit. Then decide, put your name on it, and report the outcome honestly.
""".trim(),
        deeper = """
Ownership in practice: the three behaviours that separate CMOs from senior marketers.

1. You report the number before anyone asks. Every week, you send or present pipeline against target, what changed and why, and what you're doing about it. When the number is bad, you're the first to say so, with a plan.

2. You make trade-offs explicit. Every yes has a cost: budget, people's time, focus. When the CEO adds a priority, you say what moves down. When sales wants more leads, you say what quality or cost it implies. Senior marketers try to do everything; CMOs choose.

3. You think across functions. Pipeline problems often sit in sales follow-up, pricing, product gaps or customer success. A CMO who stays inside marketing's boundaries can't own a commercial number. Raise cross-functional issues with evidence and a proposal, respectfully, through the CEO when needed.

Decision-making under uncertainty, step by step: define the decision and its deadline; list the options (including doing nothing); state what you believe and how confident you are; identify the cheapest test that would change your mind; decide, record it in the decision log with a checkpoint, and move on. Revisit at the checkpoint with the data, not with feelings.

Revenue language: translate everything. Not 'engagement up 40%' but 'meetings with target accounts up 40%, worth about $300k of pipeline at our conversion rates'. Not 'brand awareness' but 'known prospects close at twice the rate'. If you can't translate an activity into revenue logic, question whether it deserves budget.

Executive presence comes from preparation and calm. Know your numbers to one decimal place, anticipate the three hardest questions before every meeting, keep answers short, and when you don't know, say so and say when you'll know. Calm under pressure is a skill: it's mostly the result of having prepared for the pressure.
""".trim(),
        breaks = """
"Decide with incomplete data" can become an excuse for not getting data you could easily have. If a decision is expensive and hard to reverse, spending two weeks on a test or a few customer interviews is ownership, not indecision.

Telling the CEO uncomfortable truths requires standing. In week two you haven't earned it yet; bring evidence, frame it as a question ('what would explain the two-day follow-up?'), and let the data do the work. Blunt verdicts before trust exists usually end engagements.

And holding the line on focus doesn't mean saying no to everything new. Some CEO ideas are good. Evaluate them against the plan honestly — if the idea beats a current bet, swap it in and say what stops.
""".trim(),
    ),
))
