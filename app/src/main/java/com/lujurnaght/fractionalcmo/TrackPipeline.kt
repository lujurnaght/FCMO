package com.lujurnaght.fractionalcmo

/** Track: Your own pipeline. Being chosen before you pitch. */
val PIPELINE = Track("pipeline", "Your own pipeline", "Niche, offer, price, and a machine that brings founders to you.", listOf(

    Lesson("pip1", "Niche or die", 8, """
A generalist fractional CMO is a commodity, and commodities compete on price. The single biggest lever on your income isn't skill — it's how specifically you can be described in one sentence by someone who isn't you.

A niche has three dimensions: industry (who), stage (when), and problem (what's broken). "Marketing leader for growing companies" has none. "B2B SaaS between $2M and $10M ARR, stuck after founder-led sales" has all three. Each dimension you add shrinks the market on paper and grows it in practice, because the people inside it can finally recognise you.

What a niche buys you:
- Referrals become easy. People can only refer what they can describe.
- Content gets sharp. You write for one reader with one problem, so every post lands.
- Proof transfers. Your last case looks like their company, so it counts as evidence, not anecdote.
- Price rises. Specialists are compared with the cost of the problem; generalists are compared with each other.

David C. Baker's test for expertise positioning: can you name the competitors you'd lose to, and are there few of them? If you'd lose to "every marketer on LinkedIn", you have no position.

How to pick: look for the intersection of unfair insight (an industry you've worked in, a problem you've solved before), access (you can reach 200 of these companies), and ability to pay (they're past product-market fit and have budget). Choose a niche you can dominate in a year rather than one that sounds big.

The fear is always "I'll miss opportunities." You won't — you'll still take the occasional good client outside it. A niche controls what you're known for, not what you're allowed to accept. And you can widen it once you own it.
""".trim(),
        listOf(
            "Write your niche as industry × stage × problem, in one sentence.",
            "Test it on a friend: can they name two companies who fit?",
            "Name the 3–5 competitors you'd lose to. If you can't, narrow further.",
        ),
        listOf(
            QA("Your niche is 'B2B companies that need growth'. A referrer asks 'who should I send you?' and you hesitate. How do you rewrite it?", "Name all three dimensions: industry (who), stage (when) and problem (what's broken) — e.g. 'clinic-software companies at \$2–10M ARR whose growth stalled after founder-led sales'. If a referrer can't picture one company, it's not a niche."),
            QA("You're afraid narrowing to one niche will halve your pipeline. What does narrowing actually buy you, and what's the real risk?", "Easier referrals, sharper content, proof that transfers and higher prices. The real risk is a niche too small or too poor to pay — check that before narrowing, not the fear of saying no."),
            QA("Asked who your competitors are, you say 'everyone and no one'. What does David Baker say that reveals?", "That your positioning isn't real yet: a well-positioned firm can name the few competitors it would lose to. If you can't, buyers can't tell why you rather than the next fractional."),
            QA("Three possible niches: healthcare SaaS (your last job), fintech (hot market), DTC food (you love it). How do you choose?", "Where your unfair insight, your access to buyers and their ability to pay overlap. Usually that's the one you worked in — you already know the problems, the people and the numbers. Heat and passion come third."),
            QA("You've niched to 'B2B SaaS, \$2–10M ARR, post founder-led sales', but a great DTC brand wants to hire you. Take it?", "Possibly — a niche controls what you're known for, not what you may accept. Take it if you can deliver well and it doesn't pull your content and positioning away from the niche."),
        ),
        example = """
Too wide: "I help B2B companies grow with strategic marketing."
Better: "I help B2B SaaS companies grow pipeline."
Owned: "I help B2B SaaS companies between $2M and $10M ARR build a repeatable pipeline after founder-led sales stops scaling."

Why the last one works: a VC partner reading it instantly thinks of three portfolio companies whose founders are still closing every deal themselves. A founder reading it recognises the exact moment they're in. And your competitors shrink from "every marketer" to a handful of specialists — whom you can study and out-position.

Elsewhere — a different fractional's niche: "I help commercial trades software companies backed by private equity hit their value creation plan in the first 100 days." Industry (trades software), stage/situation (newly PE-acquired), problem (commercial value creation fast). Competitors they'd lose to: two PE-focused growth consultancies and a handful of ex-operating partners — few, nameable, beatable.
""".trim(),
        exercise = Exercise(
            "Write your niche in one sentence (industry × stage × problem). Then list three real companies that fit it, and the competitors you'd most likely lose to.",
            listOf("Specificity of industry, stage and problem", "Real companies named that truly fit", "Credible competitor awareness", "Commercial viability (they can pay)"),
        ),
        sources = listOf("David C. Baker — The Business of Expertise", "April Dunford — Obviously Awesome (best-fit customers)", "Blair Enns — The Win Without Pitching Manifesto (specialisation)"),
        withAi = """
Generic marketing advice is free now, so a buyer pays a specialist for what a general model can't know: the benchmarks, failure patterns and people in one niche. Use agents to deepen that knowledge — summarise every earnings call, job post and review in your niche each month — so you're the person who knows what changed last quarter.
""".trim(),
        deeper = """
Choosing and testing a niche, step by step.

1. List your candidate niches from three sources: where you've already got results (unfair insight), where you know people (access), and where companies have money and urgency (ability to pay).
2. For each, write the one-line niche: industry + stage or situation + problem.
3. Score each on: number of reachable companies (aim for several hundred at least), frequency of buying triggers, typical budget, your proof, your access, and how few credible competitors you'd face.
4. Test the top one or two for six to eight weeks: 50–100 targeted conversations, a few posts in the niche's language, and a niche-specific offer. Track conversation rate, call rate and how prospects respond to the problem framing.
5. Commit to the one that works; keep the second as a backup.

Expressing the niche everywhere: profile headline, content topics, case studies, offer names, outreach lists, referral asks. Consistency is what makes people remember you as 'the person for X'.

Niche and price. A narrow niche lets you charge more because you're compared with fewer alternatives and your proof transfers directly. Generalists compete on price.

When to widen. If you've captured a large share of the niche's buyers, or triggers are too rare to sustain three or four clients, widen along one dimension at a time (an adjacent industry with the same problem, or the same industry at the next stage) — keeping the parts that make you distinctive.

Common mistakes: choosing a niche because it sounds impressive rather than because you have proof and access; niching on an industry where companies can't afford you; changing niche every few months; and accepting so much off-niche work that the market never learns what you're for.
""".trim(),
        breaks = """
Some people build strong practices on a functional niche (pricing, PLG, product marketing) rather than an industry. If your unfair insight is a problem type that cuts across industries, niche on the problem.

A niche can be too narrow to sustain a practice: if there are only 40 possible clients and buying triggers are rare, you'll starve. Check access and volume before committing.

And niches age. Industries consolidate, problems get solved by tools, funding dries up. Review your niche every year: are triggers still frequent, can clients still pay, are you still the obvious choice?
""".trim(),
    ),

    Lesson("pip4", "Design an offer they can say yes to", 9, """
Most fractional CMOs sell themselves ("I'm available two days a week"). The top ones sell an offer: a named, scoped thing with a clear outcome, a clear first step, and a price.

Alex Hormozi's value equation is the best lens: Value = (Dream outcome × Perceived likelihood of achieving it) ÷ (Time delay × Effort and sacrifice). You raise value by making the outcome concrete, raising confidence with proof and a clear method, shortening the time to the first result, and lowering the work the client has to do.

The structure that works for fractionals is a ladder:
1. A front-door diagnostic. Fixed scope, fixed fee, two to four weeks. It ends with a written diagnosis, a 90-day plan, and a board-ready narrative. It's easy to buy because it's small, finite and useful even if they never hire you again.
2. The core retainer. You own the plan and lead the people, measured on agreed outcomes. Scoped by cadence and responsibilities, not hours.
3. An advisory tier. Lighter, for companies that already have a capable marketing lead who needs a senior sparring partner.

Name the diagnostic. "Growth Diagnostic" or "Pipeline Audit" is fine; a name turns a vague service into a product someone can forward to a co-founder.

Reduce risk where you can: a clear end date, a deliverable list, and if you're confident, a guarantee on the diagnostic tied to things both sides can check ("if I don't deliver the agreed interviews, analysis and 90-day plan by the agreed date, answering the questions we wrote down at the start, you don't pay the second half"). A guarantee on whether the plan feels "useful" invites a client who wants a free plan to say it wasn't. Risk reversal costs less than you think, because good clients rarely invoke it.

Finally, make the first result arrive fast. Something tangible in week one — a teardown of their funnel, a fixed leak, a killed wasteful campaign — buys the trust that lets the rest of the engagement happen.
""".trim(),
        listOf(
            "Name and scope a fixed-fee diagnostic as your front door.",
            "Write the retainer as responsibilities + cadence + outcomes.",
            "Promise one tangible result in week one.",
        ),
        listOf(
            QA("Your offer isn't converting. Which four parts of Hormozi's value equation can you work on?", "Raise dream outcome and perceived likelihood; cut time delay and effort/sacrifice."),
            QA("A prospect likes you but says 'we can't commit to \$9k a month yet'. What do you offer?", "The front door of your ladder: the fixed-price diagnostic. It's an easy first purchase, produces a plan they own either way, and leads naturally to the retainer — or to an advisory tier if they want to run it themselves."),
            QA("Your diagnostic is called 'Initial consultation'. Why rename it?", "A name turns a service into a product that can be forwarded and bought."),
            QA("Your price is in line with the market, but prospects hesitate. Which levers of value do you pull before touching price?", "A concrete outcome in their numbers, more and closer proof, a faster first result (a week-one win), and less effort for them. Those raise perceived value; a discount just lowers it."),
            QA("A prospect says your diagnostic sounds great but wants to skip straight to the retainer. What do you do?", "Usually make the diagnosis phase one of the retainer, so you don't commit to a plan blind. For an interim or advisory need with a clear brief — a leader just left mid-season — skip it and start."),
        ),
        example = """
"Pipeline Diagnostic — 3 weeks, $6,000.
Week 1: interviews with you, sales and 6 customers; funnel and spend audit.
Week 2: diagnosis — where pipeline really comes from, what's wasted, the 3 bets.
Week 3: 90-day plan, budget, metrics, and the slide your board will want.
If I don't deliver the agreed diagnosis and 90-day plan by the agreed date, you don't pay the second half.

Then, if you want me to run it: Growth Lead retainer — $9,000/month, two days a week, I own the plan, lead your marketer and agency, weekly sync, monthly board metrics."

Every value lever is visible: outcome (a plan and narrative), likelihood (a method and interviews), time (three weeks), effort (they give interviews, you do the rest).

Elsewhere — an offer ladder for PE-backed companies: "100-Day Commercial Plan — 4 weeks, $28k: channel P&L, price waterfall, installed-base opportunity, dollar-sized plan mapped to the VCP." Then: "Value Creation Lead — $18k/month, two days a week, owning the marketing lines of the VCP with monthly reporting to the operating partner."
""".trim(),
        exercise = Exercise(
            "Write your own offer ladder: a named diagnostic (scope, duration, price, deliverables, risk reversal) and a retainer (responsibilities, cadence, outcomes, price). Make it specific to your niche.",
            listOf("Diagnostic is concrete and easy to buy", "Retainer scoped by outcomes, not hours", "Value equation levers visible", "Fit with the niche"),
        ),
        template = "offer",
        sources = listOf("Alex Hormozi — \$100M Offers (value equation, offer design)", "Alan Weiss — Million Dollar Consulting", "Blair Enns — Pricing Creativity (offers and options)"),
        withAi = """
Build agent leverage into the offer: faster diagnostics, more frequent insight, a team's output. Sell outcomes and ownership, not deliverables an AI could generate. Revisit the offer each quarter as AI changes what clients can do themselves.
""".trim(),
        deeper = """
Designing your offer, step by step.

1. Name the outcome in your buyer's words: 'a pipeline that doesn't depend on the founder', not 'marketing strategy services'.
2. Design the front door: a named, fixed-scope, fixed-price diagnostic with a clear deliverable and timeline (Scaling track: productising it).
3. Design the core: a retainer scoped by responsibilities and outcomes, with a rhythm, a minimum term and a 90-day review.
4. Design the step-down: advisory for clients who need less, or after you've hired your replacement.
5. Raise perceived value with Hormozi's levers: make the outcome concrete, add proof (case studies, numbers, references), shorten time to the first result (a quick win in month one), and reduce client effort (you bring the method, templates and team).
6. Write a one-page offer: who it's for, the problem, the outcome, how it works, what's included, timeline, price or price range, proof, and how to start.

Risk reversal options: the diagnostic fee credited against the retainer; a guarantee on the diagnostic tied to agreed deliverables and dates (not to whether it felt useful); a three-month minimum with a clear exit. Choose terms you can honour without being exploited.

Testing the offer. Show it to five people in your niche (prospects or friendly founders) and ask: what would stop you buying this? What's unclear? What would make it a no-brainer? Rewrite based on answers.

Evolving it. Every quarter, review: which part of the ladder converts, which clients get the best results, and where you're spending time you could productise. Raise prices as proof accumulates.

Common mistakes: offers described by activities; no front door; too many options; vague outcomes; and guarantees that invite free work.
""".trim(),
        breaks = """
Risk-reversal guarantees can attract the wrong clients — those looking for free work — and can be hard to judge ('useful' is subjective). Use them when you're confident in your process and your qualification, and define the terms clearly.

The ladder assumes clients buy in sequence. Some buyers want only advisory, or only interim cover; forcing them through a diagnostic loses deals. Keep the ladder as a default, not a gate.

And Hormozi's value equation is a heuristic from consumer and small-business offers. In enterprise and PE sales, risk reduction, proof and buying-committee comfort often matter more than speed or dream outcome.
""".trim(),
    ),

    Lesson("pip5", "Pricing yourself", 8, """
Price is a positioning statement. A cheap fractional CMO signals junior; an expensive one with a sharp offer signals someone who has done this before. Underpricing doesn't win more deals — it wins worse clients.

Three anchors set your price:
- The alternative's cost. A full-time CMO costs a large salary plus equity, recruiting fees, months to hire, and a real risk of a bad hire. Two days a week of senior judgment is a fraction of that.
- The value of the problem. If flat growth is costing them a million dollars of planned revenue, a fee of $9,000 a month is a rounding error against the cost of inaction.
- The market. Fractional CMO retainers in the US commonly sit in the mid-four to low-five figures a month, with specialists above that. Know where you sit and why.

Never price by the hour. Jonathan Stark's point: hourly billing punishes you for being efficient and makes every conversation about time instead of value. Price the scope and the outcome.

Use options. Three prices (diagnostic, core, premium) let the client choose how to work with you instead of whether to. The premium option anchors the core one and is sometimes bought.

Raise prices on new clients when you're more than 80% booked or when almost nobody pushes back on price. If you qualify hard, you should win most proposals — so watch the pushback, not the win rate: if fewer than one in four prospects question the price, you're probably too cheap. Existing clients keep their rate until renewal.

Early on, the right move is often a lower price with a case-study agreement: a reduced fee in exchange for permission to publish results and a testimonial. That's buying proof, not discounting — and it should end after your first two or three clients.
""".trim(),
        listOf(
            "Anchor your price on the cost of a full-time hire and of the problem.",
            "Always present three options; never quote an hourly rate.",
            "Raise prices for new clients once you close almost everything.",
        ),
        listOf(
            QA("You're setting your first retainer price. What do you anchor it against?", "The cost of the alternative (a full-time CMO's loaded cost, or an interim), the value of the problem in their numbers, and the market range for your niche — then pick a price you can defend on all three."),
            QA("A client asks for an hourly rate. Why avoid it?", "Hourly billing punishes efficiency and turns conversations into time instead of value."),
            QA("You win nearly every proposal, but prospects rarely question your price. What does that tell you, and what do you do?", "If fewer than one in four push back on price, you're probably cheap. Raise the price for the next new client (existing clients at renewal) and watch whether pushback rises — a high win rate alone can just mean good qualification."),
            QA("Early in your practice, a prospect asks for a discount. When is one legitimate?", "In exchange for a published case study and testimonial — limited and in writing."),
        ),
        example = """
A founder says: "What's your rate?"
Weak: "I charge $150 an hour."
Strong: "I don't bill by the hour — it would make me slower to help you. Most clients start with a three-week Pipeline Diagnostic at $6,000. If you want me to run the plan afterwards, the retainer is $9,000 a month; some clients add sales alignment for $13,000. For context, a full-time CMO search alone usually takes months before anyone starts."

The founder now compares you with a full-time hire and with the cost of their stuck pipeline — not with a freelancer's hourly rate.

Elsewhere — PE pricing: a PE-backed client's operating partner compared the fractional with an interim executive at $1,500–2,500 a day, not with a freelancer. The 100-Day Commercial Plan was priced against the value at stake: a plan that credibly delivers even $300k of EBITDA is worth about $3.6M at a 12× exit multiple (operating partners discount "identified" EBITDA heavily until it shows up in the run-rate), which made $28k an easy decision.
""".trim(),
        exercise = Exercise(
            "Set your three price points (diagnostic, core retainer, premium) and write the two or three sentences you'd say when a founder asks \"what's your rate?\".",
            listOf("Anchored on value or alternatives, not time", "Three coherent options", "Confident, specific wording", "Realistic for the niche"),
        ),
        sources = listOf("Jonathan Stark — Hourly Billing Is Nuts", "Alan Weiss — Value-Based Fees", "Blair Enns — Pricing Creativity"),
        withAi = """
Assume your proposal will be pasted into an assistant with the question 'is this a fair price?'. The assistant will compare against generic market rates. Put the value case in the document itself — the problem's cost in their numbers, what's included, what the alternatives cost — so the summary carries your argument, not just your number.
""".trim(),
        deeper = """
Setting and raising your price, step by step.

1. Calculate your floor: the monthly income you need ÷ the realistic number of retainers you can serve well, plus buffer for gaps between clients. This is the minimum, not the price.
2. Anchor on value: the cost of the client's problem (lost pipeline, a stalled raise, a bad hire), the cost of alternatives (a full-time CMO's salary, benefits, equity, recruiter fee and ramp time; an agency's fees), and the market range for your experience and niche.
3. Set the price within the range where the value is clearly larger than the fee — typically you want the client to see 5–10× value.
4. Offer three options in proposals (Selling & closing track).
5. Raise for new clients when you're over about 80% booked or winning almost every proposal; raise existing clients at renewal with notice, tied to results.

Presenting price with confidence: say it plainly, without apology, then stop talking. If they push, ask what they're comparing it with, and adjust scope, not price.

Pricing for different buyers: PE-backed companies often compare you with interim executives and expect higher fees with clear dollar outcomes; bootstrapped founders compare with salaries and need fast payback; VC-backed companies compare with the cost of missing the next round. Frame value accordingly.

Tracking your pricing health: win rate on proposals (very high means too cheap; very low may mean wrong targets or weak value), effective day rate, and the share of clients who renew.

Common mistakes: pricing from your own salary history; discounting to win the first deal and never recovering; hourly billing; and never raising prices even when fully booked.
""".trim(),
        breaks = """
Market rates vary by country, industry and seniority. A price that's standard in New York or London may be unaffordable for good clients elsewhere — and vice versa. Anchor on value and alternatives, but check what your specific buyers pay.

The case-study discount can trap you if it becomes your normal price. Limit it to the first two or three clients, in writing, with a date when standard pricing applies.

And value-based pricing requires that the client believes the value. Early in your practice, before proof exists, a lower price with clear scope can be the honest way to earn that belief.
""".trim(),
    ),

    Lesson("pip11", "Your own pipeline math", 7, """
Run your own business the way you'll ask clients to run theirs: backwards from the number.

Say the goal is $27,000 a month in retainers. At $9,000 average, that's three clients. Retainers end — average engagements last somewhere between six and eighteen months — so you also need a steady flow of new ones: roughly one new client a quarter just to stay level, more to grow.

Now the funnel, per client signed. If you qualify hard before proposing, you should win about one in two proposals: two proposals. If two in five discovery calls lead to a proposal, five calls. If three in ten real conversations become a call, about seventeen conversations.

Where conversations come from is the part most people get wrong. Count per person approached, not per message. A warm contact — a past colleague, client or investor who knows your work — turns into a real conversation perhaps one time in three or four. A cold prospect, even with a good trigger and a four-touch sequence, perhaps one time in twenty. So seventeen conversations from cold alone needs about 340 prospects and well over a thousand messages — per client. In a niche of a few hundred target companies, cold outreach can't carry the practice; it can supply perhaps a third of your conversations. Warm outreach, referrals and visible content must supply the rest.

Then add the lag. Fractional work often closes three to six months after the first conversation. Activity this quarter fills your calendar next quarter or the one after.

Hormozi's Rule of 100 — a hundred primary actions a day for a hundred days — is a ramp-phase idea for large markets: volume early gives you data to improve the rates. In a narrow niche, apply it to warm outreach and content, not cold volume, or you'll burn the list.

Two leading indicators matter most: conversations started and discovery calls held. Everything else follows from them. Track them weekly (that's what Field does in this app).

The other lever is conversion. Every rate in the chain improves with a sharper niche, better proof and a better offer. Doubling your call-to-proposal rate is worth as much as doubling your outreach — and it costs no extra hours.

Finally, protect the flow. Fractionals tend to stop prospecting when busy, then starve when engagements end. Keep a minimum weekly prospecting block even when full.
""".trim(),
        listOf(
            "Write your funnel backwards from your monthly target.",
            "Track conversations started and calls held every week.",
            "Keep a prospecting block in your calendar even when fully booked.",
        ),
        listOf(
            QA("Your revenue target is \$27k a month. A friend says 'just post more on LinkedIn'. How do you decide how much of each activity you need?", "Work backwards: target → clients → proposals → calls → conversations → people approached, split into warm and cold because they convert very differently. Then compare with what content and referrals already produce and fill the gap."),
            QA("Your niche has about 250 target companies. A coach tells you to send 100 cold messages a day. What do you do instead?", "Keep the discipline, change the mix: a fixed daily block, with most actions going to warm contacts, referral asks and content. At 100 cold messages a day you'd work through the whole niche in a few weeks and burn your name in it."),
            QA("Revenue is lagging. Which two leading indicators show whether pipeline is coming?", "Conversations started and discovery calls held."),
            QA("You're fully booked and stop prospecting. What happens in four months?", "The feast-and-famine trap: engagements end and the pipeline is empty."),
            QA("You need 40 touches a week but manage 15. Which rate would you try to improve first, and how?", "Touch → conversation, by shifting the mix toward warm contacts and referral asks, which start conversations five to eight times as often as cold notes; then sharper triggers for the cold part. Raising that one rate cuts the touches you need more than anything else."),
        ),
        example = """
Target: $27,000/month → 3 clients at $9,000, signed over the first nine months.
Proposal → signed: 50% → 6 proposals.
Call → proposal: 40% → 15 discovery calls.
Conversation → call: 30% → 50 conversations.
Sources: two-thirds warm (about 33 conversations from about 110 warm contacts at 30%), one-third cold (about 17 conversations from about 340 cold prospects at 5%, four touches each).
Messages: about 110 warm notes plus about 1,360 cold touches over nine months — roughly 40 a week, 8 a day. That's the outreach target in Field. Most of the first quarter's touches should be warm; cold volume rises once the warm list is used.
Lag: expect the first signed client two to four months in, not in week three.

Elsewhere — a referral-led practice: after two years, a fractional's funnel was 70% referrals from two VC partners and past clients. Their math changed: 3 clients a year needed about 6 proposals, 10 calls, and roughly 15 qualified introductions — so the leading indicator became 'introductions requested and received per month', not touches.
""".trim(),
        exercise = Exercise(
            "Write your own reverse funnel from your monthly target down to weekly outreach, with the conversion rates you're assuming and which rate you'll try to improve first, and how.",
            listOf("Correct arithmetic", "Realistic assumptions", "Clear weekly activity number", "A smart choice of rate to improve"),
        ),
        sources = listOf("Alex Hormozi — \$100M Leads (Rule of 100, core four)", "Aaron Ross — Predictable Revenue"),
        withAi = """
Agents can handle much of your own prospecting research and drafting, which makes the required activity more achievable. Use them for research and first drafts; keep messages personal and true, because your buyers are flooded with automated outreach.
""".trim(),
        checked = "2026-12-12",
        deeper = """
Running your own pipeline as a system.

Set the target and work backwards (as in the lesson). Then turn the numbers into a weekly routine:
- Daily: outreach to your target number (warm and cold), replies within the day, one piece of content or engagement in your niche.
- Weekly: review conversations started, calls booked and held, proposals out; update your CRM; plan next week's targets and triggers.
- Monthly: review conversion rates at each step; adjust the activity mix (more warm outreach, better targeting, sharper offer).

Prioritise warm before cold. Your existing network (past colleagues, clients, investors, other fractionals) converts several times better than cold outreach. Most new fractionals under-use it. Make a list of 100 warm contacts and reach out personally over the first month with a clear, specific message about what you do and who you help.

Protect prospecting time when you're busy. Block a fixed slot every week (e.g. Friday morning) that clients can't take. The feast-and-famine cycle is the most common reason fractional practices fail.

Pipeline coverage for yourself: like any company, you need more opportunities than you'll win. If proposals convert at a third, you need three in progress for every client you want to sign. Track it.

Use the app's Field tab to log actions and see the gap to your targets each week.

Common mistakes: waiting for referrals; activity without targeting (100 generic messages); stopping when one client signs; and not tracking conversion rates, so you can't see what to improve.

Spend about a tenth of your prospecting time on bigger fish: companies one or two sizes above your usual client, with bigger problems and bigger budgets. The hit rate is lower, but one win can change your income and your skills, and the conversations teach you what larger buyers expect. Do it only once your core pipeline is reliably producing — this is the stretch, not the base.
""".trim(),
        breaks = """
Hormozi's Rule of 100 assumes a market large enough for high volume. In a narrow niche of a few hundred target companies, a hundred cold touches a day would exhaust the list in weeks and burn your reputation. Use depth over volume: fewer, better-researched touches, and refill the cold list with companies whose trigger is new this week, not with the same names again.

Conversion rates in your own funnel are small-sample numbers in year one. Don't over-read a month; look at 90-day trends.

And volume can't compensate for a weak position. If touch → conversation is under 2% after a few hundred well-targeted notes, the niche, offer or message is wrong — fix that before sending more.
""".trim(),
    ),

    Lesson("pip7", "Your profile is a landing page", 7, """
Every prospect checks your LinkedIn before replying. It's your homepage, and most fractional profiles waste it with a job title and a list of skills.

Treat it like a landing page with one reader: your niche.

The headline states who you help, the result, and how: "Fractional CMO for B2B SaaS ($2–10M ARR) — building pipeline after founder-led sales." Not "Marketing Leader | Growth | Strategy | Brand".

The banner is a billboard: the same promise, plus one proof point or your offer's name.

The About section follows a simple arc: the problem your niche feels (in their words), why it happens, what you do about it, proof (numbers, logos, a short story), and how to start ("Most clients begin with a three-week Pipeline Diagnostic — message me 'diagnostic'").

Featured is your shop window: your best case study, your offer one-pager, and your best-performing post.

Experience should read as outcomes, not duties: "Took pipeline from $400k to $1.4M a quarter in 9 months" beats "Responsible for demand generation."

Recommendations from founders in your niche are worth more than ten from colleagues. Ask your best past clients or bosses for two sentences about a specific result.

The test: a founder in your niche lands on the profile and, within ten seconds, knows you're for them and what to do next.
""".trim(),
        listOf(
            "Rewrite your headline as who + result + how.",
            "Put your offer and best case study in Featured.",
            "Rewrite experience bullets as outcomes with numbers.",
        ),
        listOf(
            QA("Your headline reads 'Marketing leader | Growth | Strategy'. A clinic-software founder scrolls past. Rewrite it.", "Who you help + the result + how: 'Fractional CMO for clinic-software companies — predictable pipeline after founder-led sales stalls.'"),
            QA("Your About section reads like a CV. A founder spends ten seconds on it. What should they read instead?", "Their problem, why it happens, what you do about it, proof (a number from a client like them), and how to start — the CV can sit below."),
            QA("How do you know your profile works?", "The ten-second test: a founder in your niche knows you're for them and what to do next."),
        ),
        example = """
Before: "Marketing Executive | Growth | Brand | Demand Gen | Ex-Agency"
After: "Fractional CMO for B2B SaaS ($2–10M ARR) · Pipeline after founder-led sales · Pipeline Diagnostic in 3 weeks"

About, first lines: "Your first $2M came from you selling. The next $8M won't — and hiring a full-time CMO to fix it takes six months you don't have. I come in two days a week, find where pipeline really comes from, and build the machine that replaces you as the only salesperson."

Elsewhere — a PE-focused profile: "Fractional CMO for PE-backed software · Commercial value creation in the first 100 days · Ex-VP Marketing, two exits." Featured: a one-page 100-Day Commercial Plan, an anonymised EBITDA bridge, and a post explaining price waterfalls to operating partners.
""".trim(),
        exercise = Exercise(
            "Write your new LinkedIn headline, the first four sentences of your About section, and one experience bullet rewritten as an outcome.",
            listOf("Headline: who + result + how", "About speaks the niche's language", "Outcome-based proof", "Clear next step"),
        ),
        sources = listOf("April Dunford — Sales Pitch (leading with context)", "Alex Hormozi — \$100M Leads (warm audience)"),
        withAi = """
Prospects increasingly ask an assistant about you before a call. Check what it says: ask several assistants 'who is [your name] and what do they do?' and fix inconsistencies across your profile, site, talks and third-party mentions. One clear sentence about who you help, repeated everywhere, is what gets repeated back.
""".trim(),
        checked = "2026-12-12",
        deeper = """
Rebuilding your profile, step by step.

1. Headline: who you help + the result + how. Test a few versions with people in your niche.
2. Banner: a single line restating the promise, or a simple visual of your method.
3. About section: their problem → why it happens → what you do → proof (one or two results with numbers) → how to start (a clear next step, such as a link to your diagnostic).
4. Featured: your one-page offer, a case study, a strong post or article, and a way to book a call.
5. Experience: frame past roles around results relevant to your niche, not job descriptions.
6. Recommendations: ask recent clients for specific ones (what was the situation, what changed).

Your profile as a landing page. Most prospects will check your profile after seeing a post, receiving outreach or hearing your name. It should answer in ten seconds: is this person for me, can they help, what do I do next?

Consistency with everything else: the same language about who you help and the outcome should appear in your profile, posts, outreach, offer and website (if you have one). Inconsistency creates doubt.

Where else to have a presence: a simple one-page website with your offer, a case study and a booking link adds credibility, especially for larger and PE clients. Podcast guest appearances and articles in niche publications add authority.

Common mistakes: a CV-style profile; listing every skill; no clear next step; no proof; and a profile that doesn't match the niche you're targeting in outreach.
""".trim(),
        breaks = """
LinkedIn matters less in some markets and industries — trades, healthcare, parts of Europe and Asia — where buyers rely on associations, events or other networks. Put your 'landing page' effort where your buyers actually look.

An over-optimised profile can read as salesy. Founders want a person, not a funnel; keep some of your real story, voice and point of view.

And the profile only converts attention you've already earned. It's not a substitute for content, outreach and referrals — fix it once, then spend your time on those.
""".trim(),
    ),

    Lesson("pip2", "The authority engine", 8, """
Content does discovery for you. When a founder has read six of your posts before your first call, you're not pitching — you're confirming.

The goal isn't reach; it's resonance with a few hundred people who could buy. A post with 2,000 views from founders in your niche beats one with 50,000 from other marketers.

What to publish, in order of power:
1. Teardowns — a real (or anonymised) company's funnel, homepage, pricing page, or positioning, with what you'd change and why.
2. Numbers from the work — "We cut CAC payback from 19 to 11 months. Here's what moved it."
3. Frameworks — your method, named and drawn simply. Frameworks make you quotable and memorable.
4. Contrarian claims with reasoning — "Your next marketing hire shouldn't be a marketer."
5. Stories of mistakes — yours or (anonymised) clients'. They build trust faster than wins.

Cadence: three posts a week is enough if they're good. Consistency over months matters more than any single post.

Repurpose everything. A spar in this app becomes a post about a negotiation lesson. A client insight becomes a teardown. Five posts on one theme become a guide. A guide becomes a talk.

Then do the half most people skip: engage. Comment thoughtfully on posts by founders in your niche every day. That's how your name appears in their world before they've followed you.

Measure resonance with the right signals: replies and DMs from your niche, profile visits from founders, and how often prospects mention your posts on calls.
""".trim(),
        listOf(
            "Publish three posts a week aimed only at your niche.",
            "Turn every spar, case and client insight into a post.",
            "Comment on five posts by founders in your niche every day.",
        ),
        listOf(
            QA("A post reaches 50,000 marketers and no founders. Reach or resonance — which matters?", "Resonance with the few hundred people who could buy."),
            QA("You need a week of posts that make founders in your niche want to talk to you. What do you write?", "Things only someone doing the work could write: a teardown of a real funnel (anonymised), numbers from an engagement, a framework you use, a contrarian claim with evidence, a mistake story. Not tips anyone could generate."),
            QA("How do you know content is producing business?", "DMs from the niche, founder profile visits, and prospects mentioning your posts on calls."),
        ),
        example = """
Spar result: you lost points for not quantifying the cost of flat growth.
Post: "A founder told me growth had been flat for three quarters. I asked about channels. Wrong question. The right one: 'What did your board plan for these nine months?' $3.2M ARR growing at plan would be ~$4.2M. That gap — a million dollars — is the real problem. Marketing tactics are just the answer to it. Price your help against the gap, not against an agency."

Elsewhere — authority for a PE niche looked different: fewer LinkedIn posts, more depth. A quarterly benchmark report on commercial performance in trades software, a talk at a PE operating partners' conference, and two guest pieces in a PE newsletter. Three operating partners introduced portfolio companies within a year.
""".trim(),
        exercise = Exercise(
            "Write one post for your niche: a hook line, one specific claim, proof (a number or story), the lesson, and a soft call to action.",
            listOf("Hook stops a founder in the niche", "One specific claim", "Credible proof", "Lesson is useful on its own"),
        ),
        template = "post",
        sources = listOf("Alex Hormozi — \$100M Leads (content as lead getter)", "Matthew Dixon & Brent Adamson — The Challenger Sale (teaching insight)"),
        withAi = """
Agents can turn one strong piece into a week of posts, but feeds are full of exactly that. What earns attention in a niche is a number from real work, a named mistake, or a view your peers disagree with. Write the substance yourself; let agents handle formatting, scheduling and repurposing.
""".trim(),
        checked = "2026-12-12",
        deeper = """
Building authority in a niche, step by step.

1. Choose two or three themes you'll own: the core problems your niche faces that you solve. Every piece of content connects to one.
2. Pick a sustainable rhythm: for example, three posts a week, or one strong long post plus a newsletter. Consistency beats bursts.
3. Build a content system: a list of ideas from client work (anonymised), sales calls, questions you're asked, and things you disagree with in the industry. Draft in batches.
4. Use formats that prove expertise: teardowns of public examples, numbers from your work, frameworks you actually use, honest mistake stories, and clear opinions.
5. Engage: comment thoughtfully on posts by people in your niche; reply to everyone who engages with you; start conversations by DM when someone in your ICP engages repeatedly.
6. Measure in sales terms: DMs from the niche, profile visits from ICP founders, prospects mentioning your content, and calls booked.

Beyond LinkedIn posts: a newsletter (owned audience), podcast appearances (deep trust with a niche audience), talks at niche events, guest articles, and an annual benchmark or report. For PE and enterprise buyers, depth (reports, talks) often matters more than frequency.

Turning content into conversations: when someone in your ICP engages more than once, send a short, personal message related to what they engaged with. Content opens doors; conversations win clients.

Common mistakes: writing for other marketers; generic advice; inconsistency; chasing viral reach; and never connecting content to a clear offer.
""".trim(),
        breaks = """
Three posts a week is a guide; some top fractionals post weekly or less and win on depth (reports, talks, newsletters). Choose the format your buyers consume and you can sustain.

Teardowns of real companies can offend if they feel like public criticism. Anonymise, ask permission, or focus on generous observations; a founder who feels mocked won't hire you.

And content doesn't replace direct outreach in year one. It compounds slowly; most new fractionals need warm and cold outreach to bring in the first clients while the authority engine builds.
""".trim(),
    ),

    Lesson("pip8", "Posts that pull", 7, """
A post has one job: make the right reader stop, think "that's me", and associate the insight with you.

The hook decides everything. The first line has to promise something specific to your reader: a number, a tension, a counterintuitive claim, or a scene. "Most SaaS founders hire their first marketer two years too early" beats "Some thoughts on marketing hires."

The body delivers on the hook with proof, in short lines and plain words. One idea per post. If you have three ideas, you have three posts.

Specificity is credibility. "We improved conversion" is forgettable; "Demo-request to meeting went from 41% to 73% after we called every lead within 10 minutes" is memorable — and it signals you've actually done it.

End with a soft call to action that fits the post: a question that invites experience ("What was your first marketing hire?"), or a low-key offer ("I wrote up the full checklist — it's in my Featured section, or message me and I'll send it"). Avoid "comment X to get it" — LinkedIn treats it as engagement bait. Hard pitches in posts repel.

Write for your reader's vocabulary, not marketing jargon. Founders say "we're not getting enough good leads", not "our MQL-to-SQL conversion is suboptimal".

Keep a hook bank: every time a client, prospect or spar says something sharp, write it down. Most great posts start as someone else's sentence.
""".trim(),
        listOf(
            "Write five hook options for every post and pick the most specific.",
            "One idea per post, proved with a number or a scene.",
            "Keep a hook bank of sharp sentences you hear.",
        ),
        listOf(
            QA("Your post opens 'Marketing is changing.' Nobody stops scrolling. What do you open with instead?", "A number ('\$47k of pipeline in six weeks'), a tension, a counterintuitive claim, or a scene from real work — something specific enough that your buyer recognises their situation."),
            QA("Why write '\$47k of pipeline in 6 weeks' rather than 'great results'?", "Specificity is credibility — it signals you've done the work."),
            QA("Your posts end 'DM me for a consultation'. Better CTA?", "A soft one: a question inviting their experience, or a low-key resource offer."),
            QA("Your best-performing post was a vague motivational quote. Should you write more?", "Only if it brought niche conversations. Engagement from the wrong audience trains the algorithm and your reputation in the wrong direction; stay specific."),
        ),
        example = """
Weak hook: "Lead response time matters."
Strong hook: "A founder lost $340k of pipeline last year to a 2-day reply time. Nobody noticed."
Body: three short lines on how you found it (demo requests vs. first reply timestamps), what changed (10-minute routing), the result.
CTA: "How fast does your team answer a demo request? Honest answers only."

Elsewhere — a hook for a PE audience: "One discount policy change was worth $9M of enterprise value." Body: the price waterfall from 70% to 82% of list, the approval bands, win rate unchanged. CTA: "Operating partners — does your portfolio track pocket price, or only list price?"
""".trim(),
        exercise = Exercise(
            "Write five different hooks for the same insight from your niche, then pick the best one and explain in one line why it's best.",
            listOf("Variety of hook types", "Specificity", "Speaks the niche's language", "Sound judgment in the pick"),
        ),
        sources = listOf("Alex Hormozi — \$100M Leads (hooks, retain, reward)"),
        withAi = """
AI-written posts have recognisable habits — the rule of three, 'here's the thing', the neat summary line — and readers scroll past them. Draft yourself, then use AI as an editor: 'cut 30%, flag any claim without evidence, flag anything generic'.
""".trim(),
        checked = "2026-12-12",
        deeper = """
Writing posts that work, step by step.

1. Start with one idea for one reader: a founder in your niche facing a specific problem.
2. Write the hook last but test several: a number, a tension, a counterintuitive claim, or a scene. The first two lines decide whether anyone reads on.
3. Body: tell it in short paragraphs with specifics — numbers, a real situation (anonymised), what was decided and why, what happened. One idea per post.
4. End with a soft CTA: a question that invites experience, or an offer of a resource.
5. Edit hard: cut anything generic, any sentence that could appear in anyone's post, and any jargon.

Post structures that work for fractionals:
- The diagnosis: 'A founder asked why pipeline flattened. Here's what we found.'
- The number: 'One change moved win rate from 14% to 22%.'
- The contrarian: 'Stop hiring a Head of Marketing first.'
- The mistake: 'I got this wrong with a client last year.'
- The framework: 'How I decide what to cut in week one.'

Using AI responsibly for content: for brainstorming, structure and editing, not for voice. Readers recognise generic AI posts instantly; your specific experience is the value.

Reading performance: look at comments and DMs from your niche, not likes. Note which themes and formats bring conversations, and do more of those.

Common mistakes: long introductions; several ideas in one post; vague results; hard pitches; and copying viral formats that don't fit your audience.
""".trim(),
        breaks = """
Hook formulas wear out: when every post opens with a shocking number, readers learn to scroll past. Rotate hook types and keep the substance stronger than the hook.

Specific numbers from client work need permission and care. Anonymise and round, and never publish anything that could identify a client's confidential data.

And 'no hard pitches' doesn't mean never mentioning your offer. An occasional clear post about what you do and how to start is useful; readers need to know you're available.
""".trim(),
    ),

    Lesson("pip6", "Target list and account research", 7, """
Outbound starts long before the first message. The quality of your list decides your reply rate more than your copy does.

Build a list of 100–200 companies that fit your niche exactly. For each: company, stage signals (headcount, funding, revenue estimates), the decision-maker (usually the CEO or founder at this stage; sometimes a COO or VP Sales), and one trigger if any.

Triggers are why now: a recent funding round, a new head of sales, a marketing job post (they're feeling the pain), a founder posting about growth, a product launch, a price change, a key marketing person leaving. Companies with a trigger reply far more often.

Tier the list:
- Tier 1 (about 20 at a time): perfect fit plus a trigger. Fully personalised research and outreach. Tier 1 is a rolling list: each week, accounts move in when a new trigger appears (a hire, a funding round, a post) and out once contacted.
- Tier 2 (50): perfect fit, no trigger. Personalised first line, lighter research.
- Tier 3 (rest): good fit. Lighter-touch sequences and content warming.

Research in ten minutes per Tier 1 account: their homepage message, pricing page, a recent post by the founder, the job board, reviews from customers, and how they show up in AI assistants for their category. You're looking for one observation that would make the founder think "they actually looked".

AI agents are perfect for the first pass — summarising a company, finding triggers, drafting an observation — but you verify every fact. One wrong detail destroys credibility.

Keep the list alive in Field → Pipeline: move people through stages and note the trigger and next step.
""".trim(),
        listOf(
            "Build a list of 100–200 exact-fit companies with the decision-maker.",
            "Tier it: 20 with triggers, 50 good fits, the rest.",
            "Find one specific observation per Tier 1 account before writing.",
        ),
        listOf(
            QA("You have 200 target companies and time to research 20 deeply. How do you choose?", "Prioritise those with a buying trigger — funding, new sales leader, marketing job post, launch, key person leaving."),
            QA("You have 200 target companies and five hours a week for outreach. How do you split your effort?", "Tier them: Tier 1 (fit plus a live trigger, about 20 at a time) gets full research and personal notes; Tier 2 (good fit) gets one personalised line; Tier 3 gets a lighter touch or content only. Tier 1 refills weekly as new triggers appear."),
            QA("Your AI agent wrote a great first line about a founder's podcast. What do you do before sending?", "Verify the fact yourself — use AI for the first pass, never send unverified claims."),
        ),
        example = """
Tier 1 entry: "Ledgerly — fintech tool for agencies, bootstrapped and profitable, ~18 people, $2.5M ARR. Founder Karim posted last week that 'outbound isn't working anymore'. Job post for a 'Growth Marketer' (junior, broad remit — they don't know what they need yet). Homepage leads with features, not the problem."

Observation for the first line: "Saw your post on outbound and the Growth Marketer opening — usually when both show up together, the real gap is the plan above the hire, not the hire."

Elsewhere — targeting PE-backed companies: the list came from PE fund portfolio pages filtered by sector and acquisition date (12 months or less). Triggers: a new CEO appointed by the fund, an add-on acquisition announced, a marketing leader departure. Tier 1 research included the fund's stated thesis from its own press release.
""".trim(),
        exercise = Exercise(
            "Pick one real company in your niche. Write its Tier 1 research note (stage signals, decision-maker, trigger) and the one observation you'd open with.",
            listOf("Real, specific research", "A genuine trigger", "Observation would make the founder reply", "Accuracy and plausibility"),
        ),
        sources = listOf("Aaron Ross — Predictable Revenue (targeting and outbound)"),
        withAi = """
Agents can build the trigger list for you: monitor job boards, funding news, leadership changes and founders' posts across your 200 companies, and push new triggers to Tier 1 weekly. That's the part worth automating. Verify each fact before using it — a wrong 'congrats on the Series B' ends the conversation before it starts.
""".trim(),
        checked = "2026-12-12",
        deeper = """
Building a target list that produces conversations.

1. Define the filter from your niche: industry, size range, stage, region, and any must-have (e.g. a sales team, a specific funding stage).
2. Build the list from several sources: databases, LinkedIn searches, investor portfolio pages, association member lists, partner customer lists, review sites. Expect to clean it.
3. Add triggers: monitor funding news, job posts (marketing roles, sales leaders), leadership changes, launches, events attended, founders' posts about growth problems.
4. Tier the list: Tier 1 (fit plus a trigger — research deeply), Tier 2 (good fit — personalise one line), Tier 3 (possible fit — lighter touch or content-only).
5. Research Tier 1 accounts properly: their positioning, recent news, the founder's public statements, signs of the problem you solve (hiring patterns, website, reviews).
6. Keep it in a simple CRM with status, trigger, last touch and next step.

AI-assisted research done right: use AI to summarise websites, news, job posts and founder content into a short brief; verify every fact you'll mention; and write the observation yourself. Mistakes in personalised outreach are worse than generic messages.

Refreshing the list: add new companies as triggers appear; remove companies that are clearly poor fits; revisit nurture contacts when new triggers arrive.

Common mistakes: lists that are too broad; buying lists without cleaning; ignoring triggers; deep research on Tier 3 accounts; and no system to track touches.
""".trim(),
        breaks = """
Lists built from databases are often stale: wrong headcount, departed founders, acquired companies. Spot-check before sequences, especially for Tier 1.

Triggers can be overused: every outreach tool now flags funding rounds, so newly funded founders get dozens of messages. A less obvious trigger (a job post, a founder's specific post) often stands out more.

And some niches don't have public signals — private, quiet companies in traditional industries. Use associations, events, partners and referrals rather than database triggers.
""".trim(),
    ),

    Lesson("pip3", "Outbound founders answer", 8, """
Founders delete templates within a sentence. They answer notes that show you understood their situation and that cost them little to reply to.

The structure: observation → hypothesis → proof → small ask. Under 90 words — usually four or five sentences — written like a person.

- Observation: something specific and true about them (from your research).
- Hypothesis: what it suggests about their problem — framed as a guess, not a diagnosis.
- Proof: one line showing you've solved this before, ideally with a number.
- Ask: low commitment and easy to answer. "Worth a 20-minute look?" or even "Want me to send the three things I'd check first?"

Interest-based asks ("want me to send...?") often outperform meeting asks for cold founders, because saying yes costs nothing and starts a conversation.

Warm before cold: comment on their posts for a week before writing. Your name is then familiar.

Channel: LinkedIn DM and email both work; a short video (60 seconds, screen-recording their homepage) can stand out for Tier 1 accounts.

Never: open with "I hope this finds you well", talk about yourself first, attach a deck, or ask for "15 minutes to introduce my services".

Hormozi's core four apply to you too: warm outreach (people who know you), cold outreach, content, and paid. Start with warm — your network, ex-colleagues, past clients — before cold. It converts several times better and teaches you what resonates.
""".trim(),
        listOf(
            "Observation → hypothesis → proof → small ask, under 90 words.",
            "Start with warm outreach before cold.",
            "Prefer interest-based asks for cold founders.",
        ),
        listOf(
            QA("Your cold note starts with your bio. In what order should a note go?", "Observation, hypothesis, proof, small ask."),
            QA("'Can we book 30 minutes?' vs 'Want me to send it?' — which and why?", "The interest-based ask: saying yes costs nothing, so it starts more conversations."),
            QA("All your leads come from LinkedIn posts, and January was empty. What's the risk, and what do you add?", "One source is one point of failure. Use all four lead getters — warm outreach, cold outreach, content and (if it pays) ads — weighted toward warm and content in a small niche."),
            QA("Your note: 'I help SaaS companies grow. Attached is my deck. Can we book 30 minutes to introduce my services?' Rewrite the approach.", "Lead with a specific, true observation about them, a hypothesis about the problem, one line of proof, and a small, interest-based ask ('want me to send the teardown?'). No deck, no 'introduce my services'."),
        ),
        example = """
"Hi Karim — saw your post that outbound stopped working, and the Growth Marketer role on your site.
When both show up together, the gap is usually the plan above the hire: nobody's decided which channel the next $1M comes from, so the new hire inherits the guesswork.
Last year I helped a fintech at a similar stage go from founder-only sales to 60% of pipeline from marketing in two quarters.
Want me to send the three things I'd look at before you hire?"

Elsewhere — a note to a PE operating partner: "Saw [fund] completed its third add-on in field-service software this year. In buy-and-build plays I've worked on, the commercial value often hides in brand architecture and cross-sell between the acquired bases — rarely in the first-year plan. I put a short checklist together on what to decide in the first 100 days. Want it?"
""".trim(),
        exercise = Exercise(
            "Write a first outbound note to a real founder in your niche using observation → hypothesis → proof → small ask. Under 90 words.",
            listOf("Specific, true observation", "Insightful hypothesis", "Credible proof", "Low-friction ask"),
        ),
        template = "outreach",
        sources = listOf("Alex Hormozi — \$100M Leads (warm and cold outreach)", "Aaron Ross — Predictable Revenue"),
        withAi = """
Senior buyers now assume a perfectly polished, oddly 'relevant' note was written by AI, and skip it. Use agents for research and a first draft, then rewrite the observation and hypothesis in your own words. Short, specific and slightly human beats fluent and generic.
""".trim(),
        checked = "2026-12-12",
        deeper = """
Writing outreach that gets replies, step by step.

1. Observation: something true and specific about them — a post the founder wrote, a job opening, a product launch, a pricing change, a public metric. It shows you're not mass-mailing.
2. Hypothesis: what that might mean for their growth, framed as a possibility, not a judgment ('When companies hire their first marketing lead after founder-led sales, the first six months often go to tactics before positioning is settled…').
3. Proof: one line on why you'd know (a similar client result, your background).
4. Small ask: interest-based ('Want me to send the short checklist?' or 'Worth a 15-minute chat?').

Warm outreach first: past colleagues, clients, investors and friends who fit or know people who do. A personal note about what you're doing now and who you help, with a specific ask for introductions, often produces the first clients.

Channels: email for detail and deliverability control; LinkedIn messages and connection notes for founders active there; voice notes or video for high-value Tier 1 prospects; phone where culturally normal. Match the channel to the prospect's habits.

Testing your outreach: track reply rates by message type, trigger and tier. Change one element at a time (the hypothesis, the ask) and compare over at least 50 sends.

Compliance basics — the rules follow the recipient, not you:
- US (CAN-SPAM): commercial email is allowed without consent if it's honest, identifies you, includes a postal address and a working opt-out honoured within ten business days.
- UK (PECR and UK GDPR): cold email to corporate addresses is allowed on legitimate interest if it's relevant to the person's role and offers an easy opt-out; sole traders and some partnerships count as individuals and need consent.
- EU: it varies by country. Germany requires prior consent even for most B2B email; France and others allow relevant B2B email with an opt-out. Check before sequencing a country.
- Canada (CASL): consent is required, though it can be implied when someone publishes their business address and your message is relevant to their role. Identify yourself, include an unsubscribe, and keep records. Penalties reach C$10M per violation for companies.
- Mailbox rules: Gmail and Yahoo (since 2024) and Outlook.com (since May 2025) require authentication (SPF, DKIM, DMARC), one-click unsubscribe for bulk senders and spam complaints under 0.3%; Gmail began rejecting non-compliant mail in November 2025.
- LinkedIn: automation tools that send messages or invitations on your behalf breach its User Agreement and get accounts restricted; invitations are capped weekly.
- Practice: send from a separate, warmed-up domain, keep volumes per inbox low, and stop the moment someone says no.

Common mistakes: long messages; talking about yourself first; vague hypotheses; asking for 30-minute calls immediately; and generic AI personalisation ('I loved your recent post!').
""".trim(),
        breaks = """
In some cultures and industries, a short, direct cold note reads as rude; a more formal introduction or a mutual connection works better. Adapt tone to the market.

Interest-based asks can generate replies that never become meetings. If 'want me to send it?' gets many yeses and few calls, follow the resource with a specific, relevant question that opens a conversation.

And outreach rules differ by jurisdiction (consent, opt-outs, data protection). Know the rules where your prospects are before scaling sequences.
""".trim(),
    ),

    Lesson("pip9", "Follow-up and cadence", 6, """
Most replies don't come from the first message. Busy founders read, mean to reply, and forget. The follow-up isn't pestering; it's catching the moment they have time.

Plan four touches before sending the first:
1. Day 0 — the note.
2. Day 3 — add value, not "just bumping this": a short teardown point, a relevant number, a resource.
3. Day 7 — a new angle on the same problem, or a short question.
4. Day 14 — the polite close: "I'll assume the timing's off — if pipeline after founder-led sales becomes a priority, I'm easy to find." Close-outs often get the most replies.

Each touch must stand alone; never require them to read the previous ones.

Vary channels: a LinkedIn note, then an email, then a comment on their post.

After the sequence: no means not now. Put them in a nurture list — they keep seeing your content, and you check in when a new trigger appears (funding, a new hire, a public struggle). A lot of fractional work closes six months after the first contact.

Track replies by touch number. If almost all replies come from touch 1, your follow-ups are weak; if they come from touch 4, your first note is weak.
""".trim(),
        listOf(
            "Plan four touches over 14 days before sending the first.",
            "Every follow-up adds value and stands alone.",
            "Move non-replies to nurture and re-open on a new trigger.",
        ),
        listOf(
            QA("You sent one note two weeks ago and gave up. What should the next two weeks have looked like?", "A four-touch cadence: the note on day 0, a value-add on day 3, a new angle on day 7, a polite close on day 14 — each one standing alone and useful."),
            QA("Your follow-up says 'just bumping this up'. What makes a good follow-up?", "It adds value and stands alone."),
            QA("No reply after four touches. What does it usually mean and what do you do?", "Not now — move them to nurture and re-open on a new trigger."),
            QA("Almost all your replies come from touch 4, the close-out. What does that suggest?", "Your first note is weak (or timing is the issue). Rework touch 1's observation and hypothesis; the close-out is doing the work the opener should."),
        ),
        example = """
Day 3: "One thing I noticed on your pricing page: the demo button sits below three feature blocks, and the plan comparison asks visitors to choose before they've seen what the product does. In the last fintech funnel I audited, moving the demo ask to the top and cutting the table to two plans took demo requests from 41 to 63 a month. Free to steal."
Day 14: "I'll assume now isn't the time. If 'where does the next $1M of pipeline come from' lands on your desk this year, I'm one message away. Good luck with the new hire."

Elsewhere — a longer cadence for PE operating partners: touch 1 (note with a checklist offer), touch 2 at day 7 (a short case on a price waterfall), touch 3 at day 21 (an invitation to a small roundtable), then quarterly value-add touches. Operating partners move slowly, but they remember who was useful.
""".trim(),
        exercise = Exercise(
            "Write touches 2, 3 and 4 that would follow your first note to the same founder.",
            listOf("Each adds new value", "Each stands alone", "Tone stays confident, not needy", "The close-out is graceful"),
        ),
        template = "outreach",
        sources = listOf("Aaron Ross — Predictable Revenue"),
        withAi = """
Remember ShiftWell's autonomous AI SDR quarter: four 'personalised' follow-ups with wrong details, two domains blocklisted. Let an agent schedule follow-ups and draft the value-add touch, but read every one before it goes, cap the cadence at four, and stop the moment someone says no.
""".trim(),
        deeper = """
Designing follow-up and nurture.

The four-touch cadence in detail:
- Day 0: the main note (observation, hypothesis, proof, ask).
- Day 3: a value-add — a relevant resource, a short insight, a benchmark — that stands alone even if they never read the first note.
- Day 7: a new angle — a different problem or trigger, or a short case example.
- Day 14: a polite close ('I'll stop here; if pipeline becomes a priority, I'm happy to help').
Vary channels across touches where appropriate (email, LinkedIn).

Nurture after no reply: add them to a light-touch list — your newsletter (with permission), occasional relevant content, and alerts for new triggers. When a trigger appears (funding, a hire, a public growth problem), reach out again with a fresh observation.

Following up after calls: within 24 hours, a recap in their words, the agreed next step and date. If they go quiet after a proposal, use the stalled-deal techniques from the Selling & closing track.

Tracking: in your CRM, record every touch, response and next step; review weekly who needs follow-up; set reminders for nurture contacts.

Respecting people: stop immediately if someone asks; don't follow up so often it feels like pressure; and keep the tone generous — many 'not now' contacts become clients or referrers later.

Common mistakes: 'just bumping this' messages; too many touches in a short period; giving up after one message; and no system for re-opening when triggers appear.
""".trim(),
        breaks = """
Four touches in 14 days suits busy founders in fast markets. In slower, relationship-driven markets (enterprise, PE, traditional industries), compressing touches feels pushy; space them out and add more value per touch.

Multi-channel follow-up can feel like being chased everywhere. Keep it proportionate, and stop immediately when someone says no.

And nurture lists decay: people change roles, companies change situations. Re-check before re-opening a conversation months later.
""".trim(),
    ),

    Lesson("pip10", "Referral and partner engine", 8, """
For most established fractional CMOs, referrals and partners bring in the majority of clients. Cold outreach gets you started; a referral engine keeps you full.

Three referral sources to build deliberately:
1. Clients. Ask at moments of win — not at the end. Be specific: "Who else do you know running a SaaS company that's stuck after founder-led sales?" Specific asks get names; vague ones get "I'll keep you in mind".
2. Other fractionals. Fractional CFOs, COOs, CTOs and heads of sales sit inside exactly the companies you want and see the marketing gap first. Build a small circle and refer to each other.
3. Capital and advisors. VCs and PE operating partners have portfolios full of companies at your stage. Offer them value first: a short workshop for their founders, office hours, a teardown session. One good partner can send several clients a year.

Agencies are also partners: many agencies need someone to own strategy above them. Position yourself as the person who makes their client relationships last longer, not a competitor.

Make referring easy. Give partners a one-line description of who you help and a short forwardable blurb. People refer when it makes them look good.

Close the loop: always tell the referrer what happened and thank them, whether it closed or not. Referrers who feel appreciated refer again.
""".trim(),
        listOf(
            "Ask clients for specific referrals at moments of win.",
            "Build a circle of other fractionals and VC/PE operating partners.",
            "Give partners a forwardable blurb and always close the loop.",
        ),
        listOf(
            QA("All your work comes from your personal network, which is starting to repeat. Which referral sources do you build deliberately?", "Clients (asked specifically, at moments of success), other fractionals in adjacent specialities, and capital and advisers — VCs and PE operating partners who see many companies with your problem."),
            QA("A happy client says 'I'll keep you in mind'. Why, and what should you have asked?", "The ask was vague; specific asks ('who do you know running a [niche] company facing [problem]?') produce names."),
            QA("You want a VC firm to refer portfolio companies. How do you start?", "Offer value first: workshops, office hours or teardowns for their founders."),
            QA("Clients stay about a year and you have four. Referrals convert about one in five. How many introductions a quarter keep you full?", "About one new client a quarter replaces leavers, so roughly four or five qualified introductions a quarter. Track introductions asked for and received each month, not just signed clients."),
        ),
        example = """
To a fractional CFO in your circle: "When you see a SaaS company where the board keeps asking why pipeline is flat and the founder is still the main closer — that's exactly my sweet spot. Here's a two-line blurb you can forward. And if I meet a company whose numbers are a mess before a raise, you're my first call."

Elsewhere — Northline's COO (from the Spar referral role-play) introduced two DTC founders from his founders' group after a specific ask: "Which brands in your group are complaining about paid social costs?" plus a two-line blurb and a draft testimonial he approved in five minutes.
""".trim(),
        exercise = Exercise(
            "Name three referral partners you could approach (types or real people), write the forwardable two-line blurb about you, and the first message to one partner.",
            listOf("Well-chosen partners", "Blurb is specific and forwardable", "Message offers value first", "Reciprocity built in"),
        ),
        sources = listOf("Alan Weiss — Million Dollar Consulting (referrals)", "David C. Baker — The Business of Expertise"),
        withAi = """
Referrals are among the most AI-resistant sources of clients — they run on trust between people. Use an agent to keep the system running: who to thank, who you haven't spoken to in 90 days, which client just hit a win worth asking after. The asking stays yours.
""".trim(),
        deeper = """
Building a referral engine, step by step.

1. Clients: deliver results, then ask at moments of success with a specific request ('Who else do you know running a clinic software company that's hit the founder-sales ceiling?'). Provide a two-line blurb they can forward. Thank them, update them on what happened, and reciprocate where you can.
2. Other fractionals and adjacent experts: build relationships with fractional CFOs, CROs, CTOs and specialist agencies who serve the same companies but don't compete with you. Refer work to them generously; agree how you'll refer back. Some formalise referral fees — disclose them to clients.
3. Capital and advisors: VCs, PE operating partners, accountants and lawyers serving your niche. Offer value first — workshops, office hours or diagnostics for their portfolio companies at a fair rate — and make them look good with every referral.

Make referrals easy: a short, forwardable description of who you help and what happens next; a simple booking link; quick, professional follow-up so referrers feel safe introducing you.

Track referrals: who referred whom, what happened, and when you last thanked or updated each referrer. Your top five referrers deserve regular attention.

Protect the relationship: be selective about referred clients you take (a bad engagement damages the referrer's trust), and tell referrers if a fit isn't right so they don't feel ignored.

Common mistakes: vague asks; only asking at the end of engagements; never giving referrals yourself; and neglecting referrers between introductions.

The referral ratio to aim for: new referrals arriving faster than clients leave. If your clients stay about a year and you serve three or four, roughly one signed client from referrals a quarter keeps the practice full without any cold outreach. At about one signed client per five qualified introductions, that means four or five good introductions a quarter — and lets you replace weaker clients with better ones. Track it: referrals received per quarter versus clients ended per quarter. If referrals fall behind, that's an early signal about client results or about how (and how often) you ask.
""".trim(),
        breaks = """
Referral partners with financial incentives (agencies, tool vendors paying commissions) can create conflicts. Disclose any fees to clients and refer on merit (Scaling track).

VC and PE partners are protective of their founders' time. One poor engagement from a partner's referral can end the relationship. Be selective about which referred clients you take.

And referral engines take years to compound. In year one, don't wait for referrals; build them alongside outreach and content.
""".trim(),
    ),

    Lesson("pip12", "Proof and references as a system", 8, """
Buyers increasingly can't tell who's good. Every fractional's website says the same things, AI can produce polished case studies for anyone, and Forrester expects vendors whose claims can't be verified to lose deals. Proof you can verify is becoming the scarcest asset in your marketing. Build it deliberately, from day one of every engagement.

The proof system has four parts:
1. Baselines. Record the numbers on day one of every engagement — pipeline by source, conversion rates, CAC, win rate — with the client's agreement on the definitions. Every claim you make later depends on them.
2. Permissions. Put a clause in your agreement asking for permission to describe the work: named, anonymised, or not at all. Most clients agree to anonymised use; many agree to more after a win.
3. Assets. For each engagement, aim to leave with at least one of: a case study with numbers, a short quote, a reference willing to take calls, a metric you can add to your benchmark.
4. A reference bench. A list of clients willing to speak to prospects, tracked like a pipeline: who, which situation they can speak to, when last asked, and how they prefer to be contacted.

Case studies under NDA. Many clients, especially PE-backed ones, won't let you name them. Anonymise properly — industry, size band, situation — and keep the numbers. Get the client to approve the wording in writing. "Field-service software, PE-backed, $20–25M revenue" is credible; "a leading company" is not.

References are the strongest proof you have. PE operating partners and experienced founders call references before hiring a fractional, and they ask hard questions. Prepare your references: tell them who will call, what the prospect is worried about, and which part of your work is relevant. Never script them. Don't over-use your best ones — rotate, and thank them every time.

Make proof checkable. Numbers with a time frame and a source ("demo-to-opportunity rate 30% → 40% in 90 days, from the CRM"), named clients where you can, references on request, and third-party traces of your work (talks, published benchmarks, clients' public results). An AI assistant summarising you, or a buyer's agent comparing you with others, should be able to find the same facts everywhere.

Protect your name. As AI makes impersonation easy, check occasionally what appears under your name — fake profiles, made-up testimonials, AI summaries with invented claims — and correct it. Never let anyone, including your own tools, publish a testimonial you can't trace to a real person who approved it.
""".trim(),
        listOf(
            "Record baselines and ask for case-study permission in every agreement.",
            "Leave each engagement with at least one asset: case study, quote, reference or benchmark data.",
            "Track your reference bench like a pipeline; prepare references, never script them.",
        ),
        listOf(
            QA("A PE operating partner asks for two references 'who'll tell me what went wrong'. You have one happy client who'd say only nice things. What do you do?", "Offer a reference who can speak honestly about a difficulty — a missed quarter and how you handled it — and brief them on what the operating partner wants to know. Experienced buyers distrust spotless references; a credible account of a problem handled well is stronger."),
            QA("Your best result came from a client who won't be named. How do you use it?", "Anonymise properly — industry, size band, situation — keep the real numbers and time frame, and get the wording approved in writing. Offer a reference call on request if the client will take one."),
            QA("A prospect's AI assistant summarises you as 'a marketing consultant with generic experience'. What do you fix?", "Make proof consistent and checkable everywhere: the same niche sentence, case studies with numbers and time frames, named clients where allowed, and third-party traces (talks, published benchmarks). Assistants repeat what they can find and verify."),
            QA("You realise you have no baseline for a client you've worked with for eight months. What now?", "Reconstruct it from data the client can verify (CRM history, finance figures), agree it with them, and use it carefully. Then add a day-one baseline and a permissions clause to every future agreement."),
            QA("Your top reference has taken six calls this quarter. A big prospect wants to speak to her. What do you do?", "Ask her first, tell her it's an important one, and from now on rotate references by situation. Track asks in your reference bench so no client carries all the load — and thank her properly."),
        ),
        example = """
Dana's proof system after two years:
- Every agreement has a baseline schedule (eight numbers with definitions) and a permissions clause: named, anonymised or private — the client chooses, and can upgrade later.
- Assets: 9 case studies (3 named, 6 anonymised and approved), 14 short quotes, a reference bench of 7 clients tagged by situation (stalled after founder-led sales; PE first 100 days; pricing reset), and 22 companies' data in her benchmark.
- Reference rules: no reference used more than twice a quarter; each gets a two-line brief before a call; each gets a handwritten thank-you and, once a year, a useful benchmark for their own company.
Result: in the last year, references were requested in 11 of 14 late-stage deals; she won 9. A PE operating partner told her the reference call — a client describing a quarter she missed and how she recovered it — was the reason he hired her.
""".trim(),
        exercise = Exercise(
            "Design your proof system: the baseline numbers you'll record at every kickoff, your permissions clause, the assets you'll aim to leave each engagement with, and how you'll run your reference bench. Then write one anonymised case study (under 150 words) from real or realistic work.",
            listOf("Baselines and permissions defined", "Clear asset target per engagement", "Reference bench managed fairly", "Case study credible and checkable"),
        ),
        template = "case",
        sources = listOf("Forrester — Predictions 2027: B2B go-to-market (verifiable claims)", "David C. Baker — The Business of Expertise", "Alan Weiss — Million Dollar Consulting"),
        withAi = """
AI makes polished case studies and testimonials free to fake, which is exactly why checkable proof gains value. Use agents to draft case studies from your notes and to watch what's published under your name; never let one invent or polish a client's words. A quote is only usable if a real person approved it.
""".trim(),
        checked = "2026-12-12",
        breaks = """
Some clients forbid any mention at all, and in some sectors (healthcare, defence, finance) even anonymised details can identify them. Respect it fully; your reputation for discretion is proof too.

Early in your practice you may have little to show. Use proof from previous roles (with care about confidentiality), a well-documented diagnostic, or a small discounted engagement in exchange for a named case study — once.

And proof doesn't replace fit. A strong case study from the wrong industry can hurt as much as it helps; match proof to the prospect's situation.
""".trim(),
    ),

    Lesson("pip13", "Marketplaces, firms and white-label work", 7, """
Not all clients come from your own pipeline. Three other routes can fill gaps or build a practice — each with a price.

Fractional marketplaces (Go Fractional, MarketerHire, Toptal and others) match companies with vetted executives. Some take a share from inside your rate, others add a margin on top that the client pays; fees are often unpublished, and one 2026 analysis put marketplace markups at 20–60% of the executive's rate. They can bring early clients and a steady flow of opportunities, but you compete in a list, often on rate, and the platform owns the relationship's terms.

Fractional firms (Chief Outsiders, for example) put a bench of executives behind one brand and methodology. You get their brand, leads, playbooks and peers; they take a share of billings and often require their method and their contracts. Good for operators who want to deliver, not sell — less good for building your own name.

White-label and subcontracting: agencies, consultancies and PE operating teams sometimes need senior marketing strategy delivered under their name. It can be well-paid, steady work. You trade visibility — the client may never know you exist — and you need clear terms on who owns the relationship.

What to check before signing any of them:
- Economics: what the client pays, what you receive, and whether the fee continues for the life of the engagement.
- Non-compete and non-solicitation clauses: can you work with that client directly later, and for how long are you barred? Some clauses quietly cover the client's whole sector.
- Ownership of the relationship and the work: whose client is it, who can use the case study, who owns materials you create.
- Positioning effects: being listed beside 200 other CMOs on a rate card makes you look like a commodity. Being a firm partner makes you look like part of a firm.
- Quality control: who is accountable if the client is unhappy, and how disputes are handled.

How top fractionals use them: as a supplement, not the engine. A marketplace can fill a gap year or test a new niche; a firm can be the right home for someone who hates selling; white-label work can fund a quiet quarter. But the practice you own — your niche, your proof, your referrals — is what lets you set your price and choose your clients.
""".trim(),
        listOf(
            "Know the full economics: what the client pays, what you keep, and for how long.",
            "Read non-compete, non-solicit and ownership clauses before signing anything.",
            "Use platforms and white-label work to supplement your own pipeline, not replace it.",
        ),
        listOf(
            QA("A marketplace offers you a $12k-a-month client. You learn the client pays $16.8k. The platform's share continues for the engagement's life. Take it?", "Maybe — if you need the client and the work builds your niche. But know you're 40% more expensive than you look to the client, which hurts renewals and price comparisons. Ask whether the fee ends after a period, and keep building direct pipeline."),
            QA("A fractional firm offers leads, a brand and a playbook for 35% of billings, plus a two-year non-compete covering 'any client in the healthcare sector'. Your niche is clinic software. What do you do?", "Negotiate or decline. The sector-wide non-compete would block your own niche for two years after leaving. Ask to limit it to the firm's actual clients, for a shorter period."),
            QA("An agency wants you to deliver strategy under its name for three of its clients at $8k each. What must you agree first?", "Who owns the client relationship and for how long you can't work with them directly; whether you can describe the work (even anonymously); who's accountable if the client is unhappy; and payment terms independent of the agency's own cash flow."),
            QA("Most of your clients come through a marketplace and you compete mainly on rate. What's the risk, and what do you do?", "You're priced as a commodity and depend on one channel you don't control. Keep the marketplace while you build your own niche, proof and referrals, and move toward direct clients at your own price."),
        ),
        example = """
A first-year fractional with savings for six months and no network in her new niche:
- Months 1–6: joined one marketplace; won two clients at $8k a month each (clients paid more). Read the agreement first: no non-compete beyond those clients, platform share ends after 12 months.
- In parallel: built her niche newsletter, collected baselines and permissions, asked both clients for introductions at their first win.
- Month 9: first direct client at $11k from a referral; month 14: the first marketplace client continued directly once the platform's term ended, at $10k.
- Year two: one white-label engagement for a PE operating team, at $9k a month for six months, with permission to describe the work anonymously.
By month 18, 80% of her income came from direct clients at higher rates; the marketplace had done its job as a bridge.
""".trim(),
        exercise = Exercise(
            "Evaluate one marketplace, firm or white-label offer (real or realistic): the full economics for you and the client, the restrictive clauses, the effect on your positioning, and your decision — including what you'd negotiate and how it fits with your own pipeline.",
            listOf("Economics understood from both sides", "Clauses read and risks named", "Positioning effect considered", "Decision fits a long-term plan"),
        ),
        sources = listOf("Go Fractional — 2026 State of Fractional Work", "David C. Baker — The Business of Expertise", "Alan Weiss — Million Dollar Consulting"),
        withAi = """
Have an agent read every platform and firm agreement and list the clauses that restrict you — non-competes, non-solicits, ownership, fee duration, sector definitions — in plain language before you sign. It's no substitute for a lawyer on anything unusual, but it catches the sector-wide non-compete buried on page eleven.
""".trim(),
        checked = "2026-12-12",
        breaks = """
For some operators, a firm is the right permanent home: they want to deliver great work, have peers and a method, and never sell. That's a legitimate choice, not a failure to build a practice.

Marketplace fees aren't always bad value. If a platform brings well-qualified clients you'd never reach, its share can be cheaper than your own cost of acquiring them. Compare it with what your own pipeline costs in time.

And non-compete law varies widely — some places restrict or ban them for independent contractors; others enforce them. Get local advice before relying on, or fearing, a clause.
""".trim(),
    ),
))
