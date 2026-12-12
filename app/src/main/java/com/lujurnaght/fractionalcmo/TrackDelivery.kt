package com.lujurnaght.fractionalcmo

/** Track: Delivery & retention. Keeping clients, proving it, growing them. */
val DELIVERY = Track("delivery", "Delivery & retention", "The CEO, the team, proof, reporting, bad news, renewal and exit.", listOf(

    Lesson("del1", "Managing the CEO", 7, """
Your real client is usually the CEO. The relationship decides renewals more than results do.

Rules that work:
- A weekly one-to-one with a short written agenda: progress, decisions needed, risks.
- No surprises, ever. Bad news travels early and comes with a plan.
- Disagree in private, commit in public. Never undermine the CEO in front of the team.
- Bring options with a recommendation, not problems.
- Speak revenue: "this adds about $80k of pipeline a month at this cost", not "this boosts awareness".

Understand their style. Some CEOs want detail, some want a one-line answer. Some decide fast, some need to think. Adapt the format; keep the substance.

Founders are often attached to past marketing decisions they made themselves. Change them with evidence and respect: "That worked brilliantly to get you here; the next stage needs something different."

A CEO who trusts your judgment renews and refers. One who has to check your work replaces you.
""".trim(),
        listOf(
            "Weekly CEO one-to-one with a written agenda.",
            "Deliver bad news early, with a plan.",
            "Bring options with a recommendation.",
        ),
        listOf(
            QA("Your CEO learns about a bad week from the dashboard before hearing it from you. Which rules for the CEO relationship broke?", "No surprises and the weekly 1:1 — the rules: weekly 1:1, no surprises, disagree privately/commit publicly, options with a recommendation, revenue language."),
            QA("The founder built the business on trade shows; you want to cut them. How do you change a past decision?", "With evidence, and respect for why it worked before."),
            QA("The CEO publicly overrules your recommendation in front of the team. What do you do?", "Commit in public, disagree in private: support the decision in the room, then raise your concerns one-to-one with evidence and a checkpoint to revisit."),
        ),
        example = """
Weekly 1:1 agenda (sent the day before): (1) Pipeline vs plan: +9%. (2) Decision needed: partner revenue share 15% or 20%? I recommend 20% — reasons attached. (3) Risk: homepage launch slips a week (designer ill); no effect on Q3 target.

Elsewhere — managing up in a PE-backed company means two principals: the CEO and the operating partner. Rule that kept trust: never tell the operating partner anything the CEO hasn't heard first, and never let the CEO be surprised by what the fund asks you.
""".trim(),
        exercise = Exercise(
            "Write next week's one-to-one agenda for a CEO client in your niche, including one decision with your recommendation and one risk.",
            listOf("Concise and prioritised", "Clear recommendation", "Risk with mitigation", "Revenue language"),
        ),
        sources = listOf("Michael Watkins — The First 90 Days (managing up)"),
        deeper = """
Building the CEO relationship over the engagement.

The weekly one-to-one (30 minutes): the numbers against target (two minutes), progress on bets, the one or two decisions you need from them, risks you see, and anything they want to raise. Send a short written agenda the day before. Keep it about decisions, not activity.

No surprises: bad news reaches the CEO from you, early, with your analysis and plan. Good news too — CEOs like hearing wins before the board does.

Disagreeing well: in private, with evidence, framed as a recommendation with trade-offs ('I'd keep the trade show budget in search for two more months because…'). If the CEO decides otherwise, commit publicly and track the result honestly. Revisit with data later if needed.

Options with a recommendation: for every decision you bring, present two or three options with consequences, and say which you recommend and why. It respects the CEO's role while showing you own the thinking.

Revenue language: frame everything in pipeline, revenue, margin, cash and risk. Translate marketing metrics before they reach the CEO.

Adapting to the CEO's style: some want data first, others the story; some want written updates, others conversations; some want to be involved in details, others only in decisions. Ask early how they like to work, and watch how they react.

When the relationship strains: name it directly in a one-to-one ('I sense you're not confident in the direction — what's driving that?'), listen, and agree what would rebuild confidence. Avoiding the conversation is how engagements end quietly.

Common mistakes: status updates instead of decisions; surprising the CEO in meetings; agreeing to everything; and becoming the CEO's marketing assistant instead of their peer.
""".trim(),
        breaks = """
Some CEOs don't want a weekly one-to-one; they want a two-line message and a monthly review. Adapt the format to their style; keep the substance (no surprises, recommendations, revenue language).

'Disagree in private, commit in public' has limits. If a decision is unethical, illegal, or will clearly harm customers, committing publicly isn't loyalty — escalate or step away.

And a CEO who checks all your work may be signalling a trust gap — or just their personality. Ask directly what would make them comfortable delegating more.
""".trim(),
    ),

    Lesson("del4", "Leading a team that isn't yours", 7, """
You'll lead people who don't report to you full time, who were there before you, and who may feel threatened. Influence comes from clarity, respect and making their work matter.

In the first weeks: meet everyone one-to-one, ask what's working, what's frustrating, and what they'd change. Take their answers seriously — they know things you don't.

Give clear ownership: each person owns a bet or a channel, with a target they helped set. People commit to goals they shaped.

Make them look good. Credit them publicly for wins, especially in front of the CEO. Take responsibility for misses yourself.

Remove obstacles: approvals, tools, unclear priorities. Often the fastest performance gain is unblocking.

Develop people: give feedback that's specific and timely, share how you think, and teach the frameworks you use. The team you leave behind is part of your legacy — and of your references.

Handle resistance directly and kindly: ask what's behind it. Usually it's fear of losing status or a disagreement worth hearing.
""".trim(),
        listOf(
            "Meet every team member one-to-one in week one.",
            "Let people help set the targets they own.",
            "Credit the team publicly; own misses yourself.",
        ),
        listOf(
            QA("You inherit a demotivated team of three. What's your first move?", "One-to-ones: what's working, what's frustrating, what they'd change."),
            QA("You set ambitious targets alone and the team ignores them. What went wrong?", "People commit to goals they helped shape — involve them in setting targets."),
            QA("The team is slow. What's often the fastest way to raise performance?", "Removing obstacles."),
            QA("A team member quietly ignores the plan and runs their own projects. First move?", "A direct, private conversation: ask what's behind it (disagreement, fear, overload), listen, then agree ownership and a target they help set."),
        ),
        example = """
Sara, the marketer, is guarded — she'd hoped to become Head of Marketing.
You: "My job is partly to make the case for exactly that. Let's make the demand-gen bet yours, with a target you set with me, and you present the results to the CEO each month." Three months later she's presenting to the board.

Elsewhere — leading an agency-heavy team at Northline: no direct reports, just a retention marketer and three agencies. Influence came from clear briefs, a single weekly review, and crediting the agencies' work in front of the COO — the paid social studio's best creative lead asked to stay on the account when the studio rotated staff.
""".trim(),
        exercise = Exercise(
            "A client's marketer resents your arrival. Write what you'd say in your first one-to-one and how you'd structure their ownership.",
            listOf("Empathetic and direct", "Clear ownership offered", "Builds their visibility", "Professional boundaries"),
        ),
        sources = listOf("Kim Scott — Radical Candor", "Andy Grove — High Output Management"),
        deeper = """
Leading a team you didn't hire.

The first two weeks: one-to-ones with everyone (what's working, what's frustrating, what they'd change, what they want for their career). Look at their work and results. Avoid big judgments until you have evidence.

Setting direction: share the diagnosis and strategy with the team early, explain why, and invite challenge. Give each person clear ownership of a number or a bet that fits their strengths. Let them help set targets.

Removing obstacles: ask every week what's blocking them — approvals, tools, data, unclear priorities, other teams. Fixing these is often the fastest performance gain.

Coaching as a part-time leader: regular one-to-ones (fortnightly is often enough), feedback on real work (specific and timely), and teaching your thinking ('here's how I'd decide this') so they can make decisions without you.

Handling performance problems: be clear about expectations, give specific feedback with examples, agree a plan with support and a timeline, and document it. If it doesn't improve, discuss with the CEO and act fairly. Avoiding the issue hurts the person and the team.

Developing the next leader: identify who could lead marketing after you; give them stretch responsibilities, visibility with the CEO, and coaching. Making yourself unnecessary is part of the job.

Common mistakes: changing everything in the first month; managing through the CEO instead of directly; giving vague feedback; taking credit for the team's work; and leaving the team dependent on you.
""".trim(),
        breaks = """
Making people look good doesn't mean hiding poor performance. If someone isn't capable of the role after clear goals and support, tell the CEO honestly — protecting a weak performer hurts the team and your credibility.

In PE-backed companies, team changes may be part of the plan from day one. Be honest with people where you can, and don't promise roles you don't control.

And as a fractional, you may not have formal authority over anyone. If influence isn't working on something critical, ask the CEO to make ownership explicit.
""".trim(),
    ),

    Lesson("del2", "Proof and case studies", 7, """
Proof is the currency of your practice. Without it, every sale starts from zero.

Record the baseline on day one: the key numbers before you started. Without a baseline, you can't prove anything later.

At milestones, write the case study:
- Situation: the company (anonymised if needed) and the problem, in numbers.
- What you did: the diagnosis and the few key decisions — not a list of activities.
- Results: before and after, with time frame.
- Quote: the CEO in their words.

Ask for permission early: put a case-study clause in your contract (anonymised by default, named with approval).

Ask for testimonials and referrals at the moment of a win — a record month, a great board meeting — when gratitude is highest. Make it easy: offer to draft the quote for their approval.

Turn each case into several assets: a one-page PDF, a LinkedIn post, a talk section, a slide in your proposals.
""".trim(),
        listOf(
            "Baseline on day one.",
            "Put a case-study clause in every contract.",
            "Ask for the testimonial at the win, and offer to draft it.",
        ),
        listOf(
            QA("Your case study is a list of activities. What structure should it follow?", "Situation, what you did (key decisions), results with a time frame, and a quote."),
            QA("When is the best moment to ask a client for a testimonial?", "At the moment of a win."),
            QA("The client says yes to a testimonial but never writes it. How do you make it easy?", "Offer to draft the quote for their approval."),
            QA("Your best result has no baseline recorded. Can you still use it as a case study?", "Only carefully — reconstruct the baseline from data the client can verify, or describe it qualitatively. Then record baselines on day one for every future client."),
        ),
        example = """
"B2B SaaS for clinics, $3.2M ARR, flat for three quarters. Diagnosis: half of demand came from clinics too small to buy. Decisions: narrowed ICP, rebuilt message around double bookings, launched a partner channel. In two quarters: qualified demos 12 → 27/month, win rate 14% → 22%, CAC payback 15 → 12 months. 'For the first time, I'm not the only person bringing in deals.' — Maya O., CEO."

Elsewhere — a PE case study, anonymised: "Field-service software, newly PE-acquired, $22M revenue. Decisions: cut three trade shows, installed-base upsell programme, discount governance. Year one: EBITDA +$1.6M from marketing-led lines; price realisation 70% → 82% of list. 'The first commercial plan our board could check line by line.' — Operating partner."
""".trim(),
        exercise = Exercise(
            "Write a case study (real or realistic) for your niche in under 150 words: situation, key decisions, results, quote.",
            listOf("Numbers before/after", "Decisions, not activities", "Credible quote", "Concise"),
        ),
        template = "case",
        sources = listOf("Alan Weiss — Million Dollar Consulting"),
        deeper = """
Turning results into case studies, step by step.

1. Record the baseline at kickoff — the starting numbers you'll compare against.
2. Track decisions and results during the engagement in your notes: what you decided, why, and what happened.
3. At a milestone or the end, draft the case study: situation (company type, stage, problem in a sentence or two), key decisions (three, with your reasoning), results (numbers with time frame), and a quote.
4. Ask for permission: named or anonymised, which numbers can be shared. Make it easy by sending the draft.
5. Draft the client's quote for them to edit: specific to the change they saw, in their voice.
6. Use it everywhere: proposals, your site, content, outreach, referral blurbs.

Writing case studies that persuade: lead with the problem buyers recognise; show decisions, not just activities (buyers want to see your judgment); give results with context (from what to what, over how long); credit the team; keep it to one page.

Testimonials: ask at moments of success, offer a draft, and ask for specifics ('What changed for you?'). LinkedIn recommendations, video clips and references by phone all help.

When clients can't share: anonymise by industry and size, use ranges, or offer references by phone. Even an anonymised story with real numbers beats generic claims.

Common mistakes: no baseline; waiting until the end and losing details; vague results; claiming all the credit; and case studies about activities rather than outcomes.
""".trim(),
        breaks = """
Clients in competitive or regulated industries often won't allow named case studies, and some won't allow numbers at all. Anonymised stories with ranges still persuade; so do references by phone.

Attributing a result fully to yourself is tempting and usually wrong — the team, the product and the market contributed. Buyers trust case studies that credit others and explain your specific decisions.

And results can reverse after you leave. Date your case studies and don't overstate durability.
""".trim(),
    ),

    Lesson("del5", "When things go wrong", 7, """
Every engagement hits a bad month: a missed target, a failed launch, a channel collapsing, a key person leaving. How you handle it decides whether you're renewed.

Tell first. The CEO should hear bad news from you, early, before they see it in a dashboard or hear it from sales.

Use a simple structure: what happened (facts, numbers), why (your honest diagnosis — including your own part), what you're doing about it (the plan, with dates), and what you need from them.

Own your part without self-flagellation. "I underestimated how long partner onboarding takes" is credible. Blaming the team, the market or the agency isn't — even when they contributed.

Separate noise from trend. One bad month may be variance; three is a pattern. Show which it is with data.

Reset expectations if the plan was wrong. It's better to revise a target with a clear reason than to miss it silently every month.

Handled well, a crisis builds more trust than a smooth quarter.
""".trim(),
        listOf(
            "Bring bad news first, early, with a plan.",
            "Use facts → why → plan → what you need.",
            "Own your part; never blame the team in public.",
        ),
        listOf(
            QA("Pipeline missed by 25%. How do you structure the message to the CEO?", "What happened, why (including your part), the plan, and what you need."),
            QA("One month of pipeline is down 20%. Pattern or variance?", "One month may be variance; three is a pattern — investigate, but don't overreact yet."),
            QA("You can see you'll miss the quarterly target. Better than missing silently?", "Revise it early with a clear reason."),
            QA("You realise mid-month you'll miss the quarter's pipeline target by 25%. When do you tell the CEO?", "Now — before the dashboard or sales tells them — with facts, your honest diagnosis including your part, the recovery plan with dates, and what you need from them."),
        ),
        example = """
"Maya — before you see the dashboard: pipeline was $210k below plan in October. Why: the partner launch slipped three weeks, and I didn't build that risk into the forecast — my miss. Plan: two co-webinars with the partner in November, plus $8k moved from brand to high-intent search for six weeks. I expect to recover about two-thirds of the gap by mid-December. I need you to call their CEO this week to lock the webinar dates."

Elsewhere — the PE version (see the Spar 'monthly review you missed' role-play): the upsell line was 35% behind. The message to the operating partner separated causes (CS talk track late — my miss; engineering freeze — outside my control), showed early accounts converting above plan, and revised the forecast with dates, rather than defending the original number.
""".trim(),
        exercise = Exercise(
            "You missed the quarterly pipeline target by 25% for a client in your niche. Write the message to the CEO using the four-part structure.",
            listOf("Facts first", "Honest ownership", "Credible plan with dates", "Clear ask"),
        ),
        sources = listOf("Kim Scott — Radical Candor"),
        deeper = """
Delivering bad news, step by step.

1. Act early: as soon as you see a target slipping, start preparing. The earlier the warning, the more options remain.
2. Get the facts straight: what happened, the numbers, the trend.
3. Diagnose honestly: why it happened — including your part — separating causes you control from those you don't.
4. Build the plan: what you'll change, by when, what the revised forecast is, and how you'll know it's working.
5. Know what you need: decisions, budget, help from sales or product.
6. Deliver it in person or on a call, not first by email; follow up in writing.

The structure in a few sentences: 'Pipeline is 25% behind target this quarter. The main cause is X; I underestimated Y. Here's what I'm changing and the revised forecast. I need Z from you.'

Variance vs pattern: one bad month may be noise (seasonality, timing of big deals); look at the trend and leading indicators. Three months in a row is a pattern that requires a change of plan.

Revising targets: when the original target was based on wrong assumptions, revise early with clear reasoning. Boards accept revised targets with good reasons; they don't accept silent misses.

After the conversation: report progress against the recovery plan weekly until it's back on track.

Common mistakes: hoping it will fix itself; blaming others; vague plans; burying bad news in long reports; and over-promising a recovery.
""".trim(),
        breaks = """
Owning your part shouldn't become taking the blame for everything. If a miss was caused by decisions outside your control, say so factually, without defensiveness — boards need an accurate diagnosis, not a sacrifice.

Revising targets early is right when the plan was wrong. Revising them every quarter is a pattern that destroys credibility; if forecasts keep missing, fix the forecasting method.

And some crises are bigger than marketing — a product failure, a security breach. Your job then is to support the company's response, not to manage the narrative around marketing's numbers.
""".trim(),
    ),

    Lesson("del3", "Renewal, expansion and a graceful exit", 7, """
Retainers end for three reasons: the goals were reached and nothing new was set, the relationship weakened, or the value stopped being visible. You can prevent all three.

Renew the plan every quarter with fresh goals. A retainer without new goals drifts toward cancellation.

Make value visible: monthly one-page reports against the baseline, and a quarterly review with the CEO.

Expand where you've earned it: more days, sales alignment, pricing work, hiring the team, a new market. Propose expansion at quarterly reviews, tied to the next goal.

Plan the end from the start. The best ending is hiring and onboarding your full-time replacement — the CMO or head of marketing who'll carry the plan forward. It's the most valuable thing you can leave, the referral nobody forgets, and companies (and founders) often hire you again later.

When you leave: a handover document (strategy, decisions, dashboards, access, open risks), a final review against the baseline, and a request for a case study and referrals.
""".trim(),
        listOf(
            "Set new goals every quarter.",
            "Propose expansion at quarterly reviews, tied to a goal.",
            "Leave with a handover, a final review, and referrals.",
        ),
        listOf(
            QA("A client ends a retainer after hitting every goal. Which of the three classic reasons is it, and how could you have prevented it?", "Goals reached with nothing new (others: weakened relationship, invisible value). Agree the next goals before the current ones are met."),
            QA("The CEO asks how you'd ideally end the engagement. What's the best answer?", "By hiring and onboarding my full-time replacement."),
            QA("Your last week with a client. What do you leave behind?", "A handover document, a final review against the baseline, and case-study and referral requests."),
            QA("Goals were hit and the client is considering ending the retainer. Is that a failure?", "Not necessarily — plan the exit well (hire your replacement, hand over, step down to advisory). A great ending produces referrals and often a return later."),
        ),
        example = """
Month 9 at ShiftWell: pipeline goal reached. Quarterly review proposes: (1) next goal — 30% of new ARR from partners; (2) expansion — lead the hiring of a Head of Marketing (+1 day/month for 3 months); (3) then step down to advisory at $3k/month. Maya accepts all three.

Elsewhere — PE exit: at Crewline, the planned end of the engagement was the sale process. In year four, the fractional built the commercial evidence pack, handed the growth engine to a newly hired VP Marketing, and stayed on as an advisor through diligence — the buyer's commercial due diligence interviewed both.
""".trim(),
        exercise = Exercise(
            "Your client hit the goals you set. Write the quarterly review proposal: the next goal, an expansion offer, and the exit path.",
            listOf("Fresh, ambitious goal", "Expansion tied to value", "Graceful exit plan", "Commercially sound"),
        ),
        sources = listOf("Alan Weiss — Million Dollar Consulting"),
        deeper = """
Renewing, expanding and ending engagements well.

Preventing the three reasons retainers end:
- Goals reached with nothing new: agree the next goals before the current ones are met; the quarterly review is where this happens.
- Weakened relationship: maintain regular, honest contact with the CEO; address tensions early.
- Invisible value: report results in revenue terms monthly; remind the CEO of the baseline.

The quarterly review: baseline vs now, what worked, what didn't, what you'd change, the next quarter's goals and bets, and the right engagement shape for the next phase. This is where renewals and expansions are decided.

Expanding with integrity: propose more scope only where you see value the client wants (a launch, a new segment, a pricing project). Show the expected return. Don't push expansion when the core work isn't fully delivering.

Planning the exit from the start: the best engagements end with a strong internal team or a full-time leader in place. Discuss with the CEO when the company will be ready for a full-time leader, and plan the hire.

The handover: a document covering strategy, plans, numbers, decisions and reasoning, team and agency notes, and open risks; a final review against baseline; introductions to the new leader; and a period of overlap or advisory support.

After you leave: ask for a case study and referrals; stay in touch (quarterly check-ins); many former clients return or refer when circumstances change.

Common mistakes: avoiding the renewal conversation; expansion pitches without results; abrupt endings; poor handovers; and losing touch with former clients.
""".trim(),
        breaks = """
Some clients will leave regardless of results — budget cuts, an acquisition, a new CEO with their own people. Don't treat every departure as a retention failure; make sure the handover is excellent.

Expansion offers can feel opportunistic if they come before value is visible. Propose expansion only where the client already sees results and the next goal is clear.

And hiring your replacement isn't always possible — a company may not be ready to afford a full-time leader. Then a step-down to advisory, with clear owners for each bet, is the responsible exit.
""".trim(),
    ),
))
